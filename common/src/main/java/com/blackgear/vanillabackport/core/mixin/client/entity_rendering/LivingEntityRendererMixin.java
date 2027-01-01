package com.blackgear.vanillabackport.core.mixin.client.entity_rendering;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.DynamicEntityRenderers;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RendererAccess;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.core.compat.ClientCompat;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntityRenderer.class, priority = 500) @SuppressWarnings("unchecked")
public abstract class LivingEntityRendererMixin<T extends LivingEntity, M extends EntityModel<T>> implements RendererAccess<T, M> {
    @Shadow protected M model;
    
    @Unique private EntityRendererProvider.Context vb$context;
    @Unique private DynamicEntityRenderer<T, M> vb$renderer;
    @Unique private boolean vb$resolved;
    @Unique private @Nullable Skin<M> vb$skin;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void vb$onInit(EntityRendererProvider.Context context, M model, float shadowRadius, CallbackInfo ci) {
        this.vb$context = context;
    }
    
    @Unique
    private @Nullable DynamicEntityRenderer<T, M> vb$renderer(LivingEntity entity) {
        if (!this.vb$resolved) {
            this.vb$renderer = DynamicEntityRenderers.create((EntityType<T>) entity.getType(), this.vb$context);
            this.vb$resolved = true;
        }
        
        return ClientCompat.getNMLActiveRemodel(entity) ? null : this.vb$renderer;
    }
    
    @Override
    public @Nullable DynamicEntityRenderer<T, M> vb$getDynamicRenderer() {
        return this.vb$renderer;
    }
    
    @WrapOperation(
        method = "getRenderType",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;"
        ))
    private ResourceLocation vb$texture(LivingEntityRenderer<T, M> instance, Entity entity, Operation<ResourceLocation> original) {
        ResourceLocation vanilla = original.call(instance, entity);
        if (!(entity instanceof LivingEntity living)) return vanilla;
        
        Skin<M> skin = this.vb$skin;
        if (skin == null && !ClientCompat.shouldBypassBabyModel(living)) {
            DynamicEntityRenderer<T, M> renderer = this.vb$renderer(living);
            skin = renderer != null ? renderer.resolve((T) living) : null;
        }
        return skin != null && skin.texture() != null ? skin.texture() : vanilla;
    }
    
    @WrapMethod(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V")
    private void vb$render(T entity, float yaw, float partialTicks, PoseStack pose, MultiBufferSource buffer, int light, Operation<Void> original) {
        DynamicEntityRenderer<T, M> renderer = this.vb$renderer(entity);
        M vanillaModel = this.model;
        Skin<M> previousSkin = this.vb$skin;
        
        Skin<M> skin = (renderer != null && !ClientCompat.shouldBypassBabyModel(entity))
            ? renderer.resolve(entity)
            : null;
        
        this.vb$skin = skin;
        if (skin != null && skin.model() != null) {
            this.model = skin.model();
        }
        
        try {
            original.call(entity, yaw, partialTicks, pose, buffer, light);
        } finally {
            this.model = vanillaModel;
            this.vb$skin = previousSkin;
        }
    }
    
    @WrapOperation(
        method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/EntityModel;young:Z", opcode = Opcodes.PUTFIELD)
    )
    private void vb$young(EntityModel<?> model, boolean value, Operation<Void> original, T entity) {
        Skin<M> skin = this.vb$skin;
        boolean suppress = skin != null && skin.suppressYouth() && entity.isBaby();
        original.call(model, !suppress && value);
    }
    
    @WrapOperation(
        method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;scale(Lnet/minecraft/world/entity/LivingEntity;Lcom/mojang/blaze3d/vertex/PoseStack;F)V"
        )
    )
    private void vb$scale(LivingEntityRenderer<T, M> instance, T entity, PoseStack pose, float partialTicks, Operation<Void> original) {
        Skin<M> skin = this.vb$skin;
        if (skin == null || !skin.suppressScale()) {
            original.call(instance, entity, pose, partialTicks);
        }
    }
}