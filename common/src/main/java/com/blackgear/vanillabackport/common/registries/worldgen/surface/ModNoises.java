package com.blackgear.vanillabackport.common.registries.worldgen.surface;

import com.blackgear.platform.core.api.registrar.bootstrap.NoiseRegistrar;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.synth.NormalNoise.NoiseParameters;

public class ModNoises {
    public static final NoiseRegistrar REGISTRIES = NoiseRegistrar.create(VanillaBackport.NAMESPACE);

    public static final ResourceKey<NoiseParameters> SMALL_PATCH = REGISTRIES.register("small_patch", -3, 3.0);
    public static final ResourceKey<NoiseParameters> SULFUR_CAVE_GRADIENT = REGISTRIES.register("sulfur_cave_gradient", -5, 1.0, 0.0, 1.0);
    public static final ResourceKey<NoiseParameters> ICE_CAVE_GRADIENT = REGISTRIES.register("ice_cave_gradient", -4, 1.0, 0.0, 1.0);
}