package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.pose.ModPoses;
import com.blackgear.vanillabackport.common.level.entities.projectile.wind_charge.BreezeWindCharge;
import com.blackgear.vanillabackport.common.registries.entities.ModMemoryModuleTypes;
import com.google.common.collect.ImmutableMap;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;

public class Shoot extends Behavior<Breeze> {
	private static final int SHOOT_INITIAL_DELAY_TICKS = Math.round(15.0F);
	private static final int SHOOT_RECOVER_DELAY_TICKS = Math.round(4.0F);
	private static final int SHOOT_COOLDOWN_TICKS = Math.round(10.0F);

	public Shoot() {
		super(ImmutableMap.of(
				MemoryModuleType.ATTACK_TARGET, MemoryStatus.VALUE_PRESENT,
				ModMemoryModuleTypes.BREEZE_SHOOT_COOLDOWN.get(), MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_SHOOT_CHARGING.get(), MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_SHOOT_RECOVERING.get(), MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_SHOOT.get(), MemoryStatus.VALUE_PRESENT,
				MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT,
				ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(), MemoryStatus.VALUE_ABSENT
			),
			SHOOT_INITIAL_DELAY_TICKS + 1 + SHOOT_RECOVER_DELAY_TICKS
		);
	}

	@Override
	protected boolean checkExtraStartConditions(ServerLevel level, Breeze breeze) {
		return breeze.getPose() == Pose.STANDING && breeze.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).map(livingEntity -> isTargetWithinRange(breeze, livingEntity)).map(withinRange -> {
            if (!withinRange) {
                breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_SHOOT.get());
            }
            
            return withinRange;
        }).orElse(false);
	}
	
	@Override
	protected boolean canStillUse(ServerLevel level, Breeze breeze, long gameTime) {
		return breeze.getBrain().hasMemoryValue(MemoryModuleType.ATTACK_TARGET) && breeze.getBrain().hasMemoryValue(ModMemoryModuleTypes.BREEZE_SHOOT.get());
	}
	
	@Override
	protected void start(ServerLevel level, Breeze breeze, long gameTime) {
		breeze.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).ifPresent(target -> breeze.setPose(ModPoses.SHOOTING.get()));
		breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT_CHARGING.get(), Unit.INSTANCE, SHOOT_INITIAL_DELAY_TICKS);
		breeze.playSound(ModSoundEvents.BREEZE_INHALE.get(), 1.0F, 1.0F);
	}
	
	@Override
	protected void stop(ServerLevel level, Breeze breeze, long gameTime) {
		if (breeze.getPose() == ModPoses.SHOOTING.get()) {
			breeze.setPose(Pose.STANDING);
		}

		breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT_COOLDOWN.get(), Unit.INSTANCE, SHOOT_COOLDOWN_TICKS);
		breeze.getBrain().eraseMemory(ModMemoryModuleTypes.BREEZE_SHOOT.get());
	}
	
	@Override
	protected void tick(ServerLevel level, Breeze breeze, long gameTime) {
		Brain<Breeze> brain = breeze.getBrain();
		LivingEntity target = brain.getMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
		if (target != null) {
			breeze.lookAt(EntityAnchorArgument.Anchor.EYES, target.position());
			if (brain.getMemory(ModMemoryModuleTypes.BREEZE_SHOOT_CHARGING.get()).isEmpty() && !brain.getMemory(ModMemoryModuleTypes.BREEZE_SHOOT_RECOVERING.get()).isPresent()) {
				brain.setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT_RECOVERING.get(), Unit.INSTANCE, SHOOT_RECOVER_DELAY_TICKS);
				double x = target.getX() - breeze.getX();
				double y = target.getY(target.isPassenger() ? 0.8 : 0.3) - breeze.getFiringYPosition();
				double z = target.getZ() - breeze.getZ();
				BreezeWindCharge charge = new BreezeWindCharge(breeze, level);
				breeze.playSound(ModSoundEvents.BREEZE_SHOOT.get(), 1.5F, 1.0F);
				charge.shoot(x, y, z, 0.7F, 5 - level.getDifficulty().getId() * 4);
				level.addFreshEntity(charge);
			}
		}
	}

	private static boolean isTargetWithinRange(Breeze breeze, LivingEntity target) {
		double distanceSqrt = breeze.position().distanceToSqr(target.position());
		return distanceSqrt < 256.0;
	}
}
