package com.blackgear.vanillabackport.client.level.model.entity.baby;

import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.extensions.AxolotlAnimationState;
import com.blackgear.vanillabackport.client.level.animation.baby.BabyAxolotlAnimation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.animal.axolotl.Axolotl;

@Environment(EnvType.CLIENT)
public class BabyAxolotlModel extends HierarchicalModel<Axolotl> {
	private final ModelPart root;
	
	public BabyAxolotlModel(ModelPart root) {
		this.root = root;
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition part = mesh.getRoot();
		PartDefinition root = part.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition body = root.addOrReplaceChild("body",
			CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-2.0F, -0.75F, -2.75F, 4.0F, 2.0F, 6.0F)
				.texOffs(0, 12)
				.addBox(0.0F, -1.75F, -2.75F, 0.0F, 3.0F, 5.0F),
			PartPose.offset(0.0F, -1.25F, 1.75F)
		);
		body.addOrReplaceChild("right_front_leg",
			CubeListBuilder.create().texOffs(20, 16).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F),
			PartPose.offset(-2.0F, 0.25F, -1.25F)
		);
		PartDefinition right_leg = body.addOrReplaceChild("right_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 0.25F, 1.75F, 0.0F, 1.5708F, 1.5708F));
		right_leg.addOrReplaceChild("right_leg_r1",
			CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 1.5708F)
		);
		body.addOrReplaceChild("left_front_leg",
			CubeListBuilder.create().texOffs(20, 13).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F),
			PartPose.offset(2.0F, 0.25F, -1.25F)
		);
		body.addOrReplaceChild("left_hind_leg",
			CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F),
			PartPose.offset(2.0F, 0.25F, 1.75F)
		);
		body.addOrReplaceChild("tail",
			CubeListBuilder.create().texOffs(10, 9).addBox(0.0F, -1.5F, -1.0F, 0.0F, 3.0F, 8.0F),
			PartPose.offset(0.0F, -0.25F, 3.25F)
		);
		PartDefinition head = body.addOrReplaceChild("head",
			CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 3.0F, 4.0F),
			PartPose.offset(0.0F, 0.25F, -2.75F)
		);
		head.addOrReplaceChild("left_gills",
			CubeListBuilder.create().texOffs(20, 8).addBox(0.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F),
			PartPose.offset(3.0F, -0.5F, -2.0F)
		);
		head.addOrReplaceChild("right_gills",
			CubeListBuilder.create().texOffs(20, 3).addBox(-3.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F),
			PartPose.offset(-3.0F, -0.5F, -2.0F)
		);
		head.addOrReplaceChild("top_gills",
			CubeListBuilder.create().texOffs(20, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 3.0F, 0.0F),
			PartPose.offset(0.0F, -2.0F, -2.0F)
		);
		
		return LayerDefinition.create(mesh, 32, 32);
	}
	
	@Override
	public void setupAnim(Axolotl entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		if (entity instanceof AxolotlAnimationState animator) {
			if (animator.walkAnimationState().isStarted()) {
				this.animateWalk(BabyAxolotlAnimation.AXOLOTL_WALK_FLOOR, limbSwing, limbSwingAmount, 15.0F, 30.0F);
			}
			
			this.animate(animator.swimAnimationState(), BabyAxolotlAnimation.BABY_AXOLOTL_SWIM, ageInTicks);
			this.animate(animator.walkUnderWaterAnimationState(), BabyAxolotlAnimation.WALK_FLOOR_UNDERWATER, ageInTicks);
			this.animate(animator.idleOnGroundAnimationState(), BabyAxolotlAnimation.BABY_AXOLOTL_IDLE_FLOOR, ageInTicks);
			this.animate(animator.idleUnderWaterAnimationState(), BabyAxolotlAnimation.IDLE_UNDERWATER, ageInTicks);
			this.animate(animator.idleUnderWaterOnGroundAnimationState(), BabyAxolotlAnimation.IDLE_FLOOR_UNDERWATER, ageInTicks);
			this.animate(animator.playDeadAnimationState(), BabyAxolotlAnimation.BABY_AXOLOTL_PLAY_DEAD, ageInTicks);
		}
	}
	
	@Override
	public ModelPart root() {
		return this.root;
	}
}