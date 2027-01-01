package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.extensions;

import net.minecraft.world.entity.AnimationState;

public interface AxolotlAnimationState {
    AnimationState swimAnimationState();
    AnimationState walkAnimationState();
    AnimationState walkUnderWaterAnimationState();
    AnimationState idleUnderWaterAnimationState();
    AnimationState idleUnderWaterOnGroundAnimationState();
    AnimationState idleOnGroundAnimationState();
    AnimationState playDeadAnimationState();
}
