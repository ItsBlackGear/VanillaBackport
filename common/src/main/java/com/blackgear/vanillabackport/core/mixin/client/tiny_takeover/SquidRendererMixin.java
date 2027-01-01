package com.blackgear.vanillabackport.core.mixin.client.tiny_takeover;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.SquidRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Squid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SquidRenderer.class)
public class SquidRendererMixin { // TODO: integrate into special mob renderer
    @Inject(method = "setupRotations(Lnet/minecraft/world/entity/animal/Squid;Lcom/mojang/blaze3d/vertex/PoseStack;FFF)V", at = @At("HEAD"), cancellable = true)
    private <T extends Squid> void vb$handleBabyTransforms(T entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, CallbackInfo ci) {
        if (entity.isBaby()) {
            float xBodyRot = Mth.lerp(partialTicks, entity.xBodyRotO, entity.xBodyRot);
            float zBodyRot = Mth.lerp(partialTicks, entity.zBodyRotO, entity.zBodyRot);
            poseStack.translate(0.0F, 0.25F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - rotationYaw));
            poseStack.mulPose(Axis.XP.rotationDegrees(xBodyRot));
            poseStack.mulPose(Axis.YP.rotationDegrees(zBodyRot));
            poseStack.translate(0.0F, -0.6F, 0.0F);
            ci.cancel();
        }
    }
}