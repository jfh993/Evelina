package com.example.evelina.client;

import com.example.evelina.EvelinaMod;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EvelinaMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class EvelinaClient {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EvelinaMod.EVELINA.get(), EvelinaZombieRenderer::new);
    }

    public static class EvelinaZombieRenderer extends ZombieRenderer {
        public EvelinaZombieRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public net.minecraft.resources.ResourceLocation getTextureLocation(net.minecraft.world.entity.monster.Zombie entity) {
            return new net.minecraft.resources.ResourceLocation(EvelinaMod.MODID, "textures/entity/evelina.png");
        }
    }
}
