package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.entity.animal.Rabbit$RabbitMoveControl")
public class RabbitMoveControlMixin extends MoveControl {
    public RabbitMoveControlMixin(Mob mob) {
        super(mob);
    }
    
    @ModifyExpressionValue(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/Rabbit$RabbitMoveControl;hasWanted()Z"
        )
    )
    private boolean vb$performJump(boolean original) {
        return original || this.operation == MoveControl.Operation.JUMPING;
    }
}
