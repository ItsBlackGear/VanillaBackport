package com.blackgear.vanillabackport.client.level.model.entity.baby;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.SquidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

@Environment(EnvType.CLIENT)
public class BabySquidModel<T extends Entity> extends SquidModel<T> {
    public BabySquidModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();
        root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -5.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 13.0F, 0.0F)
        );
        CubeListBuilder tentacle = CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 6.0F, 2.0F);

        for (int i = 0; i < 8; i++) {
            double angle = i * Math.PI * 2.0 / 8.0;
            float x = (float) Math.cos(angle) * 3.0F;
            float z = (float) Math.sin(angle) * 3.0F;
            angle = i * Math.PI * -2.0 / 8.0 + (Math.PI / 2);
            float yRot = (float) angle;
            root.addOrReplaceChild("tentacle" + i, tentacle, PartPose.offsetAndRotation(x, 18.5F, z, 0.0F, yRot, 0.0F));
        }

        return LayerDefinition.create(meshdefinition, 32, 32);
    }
}