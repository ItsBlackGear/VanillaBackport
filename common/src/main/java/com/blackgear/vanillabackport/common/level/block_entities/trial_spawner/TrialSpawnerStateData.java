package com.blackgear.vanillabackport.common.level.block_entities.trial_spawner;

import com.blackgear.vanillabackport.common.registries.entities.ModMobEffects;
import com.blackgear.vanillabackport.core.network.handlers.LevelEvents;
import com.blackgear.vanillabackport.core.util.WorldUtilities;
import com.blackgear.vanillabackport.core.util.codec.AdditionalCodecs;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Function;

public class TrialSpawnerStateData {
    protected final Set<UUID> detectedPlayers = new HashSet<>();
    protected final Set<UUID> currentMobs = new HashSet<>();
    protected long cooldownEndsAt;
    protected long nextMobSpawnsAt;
    protected int totalMobsSpawned;
    protected Optional<SpawnData> nextSpawnData = Optional.empty();
    protected Optional<ResourceLocation> ejectingLootTable = Optional.empty();
    @Nullable protected Entity displayEntity;
    @Nullable private SimpleWeightedRandomList<ItemStack> dispensing;
    protected double spin;
    protected double oSpin;
    
    public Packed pack() {
        return new Packed(
            Set.copyOf(this.detectedPlayers),
            Set.copyOf(this.currentMobs),
            this.cooldownEndsAt,
            this.nextMobSpawnsAt,
            this.totalMobsSpawned,
            this.nextSpawnData,
            this.ejectingLootTable
        );
    }
    
    public void apply(Packed packed) {
        this.detectedPlayers.clear();
        this.detectedPlayers.addAll(packed.detectedPlayers);
        this.currentMobs.clear();
        this.currentMobs.addAll(packed.currentMobs);
        this.cooldownEndsAt = packed.cooldownEndsAt;
        this.nextMobSpawnsAt = packed.nextMobSpawnsAt;
        this.totalMobsSpawned = packed.totalMobsSpawned;
        this.nextSpawnData = packed.nextSpawnData;
        this.ejectingLootTable = packed.ejectingLootTable;
    }
    
    public void reset() {
        this.currentMobs.clear();
        this.nextSpawnData = Optional.empty();
        this.resetStatistics();
    }
    
    public void resetStatistics() {
        this.detectedPlayers.clear();
        this.totalMobsSpawned = 0;
        this.nextMobSpawnsAt = 0L;
        this.cooldownEndsAt = 0L;
    }
    
    public boolean hasMobToSpawn(TrialSpawner trialSpawner, RandomSource random) {
        boolean hasNextMobToSpawn = this.getOrCreateNextSpawnData(trialSpawner, random).getEntityToSpawn().contains("id", Tag.TAG_STRING);
        return hasNextMobToSpawn || !trialSpawner.activeConfig().spawnPotentialsDefinition().isEmpty();
    }
    
    public boolean hasFinishedSpawningAllMobs(TrialSpawnerConfig config, int players) {
        return this.totalMobsSpawned >= config.calculateTargetTotalMobs(players);
    }
    
    public boolean haveAllCurrentMobsDied() {
        return this.currentMobs.isEmpty();
    }
    
    public boolean isReadyToSpawnNextMob(ServerLevel level, TrialSpawnerConfig config, int players) {
        return level.getGameTime() >= this.nextMobSpawnsAt && this.currentMobs.size() < config.calculateTargetSimultaneousMobs(players);
    }
    
    public int countAdditionalPlayers(BlockPos pos) {
        if (this.detectedPlayers.isEmpty()) {
            Util.logAndPauseIfInIde("Trial Spawner at " + pos + " has no detected players");
        }
        
        return Math.max(0, this.detectedPlayers.size() - 1);
    }
    
    public void tryDetectPlayers(ServerLevel level, BlockPos pos, TrialSpawner spawner) {
        boolean isThrottled = (pos.asLong() + level.getGameTime()) % 20L != 0L;
        if (!isThrottled) {
            if (!spawner.getState().equals(TrialSpawnerState.COOLDOWN) || !spawner.isOminous()) {
                List<UUID> inLineOfSightPlayers = spawner.getPlayerDetector().detect(level, spawner.getEntitySelector(), pos, spawner.getRequiredPlayerRange(), true);
                boolean becameOminous;
                if (!spawner.isOminous() && !inLineOfSightPlayers.isEmpty()) {
                    Optional<Pair<Player, MobEffect>> playerWithOminousEffect = findPlayerWithOminousEffect(level, inLineOfSightPlayers);
                    playerWithOminousEffect.ifPresent(pair -> {
                        Player player = pair.getFirst();
                        if (pair.getSecond() == MobEffects.BAD_OMEN) {
                            transformBadOmenIntoTrialOmen(player);
                        }
                        
                        LevelEvents.TRIAL_SPAWNER_BECOME_OMINOUS.trigger(level, BlockPos.containing(player.getEyePosition()), 0);
                        spawner.applyOminous(level, pos);
                    });
                    becameOminous = playerWithOminousEffect.isPresent();
                } else {
                    becameOminous = false;
                }
                
                if (!spawner.getState().equals(TrialSpawnerState.COOLDOWN) || becameOminous) {
                    boolean isSearchingForFirstPlayer = spawner.getStateData().detectedPlayers.isEmpty();
                    List<UUID> foundPlayers = isSearchingForFirstPlayer
                        ? inLineOfSightPlayers
                        : spawner.getPlayerDetector().detect(level, spawner.getEntitySelector(), pos, spawner.getRequiredPlayerRange(), false);
                    if (this.detectedPlayers.addAll(foundPlayers)) {
                        this.nextMobSpawnsAt = Math.max(level.getGameTime() + 40L, this.nextMobSpawnsAt);
                        if (!becameOminous) {
                            LevelEvents event = spawner.isOminous() ? LevelEvents.TRIAL_SPAWNER_DETECT_PLAYER_OMINOUS : LevelEvents.TRIAL_SPAWNER_DETECT_PLAYER;
                            event.trigger(level, pos, this.detectedPlayers.size());
                        }
                    }
                }
            }
        }
    }
    
    private static Optional<Pair<Player, MobEffect>> findPlayerWithOminousEffect(ServerLevel level, List<UUID> inLineOfSightPlayers) {
        Player playerWithBadOmen = null;
        
        for (UUID playerUuid : inLineOfSightPlayers) {
            Player player = level.getPlayerByUUID(playerUuid);
            if (player != null) {
                MobEffect trialOmen = ModMobEffects.TRIAL_OMEN;
                if (player.hasEffect(trialOmen)) {
                    return Optional.of(Pair.of(player, trialOmen));
                }
                
                if (player.hasEffect(MobEffects.BAD_OMEN)) {
                    playerWithBadOmen = player;
                }
            }
        }
        
        return Optional.ofNullable(playerWithBadOmen).map(playerx -> Pair.of(playerx, MobEffects.BAD_OMEN));
    }
    
    public void resetAfterBecomingOminous(TrialSpawner spawner, ServerLevel level) {
        this.currentMobs.stream().map(level::getEntity).forEach(entity -> {
            if (entity != null) {
                LevelEvents.TRIAL_SPAWNER_SPAWN_MOB_AT.trigger(level, entity.blockPosition(), TrialSpawner.FlameParticle.NORMAL.encode());
                if (entity instanceof Mob mob) {
                    WorldUtilities.EntityUtils.dropPreservedEquipment(mob);
                }
                
                entity.remove(Entity.RemovalReason.DISCARDED);
            }
        });
        if (!spawner.ominousConfig().spawnPotentialsDefinition().isEmpty()) {
            this.nextSpawnData = Optional.empty();
        }
        
        this.totalMobsSpawned = 0;
        this.currentMobs.clear();
        this.nextMobSpawnsAt = level.getGameTime() + spawner.ominousConfig().ticksBetweenSpawn();
        spawner.markUpdated();
        this.cooldownEndsAt = level.getGameTime() + spawner.ominousConfig().ticksBetweenItemSpawners();
    }
    
    private static void transformBadOmenIntoTrialOmen(Player player) {
        MobEffectInstance badOmen = player.getEffect(MobEffects.BAD_OMEN);
        if (badOmen != null) {
            int amplifier = badOmen.getAmplifier() + 1;
            int duration = 18000 * amplifier;
            player.removeEffect(MobEffects.BAD_OMEN);
            player.addEffect(new MobEffectInstance(ModMobEffects.TRIAL_OMEN, duration, 0));
        }
    }
    
    public boolean isReadyToOpenShutter(ServerLevel level, float delay, int targetCooldownLength) {
        long cooldownStartedAt = this.cooldownEndsAt - targetCooldownLength;
        return (float) level.getGameTime() >= (float)cooldownStartedAt + delay;
    }
    
    public boolean isReadyToEjectItems(ServerLevel level, float delay, int targetCooldownLength) {
        long cooldownStartedAt = this.cooldownEndsAt - targetCooldownLength;
        return (float) (level.getGameTime() - cooldownStartedAt) % delay == 0.0F;
    }
    
    public boolean isCooldownFinished(ServerLevel level) {
        return level.getGameTime() >= this.cooldownEndsAt;
    }
    
    protected SpawnData getOrCreateNextSpawnData(TrialSpawner spawner, RandomSource random) {
        if (this.nextSpawnData.isEmpty()) {
            SimpleWeightedRandomList<SpawnData> spawnPotentials = spawner.activeConfig().spawnPotentialsDefinition();
            Optional<SpawnData> selected = spawnPotentials.isEmpty() ? this.nextSpawnData : spawnPotentials.getRandom(random).map(WeightedEntry.Wrapper::getData);
            this.nextSpawnData = Optional.of(selected.orElseGet(SpawnData::new));
            spawner.markUpdated();
        }
        
        return this.nextSpawnData.get();
    }
    
    @Nullable
    public Entity getOrCreateDisplayEntity(TrialSpawner spawner, Level level, TrialSpawnerState state) {
        if (!state.hasSpinningMob()) {
            return null;
        } else {
            if (this.displayEntity == null) {
                CompoundTag entityToSpawn = this.getOrCreateNextSpawnData(spawner, level.getRandom()).getEntityToSpawn();
                if (entityToSpawn.contains("id", Tag.TAG_STRING)) {
                    this.displayEntity = EntityType.loadEntityRecursive(entityToSpawn, level, Function.identity());
                }
            }
            
            return this.displayEntity;
        }
    }
    
    public CompoundTag getUpdateTag(TrialSpawnerState state) {
        CompoundTag tag = new CompoundTag();
        if (state == TrialSpawnerState.ACTIVE) {
            tag.putLong("next_mob_spawns_at", this.nextMobSpawnsAt);
        }
        
        this.nextSpawnData.ifPresent(spawnData -> tag.put("spawn_data", SpawnData.CODEC.encodeStart(NbtOps.INSTANCE, spawnData).result().orElseThrow(() -> new IllegalStateException("Invalid SpawnData"))));
        return tag;
    }
    
    public double getSpin() {
        return this.spin;
    }
    
    public double getOSpin() {
        return this.oSpin;
    }
    
    SimpleWeightedRandomList<ItemStack> getDispensingItems(ServerLevel level, TrialSpawnerConfig config, BlockPos pos) {
        if (this.dispensing != null) {
            return this.dispensing;
        } else {
            LootTable lootTable = level.getServer().getLootData().getLootTable(config.itemsToDropWhenOminous());
            LootParams params = new LootParams.Builder(level).create(LootContextParamSets.EMPTY);
            long simplePositionalSeed = lowResolutionPosition(level, pos);
            ObjectArrayList<ItemStack> lootDrops = lootTable.getRandomItems(params, simplePositionalSeed);
            if (lootDrops.isEmpty()) {
                return SimpleWeightedRandomList.empty();
            } else {
                SimpleWeightedRandomList.Builder<ItemStack> builder = new SimpleWeightedRandomList.Builder<>();
                
                for (ItemStack drop : lootDrops) {
                    builder.add(drop.copyWithCount(1), drop.getCount());
                }
                
                this.dispensing = builder.build();
                return this.dispensing;
            }
        }
    }
    
    private static long lowResolutionPosition(ServerLevel level, BlockPos pos) {
        BlockPos lowResolutionPosition = new BlockPos(Mth.floor(pos.getX() / 30.0F), Mth.floor(pos.getY() / 20.0F), Mth.floor(pos.getZ() / 30.0F));
        return level.getSeed() + lowResolutionPosition.asLong();
    }
    
    public record Packed(
        Set<UUID> detectedPlayers,
        Set<UUID> currentMobs,
        long cooldownEndsAt,
        long nextMobSpawnsAt,
        int totalMobsSpawned,
        Optional<SpawnData> nextSpawnData,
        Optional<ResourceLocation> ejectingLootTable
    ) {
        public static final MapCodec<Packed> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            AdditionalCodecs.UUID_CODEC_SET.optionalFieldOf("registered_players", Sets.newHashSet()).forGetter(trialSpawnerData -> trialSpawnerData.detectedPlayers),
            AdditionalCodecs.UUID_CODEC_SET.optionalFieldOf("current_mobs", Sets.newHashSet()).forGetter(trialSpawnerData -> trialSpawnerData.currentMobs),
            Codec.LONG.optionalFieldOf("cooldown_ends_at", 0L).forGetter(trialSpawnerData -> trialSpawnerData.cooldownEndsAt),
            Codec.LONG.optionalFieldOf("next_mob_spawns_at", 0L).forGetter(trialSpawnerData -> trialSpawnerData.nextMobSpawnsAt),
            Codec.intRange(0, Integer.MAX_VALUE).optionalFieldOf("total_mobs_spawned", 0).forGetter(trialSpawnerData -> trialSpawnerData.totalMobsSpawned),
            SpawnData.CODEC.optionalFieldOf("spawn_data").forGetter(trialSpawnerData -> trialSpawnerData.nextSpawnData),
            ResourceLocation.CODEC.optionalFieldOf("ejecting_loot_table").forGetter(trialSpawnerData -> trialSpawnerData.ejectingLootTable)
        ).apply(instance, Packed::new));
    }
}