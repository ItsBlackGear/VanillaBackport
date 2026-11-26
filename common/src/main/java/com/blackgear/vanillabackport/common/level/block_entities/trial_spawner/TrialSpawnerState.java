package com.blackgear.vanillabackport.common.level.block_entities.trial_spawner;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.level.entities.OminousItemSpawner;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.stream.Stream;

public enum TrialSpawnerState implements StringRepresentable {
    INACTIVE("inactive", 0, ParticleEmission.NONE, -1.0, false),
    WAITING_FOR_PLAYERS("waiting_for_players", 4, ParticleEmission.SMALL_FLAMES, 200.0, true),
    ACTIVE("active", 8, ParticleEmission.FLAMES_AND_SMOKE, 1000.0, true),
    WAITING_FOR_REWARD_EJECTION("waiting_for_reward_ejection", 8, ParticleEmission.SMALL_FLAMES, -1.0, false),
    EJECTING_REWARD("ejecting_reward", 8, ParticleEmission.SMALL_FLAMES, -1.0, false),
    COOLDOWN("cooldown", 0, ParticleEmission.SMOKE_INSIDE_AND_TOP_FACE, -1.0, false);
    
    private static final int TIME_BETWEEN_EACH_EJECTION = Mth.floor(30.0F);
    private final String name;
    private final int lightLevel;
    private final double spinningMobSpeed;
    private final ParticleEmission particleEmission;
    private final boolean isCapableOfSpawning;
    
    TrialSpawnerState(
        String name,
        int lightLevel,
        ParticleEmission particleEmission,
        double spinningMobSpeed,
        boolean isCapableOfSpawning
    ) {
        this.name = name;
        this.lightLevel = lightLevel;
        this.particleEmission = particleEmission;
        this.spinningMobSpeed = spinningMobSpeed;
        this.isCapableOfSpawning = isCapableOfSpawning;
    }
    
    TrialSpawnerState tickAndGetNext(BlockPos pos, TrialSpawner spawner, ServerLevel level) {
        TrialSpawnerStateData data = spawner.getStateData();
        TrialSpawnerConfig config = spawner.activeConfig();
        RandomSource random = level.getRandom();
        
        return switch (this) {
            case INACTIVE -> data.getOrCreateDisplayEntity(spawner, level, WAITING_FOR_PLAYERS) == null ? this : WAITING_FOR_PLAYERS;
            
            case WAITING_FOR_PLAYERS -> {
                if (!spawner.canSpawnInLevel(level)) {
                    data.resetStatistics();
                    yield this;
                } else if (!data.hasMobToSpawn(spawner, random)) {
                    yield INACTIVE;
                } else {
                    data.tryDetectPlayers(level, pos, spawner);
                    yield data.detectedPlayers.isEmpty() ? this : ACTIVE;
                }
            }
            
            case ACTIVE -> {
                if (!spawner.canSpawnInLevel(level)) {
                    data.resetStatistics();
                    yield WAITING_FOR_PLAYERS;
                } else if (!data.hasMobToSpawn(spawner, random)) {
                    yield INACTIVE;
                } else {
                    int additionalPlayers = data.countAdditionalPlayers(pos);
                    data.tryDetectPlayers(level, pos, spawner);
                    if (spawner.isOminous()) {
                        this.spawnOminousOminousItemSpawner(level, pos, spawner);
                    }
                    
                    if (data.hasFinishedSpawningAllMobs(config, additionalPlayers)) {
                        if (data.haveAllCurrentMobsDied()) {
                            data.cooldownEndsAt = level.getGameTime() + spawner.getTargetCooldownLength();
                            data.totalMobsSpawned = 0;
                            data.nextMobSpawnsAt = 0L;
                            yield WAITING_FOR_REWARD_EJECTION;
                        }
                    } else if (data.isReadyToSpawnNextMob(level, config, additionalPlayers)) {
                        spawner.spawnMob(level, pos).ifPresent(id -> {
                            data.currentMobs.add(id);
                            data.totalMobsSpawned++;
                            data.nextMobSpawnsAt = level.getGameTime() + config.ticksBetweenSpawn();
                            config.spawnPotentialsDefinition().getRandom(random).ifPresent(entry -> {
                                data.nextSpawnData = Optional.of(entry.getData());
                                spawner.markUpdated();
                            });
                        });
                    }
                    
                    yield this;
                }
            }
            
            case WAITING_FOR_REWARD_EJECTION -> {
                if (data.isReadyToOpenShutter(level, 40.0F, spawner.getTargetCooldownLength())) {
                    level.playSound(null, pos, ModSoundEvents.TRIAL_SPAWNER_OPEN_SHUTTER.get(), SoundSource.BLOCKS);
                    yield EJECTING_REWARD;
                } else {
                    yield this;
                }
            }
            
            case EJECTING_REWARD -> {
                if (!data.isReadyToEjectItems(level, TIME_BETWEEN_EACH_EJECTION, spawner.getTargetCooldownLength())) {
                    yield this;
                } else if (data.detectedPlayers.isEmpty()) {
                    level.playSound(null, pos, ModSoundEvents.TRIAL_SPAWNER_CLOSE_SHUTTER.get(), SoundSource.BLOCKS);
                    data.ejectingLootTable = Optional.empty();
                    yield COOLDOWN;
                } else {
                    if (data.ejectingLootTable.isEmpty()) {
                        data.ejectingLootTable = config.lootTablesToEject().getRandomValue(random);
                    }
                    
                    data.ejectingLootTable.ifPresent(lootTable -> spawner.ejectReward(level, pos, lootTable));
                    data.detectedPlayers.remove(data.detectedPlayers.iterator().next());
                    yield this;
                }
            }
            
            case COOLDOWN -> {
                data.tryDetectPlayers(level, pos, spawner);
                if (!data.detectedPlayers.isEmpty()) {
                    data.totalMobsSpawned = 0;
                    data.nextMobSpawnsAt = 0L;
                    yield ACTIVE;
                } else if (data.isCooldownFinished(level)) {
                    spawner.removeOminous(level, pos);
                    data.reset();
                    yield WAITING_FOR_PLAYERS;
                } else {
                    yield this;
                }
            }
        };
    }
    
    private void spawnOminousOminousItemSpawner(ServerLevel level, BlockPos origin, TrialSpawner spawner) {
        TrialSpawnerStateData data = spawner.getStateData();
        TrialSpawnerConfig config = spawner.activeConfig();
        RandomSource random = level.getRandom();
        ItemStack itemToDispense = data.getDispensingItems(level, config, origin).getRandomValue(random).orElse(ItemStack.EMPTY);
        if (!itemToDispense.isEmpty()) {
            if (this.timeToSpawnItemSpawner(level, data)) {
                calculatePositionToSpawnSpawner(level, origin, spawner, data).ifPresent(pos -> {
                    OminousItemSpawner itemSpawner = OminousItemSpawner.create(level, itemToDispense);
                    itemSpawner.moveTo(pos);
                    level.addFreshEntity(itemSpawner);
                    float pitch = (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F;
                    level.playSound(null, BlockPos.containing(pos), ModSoundEvents.TRIAL_SPAWNER_SPAWN_ITEM_BEGIN.get(), SoundSource.BLOCKS, 1.0F, pitch);
                    data.cooldownEndsAt = level.getGameTime() + spawner.ominousConfig().ticksBetweenItemSpawners();
                });
            }
        }
    }
    
    private static Optional<Vec3> calculatePositionToSpawnSpawner(ServerLevel level, BlockPos pos, TrialSpawner spawner, TrialSpawnerStateData data) {
        List<Player> nearbyPlayers = data.detectedPlayers
            .stream()
            .map(level::getPlayerByUUID)
            .filter(Objects::nonNull)
            .filter(
                player -> !player.isCreative()
                    && !player.isSpectator()
                    && player.isAlive()
                    && player.distanceToSqr(pos.getCenter()) <= Mth.square(spawner.getRequiredPlayerRange())
            ).toList();
        if (nearbyPlayers.isEmpty()) {
            return Optional.empty();
        } else {
            Entity entity = selectEntityToSpawnItemAbove(nearbyPlayers, data.currentMobs, spawner, pos, level);
            return entity == null ? Optional.empty() : calculatePositionAbove(entity, level);
        }
    }
    
    private static Optional<Vec3> calculatePositionAbove(Entity entity, ServerLevel level) {
        Vec3 entityPos = entity.position();
        Vec3 trySpawnPos = entityPos.relative(Direction.UP, entity.getBbHeight() + 2.0F + level.getRandom().nextInt(4));
        BlockHitResult hitResult = level.clip(new ClipContext(entityPos, trySpawnPos, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, null));
        Vec3 down = hitResult.getBlockPos().getCenter().relative(Direction.DOWN, 1.0);
        BlockPos below = BlockPos.containing(down);
        return !level.getBlockState(below).getCollisionShape(level, below).isEmpty() ? Optional.empty() : Optional.of(down);
    }
    
    @Nullable
    private static Entity selectEntityToSpawnItemAbove(List<Player> nearbyPlayers, Set<UUID> mobIds, TrialSpawner spawner, BlockPos pos, ServerLevel level) {
        Stream<Entity> nearbyMobs = mobIds.stream()
            .map(level::getEntity)
            .filter(Objects::nonNull)
            .filter(target -> target.isAlive() && target.distanceToSqr(pos.getCenter()) <= Mth.square(spawner.getRequiredPlayerRange()));
        RandomSource random = level.getRandom();
        List<? extends Entity> eligibleEntities = random.nextBoolean() ? nearbyMobs.toList() : nearbyPlayers;
        if (eligibleEntities.isEmpty()) {
            return null;
        } else {
            return eligibleEntities.size() == 1 ? eligibleEntities.get(0) : Util.getRandom(eligibleEntities, random);
        }
    }
    
    private boolean timeToSpawnItemSpawner(ServerLevel level, TrialSpawnerStateData data) {
        return level.getGameTime() >= data.cooldownEndsAt;
    }
    
    public int lightLevel() {
        return this.lightLevel;
    }
    
    public double spinningMobSpeed() {
        return this.spinningMobSpeed;
    }
    
    public boolean hasSpinningMob() {
        return this.spinningMobSpeed >= 0.0;
    }
    
    public boolean isCapableOfSpawning() {
        return this.isCapableOfSpawning;
    }
    
    public void emitParticles(Level level, BlockPos pos, boolean isOminous) {
        this.particleEmission.emit(level, level.getRandom(), pos, isOminous);
    }
    
    @Override
    public String getSerializedName() {
        return this.name;
    }
    
    static class LightLevel {
        private static final int UNLIT = 0;
        private static final int HALF_LIT = 4;
        private static final int LIT = 8;
    }
    
    interface ParticleEmission {
        ParticleEmission NONE = (level, random, pos, isOminous) -> {};
        
        ParticleEmission SMALL_FLAMES = (level, random, pos, isOminous) -> {
            if (random.nextInt(2) == 0) {
                Vec3 offset = pos.getCenter().offsetRandom(random, 0.9F);
                addParticle(isOminous ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.SMALL_FLAME, offset, level);
            }
        };
        
        ParticleEmission FLAMES_AND_SMOKE = (level, random, pos, isOminous) -> {
            Vec3 offset = pos.getCenter().offsetRandom(random, 1.0F);
            addParticle(ParticleTypes.SMOKE, offset, level);
            addParticle(isOminous ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.FLAME, offset, level);
        };
        
        ParticleEmission SMOKE_INSIDE_AND_TOP_FACE = (level, random, pos, isOminous) -> {
            Vec3 offset = pos.getCenter().offsetRandom(random, 0.9F);
            if (random.nextInt(3) == 0) {
                addParticle(ParticleTypes.SMOKE, offset, level);
            }
            
            if (level.getGameTime() % 20L == 0L) {
                Vec3 topFace = pos.getCenter().add(0.0, 0.5, 0.0);
                int smokeCount = level.getRandom().nextInt(4) + 20;
                
                for (int i = 0; i < smokeCount; i++) {
                    addParticle(ParticleTypes.SMOKE, topFace, level);
                }
            }
        };
        
        private static void addParticle(SimpleParticleType smoke, Vec3 pos, Level level) {
            level.addParticle(smoke, pos.x(), pos.y(), pos.z(), 0.0, 0.0, 0.0);
        }
        
        void emit(Level level, RandomSource random, BlockPos pos, boolean isOminous);
    }
    
    static class SpinningMob {
        private static final double NONE = -1.0;
        private static final double SLOW = 200.0;
        private static final double FAST = 1000.0;
    }
}