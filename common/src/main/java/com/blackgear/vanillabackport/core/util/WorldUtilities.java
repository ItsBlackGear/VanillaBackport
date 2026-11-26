package com.blackgear.vanillabackport.core.util;

import com.blackgear.vanillabackport.common.api.modules.leash_behavior.Leashable;
import com.blackgear.vanillabackport.core.mixin.common.access.AnimationStateAccessor;
import com.blackgear.vanillabackport.core.mixin.common.access.MobAccessor;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.SpawnUtil;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.GoalUtils;
import net.minecraft.world.entity.ai.util.RandomPos;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.*;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

import static net.minecraft.world.entity.ai.util.LandRandomPos.movePosUpOutOfSolid;

public class WorldUtilities {
    public static class ItemHelper {
        public static void consume(ItemStack stack, int amount, @Nullable LivingEntity entity) {
            boolean hasInfiniteMaterials = entity instanceof Player player && !player.isCreative();
            if (entity == null || !hasInfiniteMaterials) {
                stack.shrink(amount);
            }
        }
    }
    
    public static class BlockUtils {
        public static int getBestOwnOrNeighbourSignal(SignalGetter level, BlockPos pos) {
            BlockState state = level.getBlockState(pos);
            return Math.max(level.getBestNeighborSignal(pos), state.isSignalSource() ? getOwnSignal(level, state, pos) : 0);
        }
        
        private static int getOwnSignal(SignalGetter level, BlockState state, BlockPos pos) {
            int best = 0;
            
            for (Direction direction : Direction.values()) {
                int signal = state.getSignal(level, pos, direction);
                if (signal >= 15) {
                    return 15;
                }
                
                if (signal > best) {
                    best = signal;
                }
            }
            
            return best;
        }
        
        public static Function<BlockState, VoxelShape> getShapeForEachState(Block block, Function<BlockState, VoxelShape> calculator) {
            return block.getStateDefinition().getPossibleStates().stream().collect(ImmutableMap.toImmutableMap(Function.identity(), calculator))::get;
        }
    }
    
    public static class EntityUtils {
        public static boolean isPanicking(PathfinderMob mob) {
            if (mob.getBrain().hasMemoryValue(MemoryModuleType.IS_PANICKING)) {
                return mob.getBrain().getMemory(MemoryModuleType.IS_PANICKING).isPresent();
            } else {
                for (WrappedGoal goal : mob.goalSelector.getAvailableGoals()) {
                    if (goal.isRunning() && goal.getGoal() instanceof PanicGoal) {
                        return true;
                    }
                }
                
                return false;
            }
        }
        
        public static float getKnockback(LivingEntity entity) {
            return EnchantmentHelper.getKnockbackBonus(entity) + (entity.getAttributes().hasAttribute(Attributes.ATTACK_KNOCKBACK) ? (float) entity.getAttributeValue(Attributes.ATTACK_KNOCKBACK) : 0.0F);
        }
        
        public static boolean isInLiquid(Entity mob) {
            return mob.isInWaterOrBubble() || mob.isInLava();
        }
        
        public static void stopInPlace(PathfinderMob mob) {
            mob.getNavigation().stop();
            mob.setXxa(0.0F);
            mob.setYya(0.0F);
            mob.setSpeed(0.0F);
            mob.setDeltaMovement(0.0, 0.0, 0.0);
            ((Leashable) mob).vb$resetAngularMomentum();
        }
        
        @Nullable
        public static <T extends Entity> T getNearestEntity(List<? extends T> entities, double x, double y, double z) {
            double best = -1.0;
            T result = null;
            
            for (T entity : entities) {
                double dist = entity.distanceToSqr(x, y, z);
                if (best == -1.0 || dist < best) {
                    best = dist;
                    result = entity;
                }
            }
            
            return result;
        }
        
        @Nullable
        public static LivingEntity getNearestEntity(
            Level level,
            TagKey<EntityType<?>> tag,
            TargetingConditions conditions,
            @Nullable LivingEntity source,
            double x,
            double y,
            double z,
            AABB bb
        ) {
            double bestDistance = Double.MAX_VALUE;
            LivingEntity nearestEntity = null;
            
            for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, bb, e -> e.getType().is(tag))) {
                if (conditions.test(source, entity)) {
                    double distance = entity.distanceToSqr(x, y, z);
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        nearestEntity = entity;
                    }
                }
            }
            
            return nearestEntity;
        }
        
        public static void fastForward(AnimationState state, int duration, float speed) {
            if (state.isStarted()) {
                ((AnimationStateAccessor)state).setAccumulatedTime(state.getAccumulatedTime() + (long) ((float) (duration * 1000) * speed));
            }
        }
        
        public static void dropPreservedEquipment(Mob mob) {
            dropPreservedEquipment(stack -> true, mob);
        }
        
        public static Set<EquipmentSlot> dropPreservedEquipment(Predicate<ItemStack> filter, Mob mob) {
            Set<EquipmentSlot> equipment = new HashSet<>();
            
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                ItemStack stack = mob.getItemBySlot(slot);
                if (!stack.isEmpty()) {
                    if (!filter.test(stack)) {
                        equipment.add(slot);
                    } else {
                        double chance = ((MobAccessor) mob).callGetEquipmentDropChance(slot);
                        if (chance > 1.0) {
                            mob.setItemSlot(slot, ItemStack.EMPTY);
                            mob.spawnAtLocation(stack);
                        }
                    }
                }
            }
            
            return equipment;
        }
        
        public static boolean isLookingAtMe(LivingEntity user, LivingEntity target, double coneSize, boolean adjustForDistance, boolean seeThroughTransparentBlocks, double... gazeHeights) {
            Vec3 look = target.getViewVector(1.0F).normalize();
            
            for (double gazeHeight : gazeHeights) {
                Vec3 dir = new Vec3(user.getX() - target.getX(), gazeHeight - target.getEyeY(), user.getZ() - target.getZ());
                double dist = dir.length();
                dir = dir.normalize();
                double dot = look.dot(dir);
                
                double lookThreshold = 1.0 - coneSize / (adjustForDistance ? dist : 1.0);
                if (dot > lookThreshold && hasLineOfSight(target, user, seeThroughTransparentBlocks ? ClipContext.Block.VISUAL : ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, gazeHeight)) {
                    return true;
                }
            }
            
            return false;
        }
        
        public static boolean hasLineOfSight(LivingEntity user, Entity target, ClipContext.Block blockCollidingContext, ClipContext.Fluid fluidCollidingContext, double eyeHeight) {
            if (target.level() != user.level()) {
                return false;
            } else {
                Vec3 from = new Vec3(user.getX(), user.getEyeY(), user.getZ());
                Vec3 to = new Vec3(target.getX(), eyeHeight, target.getZ());
                return to.distanceTo(from) <= 128.0 && user.level().clip(new ClipContext(from, to, blockCollidingContext, fluidCollidingContext, user)).getType() == HitResult.Type.MISS;
            }
        }
    }
    
    public static class SpawnUtils {
        public static final SpawnUtil.Strategy ON_TOP_OF_COLLIDER_NO_LEAVES = (level, pos, target, mutable, state) -> state.getCollisionShape(level, mutable).isEmpty()
            && !target.is(BlockTags.LEAVES)
            && Block.isFaceFull(target.getCollisionShape(level, pos), Direction.UP);
        
        public static <T extends Mob> Optional<T> trySpawnMob(
            EntityType<T> entityType,
            MobSpawnType spawnType,
            ServerLevel level,
            BlockPos pos,
            int attempts,
            int spread,
            int yOffset,
            SpawnUtil.Strategy strategy,
            boolean checkForCollisions
        ) {
            BlockPos.MutableBlockPos mutable = pos.mutable();
            
            for (int i = 0; i < attempts; i++) {
                int xOffset = Mth.randomBetweenInclusive(level.random, -spread, spread);
                int zOffset = Mth.randomBetweenInclusive(level.random, -spread, spread);
                mutable.setWithOffset(pos, xOffset, yOffset, zOffset);
                if (level.getWorldBorder().isWithinBounds(mutable)
                    && moveToPossibleSpawnPosition(level, yOffset, mutable, strategy)
                    && (!checkForCollisions || level.noCollision(entityType.getAABB(mutable.getX() + 0.5, mutable.getY(), mutable.getZ() + 0.5)))) {
                    T mob = entityType.create(level, null, null, mutable, spawnType, false, false);
                    if (mob != null) {
                        if (mob.checkSpawnRules(level, spawnType) && mob.checkSpawnObstruction(level)) {
                            level.addFreshEntityWithPassengers(mob);
                            mob.playAmbientSound();
                            return Optional.of(mob);
                        }
                        
                        mob.discard();
                    }
                }
            }
            
            return Optional.empty();
        }
        
        private static boolean moveToPossibleSpawnPosition(ServerLevel level, int yOffset, BlockPos.MutableBlockPos pos, SpawnUtil.Strategy strategy) {
            BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos().set(pos);
            BlockState state = level.getBlockState(mutable);
            
            for (int i = yOffset; i >= -yOffset; i--) {
                pos.move(Direction.DOWN);
                mutable.setWithOffset(pos, Direction.UP);
                BlockState target = level.getBlockState(pos);
                if (strategy.canSpawnOn(level, pos, target, mutable, state)) {
                    pos.move(Direction.UP);
                    return true;
                }
                
                state = target;
            }
            
            return false;
        }
    }
    
    public static class LootUtils {
        private static boolean dropFromLootTable(
            ServerLevel level,
            ResourceLocation key,
            Function<LootParams.Builder, LootParams> function,
            BiConsumer<ServerLevel, ItemStack> consumer
        ) {
            LootTable lootTable = level.getServer().getLootData().getLootTable(key);
            LootParams lootParams = function.apply(new LootParams.Builder(level));
            List<ItemStack> list = lootTable.getRandomItems(lootParams);
            if (!list.isEmpty()) {
                list.forEach(stack -> consumer.accept(level, stack));
                return true;
            } else {
                return false;
            }
        }
        
        public static boolean dropFromGiftLootTable(
            Entity entity,
            ServerLevel level,
            ResourceLocation key,
            BiConsumer<ServerLevel, ItemStack> consumer
        ) {
            return dropFromLootTable(
                level,
                key,
                builder -> builder.withParameter(LootContextParams.ORIGIN, entity.position())
                    .withParameter(LootContextParams.THIS_ENTITY, entity)
                    .create(LootContextParamSets.GIFT),
                consumer
            );
        }
    }
    
    public static class EnvironmentUtils {
        public static boolean isNaturalNight(Level level) {
            if (!level.dimensionType().natural()) {
                return false;
            } else {
                int ticks = (int) (level.getDayTime() % 24000L);
                return ticks >= 12600 && ticks <= 23400;
            }
        }
        
        public static Biome.Precipitation precipitationAt(Level level, BlockPos pos) {
            if (!level.isRaining()) {
                return Biome.Precipitation.NONE;
            } else if (!level.canSeeSky(pos)) {
                return Biome.Precipitation.NONE;
            } else if (level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, pos).getY() > pos.getY()) {
                return Biome.Precipitation.NONE;
            } else {
                Biome biome = level.getBiome(pos).value();
                return biome.getPrecipitationAt(pos);
            }
        }
        
        public static boolean isInClouds(Entity entity) {
            if (entity.level().dimensionType().natural()) {
                int cloudHeight = 192;
                if (entity.getY() + entity.getBbHeight() < cloudHeight) {
                    return false;
                } else {
                    int cloudRange = cloudHeight + 4;
                    return entity.getY() <= cloudRange;
                }
            }
            
            return false;
        }
    }
    
    public static class ExplosionUtils {
        
        /**
         * Calcula el porcentaje de visibilidad del raycast hacia una entidad.
         */
        public static float getSeenPercent(Vec3 explosionVector, Entity entity) {
            AABB aABB = entity.getBoundingBox();
            double d = 1.0 / (((aABB.maxX - aABB.minX) * 2.0) + 1.0);
            double e = 1.0 / (((aABB.maxY - aABB.minY) * 2.0) + 1.0);
            double f = 1.0 / (((aABB.maxZ - aABB.minZ) * 2.0) + 1.0);
            double g = (1.0 - (Math.floor(1.0 / d) * d)) / 2.0;
            double h = (1.0 - (Math.floor(1.0 / f) * f)) / 2.0;
            
            if (d >= 0.0 && e >= 0.0 && f >= 0.0) {
                int i = 0;
                int j = 0;
                for (double k = 0.0; k <= 1.0; k += d) {
                    for (double l = 0.0; l <= 1.0; l += e) {
                        for (double m = 0.0; m <= 1.0; m += f) {
                            double n = Mth.lerp(k, aABB.minX, aABB.maxX);
                            double o = Mth.lerp(l, aABB.minY, aABB.maxY);
                            double p = Mth.lerp(m, aABB.minZ, aABB.maxZ);
                            Vec3 vec3 = new Vec3(n + g, o, p + h);
                            if (entity.level().clip(new ClipContext(vec3, explosionVector, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getType() == HitResult.Type.MISS) {
                                i++;
                            }
                            j++;
                        }
                    }
                }
                return (float) i / j;
            }
            return 0.0f;
        }
        
        /**
         * Resuelve la entidad origen indirecta (dueño/lanzador) de la explosión.
         */
        @Nullable
        public static LivingEntity getIndirectSourceEntity(@Nullable Entity source) {
            if (source == null) {
                return null;
            }
            if (source instanceof PrimedTnt primedTnt) {
                return primedTnt.getOwner();
            }
            if (source instanceof LivingEntity livingEntity) {
                return livingEntity;
            }
            if (source instanceof Projectile projectile && projectile.getOwner() instanceof LivingEntity livingOwner) {
                return livingOwner;
            }
            return null;
        }
        
        /**
         * Agrupa o combina stacks de ítems tirados por bloques destruidos.
         */
        public static void addOrAppendStack(ObjectArrayList<Pair<ItemStack, BlockPos>> dropList, ItemStack stackToAppend, BlockPos pos) {
            int size = dropList.size();
            for (int i = 0; i < size; i++) {
                Pair<ItemStack, BlockPos> pair = dropList.get(i);
                ItemStack existingStack = pair.getFirst();
                if (ItemEntity.areMergable(existingStack, stackToAppend)) {
                    ItemStack merged = ItemEntity.merge(existingStack, stackToAppend, 16);
                    dropList.set(i, Pair.of(merged, pair.getSecond()));
                    if (stackToAppend.isEmpty()) {
                        return;
                    }
                }
            }
            dropList.add(Pair.of(stackToAppend, pos));
        }
    }
    
    public static class PathfindingUtils {
        public static boolean mobRestricted(PathfinderMob mob, double horizontalDist) {
            return mob.hasRestriction() && mob.getRestrictCenter().closerToCenterThan(mob.position(), (double) mob.getRestrictRadius() + horizontalDist + 1.0);
        }
        
        @Nullable
        public static Vec3 getPosAway(PathfinderMob mob, double minHorizontalDist, double maxHorizontalDist, int verticalDist, Vec3 avoidPos) {
            Vec3 dirAway = mob.position().subtract(avoidPos);
            if (dirAway.length() == 0.0) {
                dirAway = new Vec3(mob.getRandom().nextDouble() - 0.5, 0.0, mob.getRandom().nextDouble() - 0.5);
            }
            
            boolean restrict = mobRestricted(mob, maxHorizontalDist);
            return getPosInDirection(mob, minHorizontalDist, maxHorizontalDist, verticalDist, dirAway, restrict);
        }
        
        @Nullable
        private static Vec3 getPosInDirection(PathfinderMob mob, double minHorizontalDist, double maxHorizontalDist, int verticalDist, Vec3 dir, boolean restrict) {
            return RandomPos.generateRandomPos(mob, () -> {
                BlockPos direction = generateRandomDirectionWithinRadians(mob.getRandom(), minHorizontalDist, maxHorizontalDist, verticalDist, 0, dir.x, dir.z, Mth.HALF_PI);
                if (direction == null) {
                    return null;
                } else {
                    BlockPos pos = generateRandomPosTowardDirection(mob, maxHorizontalDist, restrict, direction);
                    return pos == null ? null : movePosUpOutOfSolid(mob, pos);
                }
            });
        }
        
        @Nullable
        public static BlockPos generateRandomPosTowardDirection(PathfinderMob mob, double horizontalDist, boolean restrict, BlockPos direction) {
            BlockPos pos = generateRandomPosTowardDirection(mob, horizontalDist, mob.getRandom(), direction);
            return !GoalUtils.isOutsideLimits(pos, mob) && !GoalUtils.isRestricted(restrict, mob, pos) && !GoalUtils.isNotStable(mob.getNavigation(), pos) ? pos : null;
        }
        
        @Nullable
        private static BlockPos generateRandomDirectionWithinRadians(
            RandomSource random,
            double minHorizontalDist,
            double maxHorizontalDist,
            int verticalDist,
            int flyingHeight,
            double xDir,
            double zDir,
            double maxXzRadiansFromDir
        ) {
            double yRadiansCenter = Mth.atan2(zDir, xDir) - (double) Mth.HALF_PI;
            double yRadians = yRadiansCenter + (double) (2.0F * random.nextFloat() - 1.0F) * maxXzRadiansFromDir;
            double dist = Mth.lerp(Math.sqrt(random.nextDouble()), minHorizontalDist, maxHorizontalDist) * (double) Mth.SQRT_OF_TWO;
            double xt = -dist * Math.sin(yRadians);
            double zt = dist * Math.cos(yRadians);
            if (!(Math.abs(xt) > maxHorizontalDist) && !(Math.abs(zt) > maxHorizontalDist)) {
                int yt = random.nextInt(2 * verticalDist + 1) - verticalDist + flyingHeight;
                return BlockPos.containing(xt, yt, zt);
            } else {
                return null;
            }
    }
        
        private static BlockPos generateRandomPosTowardDirection(PathfinderMob mob, double xzDist, RandomSource random, BlockPos direction) {
            double xt = direction.getX();
            double zt = direction.getZ();
            if (mob.hasRestriction() && xzDist > 1.0) {
                BlockPos center = mob.getRestrictCenter();
                if (mob.getX() > (double) center.getX()) {
                    xt -= random.nextDouble() * xzDist / 2.0;
                } else {
                    xt += random.nextDouble() * xzDist / 2.0;
                }
                
                if (mob.getZ() > (double) center.getZ()) {
                    zt -= random.nextDouble() * xzDist / 2.0;
                } else {
                    zt += random.nextDouble() * xzDist / 2.0;
                }
            }
            
            return BlockPos.containing(xt + mob.getX(), (double) direction.getY() + mob.getY(), zt + mob.getZ());
        }
    }
}