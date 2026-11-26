package com.blackgear.vanillabackport.common.api.extensions.entity.spawn;

import net.minecraft.world.entity.MobSpawnType;

public enum ModSpawnType {
    TRIAL_SPAWNER;

    public MobSpawnType get() {
        return MobSpawnType.valueOf(this.name());
    }
    
    public static boolean isSpawner(MobSpawnType reason) {
        return reason == MobSpawnType.SPAWNER || reason == TRIAL_SPAWNER.get();
    }
    
    public static boolean ignoresLightRequirements(MobSpawnType reason) {
        return reason == TRIAL_SPAWNER.get();
    }
}