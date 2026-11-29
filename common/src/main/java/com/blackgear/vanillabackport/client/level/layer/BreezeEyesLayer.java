package com.blackgear.vanillabackport.client.level.layer;

import com.blackgear.vanillabackport.client.level.model.entity.BreezeModel;
import com.blackgear.vanillabackport.client.level.renderer.entity.mob.BreezeRenderer;
import com.blackgear.vanillabackport.client.registries.ModRenderTypes;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class BreezeEyesLayer extends RenderLayer<Breeze, BreezeModel<Breeze>> {
	private static final RenderType BREEZE_EYES = ModRenderTypes.breezeEyes(new ResourceLocation("textures/entity/breeze/breeze_eyes.png"));

	public BreezeEyesLayer(RenderLayerParent<Breeze, BreezeModel<Breeze>> renderLayerParent) {
		super(renderLayerParent);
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
		VertexConsumer vertices = buffer.getBuffer(BREEZE_EYES);
		BreezeModel<Breeze> model = this.getParentModel();
		BreezeRenderer.enable(model, model.head(), model.eyes()).renderToBuffer(pose, vertices, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
	}
}
