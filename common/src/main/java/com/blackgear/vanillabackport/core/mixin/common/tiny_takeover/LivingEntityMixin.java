package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.vanillabackport.common.api.modules.tiny_takeover.DynamicEntityDimensions;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void vb$handleDimensions(Pose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        if (pose == Pose.SLEEPING) return;
        
        LivingEntity self = (LivingEntity) (Object) this;
        EntityDimensions custom = DynamicEntityDimensions.get(self, pose, cir.getReturnValue());
        if (custom != null) {
            cir.setReturnValue(custom.scale(1.0F));
        }
    }
}