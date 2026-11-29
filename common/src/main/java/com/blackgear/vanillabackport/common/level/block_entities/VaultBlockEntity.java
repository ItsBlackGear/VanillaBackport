package com.blackgear.vanillabackport.common.level.block_entities;

import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.level.block_entities.vault.*;
import com.blackgear.vanillabackport.common.level.blocks.VaultBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.loot.ModLootContextParamSets;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.google.common.annotations.VisibleForTesting;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

import com.mojang.serialization.Codec;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class VaultBlockEntity extends BlockEntity {
	private final VaultServerData serverData = new VaultServerData();
	private final VaultSharedData sharedData = new VaultSharedData();
	private final VaultClientData clientData = new VaultClientData();
	private VaultConfig config = VaultConfig.DEFAULT;

	public VaultBlockEntity(BlockPos worldPosition, BlockState blockState) {
		super(ModBlockEntities.VAULT.get(), worldPosition, blockState);
	}
	
	@Override
	public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}
	
	@Override
	public CompoundTag getUpdateTag() {
		return Util.make(new CompoundTag(), tag -> tag.put("shared_data", encode(VaultSharedData.CODEC, this.sharedData)));
	}
	
	@Override
	protected void saveAdditional(CompoundTag tag) {
		super.saveAdditional(tag);
		tag.put("config", encode(VaultConfig.CODEC, this.config));
		tag.put("shared_data", encode(VaultSharedData.CODEC, this.sharedData));
		tag.put("server_data", encode(VaultServerData.CODEC, this.serverData));
	}
	
	private static <T> Tag encode(Codec<T> codec, T value) {
		return codec.encodeStart(NbtOps.INSTANCE, value).getOrThrow(true, IllegalStateException::new);
	}
	
	private static <T> void read(CompoundTag tag, String data, Codec<T> codec, Consumer<? super T> value) {
		if (tag.contains(data)) {
			codec.parse(NbtOps.INSTANCE, tag.get(data)).resultOrPartial(VanillaBackport.LOGGER::error).ifPresent(value);
		}
	}
	
	@Override
	public void load(CompoundTag tag) {
		super.load(tag);
		read(tag, "server_data", VaultServerData.CODEC, this.serverData::set);
		read(tag, "config", VaultConfig.CODEC, config -> this.config = config);
		read(tag, "shared_data", VaultSharedData.CODEC, this.sharedData::set);
	}
	
	@Nullable
	public VaultServerData getServerData() {
		return this.level != null && !this.level.isClientSide() ? this.serverData : null;
	}

	public VaultSharedData getSharedData() {
		return this.sharedData;
	}

	public VaultClientData getClientData() {
		return this.clientData;
	}

	public VaultConfig getConfig() {
		return this.config;
	}

	@VisibleForTesting
	public void setConfig(VaultConfig config) {
		this.config = config;
	}

	public static final class Client {
		public static void tick(Level level, BlockPos pos, BlockState state, VaultClientData clientData, VaultSharedData sharedData) {
			clientData.updateDisplayItemSpin();
			if (level.getGameTime() % 20L == 0L) {
				emitConnectionParticlesForNearbyPlayers(level, pos, state, sharedData);
			}

			emitIdleParticles(level, pos, sharedData, state.getValue(VaultBlock.OMINOUS) ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.SMALL_FLAME);
			playIdleSounds(level, pos, sharedData);
		}

		public static void emitActivationParticles(Level level, BlockPos pos, BlockState blockState, VaultSharedData sharedData, ParticleOptions flameParticle) {
			emitConnectionParticlesForNearbyPlayers(level, pos, blockState, sharedData);
			RandomSource random = level.getRandom();

			for (int i = 0; i < 20; i++) {
				Vec3 particlePos = randomPosInsideCage(pos, random);
				level.addParticle(ParticleTypes.SMOKE, particlePos.x(), particlePos.y(), particlePos.z(), 0.0, 0.0, 0.0);
				level.addParticle(flameParticle, particlePos.x(), particlePos.y(), particlePos.z(), 0.0, 0.0, 0.0);
			}
		}

		public static void emitDeactivationParticles(Level level, BlockPos pos, ParticleOptions flameParticle) {
			RandomSource random = level.getRandom();

			for (int i = 0; i < 20; i++) {
				Vec3 particlePos = randomPosCenterOfCage(pos, random);
				Vec3 dir = new Vec3(random.nextGaussian() * 0.02, random.nextGaussian() * 0.02, random.nextGaussian() * 0.02);
				level.addParticle(flameParticle, particlePos.x(), particlePos.y(), particlePos.z(), dir.x(), dir.y(), dir.z());
			}
		}

		private static void emitIdleParticles(Level level, BlockPos pos, VaultSharedData sharedData, ParticleOptions flameParticle) {
			RandomSource random = level.getRandom();
			if (random.nextFloat() <= 0.5F) {
				Vec3 particlePos = randomPosInsideCage(pos, random);
				level.addParticle(ParticleTypes.SMOKE, particlePos.x(), particlePos.y(), particlePos.z(), 0.0, 0.0, 0.0);
				if (shouldDisplayActiveEffects(sharedData)) {
					level.addParticle(flameParticle, particlePos.x(), particlePos.y(), particlePos.z(), 0.0, 0.0, 0.0);
				}
			}
		}

		private static void emitConnectionParticlesForPlayer(Level level, Vec3 flyTowards, Player player) {
			RandomSource random = level.getRandom();
			Vec3 direction = flyTowards.vectorTo(player.position().add(0.0, player.getBbHeight() / 2.0F, 0.0));
			int particleCount = Mth.nextInt(random, 2, 5);

			for (int i = 0; i < particleCount; i++) {
				Vec3 randomDirection = direction.offsetRandom(random, 1.0F);
				level.addParticle(ModParticles.VAULT_CONNECTION.get(), flyTowards.x(), flyTowards.y(), flyTowards.z(), randomDirection.x(), randomDirection.y(), randomDirection.z());
			}
		}

		private static void emitConnectionParticlesForNearbyPlayers(Level level, BlockPos pos, BlockState blockState, VaultSharedData sharedData) {
			Set<UUID> connectedPlayers = sharedData.getConnectedPlayers();
			if (!connectedPlayers.isEmpty()) {
				Vec3 keyholePos = keyholePos(pos, blockState.getValue(VaultBlock.FACING));

				for (UUID uuid : connectedPlayers) {
					Player player = level.getPlayerByUUID(uuid);
					if (player != null && isWithinConnectionRange(pos, sharedData, player)) {
						emitConnectionParticlesForPlayer(level, keyholePos, player);
					}
				}
			}
		}

		private static boolean isWithinConnectionRange(BlockPos vaultPos, VaultSharedData sharedData, Player player) {
			return player.blockPosition().distSqr(vaultPos) <= Mth.square(sharedData.connectedParticlesRange());
		}

		private static void playIdleSounds(Level clientLevel, BlockPos pos, VaultSharedData sharedData) {
			if (shouldDisplayActiveEffects(sharedData)) {
				RandomSource random = clientLevel.getRandom();
				if (random.nextFloat() <= 0.02F) {
					clientLevel.playLocalSound(pos, ModSoundEvents.VAULT_AMBIENT.get(), SoundSource.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
				}
			}
		}

		public static boolean shouldDisplayActiveEffects(VaultSharedData sharedData) {
			return sharedData.hasDisplayItem();
		}

		private static Vec3 randomPosCenterOfCage(BlockPos blockPos, RandomSource random) {
			return Vec3.atLowerCornerOf(blockPos).add(Mth.nextDouble(random, 0.4, 0.6), Mth.nextDouble(random, 0.4, 0.6), Mth.nextDouble(random, 0.4, 0.6));
		}

		private static Vec3 randomPosInsideCage(BlockPos blockPos, RandomSource random) {
			return Vec3.atLowerCornerOf(blockPos).add(Mth.nextDouble(random, 0.1, 0.9), Mth.nextDouble(random, 0.25, 0.75), Mth.nextDouble(random, 0.1, 0.9));
		}

		private static Vec3 keyholePos(BlockPos blockPos, Direction blockFacing) {
			return Vec3.atBottomCenterOf(blockPos).add(blockFacing.getStepX() * 0.5, 1.75, blockFacing.getStepZ() * 0.5);
		}
	}

	public static final class Server {
		public static void tick(ServerLevel serverLevel, BlockPos pos, BlockState blockState, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) {
			VaultState currentState = blockState.getValue(VaultBlock.STATE);
			if (shouldCycleDisplayItem(serverLevel.getGameTime(), currentState)) {
				cycleDisplayItemFromLootTable(serverLevel, currentState, config, sharedData, pos);
			}

			BlockState nextBlockState = blockState;
			if (serverLevel.getGameTime() >= serverData.stateUpdatingResumesAt()) {
				nextBlockState = blockState.setValue(VaultBlock.STATE, currentState.tickAndGetNext(serverLevel, pos, config, serverData, sharedData));
				if (blockState != nextBlockState) {
					setVaultState(serverLevel, pos, blockState, nextBlockState, config, sharedData);
				}
			}

			if (serverData.isDirty || sharedData.isDirty) {
				VaultBlockEntity.setChanged(serverLevel, pos, blockState);
				if (sharedData.isDirty) {
					serverLevel.sendBlockUpdated(pos, blockState, nextBlockState, 2);
				}

				serverData.isDirty = false;
				sharedData.isDirty = false;
			}
		}

		public static void tryInsertKey(ServerLevel level, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, Player player, ItemStack stack) {
			VaultState vaultState = state.getValue(VaultBlock.STATE);
			if (canEjectReward(config, vaultState)) {
				if (!isValidToInsert(config, stack)) {
					playInsertFailSound(level, serverData, pos, ModSoundEvents.VAULT_INSERT_ITEM_FAIL.get());
				} else if (serverData.hasRewardedPlayer(player)) {
					playInsertFailSound(level, serverData, pos, ModSoundEvents.VAULT_REJECT_REWARDED_PLAYER.get());
				} else {
					List<ItemStack> itemsToEject = resolveItemsToEject(level, config, pos, player, stack);
					if (!itemsToEject.isEmpty()) {
						player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
						if (!player.isCreative()) stack.shrink(config.keyItem().getCount());
						unlock(level, state, pos, config, serverData, sharedData, itemsToEject);
						serverData.addToRewardedPlayers(player);
						sharedData.updateConnectedPlayersWithinRange(level, pos, serverData, config, config.deactivationRange());
					}
				}
			}
		}

		private static void setVaultState(ServerLevel level, BlockPos pos, BlockState currentState, BlockState newState, VaultConfig config, VaultSharedData sharedData) {
			VaultState currentVaultState = currentState.getValue(VaultBlock.STATE);
			VaultState newVaultState = newState.getValue(VaultBlock.STATE);
			level.setBlockAndUpdate(pos, newState);
			currentVaultState.onTransition(level, pos, newVaultState, config, sharedData, newState.getValue(VaultBlock.OMINOUS));
		}

		public static void cycleDisplayItemFromLootTable(ServerLevel serverLevel, VaultState vaultState, VaultConfig config, VaultSharedData sharedData, BlockPos pos) {
			if (!canEjectReward(config, vaultState)) {
				sharedData.setDisplayItem(ItemStack.EMPTY);
			} else {
				ItemStack displayItem = getRandomDisplayItemFromLootTable(serverLevel, pos, config.overrideLootTableToDisplay().orElse(config.lootTable()));
				sharedData.setDisplayItem(displayItem);
			}
		}

		private static ItemStack getRandomDisplayItemFromLootTable(ServerLevel level, BlockPos pos, ResourceLocation lootTableId) {
			LootTable lootTable = level.getServer().getLootData().getLootTable(lootTableId);
			LootParams params = new Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos)).create(ModLootContextParamSets.VAULT);
			List<ItemStack> results = lootTable.getRandomItems(params);
			return results.isEmpty() ? ItemStack.EMPTY : Util.getRandom(results, level.getRandom());
		}

		private static void unlock(ServerLevel level, BlockState state, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, List<ItemStack> itemsToEject) {
			serverData.setItemsToEject(itemsToEject);
			sharedData.setDisplayItem(serverData.getNextItemToEject());
			serverData.pauseStateUpdatingUntil(level.getGameTime() + 14L);
			setVaultState(level, pos, state, state.setValue(VaultBlock.STATE, VaultState.UNLOCKING), config, sharedData);
		}

		private static List<ItemStack> resolveItemsToEject(ServerLevel serverLevel, VaultConfig config, BlockPos pos, Player player, ItemStack stack) {
			LootTable lootTable = serverLevel.getServer().getLootData().getLootTable(config.lootTable());
			LootParams params = new Builder(serverLevel)
				.withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
				.withLuck(player.getLuck())
				.withParameter(LootContextParams.THIS_ENTITY, player)
				.withParameter(LootContextParams.TOOL, stack)
				.create(ModLootContextParamSets.VAULT);
			return lootTable.getRandomItems(params);
		}

		private static boolean canEjectReward(VaultConfig config, VaultState vaultState) {
			return !config.keyItem().isEmpty() && vaultState != VaultState.INACTIVE;
		}

		private static boolean isValidToInsert(VaultConfig config, ItemStack stackToInsert) {
			return ItemStack.isSameItemSameTags(stackToInsert, config.keyItem()) && stackToInsert.getCount() >= config.keyItem().getCount();
		}

		private static boolean shouldCycleDisplayItem(long gameTime, VaultState vaultState) {
			return gameTime % 20L == 0L && vaultState == VaultState.ACTIVE;
		}

		private static void playInsertFailSound(ServerLevel serverLevel, VaultServerData serverData, BlockPos pos, SoundEvent sound) {
			if (serverLevel.getGameTime() >= serverData.getLastInsertFailTimestamp() + 15L) {
				serverLevel.playSound(null, pos, sound, SoundSource.BLOCKS);
				serverData.setLastInsertFailTimestamp(serverLevel.getGameTime());
			}
		}
	}
}
