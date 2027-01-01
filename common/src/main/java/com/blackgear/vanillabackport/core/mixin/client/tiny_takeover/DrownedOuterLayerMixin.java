package com.blackgear.vanillabackport.core.mixin.client.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.DynamicEntityRenderers;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyDrownedModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.DrownedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.DrownedOuterLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Drowned;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrownedOuterLayer.class)
public abstract class DrownedOuterLayerMixin extends RenderLayer<Drowned, DrownedModel<Drowned>> {
    @Unique private DrownedModel<Drowned> vb$model;
    
    public DrownedOuterLayerMixin(RenderLayerParent<Drowned, DrownedModel<Drowned>> renderer) {
        super(renderer);
    }
    
    @Inject(method = "<init>", at = @At("TAIL"))
    private void vb$onInit(RenderLayerParent<Drowned, DrownedModel<Drowned>> renderer, EntityModelSet modelSet, CallbackInfo ci) {
        this.vb$model = new BabyDrownedModel<>(modelSet.bakeLayer(ModModelLayers.DROWNED_BABY_OUTER_LAYER));
    }
    
    @WrapOperation(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/monster/Drowned;FFFFFF)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/layers/DrownedOuterLayer;coloredCutoutModelCopyLayerRender(Lnet/minecraft/client/model/EntityModel;Lnet/minecraft/client/model/EntityModel;Lnet/minecraft/resources/ResourceLocation;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFFFFF)V"))
    private void wrapLayer(EntityModel<Drowned> parent, EntityModel<Drowned> model, ResourceLocation texture, PoseStack pose, MultiBufferSource buffer, int packedLight, LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float partialTicks, float red, float green, float blue, Operation<Void> original) {
        if (entity instanceof Drowned drowned && drowned.isBaby() && DynamicEntityRenderers.hasDynamicModel(this, drowned)) {
            model = this.vb$model;
            texture = new ResourceLocation("textures/entity/zombie/drowned_outer_layer_baby.png");
        }
        
        original.call(parent, model, texture, pose, buffer, packedLight, entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, partialTicks, red, green, blue);
    }
}