package com.blackgear.vanillabackport.common.api.modules.tiny_takeover;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface DimensionProvider {
    @Nullable EntityDimensions dimensions(LivingEntity entity, Pose pose, EntityDimensions dimensions);
}