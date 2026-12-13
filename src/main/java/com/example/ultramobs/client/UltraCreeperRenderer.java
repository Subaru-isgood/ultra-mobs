package com.example.ultramobs.client;

import com.example.ultramobs.entity.UltraCreeper;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class UltraCreeperRenderer extends MobRenderer<UltraCreeper, CreeperRenderState, UltraCreeperModel> {
    private static final ResourceLocation CREEPER_LOCATION =
            ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper.png");

    public UltraCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new UltraCreeperModel(context.bakeLayer(UltraCreeperModel.LAYER)), 0.5F);
    }

    @Override
    public CreeperRenderState createRenderState() {
        return new CreeperRenderState();
    }

    @Override
    public void extractRenderState(UltraCreeper entity, CreeperRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.swelling = entity.getSwelling(partialTick);
        state.isPowered = entity.isPowered();
    }

    @Override
    protected float getWhiteOverlayProgress(CreeperRenderState state) {
        float swelling = state.swelling;
        return (int) (swelling * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(swelling, 0.5F, 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(CreeperRenderState state) {
        return CREEPER_LOCATION;
    }
}
