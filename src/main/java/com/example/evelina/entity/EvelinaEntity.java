package com.example.evelina.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EvelinaEntity extends Zombie {
    private int hunger = 0; // 0 = full, 100 = starving

    public EvelinaEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
        setCustomName(Component.literal("Эвелина"));
        setCustomNameVisible(true);
        xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Zombie.createAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.27D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount % 200 == 0) {
            hunger = Math.min(100, hunger + 5);
            if (getAttribute(Attributes.ATTACK_DAMAGE) != null) {
                getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(hunger >= 60 ? 8.0D : 4.0D);
            }
            if (hunger >= 60 && tickCount % 400 == 0) {
                Player nearest = level().getNearestPlayer(this, 24.0D);
                if (nearest != null) setTarget(nearest);
            }
        }
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        return hunger >= 60 && super.canAttack(target);
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (held.isEdible() && hunger > 0) {
            if (!level().isClientSide) {
                int foodValue = held.getFoodProperties(this).getNutrition();
                hunger = Math.max(0, hunger - Math.max(15, foodValue * 5));
                if (!player.getAbilities().instabuild) held.shrink(1);
                setHealth(Math.min(getMaxHealth(), getHealth() + 4.0F));
                if (hunger < 60) setTarget(null);
                player.displayClientMessage(Component.literal("Эвелина довольно улыбается. Голод: " + hunger + "/100"), true);
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        player.displayClientMessage(Component.literal("Эвелина: «Ням-ням... принеси мне что-нибудь вкусное!»"), true);
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("EvelinaHunger", hunger);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        hunger = tag.getInt("EvelinaHunger");
    }
}
