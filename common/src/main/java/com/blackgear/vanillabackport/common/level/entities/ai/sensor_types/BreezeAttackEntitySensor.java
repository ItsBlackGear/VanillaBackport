package com.blackgear.vanillabackport.common.level.entities.ai.sensor_types;

import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.NearestLivingEntitySensor;
import net.minecraft.world.entity.ai.sensing.Sensor;

public class BreezeAttackEntitySensor extends NearestLivingEntitySensor<Breeze> {
	@Override
	public Set<MemoryModuleType<?>> requires() {
		return ImmutableSet.copyOf(Iterables.concat(super.requires(), List.of(MemoryModuleType.NEAREST_ATTACKABLE)));
	}

	@Override
	protected void doTick(ServerLevel level, Breeze breeze) {
		super.doTick(level, breeze);
		breeze.getBrain()
			.getMemory(MemoryModuleType.NEAREST_LIVING_ENTITIES)
			.stream()
			.flatMap(Collection::stream)
			.filter(EntitySelector.NO_CREATIVE_OR_SPECTATOR)
			.filter(target -> Sensor.isEntityAttackable(breeze, target))
			.findFirst()
			.ifPresentOrElse(
				target -> breeze.getBrain().setMemory(MemoryModuleType.NEAREST_ATTACKABLE, target),
				() -> breeze.getBrain().eraseMemory(MemoryModuleType.NEAREST_ATTACKABLE)
			);
	}

	@Override
	protected int radiusXZ() {
		return 24;
	}

	@Override
	protected int radiusY() {
		return 24;
	}
}
