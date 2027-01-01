package com.blackgear.vanillabackport.core.mixin.client.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.DynamicEntityRenderers;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyWolfModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.WolfCollarLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WolfCollarLayer.class)
public abstract class WolfCollarLayerMixin extends RenderLayer<Wolf, WolfModel<Wolf>> {
    @Unique private WolfModel<Wolf> vb$model;
    
    public WolfCollarLayerMixin(RenderLayerParent<Wolf, WolfModel<Wolf>> renderer) {
        super(renderer);
    }
    
    @Inject(method = "<init>", at = @At("TAIL"))
    private void vb$onInit(RenderLayerParent<Wolf, WolfModel<Wolf>> renderer, CallbackInfo ci) {
        this.vb$model = new BabyWolfModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ModModelLayers.WOLF_BABY));
    }
    
    
    @WrapOperation(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/Wolf;FFFFFF)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/layers/WolfCollarLayer;renderColoredCutoutModel(Lnet/minecraft/client/model/EntityModel;Lnet/minecraft/resources/ResourceLocation;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFF)V")
    )
    private void vb$wrapRenderer(EntityModel<Wolf> instance, ResourceLocation texture, PoseStack poseStack, MultiBufferSource buffer, int packedLight, LivingEntity entity, float red, float green, float blue, Operation<Void> original, PoseStack methodPoseStack, net.minecraft.client.renderer.MultiBufferSource methodBuffer, int methodPackedLight, Wolf wolf, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (wolf.isBaby() && DynamicEntityRenderers.hasDynamicModel(this, wolf)) {
            instance.copyPropertiesTo(this.vb$model);
            this.vb$model.prepareMobModel(wolf, limbSwing, limbSwingAmount, partialTicks);
            this.vb$model.setupAnim(wolf, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            instance = this.vb$model;
            texture = new ResourceLocation("textures/entity/wolf/wolf_collar_baby.png");
        }
        
        original.call(instance, texture, poseStack, buffer, packedLight, entity, red, green, blue);
    }
}
