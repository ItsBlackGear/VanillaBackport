package com.blackgear.vanillabackport.common.level.block_entities.vault;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.level.block_entities.VaultBlockEntity;
import com.blackgear.vanillabackport.core.network.handlers.LevelEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public enum VaultState implements StringRepresentable {
	INACTIVE("inactive", LightLevel.HALF_LIT) {
		@Override
		protected void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
			sharedData.setDisplayItem(ItemStack.EMPTY);
			LevelEvents.VAULT_DEACTIVATE.trigger(level, pos, isOminous ? 1 : 0);
		}
	},
	ACTIVE("active", LightLevel.LIT) {
		@Override
		protected void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
			if (!sharedData.hasDisplayItem()) {
				VaultBlockEntity.Server.cycleDisplayItemFromLootTable(level, this, config, sharedData, pos);
			}
			
			LevelEvents.VAULT_ACTIVATE.trigger(level, pos, isOminous ? 1 : 0);
		}
	},
	UNLOCKING("unlocking", LightLevel.LIT) {
		@Override
		protected void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
			level.playSound(null, pos, ModSoundEvents.VAULT_INSERT_ITEM.get(), SoundSource.BLOCKS);
		}
	},
	EJECTING("ejecting", LightLevel.LIT) {
		@Override
		protected void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
			level.playSound(null, pos, ModSoundEvents.VAULT_OPEN_SHUTTER.get(), SoundSource.BLOCKS);
		}

		@Override
		protected void onExit(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData) {
			level.playSound(null, pos, ModSoundEvents.VAULT_CLOSE_SHUTTER.get(), SoundSource.BLOCKS);
		}
	};

	private final String stateName;
	private final LightLevel lightLevel;

	VaultState(String stateName, LightLevel lightLevel) {
		this.stateName = stateName;
		this.lightLevel = lightLevel;
	}

	@Override
	public String getSerializedName() {
		return this.stateName;
	}

	public int lightLevel() {
		return this.lightLevel.value;
	}

	public VaultState tickAndGetNext(ServerLevel level, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) {
		return switch (this) {
			case INACTIVE -> updateStateForConnectedPlayers(level, pos, config, serverData, sharedData, config.activationRange());
			case ACTIVE -> updateStateForConnectedPlayers(level, pos, config, serverData, sharedData, config.deactivationRange());
			case UNLOCKING -> {
				serverData.pauseStateUpdatingUntil(level.getGameTime() + 20L);
				yield EJECTING;
			}
			case EJECTING -> {
				if (serverData.getItemsToEject().isEmpty()) {
					serverData.markEjectionFinished();
					yield updateStateForConnectedPlayers(level, pos, config, serverData, sharedData, config.deactivationRange());
				} else {
					float ejectionSoundProgress = serverData.ejectionProgress();
					ejectResultItem(level, pos, serverData.popNextItemToEject(), ejectionSoundProgress);
					sharedData.setDisplayItem(serverData.getNextItemToEject());
					serverData.pauseStateUpdatingUntil(level.getGameTime() + 20);
					yield EJECTING;
				}
			}
		};
	}

	private static VaultState updateStateForConnectedPlayers(ServerLevel level, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, double activationRange) {
		sharedData.updateConnectedPlayersWithinRange(level, pos, serverData, config, activationRange);
		serverData.pauseStateUpdatingUntil(level.getGameTime() + 20L);
		return sharedData.hasConnectedPlayers() ? ACTIVE : INACTIVE;
	}

	public void onTransition(ServerLevel level, BlockPos pos, VaultState to, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
		this.onExit(level, pos, config, sharedData);
		to.onEnter(level, pos, config, sharedData, isOminous);
	}

	protected void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous) {
	}

	protected void onExit(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData) {
	}

	private static void ejectResultItem(ServerLevel level, BlockPos pos, ItemStack stack, float ejectionSoundProgress) {
		DefaultDispenseItemBehavior.spawnItem(level, stack, 2, Direction.UP, Vec3.atBottomCenterOf(pos).relative(Direction.UP, 1.2));
		LevelEvents.VAULT_EJECT_ITEM.trigger(level, pos, 0);
		level.playSound(null, pos, ModSoundEvents.VAULT_EJECT_ITEM.get(), SoundSource.BLOCKS, 1.0F, 0.8F + 0.4F * ejectionSoundProgress);
	}

	private enum LightLevel {
		HALF_LIT(6),
		LIT(12);

		private final int value;

		LightLevel(int value) {
			this.value = value;
		}
	}
}
