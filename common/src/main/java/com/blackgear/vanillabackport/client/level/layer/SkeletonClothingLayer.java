package com.blackgear.vanillabackport.client.level.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.RangedAttackMob;

@Environment(EnvType.CLIENT)
public class SkeletonClothingLayer<T extends Mob & RangedAttackMob, M extends EntityModel<T>> extends RenderLayer<T, M> {
	private final SkeletonModel<T> layerModel;
	private final ResourceLocation clothes;

	public SkeletonClothingLayer(RenderLayerParent<T, M> renderer, EntityModelSet modelSet, ModelLayerLocation modelLayer, ResourceLocation clothes) {
		super(renderer);
        this.clothes = clothes;
        this.layerModel = new SkeletonModel<>(modelSet.bakeLayer(modelLayer));
	}

	public void render(
		PoseStack poseStack,
		MultiBufferSource buffer,
		int packedLight,
		T livingEntity,
		float limbSwing,
		float limbSwingAmount,
		float partialTicks,
		float ageInTicks,
		float netHeadYaw,
		float headPitch
	) {
		coloredCutoutModelCopyLayerRender(
			this.getParentModel(),
			this.layerModel,
			this.clothes,
			poseStack,
			buffer,
			packedLight,
			livingEntity,
			limbSwing,
			limbSwingAmount,
			ageInTicks,
			netHeadYaw,
			headPitch,
			partialTicks,
			1.0F,
			1.0F,
			1.0F
		);
	}
}
