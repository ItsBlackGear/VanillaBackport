package com.blackgear.vanillabackport.core.mixin.common.spawns;

import com.blackgear.vanillabackport.common.api.extensions.entity.spawn.ModSpawnType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.LevelAccessor;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Animal.class)
public class AnimalSpawnMixin {
    @ModifyExpressionValue(
        method = "checkAnimalSpawnRules",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Animal;isBrightEnoughToSpawn(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)Z")
    )
    private static boolean ignoreLightForTrialSpawner(boolean original, EntityType<? extends Animal> animal, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return ModSpawnType.ignoresLightRequirements(spawnType) || original;
    }
}