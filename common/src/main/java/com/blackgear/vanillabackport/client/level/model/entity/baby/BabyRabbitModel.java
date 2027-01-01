package com.blackgear.vanillabackport.client.level.model.entity.baby;

import com.blackgear.platform.client.animator.v3.KeyframeAnimation;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.extensions.RabbitAnimationState;
import com.blackgear.vanillabackport.client.level.animation.baby.BabyRabbitAnimation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.RabbitModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.animal.Rabbit;
import org.jetbrains.annotations.NotNull;

public class BabyRabbitModel<T extends Rabbit> extends RabbitModel<T> {
    private final ModelPart root;
    private final ModelPart headx;
    
    private final KeyframeAnimation hopAnimation;
    private final KeyframeAnimation idleHeadTiltAnimation;
    
    public BabyRabbitModel(ModelPart root) {
        super(root);
        this.root = root;
        ModelPart body = root.getChild("body");
        this.headx = body.getChild("headx");
        
        this.hopAnimation = BabyRabbitAnimation.HOP.bake(root);
        this.idleHeadTiltAnimation = BabyRabbitAnimation.IDLE_HEAD_TILT.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("left_hind_foot", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_hind_foot", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_haunch", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_haunch", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_front_leg", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_front_leg", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_ear", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_ear", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 1.6F));
        body.addOrReplaceChild("body_r1",
            CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 3.0F, 6.0F),
            PartPose.offsetAndRotation(0.0F, -2.0F, -1.6F, -0.5236F, 0.0F, 0.0F)
        );
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -2.2F, 2.0F));
        tail.addOrReplaceChild("tail_r1",
            CubeListBuilder.create().texOffs(0, 21).addBox(-1.4F, -2.0268F, -1.0177F, 3.0F, 3.0F, 3.0F),
            PartPose.offsetAndRotation(-0.1F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F)
        );
        PartDefinition head = body.addOrReplaceChild("headx",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 4.0F, 4.0F),
            PartPose.offset(0.0F, -5.0F, -2.6F)
        );
        head.addOrReplaceChild("right_ear",
            CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
            PartPose.offset(-1.5F, -3.5F, -0.5F)
        );
        head.addOrReplaceChild("left_ear",
            CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
            PartPose.offset(1.5F, -3.5F, -0.5F)
        );
        PartDefinition frontLegs = body.addOrReplaceChild("frontlegs", CubeListBuilder.create(), PartPose.offset(0.0F, -2.5F, -2.6F));
        PartDefinition leftFrontLeg = frontLegs.addOrReplaceChild("left_front_leg",
            CubeListBuilder.create(),
            PartPose.offsetAndRotation(1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
        );
        leftFrontLeg.addOrReplaceChild("left_front_leg_r1",
            CubeListBuilder.create().texOffs(18, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        PartDefinition rightFrontLeg = frontLegs.addOrReplaceChild("right_front_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F));
        rightFrontLeg.addOrReplaceChild("right_front_leg_r1",
            CubeListBuilder.create().texOffs(14, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        PartDefinition backLegs = root.addOrReplaceChild("backlegs", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 2.0F));
        PartDefinition leftBackLeg = backLegs.addOrReplaceChild("left_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F));
        leftBackLeg.addOrReplaceChild("left_haunch",
            CubeListBuilder.create().texOffs(10, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            PartPose.offsetAndRotation(1.0F, 0.0F, 0.5F, 0.0F, -0.7854F, 0.0F)
        );
        PartDefinition rightBackLeg = backLegs.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F));
        rightBackLeg.addOrReplaceChild("right_haunch",
            CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            PartPose.offsetAndRotation(0.5F, 0.0F, -0.9F, 0.0F, 0.7854F, 0.0F)
        );
        
        return LayerDefinition.create(mesh, 32, 32);
    }
    
    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(pose, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
    
    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity instanceof RabbitAnimationState state) {
            this.root.getAllParts().forEach(ModelPart::resetPose);
            if (!state.idleHeadTiltAnimationState().isStarted()) {
                this.headx.xRot += headPitch * ((float)Math.PI / 180F);
                this.headx.yRot += netHeadYaw * ((float)Math.PI / 180F);
            }
            
            this.hopAnimation.apply(state.hopAnimationState(), ageInTicks);
            this.idleHeadTiltAnimation.apply(state.idleHeadTiltAnimationState(), ageInTicks);
        }
    }
}