package com.example.ultramobs.client;

import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;

public class UltraCreeperModel extends CreeperModel {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("ultra_mobs", "ultra_creeper"), "main");

    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;

    public UltraCreeperModel(ModelPart root) {
        super(root);
        this.rightHindLeg = root.getChild(PartNames.RIGHT_HIND_LEG);
        this.leftHindLeg = root.getChild(PartNames.LEFT_HIND_LEG);
        this.rightFrontLeg = root.getChild(PartNames.RIGHT_FRONT_LEG);
        this.leftFrontLeg = root.getChild(PartNames.LEFT_FRONT_LEG);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(PartNames.HEAD,
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 6.0F, 0.0F));

        root.addOrReplaceChild(PartNames.BODY,
                CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 6.0F, 0.0F));

        CubeListBuilder legBuilder = CubeListBuilder.create()
                .texOffs(0, 16)
                .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, CubeDeformation.NONE);

        root.addOrReplaceChild(PartNames.RIGHT_HIND_LEG, legBuilder, PartPose.offset(-2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild(PartNames.LEFT_HIND_LEG, legBuilder, PartPose.offset(2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild(PartNames.RIGHT_FRONT_LEG, legBuilder, PartPose.offset(-2.0F, 18.0F, -4.0F));
        root.addOrReplaceChild(PartNames.LEFT_FRONT_LEG, legBuilder, PartPose.offset(2.0F, 18.0F, -4.0F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(CreeperRenderState state) {
        super.setupAnim(state);
        float quarterTurn = (float) (Math.PI / 2.0);
        // Point the 4 legs in 4 different directions: left, right, forward, backward
        this.rightFrontLeg.zRot = quarterTurn;    // Right
        this.leftFrontLeg.zRot = -quarterTurn;    // Left
        this.rightHindLeg.xRot = -quarterTurn;    // Forward
        this.leftHindLeg.xRot = quarterTurn;      // Backward
    }
}
