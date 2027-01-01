package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.vanillabackport.common.api.extensions.entity.age.AgeLockable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.AgeableMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AgeableMob.class)
public class AgeableMobMixin {
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/AgeableMob;setAge(I)V"))
    private void vb$lockAge(AgeableMob instance, int age, Operation<Void> original) {
        if (!((AgeLockable) this).vb$isAgeLocked()) {
            original.call(instance, age);
        }
    }
    
    @Inject(method = "ageUp(IZ)V", at = @At("HEAD"), cancellable = true)
    private void vb$lockAge(int amount, boolean forced, CallbackInfo ci) {
        if (((AgeLockable) this).vb$isAgeLocked()) {
            ci.cancel();
        }
    }
}