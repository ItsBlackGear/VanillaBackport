package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.pose.ModPoses;
import com.blackgear.vanillabackport.common.registries.entities.ModMemoryModuleTypes;
import com.blackgear.vanillabackport.common.registries.entities.ModSensorTypes;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.*;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.schedule.Activity;

import java.util.List;
import java.util.Set;

public class BreezeAi {
    static final List<SensorType<? extends Sensor<? super Breeze>>> SENSOR_TYPES = ImmutableList.of(
        SensorType.NEAREST_LIVING_ENTITIES,
        SensorType.HURT_BY,
        SensorType.NEAREST_PLAYERS,
        ModSensorTypes.BREEZE_ATTACK_ENTITY_SENSOR.get()
    );
    static final List<MemoryModuleType<?>> MEMORY_TYPES = ImmutableList.of(
        MemoryModuleType.LOOK_TARGET,
        MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES,
        MemoryModuleType.NEAREST_ATTACKABLE,
        MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE,
        MemoryModuleType.ATTACK_TARGET,
        MemoryModuleType.WALK_TARGET,
        ModMemoryModuleTypes.BREEZE_JUMP_COOLDOWN.get(),
        ModMemoryModuleTypes.BREEZE_JUMP_INHALING.get(),
        ModMemoryModuleTypes.BREEZE_SHOOT.get(),
        ModMemoryModuleTypes.BREEZE_SHOOT_CHARGING.get(),
        ModMemoryModuleTypes.BREEZE_SHOOT_RECOVERING.get(),
        ModMemoryModuleTypes.BREEZE_SHOOT_COOLDOWN.get(),
        ModMemoryModuleTypes.BREEZE_JUMP_TARGET.get(),
        ModMemoryModuleTypes.BREEZE_LEAVING_WATER.get(),
        MemoryModuleType.HURT_BY,
        MemoryModuleType.HURT_BY_ENTITY,
        MemoryModuleType.PATH
    );
    
    protected static Brain<?> makeBrain(Breeze breeze, Brain<Breeze> brain) {
        initCoreActivity(brain);
        initIdleActivity(brain);
        initFightActivity(breeze, brain);
        brain.setCoreActivities(Set.of(Activity.CORE));
        brain.setDefaultActivity(Activity.FIGHT);
        brain.useDefaultActivity();
        return brain;
    }
    
    private static void initCoreActivity(Brain<Breeze> brain) {
        brain.addActivity(Activity.CORE, 0, ImmutableList.of(new Swim(0.8F), new LookAtTargetSink(45, 90)));
    }
    
    private static void initIdleActivity(Brain<Breeze> brain) {
        brain.addActivity(
            Activity.IDLE,
            ImmutableList.of(
                Pair.of(0, StartAttacking.create(breeze -> breeze.getBrain().getMemory(MemoryModuleType.NEAREST_ATTACKABLE))),
                Pair.of(1, StartAttacking.create(Breeze::getHurtBy)),
                Pair.of(2, new SlideToTargetSink(20, 40)),
                Pair.of(3, new RunOne<>(ImmutableList.of(Pair.of(new DoNothing(20, 100), 1), Pair.of(RandomStroll.stroll(0.6F), 2))))
            )
        );
    }
    
    private static void initFightActivity(Breeze breeze, Brain<Breeze> brain) {
        brain.addActivityWithConditions(
            Activity.FIGHT,
            ImmutableList.of(
                Pair.of(0, StopAttackingIfTargetInvalid.create(target -> !Sensor.isEntityAttackable(breeze, target))),
                Pair.of(1, new Shoot()),
                Pair.of(2, new LongJump()),
                Pair.of(3, new ShootWhenStuck()),
                Pair.of(4, new Slide())
            ),
            ImmutableSet.of(Pair.of(MemoryModuleType.ATTACK_TARGET, MemoryStatus.VALUE_PRESENT), Pair.of(MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT))
        );
    }
    
    static void updateActivity(Breeze breeze) {
        breeze.getBrain().setActiveActivityToFirstValid(ImmutableList.of(Activity.FIGHT, Activity.IDLE));
    }
    
    public static class SlideToTargetSink extends MoveToTargetSink {
        public SlideToTargetSink(int minDuration, int maxDuration) {
            super(minDuration, maxDuration);
        }
        
        @Override
        protected void start(ServerLevel level, Mob entity, long gameTime) {
            super.start(level, entity, gameTime);
            entity.playSound(ModSoundEvents.BREEZE_SLIDE.get());
            entity.setPose(ModPoses.SLIDING.get());
        }
        
        @Override
        protected void stop(ServerLevel level, Mob entity, long gameTime) {
            super.stop(level, entity, gameTime);
            entity.setPose(Pose.STANDING);
            if (entity.getBrain().hasMemoryValue(MemoryModuleType.ATTACK_TARGET)) {
                entity.getBrain().setMemoryWithExpiry(ModMemoryModuleTypes.BREEZE_SHOOT.get(), Unit.INSTANCE, 60L);
            }
        }
    }
}