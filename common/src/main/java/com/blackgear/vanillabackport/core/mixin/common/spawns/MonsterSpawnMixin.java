package com.blackgear.vanillabackport.core.mixin.common.spawns;

import com.blackgear.vanillabackport.common.api.extensions.entity.spawn.ModSpawnType;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Monster.class)
public class MonsterSpawnMixin {
    @ModifyExpressionValue(
        method = "checkMonsterSpawnRules",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Monster;isDarkEnoughToSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)Z")
    )
    private static boolean ignoreLightForTrialSpawner(boolean original, EntityType<? extends Monster> type, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return ModSpawnType.ignoresLightRequirements(spawnType) || original;
    }
}