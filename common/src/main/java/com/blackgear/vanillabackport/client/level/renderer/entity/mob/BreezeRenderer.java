package com.blackgear.vanillabackport.client.level.renderer.entity.mob;

import com.blackgear.vanillabackport.client.level.layer.BreezeEyesLayer;
import com.blackgear.vanillabackport.client.level.layer.BreezeWindLayer;
import com.blackgear.vanillabackport.client.level.model.entity.BreezeModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class BreezeRenderer extends MobRenderer<Breeze, BreezeModel<Breeze>> {
	private static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("textures/entity/breeze/breeze.png");

	public BreezeRenderer(EntityRendererProvider.Context context) {
		super(context, new BreezeModel<>(context.bakeLayer(ModModelLayers.BREEZE)), 0.5F);
		this.addLayer(new BreezeWindLayer(context, this));
		this.addLayer(new BreezeEyesLayer(this));
	}
	
	@Override
	public void render(Breeze breeze, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
		BreezeModel<Breeze> model = this.getModel();
		enable(model, model.head(), model.rods());
		super.render(breeze, entityYaw, partialTicks, poseStack, buffer, packedLight);
	}

	@Override
	public ResourceLocation getTextureLocation(Breeze breeze) {
		return TEXTURE_LOCATION;
	}

	public static BreezeModel<Breeze> enable(BreezeModel<Breeze> model, ModelPart... parts) {
		model.head().visible = false;
		model.eyes().visible = false;
		model.rods().visible = false;
		model.wind().visible = false;

		for (ModelPart modelPart : parts) {
			modelPart.visible = true;
		}

		return model;
	}
}
