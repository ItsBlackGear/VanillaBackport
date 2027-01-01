package com.blackgear.vanillabackport.client.level.model.entity.baby;

import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.npc.Villager;

public class BabyVillagerModel<T extends Villager> extends VillagerModel<T> {
    public BabyVillagerModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        return LayerDefinition.create(createBodyModel(), 64, 64);
    }

    public static LayerDefinition createNoHatLayer() {
        return LayerDefinition.create(createNoHatModel(), 64, 64);
    }

    public static MeshDefinition createNoHatModel() {
        MeshDefinition mesh = createBodyModel();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));
        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        hat.addOrReplaceChild("hat_rim", CubeListBuilder.create(), PartPose.ZERO);
        head.addOrReplaceChild("hat_rim", CubeListBuilder.create(), PartPose.ZERO);
        head.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.ZERO);
        return mesh;
    }

    public static MeshDefinition createBodyModel() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition arms = root.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 17.5F, 0.0F));
        arms.addOrReplaceChild("right_hand",
            CubeListBuilder.create().texOffs(36, 15).addBox(-1.0F, -2.4925F, -1.8401F, 2.0F, 4.0F, 2.0F).texOffs(16, 15).addBox(5.0F, -2.4925F, -1.8401F, 2.0F, 4.0F, 2.0F),
            PartPose.offsetAndRotation(-3.0F, 1.4025F, -0.9599F, -1.0472F, 0.0F, 0.0F)
        );
        arms.addOrReplaceChild("middlearm_r1",
            CubeListBuilder.create().texOffs(24, 17).addBox(-2.0F, -0.9924F, -0.9825F, 4.0F, 2.0F, 2.0F),
            PartPose.offsetAndRotation(0.0F, 0.9024F, -1.8175F, -1.0472F, 0.0F, 0.0F)
        );
        root.addOrReplaceChild("right_leg",
            CubeListBuilder.create().texOffs(8, 23).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F),
            PartPose.offset(-1.0F, 21.5F, 0.0F)
        );
        root.addOrReplaceChild("left_leg",
            CubeListBuilder.create().texOffs(0, 23).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F),
            PartPose.offset(1.0F, 21.5F, 0.0F)
        );

        PartDefinition head = root.addOrReplaceChild("head",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -3.5F, 8.0F, 8.0F, 7.0F),
            PartPose.offset(0.0F, 16.0F, 0.0F)
        );

        PartDefinition hat = head.addOrReplaceChild("hat",
            CubeListBuilder.create().texOffs(0, 30).addBox(-4.0F, -4.0F, -3.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.3F)),
            PartPose.offset(0.0F, -4.0F, 0.0F)
        );
        hat.addOrReplaceChild("hat_rim", CubeListBuilder.create(), PartPose.ZERO);

        head.addOrReplaceChild("hat_rim",
            CubeListBuilder.create().texOffs(0, 45).addBox(-7.0F, -0.5F, -6.0F, 14.0F, 1.0F, 12.0F),
            PartPose.offset(0.0F, -4.5F, 0.0F)
        );

        head.addOrReplaceChild("nose",
            CubeListBuilder.create().texOffs(23, 0).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F),
            PartPose.offset(0.0F, -2.0F, -4.0F)
        );
        root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 15).addBox(-2.0F, -2.75F, -1.5F, 4.0F, 5.0F, 3.0F),
            PartPose.offset(0.0F, 18.75F, 0.0F)
        );
        root.addOrReplaceChild("bb_main",
            CubeListBuilder.create().texOffs(16, 21).addBox(-2.5F, -8.0F, -1.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.2F)),
            PartPose.offset(0.5F, 24.0F, 0.0F)
        );
        return mesh;
    }
}