package com.blackgear.vanillabackport.common.level.block_entities.trial_spawner;

import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.EquipmentSpawnData;
import com.blackgear.vanillabackport.common.api.extensions.entity.EquipmentUser;
import com.blackgear.vanillabackport.common.api.extensions.entity.spawn.ModSpawnType;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerStateData.Packed;
import com.blackgear.vanillabackport.common.level.blocks.TrialSpawnerBlock;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.network.handlers.LevelEvents;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.*;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.PlayerDetector.EntitySelector;

public final class TrialSpawner {
	private static final int MAX_MOB_TRACKING_DISTANCE_SQR = Mth.square(47);
	private final TrialSpawnerStateData data = new TrialSpawnerStateData();
	private FullConfig config;
	private final StateAccessor stateAccessor;
	private final PlayerDetector playerDetector;
	private final EntitySelector entitySelector;
    private boolean isOminous;

	public TrialSpawner(
		FullConfig config,
		StateAccessor stateAccessor,
		PlayerDetector playerDetector,
		EntitySelector entitySelector
	) {
		this.config = config;
		this.stateAccessor = stateAccessor;
		this.playerDetector = playerDetector;
		this.entitySelector = entitySelector;
	}

	public TrialSpawnerConfig activeConfig() {
		return this.isOminous ? this.config.ominous() : this.config.normal();
	}

	public TrialSpawnerConfig normalConfig() {
		return this.config.normal();
	}

	public TrialSpawnerConfig ominousConfig() {
		return this.config.ominous();
	}
	
	public void load(CompoundTag tag) {
		Packed.MAP_CODEC.codec().parse(NbtOps.INSTANCE, tag).resultOrPartial(VanillaBackport.LOGGER::error).ifPresent(this.data::apply);
		this.config = FullConfig.MAP_CODEC.codec().parse(NbtOps.INSTANCE, tag).resultOrPartial(VanillaBackport.LOGGER::error).orElse(FullConfig.DEFAULT);
	}

	public void store(CompoundTag tag) {
		Packed.MAP_CODEC.codec().encodeStart(NbtOps.INSTANCE, this.data.pack()).get()
			.ifLeft(value -> tag.merge((CompoundTag) value))
			.ifRight(error -> VanillaBackport.LOGGER.warn("Failed to encode TrialSpawner {}", error.message()));
		
		FullConfig.MAP_CODEC.codec().encodeStart(NbtOps.INSTANCE, this.config).get()
			.ifLeft(value -> tag.merge((CompoundTag) value))
			.ifRight(error -> VanillaBackport.LOGGER.warn("Failed to encode TrialSpawner Configuration {}", error.message()));
	}
	
	public void applyOminous(ServerLevel level, BlockPos pos) {
		level.setBlock(pos, level.getBlockState(pos).setValue(TrialSpawnerBlock.OMINOUS, true), 3);
		LevelEvents.TRIAL_SPAWNER_BECOME_OMINOUS.trigger(level, pos, 1);
		this.isOminous = true;
		this.data.resetAfterBecomingOminous(this, level);
	}

	public void removeOminous(ServerLevel level, BlockPos pos) {
		level.setBlock(pos, level.getBlockState(pos).setValue(TrialSpawnerBlock.OMINOUS, false), 3);
		this.isOminous = false;
	}

	public boolean isOminous() {
		return this.isOminous;
	}

	public int getTargetCooldownLength() {
		return this.config.targetCooldownLength;
	}
	
	public int getRequiredPlayerRange() {
		return this.config.requiredPlayerRange;
	}
	
	public TrialSpawnerState getState() {
		return this.stateAccessor.getState();
	}
	
	public TrialSpawnerStateData getStateData() {
		return this.data;
	}

	public void setState(Level level, TrialSpawnerState state) {
		this.stateAccessor.setState(level, state);
	}

	public void markUpdated() {
		this.stateAccessor.markUpdated();
	}

	public PlayerDetector getPlayerDetector() {
		return this.playerDetector;
	}

	public EntitySelector getEntitySelector() {
		return this.entitySelector;
	}

	public boolean canSpawnInLevel(Level level) {
		return level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING);
	}

	public Optional<UUID> spawnMob(ServerLevel level, BlockPos spawnerPos) {
		RandomSource random = level.getRandom();
		SpawnData nextSpawnData = this.data.getOrCreateNextSpawnData(this, level.getRandom());
		
		CompoundTag entityTag = nextSpawnData.getEntityToSpawn();
		Optional<EntityType<?>> entityType = EntityType.by(entityTag);
		
		if (entityType.isEmpty()) {
			return Optional.empty();
		} else {
			ListTag posList = entityTag.getList("Pos", Tag.TAG_DOUBLE);
			Vec3 spawnPos;
			if (posList.size() >= 3) {
				spawnPos = new Vec3(posList.getDouble(0), posList.getDouble(1), posList.getDouble(2));
			} else {
				TrialSpawnerConfig activeConfig = this.activeConfig();
				double x = spawnerPos.getX() + (random.nextDouble() - random.nextDouble()) * activeConfig.spawnRange() + 0.5;
				double y = spawnerPos.getY() + random.nextInt(3) - 1;
				double z = spawnerPos.getZ() + (random.nextDouble() - random.nextDouble()) * activeConfig.spawnRange() + 0.5;
				spawnPos = new Vec3(x, y, z);
			}
			
			if (!level.noCollision(entityType.get().getAABB(spawnPos.x, spawnPos.y, spawnPos.z))) {
				return Optional.empty();
			} else {
				if (!inLineOfSight(level, spawnerPos.getCenter(), spawnPos)) {
					return Optional.empty();
				} else {
					BlockPos spawnBlockPos = BlockPos.containing(spawnPos);
					if (!SpawnPlacements.checkSpawnRules(entityType.get(), level, ModSpawnType.TRIAL_SPAWNER.get(), spawnBlockPos, level.getRandom())) {
						return Optional.empty();
					} else {
						if (nextSpawnData.getCustomSpawnRules().isPresent()) {
							SpawnData.CustomSpawnRules customSpawnRules = nextSpawnData.getCustomSpawnRules().get();
							int blockLight = level.getBrightness(LightLayer.BLOCK, spawnBlockPos);
							int skyLight = level.getBrightness(LightLayer.SKY, spawnBlockPos);
							if (!customSpawnRules.blockLightLimit().isValueInRange(blockLight) || !customSpawnRules.skyLightLimit().isValueInRange(skyLight)) {
								return Optional.empty();
							}
                        }

						Entity entity = EntityType.loadEntityRecursive(entityTag, level, mob -> {
							mob.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, random.nextFloat() * 360.0F, 0.0F);
							return mob;
						});
						
						if (entity == null) {
							return Optional.empty();
						} else {
							if (entity instanceof Mob mob) {
								if (!mob.checkSpawnObstruction(level)) {
									return Optional.empty();
								}

								boolean hasNoConfiguration = entityTag.size() == 1 && entityTag.contains("id", Tag.TAG_STRING);
								if (hasNoConfiguration) {
									mob.finalizeSpawn(level, level.getCurrentDifficultyAt(mob.blockPosition()), ModSpawnType.TRIAL_SPAWNER.get(), null, null);
								}

								mob.setPersistenceRequired();
								((EquipmentSpawnData)(Object)nextSpawnData).vb$getEquipment().ifPresent(table -> ((EquipmentUser) mob).equip(table));
							}

							if (!level.tryAddFreshEntityWithPassengers(entity)) {
								return Optional.empty();
							} else {
								FlameParticle flameParticle = this.isOminous ? FlameParticle.OMINOUS : FlameParticle.NORMAL;
								LevelEvents.TRIAL_SPAWNER_SPAWN.trigger(level, spawnerPos, flameParticle.encode());
								LevelEvents.TRIAL_SPAWNER_SPAWN_MOB_AT.trigger(level, spawnBlockPos, flameParticle.encode());
								level.gameEvent(entity, GameEvent.ENTITY_PLACE, spawnBlockPos);
								return Optional.of(entity.getUUID());
							}
						}
					}
				}
			}
		}
	}

	public void ejectReward(ServerLevel level, BlockPos pos, ResourceLocation ejectingLootTable) {
		LootTable lootTable = level.getServer().getLootData().getLootTable(ejectingLootTable);
		LootParams params = new LootParams.Builder(level).create(LootContextParamSets.EMPTY);
		ObjectArrayList<ItemStack> lootDrops = lootTable.getRandomItems(params);
		if (!lootDrops.isEmpty()) {
			for (ItemStack item : lootDrops) {
				DefaultDispenseItemBehavior.spawnItem(level, item, 2, Direction.UP, Vec3.atBottomCenterOf(pos).relative(Direction.UP, 1.2));
			}

			LevelEvents.TRIAL_SPAWNER_EJECT_ITEM.trigger(level, pos, 0);
		}
	}

	public void tickClient(Level level, BlockPos pos, boolean isOminous) {
		TrialSpawnerState currentState = this.getState();
		currentState.emitParticles(level, pos, isOminous);
		if (currentState.hasSpinningMob()) {
			double spawnDelay = Math.max(0L, this.data.nextMobSpawnsAt - level.getGameTime());
			this.data.oSpin = this.data.spin;
			this.data.spin = (this.data.spin + currentState.spinningMobSpeed() / (spawnDelay + 200.0)) % 360.0;
		}

		if (currentState.isCapableOfSpawning()) {
			RandomSource random = level.getRandom();
			if (random.nextFloat() <= 0.02F) {
				SoundEvent ambientSound = isOminous ? ModSoundEvents.TRIAL_SPAWNER_AMBIENT_OMINOUS.get() : ModSoundEvents.TRIAL_SPAWNER_AMBIENT.get();
				level.playLocalSound(pos, ambientSound, SoundSource.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
			}
		}
	}

	public void tickServer(ServerLevel level, BlockPos pos, boolean isOminous) {
		this.isOminous = isOminous;
		TrialSpawnerState currentState = this.getState();
		if (this.data.currentMobs.removeIf(id -> shouldMobBeUntracked(level, pos, id))) {
			this.data.nextMobSpawnsAt = level.getGameTime() + this.activeConfig().ticksBetweenSpawn();
		}

		TrialSpawnerState nextState = currentState.tickAndGetNext(pos, this, level);
		if (nextState != currentState) {
			this.setState(level, nextState);
		}
	}

	private static boolean shouldMobBeUntracked(ServerLevel level, BlockPos pos, UUID id) {
		Entity entity = level.getEntity(id);
		return entity == null
			|| !entity.isAlive()
			|| !entity.level().dimension().equals(level.dimension())
			|| entity.blockPosition().distSqr(pos) > MAX_MOB_TRACKING_DISTANCE_SQR;
	}

	private static boolean inLineOfSight(Level level, Vec3 origin, Vec3 destination) {
		BlockHitResult hitResult = level.clip(new ClipContext(destination, origin, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, null));
		return hitResult.getBlockPos().equals(BlockPos.containing(origin)) || hitResult.getType() == HitResult.Type.MISS;
	}

	public static void addSpawnParticles(Level level, BlockPos pos, RandomSource random, SimpleParticleType particle) {
		for (int i = 0; i < 20; i++) {
			double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			double y = pos.getY() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.0, 0.0);
			level.addParticle(particle, x, y, z, 0.0, 0.0, 0.0);
		}
	}

	public static void addBecomeOminousParticles(Level level, BlockPos pos, RandomSource random) {
		for (int i = 0; i < 20; i++) {
			double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			double y = pos.getY() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 2.0;
			double xa = random.nextGaussian() * 0.02;
			double ya = random.nextGaussian() * 0.02;
			double za = random.nextGaussian() * 0.02;
			level.addParticle(ModParticles.TRIAL_OMEN.get(), x, y, z, xa, ya, za);
			level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, xa, ya, za);
		}
	}

	public static void addDetectPlayerParticles(Level level, BlockPos pos, RandomSource random, int type, ParticleOptions particle) {
		for (int i = 0; i < 30 + Math.min(type, 10) * 5; i++) {
			double xOffset = (2.0F * random.nextFloat() - 1.0F) * 0.65;
			double zOffset = (2.0F * random.nextFloat() - 1.0F) * 0.65;
			double x = pos.getX() + 0.5 + xOffset;
			double y = pos.getY() + 0.1 + random.nextFloat() * 0.8;
			double z = pos.getZ() + 0.5 + zOffset;
			level.addParticle(particle, x, y, z, 0.0, 0.0, 0.0);
		}
	}

	public static void addEjectItemParticles(Level level, BlockPos pos, RandomSource random) {
		for (int i = 0; i < 20; i++) {
			double x = pos.getX() + 0.4 + random.nextDouble() * 0.2;
			double y = pos.getY() + 0.4 + random.nextDouble() * 0.2;
			double z = pos.getZ() + 0.4 + random.nextDouble() * 0.2;
			double xa = random.nextGaussian() * 0.02;
			double ya = random.nextGaussian() * 0.02;
			double za = random.nextGaussian() * 0.02;
			level.addParticle(ParticleTypes.SMALL_FLAME, x, y, z, xa, ya, za * 0.25);
			level.addParticle(ParticleTypes.SMOKE, x, y, z, xa, ya, za);
		}
	}

	public void overrideEntityToSpawn(EntityType<?> type, Level level) {
		this.data.reset();
		this.config = this.config.overrideEntity(type);
		this.setState(level, TrialSpawnerState.INACTIVE);
	}
	
	public enum FlameParticle {
		NORMAL(ParticleTypes.FLAME),
		OMINOUS(ParticleTypes.SOUL_FIRE_FLAME);

		public final SimpleParticleType particleType;

		FlameParticle(SimpleParticleType particleType) {
			this.particleType = particleType;
		}

		public static FlameParticle decode(int id) {
			FlameParticle[] values = values();
			return id <= values.length && id >= 0 ? values[id] : NORMAL;
		}

		public int encode() {
			return this.ordinal();
		}
	}
	
	public record FullConfig(TrialSpawnerConfig normal, TrialSpawnerConfig ominous, int targetCooldownLength, int requiredPlayerRange) {
		public static final MapCodec<FullConfig> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			TrialSpawnerConfig.CODEC.optionalFieldOf("normal_config", TrialSpawnerConfig.DEFAULT).forGetter(FullConfig::normal),
			TrialSpawnerConfig.CODEC.optionalFieldOf("ominous_config", TrialSpawnerConfig.DEFAULT).forGetter(FullConfig::ominous),
			ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("target_cooldown_length", 36000).forGetter(FullConfig::targetCooldownLength),
			Codec.intRange(1, 128).optionalFieldOf("required_player_range", 14).forGetter(FullConfig::requiredPlayerRange)
		).apply(instance, FullConfig::new));
		
		public static final FullConfig DEFAULT = new FullConfig(TrialSpawnerConfig.DEFAULT, TrialSpawnerConfig.DEFAULT, 36000, 14);
		
		public FullConfig overrideEntity(EntityType<?> type) {
			return new FullConfig(this.normal.withSpawning(type), this.ominous.withSpawning(type), this.targetCooldownLength, this.requiredPlayerRange);
		}
	}
	
	public interface StateAccessor {
		void setState(Level level, TrialSpawnerState state);

		TrialSpawnerState getState();

		void markUpdated();
	}
}
