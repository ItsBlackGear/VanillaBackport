package com.blackgear.vanillabackport.core.mixin.common.spawns;

import com.blackgear.vanillabackport.common.api.extensions.entity.spawn.ModSpawnType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpawnPlacements.class)
public class SpawnPlacementsMixin {
    @Inject(method = "checkSpawnRules", at = @At("HEAD"), cancellable = true)
    private static <T extends Entity> void vb$handleTrialSpawns(EntityType<T> type, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random, CallbackInfoReturnable<Boolean> cir) {
        if (ModSpawnType.ignoresLightRequirements(spawnType)) {
            boolean validPosition = NaturalSpawner.isSpawnPositionOk(SpawnPlacements.getPlacementType(type), level, pos, type);
            boolean validDifficulty = level.getDifficulty() != Difficulty.PEACEFUL || type.getCategory().isFriendly();
            cir.setReturnValue(validPosition && validDifficulty);
        }
    }
}