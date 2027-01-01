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
    @Inject(method = "setupRotations(Lnet/minecraft/world/entity/animal/Squid;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V", at = @At("HEAD"), cancellable = true)
    private void vb$handleBabyTransforms(Squid entity, PoseStack pose, float bob, float yBodyRot, float partialTick, float scale, CallbackInfo ci) {
        if (entity.isBaby()) {
            float xBodyRot = Mth.lerp(partialTick, entity.xBodyRotO, entity.xBodyRot);
            float zBodyRot = Mth.lerp(partialTick, entity.zBodyRotO, entity.zBodyRot);
            pose.translate(0.0F, 0.25F, 0.0F);
            pose.mulPose(Axis.YP.rotationDegrees(180.0F - yBodyRot));
            pose.mulPose(Axis.XP.rotationDegrees(xBodyRot));
            pose.mulPose(Axis.YP.rotationDegrees(zBodyRot));
            pose.translate(0.0F, -0.6F, 0.0F);
            ci.cancel();
        }
    }
}