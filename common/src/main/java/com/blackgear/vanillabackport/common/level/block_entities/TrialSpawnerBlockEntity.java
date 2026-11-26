package com.blackgear.vanillabackport.common.level.block_entities;

import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.PlayerDetector;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.PlayerDetector.EntitySelector;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawner;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerState;
import com.blackgear.vanillabackport.common.level.blocks.TrialSpawnerBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockStateProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TrialSpawnerBlockEntity extends BlockEntity implements TrialSpawner.StateAccessor {
	private final TrialSpawner trialSpawner = this.createDefaultSpawner();

	public TrialSpawnerBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.TRIAL_SPAWNER.get(), pos, state);
	}
	
	private TrialSpawner createDefaultSpawner() {
		PlayerDetector playerDetector = PlayerDetector.NO_CREATIVE_PLAYERS;
		EntitySelector entitySelector = EntitySelector.SELECT_FROM_LEVEL;
		return new TrialSpawner(TrialSpawner.FullConfig.DEFAULT, this, playerDetector, entitySelector);
	}

	@Override
	public void load(CompoundTag tag) {
		super.load(tag);
		this.trialSpawner.load(tag);
		if (this.level != null) {
			this.markUpdated();
		}
	}

	@Override
	protected void saveAdditional(CompoundTag tag) {
		super.saveAdditional(tag);
		this.trialSpawner.store(tag);
	}

	public ClientboundBlockEntityDataPacket getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}
	
	@Override
	public CompoundTag getUpdateTag() {
		return this.trialSpawner.getStateData().getUpdateTag(this.getBlockState().getValue(TrialSpawnerBlock.STATE));
	}

	@Override
	public boolean onlyOpCanSetNbt() {
		return true;
	}
	
	public void setEntityId(EntityType<?> entity, RandomSource random) {
		this.trialSpawner.overrideEntityToSpawn(entity, this.level);
		this.setChanged();
	}

	public TrialSpawner getTrialSpawner() {
		return this.trialSpawner;
	}

	@Override
	public TrialSpawnerState getState() {
		return !this.getBlockState().hasProperty(ModBlockStateProperties.TRIAL_SPAWNER_STATE)
			? TrialSpawnerState.INACTIVE
			: this.getBlockState().getValue(ModBlockStateProperties.TRIAL_SPAWNER_STATE);
	}

	@Override
	public void setState(Level level, TrialSpawnerState state) {
		this.setChanged();
		level.setBlockAndUpdate(this.worldPosition, this.getBlockState().setValue(ModBlockStateProperties.TRIAL_SPAWNER_STATE, state));
	}

	@Override
	public void markUpdated() {
		this.setChanged();
		if (this.level != null) {
			this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
		}
	}
}
