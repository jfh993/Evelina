package com.example.evelina.client;

import com.example.evelina.EvelinaMod;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EvelinaMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class EvelinaClient {
    private EvelinaClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Use the complete vanilla zombie model and skin as a reliable fallback.
        // Replace the renderer's texture only after a finished Evelina skin is added.
        event.registerEntityRenderer(EvelinaMod.EVELINA.get(), ZombieRenderer::new);
    }
}
