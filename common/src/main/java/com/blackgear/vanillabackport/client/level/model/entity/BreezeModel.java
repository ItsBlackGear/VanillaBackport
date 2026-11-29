package com.blackgear.vanillabackport.client.level.model.entity;

import com.blackgear.vanillabackport.client.level.animation.BreezeAnimation;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

@Environment(EnvType.CLIENT)
public class BreezeModel<T extends Breeze> extends HierarchicalModel<T> {
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart eyes;
	private final ModelPart wind;
	private final ModelPart windTop;
	private final ModelPart windMid;
	private final ModelPart windBottom;
	private final ModelPart rods;

	public BreezeModel(ModelPart root) {
		super(RenderType::entityTranslucent);
		this.root = root;
		this.wind = root.getChild("wind_body");
		this.windBottom = this.wind.getChild("wind_bottom");
		this.windMid = this.windBottom.getChild("wind_mid");
		this.windTop = this.windMid.getChild("wind_top");
		this.head = root.getChild("body").getChild("head");
		this.eyes = this.head.getChild("eyes");
		this.rods = root.getChild("body").getChild("rods");
	}

	public static LayerDefinition createBodyLayer(int width, int height) {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition rods = body.addOrReplaceChild("rods", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));
		rods.addOrReplaceChild("rod_1",
			CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)),
			PartPose.offsetAndRotation(2.5981F, -3.0F, 1.5F, -2.7489F, -1.0472F, 3.1416F)
		);
		rods.addOrReplaceChild("rod_2",
			CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)),
			PartPose.offsetAndRotation(-2.5981F, -3.0F, 1.5F, -2.7489F, 1.0472F, 3.1416F)
		);
		rods.addOrReplaceChild("rod_3",
			CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)),
			PartPose.offsetAndRotation(0.0F, -3.0F, -3.0F, 0.3927F, 0.0F, 0.0F)
		);
		PartDefinition head = body.addOrReplaceChild("head",
			CubeListBuilder.create()
				.texOffs(4, 24)
				.addBox(-5.0F, -5.0F, -4.2F, 10.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0)
				.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
			PartPose.offset(0.0F, 4.0F, 0.0F)
		);
		head.addOrReplaceChild("eyes",
			CubeListBuilder.create()
				.texOffs(4, 24)
				.addBox(-5.0F, -5.0F, -4.2F, 10.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0)
				.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
			PartPose.offset(0.0F, 0.0F, 0.0F)
		);
		PartDefinition windBody = root.addOrReplaceChild("wind_body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition windBottom = windBody.addOrReplaceChild("wind_bottom",
			CubeListBuilder.create().texOffs(1, 83).addBox(-2.5F, -7.0F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)),
			PartPose.offset(0.0F, 24.0F, 0.0F)
		);
		PartDefinition windMid = windBottom.addOrReplaceChild("wind_mid",
			CubeListBuilder.create()
				.texOffs(74, 28)
				.addBox(-6.0F, -6.0F, -6.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(78, 32)
				.addBox(-4.0F, -6.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(49, 71)
				.addBox(-2.5F, -6.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)),
			PartPose.offset(0.0F, -7.0F, 0.0F)
		);
		windMid.addOrReplaceChild("wind_top",
			CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-9.0F, -8.0F, -9.0F, 18.0F, 8.0F, 18.0F, new CubeDeformation(0.0F))
				.texOffs(6, 6)
				.addBox(-6.0F, -8.0F, -6.0F, 12.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(105, 57)
				.addBox(-2.5F, -8.0F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)),
			PartPose.offset(0.0F, -6.0F, 0.0F)
		);
		return LayerDefinition.create(mesh, width, height);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float progress = ageInTicks * (float) Math.PI * -0.1F;
		this.windTop.x = Mth.cos(progress) * 1.0F * 0.6F;
		this.windTop.z = Mth.sin(progress) * 1.0F * 0.6F;
		this.windMid.x = Mth.sin(progress) * 0.5F * 0.8F;
		this.windMid.z = Mth.cos(progress) * 0.8F;
		this.windBottom.x = Mth.cos(progress) * -0.25F * 1.0F;
		this.windBottom.z = Mth.sin(progress) * -0.25F * 1.0F;
		this.head.y = 4.0F + Mth.cos(progress) / 4.0F;
		this.rods.yRot = ageInTicks * (float) Math.PI * 0.1F;
		this.animate(entity.shoot, BreezeAnimation.SHOOT, ageInTicks);
		this.animate(entity.slide, BreezeAnimation.SLIDE, ageInTicks);
		this.animate(entity.slideBack, BreezeAnimation.SLIDE_BACK, ageInTicks);
		this.animate(entity.longJump, BreezeAnimation.JUMP, ageInTicks);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	public ModelPart head() {
		return this.head;
	}

	public ModelPart eyes() {
		return this.eyes;
	}

	public ModelPart rods() {
		return this.rods;
	}

	public ModelPart wind() {
		return this.wind;
	}
}
