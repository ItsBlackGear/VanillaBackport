package com.blackgear.vanillabackport.common.api.extensions.entity.pose;

import net.minecraft.world.entity.Pose;

public enum ModPoses {
    SLIDING,
    SHOOTING,
    INHALING;
    
    public Pose get() {
        return Pose.valueOf(this.name());
    }
}