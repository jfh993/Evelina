package com.example.evelina;

import com.example.evelina.entity.EvelinaEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(EvelinaMod.MODID)
public class EvelinaMod {
    public static final String MODID = "evelina";
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);

    public static final RegistryObject<EntityType<EvelinaEntity>> EVELINA =
            ENTITIES.register("evelina", () -> EntityType.Builder
                    .of(EvelinaEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .build("evelina"));

    public EvelinaMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        bus.addListener(this::createAttributes);
    }

    private void createAttributes(EntityAttributeCreationEvent event) {
        event.put(EVELINA.get(), EvelinaEntity.createAttributes().build());
    }
}
