package com.blackgear.vanillabackport.common.level.blocks;

import com.blackgear.vanillabackport.common.level.block_entities.TrialSpawnerBlockEntity;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerState;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;

import java.util.List;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlockStateProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;

public class TrialSpawnerBlock extends BaseEntityBlock {
	public static final EnumProperty<TrialSpawnerState> STATE = ModBlockStateProperties.TRIAL_SPAWNER_STATE;
	public static final BooleanProperty OMINOUS = ModBlockStateProperties.OMINOUS;
	
	public TrialSpawnerBlock(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(STATE, TrialSpawnerState.INACTIVE).setValue(OMINOUS, false));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(STATE, OMINOUS);
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Nullable @Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new TrialSpawnerBlockEntity(pos, state);
	}

	@Nullable @Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
		return level instanceof ServerLevel serverLevel
			? createTickerHelper(
				blockEntityType,
				ModBlockEntities.TRIAL_SPAWNER.get(),
				(innerLevel, blockPos, blockState, spawner) -> spawner.getTrialSpawner()
					.tickServer(serverLevel, blockPos, blockState.getOptionalValue(OMINOUS).orElse(false))
			)
			: createTickerHelper(
				blockEntityType,
				ModBlockEntities.TRIAL_SPAWNER.get(),
				(innerLevel, blockPos, blockState, spawner) -> spawner.getTrialSpawner()
					.tickClient(innerLevel, blockPos, blockState.getOptionalValue(OMINOUS).orElse(false))
			);
	}
}
