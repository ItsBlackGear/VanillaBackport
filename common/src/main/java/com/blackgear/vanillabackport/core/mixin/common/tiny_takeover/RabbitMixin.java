package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.extensions.RabbitAnimationState;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Rabbit.class)
public abstract class RabbitMixin extends Animal implements RabbitAnimationState {
    @Unique private final AnimationState hopAnimationState = new AnimationState();
    @Unique private final AnimationState idleHeadTiltAnimationState = new AnimationState();
    @Unique private int idleAnimationTimeout = this.random.nextInt(40) + 180;
    @Shadow private int jumpTicks;
    
    protected RabbitMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }
    
    @Override
    public AnimationState hopAnimationState() {
        return this.hopAnimationState;
    }
    
    @Override
    public AnimationState idleHeadTiltAnimationState() {
        return this.idleHeadTiltAnimationState;
    }
    
    @Unique
    private void vb$setupAnimationStates() {
        if (this.vb$shouldPlayIdleAnimation()) {
            this.idleAnimationTimeout = this.random.nextInt(40) + 180;
            this.idleHeadTiltAnimationState.start(this.tickCount);
        } else if (this.jumpTicks > 0) {
            this.hopAnimationState.startIfStopped(this.tickCount);
            this.idleHeadTiltAnimationState.stop();
        } else {
            this.idleAnimationTimeout--;
            this.hopAnimationState.stop();
        }
    }
    
    @Unique
    private boolean vb$shouldPlayIdleAnimation() {
        return this.idleAnimationTimeout <= 0 && (this.getLeashData() == null || this.getLeashData().leashHolder == null) && !this.isNoAi();
    }
    
    @Override
    public void setLeashData(@Nullable Leashable.LeashData leashData) {
        super.setLeashData(leashData);
        this.idleHeadTiltAnimationState.stop();
    }
    
    @Override
    public void baseTick() {
        super.baseTick();
        if (this.level().isClientSide()) {
            this.vb$setupAnimationStates();
        }
    }
    
    @ModifyConstant(
        method = {"startJumping", "handleEntityEvent"},
        constant = @Constant(intValue = 10)
    )
    private int vb$jumpDuration(int original) {
        return 15;
    }
    
    @ModifyConstant(
        method = "setLandingDelay",
        constant = @Constant(intValue = 1)
    )
    private int vb$panicLandingDelay(int original) {
        return 3;
    }
    
    @WrapOperation(
        method = "jumpFromGround",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/Rabbit;moveRelative(FLnet/minecraft/world/phys/Vec3;)V"
        )
    )
    private void vb$jumpRelativeImpulse(Rabbit instance, float speed, Vec3 relative, Operation<Void> original) {
        double yImpulse = instance.isBaby() ? 0.5 : 1.5;
        original.call(instance, speed, new Vec3(0.0, yImpulse, relative.z));
    }
    
    @ModifyExpressionValue(
        method = "getJumpPower",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/ai/control/MoveControl;hasWanted()Z"
        )
    )
    private boolean vb$useJumpingFlag(boolean original) {
        return this.jumping;
    }
    
    @Inject(method = "getJumpPower", at = @At("HEAD"), cancellable = true)
    private void vb$getJumpPower(CallbackInfoReturnable<Float> cir) {
        float baseJumpPower = 0.3F;
        if (this.moveControl.getSpeedModifier() <= 0.6) {
            baseJumpPower = 0.2F;
        }
        
        Path path = this.navigation.getPath();
        if (path != null && !path.isDone()) {
            Vec3 currentPos = path.getNextEntityPos(this);
            if (currentPos.y > this.getY() + 0.5) {
                baseJumpPower = 0.5F;
            }
        }
        
        if (this.horizontalCollision || this.jumping && this.moveControl.getWantedY() > this.getY() + 0.5) {
            baseJumpPower = 0.5F;
        }
        
        cir.setReturnValue(super.getJumpPower(baseJumpPower / 0.42F));
    }
}