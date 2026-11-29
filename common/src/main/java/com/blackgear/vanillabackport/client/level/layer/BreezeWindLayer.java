package com.blackgear.vanillabackport.client.level.layer;

import com.blackgear.vanillabackport.client.level.model.entity.BreezeModel;
import com.blackgear.vanillabackport.client.level.renderer.entity.mob.BreezeRenderer;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.client.registries.ModRenderTypes;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class BreezeWindLayer extends RenderLayer<Breeze, BreezeModel<Breeze>> {
	private static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("textures/entity/breeze/breeze_wind.png");
	private final BreezeModel<Breeze> model;

	public BreezeWindLayer(EntityRendererProvider.Context context, RenderLayerParent<Breeze, BreezeModel<Breeze>> renderer) {
		super(renderer);
		this.model = new BreezeModel<>(context.bakeLayer(ModModelLayers.BREEZE_WIND));
	}

	@Override
	public void render(
		PoseStack pose,
		MultiBufferSource buffer,
		int packedLight,
		Breeze breeze,
		float limbSwing,
		float limbSwingAmount,
		float partialTick,
		float ageInTicks,
		float netHeadYaw,
		float headPitch
	) {
		float progress = breeze.tickCount + partialTick;
		VertexConsumer vertices = buffer.getBuffer(ModRenderTypes.breezeWind(TEXTURE_LOCATION, this.xOffset(progress) % 1.0F, 0.0F));
		this.model.setupAnim(breeze, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		BreezeRenderer.enable(this.model, this.model.wind()).renderToBuffer(pose, vertices, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
	}

	private float xOffset(float tickCount) {
		return tickCount * 0.02F;
	}
}
