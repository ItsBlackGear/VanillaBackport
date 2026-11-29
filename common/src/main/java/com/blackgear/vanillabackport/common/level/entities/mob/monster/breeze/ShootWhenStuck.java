package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import java.util.Map;

import com.blackgear.vanillabackport.common.registries.entities.ModMemoryModuleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;

public class ShootWhenStuck extends Behavior<Breeze> {
	public ShootWhenStuck() {
		super(Map.of(
			MemoryModuleType.ATTACK_TARGET, MemoryStatus.VALUE_PRESENT,
			ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get(), MemoryStatus.VALUE_ABSENT,
			ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(), MemoryStatus.VALUE_ABSENT,
			MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT,
			ModMemoryModuleTypes.BREEZE_SHOOT.get(), MemoryStatus.VALUE_ABSENT
		));
	}

	@Override
	protected boolean checkExtraStartConditions(ServerLevel level, Breeze breeze) {
		return breeze.isPassenger() || breeze.isInWater() || breeze.getEffect(MobEffects.LEVITATION) != null;
	}
	
	@Override
	protected void start(ServerLevel level, Breeze breeze, long gameTime) {
		breeze.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT.get(), Unit.INSTANCE, 60L);
	}
}
