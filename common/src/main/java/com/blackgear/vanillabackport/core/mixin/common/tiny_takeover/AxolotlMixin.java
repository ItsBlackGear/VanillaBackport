package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.extensions.AxolotlAnimationState;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Axolotl.class)
public abstract class AxolotlMixin extends Animal implements AxolotlAnimationState {
    @Shadow public abstract boolean isPlayingDead();
    
    @Unique public final AnimationState swimAnimationState = new AnimationState();
    @Unique public final AnimationState walkAnimationState = new AnimationState();
    @Unique public final AnimationState walkUnderWaterAnimationState = new AnimationState();
    @Unique public final AnimationState idleUnderWaterAnimationState = new AnimationState();
    @Unique public final AnimationState idleUnderWaterOnGroundAnimationState = new AnimationState();
    @Unique public final AnimationState idleOnGroundAnimationState = new AnimationState();
    @Unique public final AnimationState playDeadAnimationState = new AnimationState();
    @Unique private final ImmutableList<AnimationState> allAnimations = ImmutableList.of(
        this.swimAnimationState,
        this.walkAnimationState,
        this.walkUnderWaterAnimationState,
        this.idleUnderWaterAnimationState,
        this.idleUnderWaterOnGroundAnimationState,
        this.idleOnGroundAnimationState,
        this.playDeadAnimationState
    );
    
    protected AxolotlMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }
    
    @Inject(method = "baseTick", at = @At("TAIL"))
    private void vb$baseTick(CallbackInfo ci) {
        if (this.level().isClientSide() && this.isBaby()) {
            this.vb$tickBabyAnimations();
        }
    }
    
    @Unique
    private void vb$tickBabyAnimations() {
        boolean isPlayingDead = this.isPlayingDead();
        boolean isInWater = this.isInWater();
        boolean onGround = this.onGround();
        boolean isMoving = this.walkAnimation.isMoving() || this.getXRot() != this.xRotO || this.getYRot() != this.yRotO;
        if (isPlayingDead) {
            this.soloAnimation(this.playDeadAnimationState);
        } else {
            if (isMoving) {
                if (isInWater && !onGround) {
                    this.soloAnimation(this.swimAnimationState);
                } else if (!isInWater && onGround) {
                    this.soloAnimation(this.walkAnimationState);
                } else {
                    this.soloAnimation(this.walkUnderWaterAnimationState);
                }
            } else if (isInWater && !onGround) {
                this.soloAnimation(this.idleUnderWaterAnimationState);
            } else if (isInWater && onGround) {
                this.soloAnimation(this.idleUnderWaterOnGroundAnimationState);
            } else {
                this.soloAnimation(this.idleOnGroundAnimationState);
            }
        }
    }
    
    @Unique
    private void soloAnimation(final AnimationState toStart) {
        for (AnimationState animation : this.allAnimations) {
            if (animation == toStart) {
                animation.startIfStopped(this.tickCount);
            } else {
                animation.stop();
            }
        }
    }
    
    @Override public AnimationState swimAnimationState() { return this.swimAnimationState; }
    @Override public AnimationState walkAnimationState() { return this.walkAnimationState; }
    @Override public AnimationState walkUnderWaterAnimationState() { return this.walkUnderWaterAnimationState; }
    @Override public AnimationState idleUnderWaterAnimationState() { return this.idleUnderWaterAnimationState; }
    @Override public AnimationState idleUnderWaterOnGroundAnimationState() { return this.idleUnderWaterOnGroundAnimationState; }
    @Override public AnimationState idleOnGroundAnimationState() { return this.idleOnGroundAnimationState; }
    @Override public AnimationState playDeadAnimationState() { return this.playDeadAnimationState; }
}