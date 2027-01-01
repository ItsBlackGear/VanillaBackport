package com.blackgear.vanillabackport.core.mixin.client.tiny_takeover;

import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyLlamaModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.LlamaModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.LlamaDecorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.horse.Llama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LlamaDecorLayer.class)
public abstract class LlamaDecorLayerMixin extends RenderLayer<Llama, LlamaModel<Llama>> {
    @Unique private LlamaModel<Llama> vb$model;
    
    public LlamaDecorLayerMixin(RenderLayerParent<Llama, LlamaModel<Llama>> renderer) {
        super(renderer);
    }
    
    @Inject(method = "<init>", at = @At("TAIL"))
    private void vb$onInit(RenderLayerParent<Llama, LlamaModel<Llama>> renderer, EntityModelSet modelSet, CallbackInfo ci) {
        this.vb$model = new BabyLlamaModel<>(modelSet.bakeLayer(ModModelLayers.LLAMA_BABY_DECOR));
    }
    
    @Inject(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/horse/Llama;FFFFFF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void vb$preRender(PoseStack poseStack, MultiBufferSource buffer, int packedLight, Llama entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (entity.isBaby() && !entity.isTraderLlama()) {
            ci.cancel();
        }
    }
    
    @WrapOperation(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/horse/Llama;FFFFFF)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/RenderType;entityCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"
        )
    )
    private RenderType vb$wrapRenderType(ResourceLocation location, Operation<RenderType> original, PoseStack poseStack, MultiBufferSource buffer, int packedLight, Llama entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isBaby() && entity.isTraderLlama()) {
            ResourceLocation texture = new ResourceLocation("textures/entity/equipment/llama_body/trader_llama_baby.png");
            if (Minecraft.getInstance().getResourceManager().getResource(texture).isPresent()) {
                location = texture;
            }
        }
        
        return original.call(location);
    }
    
    @WrapOperation(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/horse/Llama;FFFFFF)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/model/LlamaModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;IIFFFF)V"
        )
    )
    private void vb$wrapRenderToBuffer(LlamaModel<Llama> model, PoseStack poseStack, VertexConsumer buffer, int packedLight, int overlay, float red, float green, float blue, float alpha, Operation<Void> original, PoseStack methodPoseStack, MultiBufferSource methodBuffer, int methodPackedLight, Llama entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isBaby() && entity.isTraderLlama() && this.vb$model != null) {
            this.vb$model.young = false;
            this.getParentModel().copyPropertiesTo(this.vb$model);
            this.vb$model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            original.call(this.vb$model, poseStack, buffer, packedLight, overlay, red, green, blue, alpha);
            return;
        }
        
        original.call(model, poseStack, buffer, packedLight, overlay, red, green, blue, alpha);
    }
}