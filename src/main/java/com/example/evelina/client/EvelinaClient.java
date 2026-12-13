package com.example.evelina.client;

import com.example.evelina.EvelinaMod;
import com.example.evelina.entity.EvelinaEntity;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EvelinaMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class EvelinaClient {
    private EvelinaClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EvelinaMod.EVELINA.get(), EvelinaRenderer::new);
    }

    private static final class EvelinaRenderer
            extends HumanoidMobRenderer<EvelinaEntity, ZombieModel<EvelinaEntity>> {
        private static final ResourceLocation TEXTURE =
                new ResourceLocation("minecraft", "textures/entity/zombie/zombie.png");

        private EvelinaRenderer(EntityRendererProvider.Context context) {
            super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
        }

        @Override
        public ResourceLocation getTextureLocation(EvelinaEntity entity) {
            return TEXTURE;
        }
    }
}
