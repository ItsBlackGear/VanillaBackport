package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.pose.ModPoses;
import com.blackgear.vanillabackport.common.registries.entities.ModMemoryModuleTypes;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.Util;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class LongJump extends Behavior<Breeze> {
	private static final int INHALING_DURATION_TICKS = Math.round(10.0F);
	private static final ObjectArrayList<Integer> ALLOWED_ANGLES = new ObjectArrayList<>(List.of(40, 55, 60, 75, 80));

	public LongJump() {
		super(Map.of(
				MemoryModuleType.ATTACK_TARGET, MemoryStatus.VALUE_PRESENT,
				ModMemoryModuleTypes.BREEZE_JUMP_COOLDOWN.get(), MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get(), MemoryStatus.REGISTERED,
				ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(), MemoryStatus.REGISTERED,
				ModMemoryModuleTypes.BREEZE_SHOOT.get(), MemoryStatus.VALUE_ABSENT,
				MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get(), MemoryStatus.REGISTERED
			),
			200
		);
	}

	public static boolean canRun(ServerLevel level, Breeze breeze) {
		if (!breeze.onGround() && !breeze.isInWater()) {
			return false;
		} else if (breeze.isInWater() && breeze.getFluidHeight(FluidTags.WATER) > breeze.getFluidJumpThreshold() || breeze.isInLava()) {
			return false;
		} else if (breeze.getBrain().checkMemory(ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(), MemoryStatus.VALUE_PRESENT)) {
			return true;
		} else {
			LivingEntity target = breeze.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
			if (target == null) {
				return false;
			} else if (outOfAggroRange(breeze, target)) {
				breeze.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
				return false;
			} else if (tooCloseForJump(breeze, target)) {
				return false;
			} else if (!canJumpFromCurrentPosition(level, breeze)) {
				return false;
			} else {
				BlockPos pos = snapToSurface(breeze, BreezeUtil.randomPointBehindTarget(target, breeze.getRandom()));
				if (pos == null) {
					return false;
				} else {
					BlockState state = level.getBlockState(pos.below());
					if (breeze.getType().isBlockDangerous(state)) {
						return false;
					} else if (!BreezeUtil.hasLineOfSight(breeze, pos.getCenter()) && !BreezeUtil.hasLineOfSight(breeze, pos.above(4).getCenter())) {
						return false;
					} else {
						breeze.getBrain().setMemory(ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(), pos);
						return true;
					}
				}
			}
		}
	}
	
	@Override
	protected boolean checkExtraStartConditions(ServerLevel level, Breeze breeze) {
		return canRun(level, breeze);
	}
	
	@Override
	protected boolean canStillUse(ServerLevel level, Breeze breeze, long gameTime) {
		return breeze.getPose() != Pose.STANDING && !breeze.getBrain().hasMemoryValue(ModMemoryModuleTypes.BREEZE_JUMP_COOLDOWN.get());
	}
	
	@Override
	protected void start(ServerLevel level, Breeze breeze, long gameTime) {
		if (breeze.getBrain().checkMemory(ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get(), MemoryStatus.VALUE_ABSENT)) {
			breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get(), Unit.INSTANCE, INHALING_DURATION_TICKS);
		}

		breeze.setPose(ModPoses.INHALING.get());
		level.playSound(null, breeze, ModSoundEvents.BREEZE_CHARGE.get(), SoundSource.HOSTILE, 1.0F, 1.0F);
		breeze.getBrain().getMemory(ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get()).ifPresent(blockPos -> breeze.lookAt(EntityAnchorArgument.Anchor.EYES, blockPos.getCenter()));
	}
	
	@Override
	protected void tick(ServerLevel level, Breeze breeze, long gameTime) {
		boolean inWater = breeze.isInWater();
		if (!inWater && breeze.getBrain().checkMemory(ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get(), MemoryStatus.VALUE_PRESENT)) {
			breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get());
		}

		if (isFinishedInhaling(breeze)) {
			Vec3 velocityVector = breeze.getBrain()
				.getMemory(ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get())
				.flatMap(blockPos -> calculateOptimalJumpVector(breeze, breeze.getRandom(), Vec3.atBottomCenterOf(blockPos)))
				.orElse(null);
			if (velocityVector == null) {
				breeze.setPose(Pose.STANDING);
				return;
			}

			if (inWater) {
				breeze.getBrain().setMemory(ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get(), Unit.INSTANCE);
			}

			breeze.playSound(ModSoundEvents.BREEZE_JUMP.get(), 1.0F, 1.0F);
			breeze.setPose(Pose.LONG_JUMPING);
			breeze.setYRot(breeze.yBodyRot);
			breeze.setDiscardFriction(true);
			breeze.setDeltaMovement(velocityVector);
		} else if (isFinishedJumping(breeze)) {
			breeze.playSound(ModSoundEvents.BREEZE_LAND.get(), 1.0F, 1.0F);
			breeze.setPose(Pose.STANDING);
			breeze.setDiscardFriction(false);
			boolean wasHurt = breeze.getBrain().hasMemoryValue(MemoryModuleType.HURT_BY);
			breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_JUMP_COOLDOWN.get(), Unit.INSTANCE, wasHurt ? 2L : 10L);
			breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT.get(), Unit.INSTANCE, 100L);
		}
	}
	
	@Override
	protected void stop(ServerLevel level, Breeze breeze, long gameTime) {
		if (breeze.getPose() == Pose.LONG_JUMPING || breeze.getPose() == ModPoses.INHALING.get()) {
			breeze.setPose(Pose.STANDING);
		}

		breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get());
		breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get());
		breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get());
	}
	
	private static boolean isFinishedInhaling(Breeze breeze) {
		return breeze.getBrain().getMemory(ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get()).isEmpty() && breeze.getPose() == ModPoses.INHALING.get();
	}

	private static boolean isFinishedJumping(Breeze breeze) {
		boolean isJumping = breeze.getPose() == Pose.LONG_JUMPING;
		boolean landedOnGround = breeze.onGround();
		boolean landedInWater = breeze.isInWater() && breeze.getBrain().checkMemory(ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get(), MemoryStatus.VALUE_ABSENT);
		return isJumping && (landedOnGround || landedInWater);
	}

	@Nullable
	private static BlockPos snapToSurface(LivingEntity entity, Vec3 target) {
		ClipContext collisionBelow = new ClipContext(target, target.relative(Direction.DOWN, 10.0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity);
		HitResult surfaceBelow = entity.level().clip(collisionBelow);
		if (surfaceBelow.getType() == HitResult.Type.BLOCK) {
			return BlockPos.containing(surfaceBelow.getLocation()).above();
		} else {
			ClipContext collisionAbove = new ClipContext(target, target.relative(Direction.UP, 10.0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity);
			HitResult surfaceAbove = entity.level().clip(collisionAbove);
			return surfaceAbove.getType() == HitResult.Type.BLOCK ? BlockPos.containing(surfaceAbove.getLocation()).above() : null;
		}
	}

	private static boolean outOfAggroRange(Breeze breeze, LivingEntity target) {
		return !target.closerThan(breeze, 24.0);
	}

	private static boolean tooCloseForJump(Breeze breeze, LivingEntity target) {
		return target.distanceTo(breeze) - 4.0F <= 0.0F;
	}

	private static boolean canJumpFromCurrentPosition(ServerLevel level, Breeze breeze) {
		BlockPos currentPos = breeze.blockPosition();
		if (level.getBlockState(currentPos).is(Blocks.HONEY_BLOCK)) {
			return false;
		} else {
			for (int i = 1; i <= 4; i++) {
				BlockPos offsetPos = currentPos.relative(Direction.UP, i);
				if (!level.getBlockState(offsetPos).isAir() && !level.getFluidState(offsetPos).is(FluidTags.WATER)) {
					return false;
				}
			}
	
			return true;
		}
	}

	private static Optional<Vec3> calculateOptimalJumpVector(Breeze breeze, RandomSource random, Vec3 target) {
		for (int angle : Util.shuffledCopy(ALLOWED_ANGLES, random)) {
			Optional<Vec3> velocityVector = LongJumpUtil.calculateJumpVectorForAngle(breeze, target, 1.4F, angle, false);
			if (velocityVector.isPresent()) {
				if (breeze.hasEffect(MobEffects.JUMP)) {
					double jumpEffectAmplifier = velocityVector.get().normalize().y * breeze.getJumpBoostPower();
					return velocityVector.map(vector -> vector.add(0.0, jumpEffectAmplifier, 0.0));
				}
				
				return velocityVector;
			}
		}

		return Optional.empty();
	}
}
