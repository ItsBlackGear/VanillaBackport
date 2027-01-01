package com.blackgear.vanillabackport.client.level.model.entity.baby;

import net.minecraft.client.model.LlamaModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.animal.horse.Llama;

public class BabyLlamaModel<T extends Llama> extends LlamaModel<T> {
    public BabyLlamaModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        return LayerDefinition.create(createBabyMesh(CubeDeformation.NONE), 64, 64);
    }

    public static LayerDefinition createDecorLayer(CubeDeformation grow) {
        return LayerDefinition.create(createBabyMesh(grow), 64, 64);
    }

    private static MeshDefinition createBabyMesh(CubeDeformation grow) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-3.0F, -9.0F, -4.0F, 6.0F, 11.0F, 4.0F, grow)
                .texOffs(0, 15)
                .addBox(-1.5F, -7.0F, -7.0F, 3.0F, 3.0F, 3.0F, grow)
                .texOffs(20, 4)
                .addBox(0.5F, -11.0F, -3.0F, 2.0F, 2.0F, 2.0F, grow)
                .texOffs(20, 0)
                .addBox(-2.5F, -11.0F, -3.0F, 2.0F, 2.0F, 2.0F, grow),
            PartPose.offset(0.0F, 12.0F, -4.0F)
        );
        root.addOrReplaceChild("right_hind_leg",
            CubeListBuilder.create().texOffs(0, 45).addBox(-1.4F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, grow),
            PartPose.offset(-2.5F, 16.5F, 4.5F)
        );
        root.addOrReplaceChild("left_hind_leg",
            CubeListBuilder.create().texOffs(12, 45).addBox(-1.6F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, grow),
            PartPose.offset(2.5F, 16.5F, 4.5F)
        );
        root.addOrReplaceChild("right_front_leg",
            CubeListBuilder.create().texOffs(0, 34).addBox(-1.4F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, grow),
            PartPose.offset(-2.5F, 16.5F, -3.5F)
        );
        root.addOrReplaceChild("left_front_leg",
            CubeListBuilder.create().texOffs(12, 34).addBox(-1.6F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, grow),
            PartPose.offset(2.5F, 16.5F, -3.5F)
        );
        root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 15).addBox(-4.0F, -3.0F, -8.5F, 8.0F, 6.0F, 13.0F, grow),
            PartPose.offset(0.0F, 14.0F, 2.5F)
        );
        root.addOrReplaceChild("right_chest",
            CubeListBuilder.create().texOffs(45, 28).addBox(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, grow),
            PartPose.offsetAndRotation(-8.5F, 4.0F, 3.0F, 0.0F, (float) (Math.PI / 2), 0.0F)
        );
        root.addOrReplaceChild("left_chest",
            CubeListBuilder.create().texOffs(45, 41).addBox(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, grow),
            PartPose.offsetAndRotation(5.5F, 4.0F, 3.0F, 0.0F, (float) (Math.PI / 2), 0.0F)
        );

        return mesh;
    }
}