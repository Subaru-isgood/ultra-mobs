package com.example.ultramobs.client;

import com.example.ultramobs.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.ZombieRenderer;

public class UltraMobsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.ULTRA_ZOMBIE, ZombieRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(UltraCreeperModel.LAYER, UltraCreeperModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ULTRA_CREEPER, UltraCreeperRenderer::new);
    }
}
