package com.blackgear.vanillabackport.common.integrations;

import com.blackgear.platform.common.integration.MobIntegration.Event;
import com.blackgear.platform.common.integration.v2.spawn_placement.SpawnPlacementStrategy;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.age.AgeLockable;
import com.blackgear.vanillabackport.common.integrations.interactions.GhastHarnessInteraction;
import com.blackgear.vanillabackport.common.integrations.interactions.LeashInteraction;
import com.blackgear.vanillabackport.common.level.entities.ai.goal.OfferCopperGolemFlowerGoal;
import com.blackgear.vanillabackport.common.level.entities.ai.goal.SpearUseGoal;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.golem.copper_golem.CopperGolem;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.AbstractNautilus;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilus;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.creaking.Creaking;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.skeleton.Parched;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.sulfur_cube.SulfurCube;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.zombie.Frostbite;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import com.blackgear.vanillabackport.core.data.tags.ModEntityTypeTags;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.levelgen.Heightmap;

public class MobIntegrations {
    private static void registerInteractions(Event event) {
        event.registerMobInteraction(new GhastHarnessInteraction());
        event.registerMobInteraction(new LeashInteraction());
        event.registerMobInteraction((player, entity, hand) -> {
            if (entity instanceof Mob mob && mob instanceof AgeLockable lockable) {
                ItemStack stack = player.getItemInHand(hand);
                if (stack.is(ModBlocks.GOLDEN_DANDELION.get().asItem()) && mob.isBaby() && lockable.vb$getAgeLockParticleTimer() == 0 && !mob.getType().is(ModEntityTypeTags.CANNOT_BE_AGE_LOCKED)) {
                    lockable.vb$setAgeLockedData();
                    stack.consume(1, player);
                    boolean isAgeLocked = lockable.vb$isAgeLocked();
                    if (isAgeLocked) {
                        mob.setPersistenceRequired();
                    }
                    
                    if (!mob.isSilent()) {
                        mob.level().playSound(null, mob.blockPosition(), isAgeLocked ? ModSoundEvents.GOLDEN_DANDELION_USE.get() : ModSoundEvents.GOLDEN_DANDELION_UNUSE.get(), SoundSource.PLAYERS);
                    }
                    
                    return InteractionResult.SUCCESS;
                }
            }
            
            return InteractionResult.PASS;
        });
    }
    
    private static void registerPlacements(Event event) {
        event.registerPlacement(ModEntityTypes.CREAKING, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkMonsterSpawnRules);
        event.registerPlacement(() -> EntityType.CAMEL, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkCamelSpawnRules, SpawnPlacementStrategy.OR);
        event.registerPlacement(ModEntityTypes.SULFUR_CUBE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SulfurCube::checkSulfurCubeSpawnRules);
        event.registerPlacement(ModEntityTypes.PARCHED, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkSurfaceMonstersSpawnRules);
        event.registerPlacement(ModEntityTypes.CAMEL_HUSK, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkSurfaceMonstersSpawnRules);
        event.registerPlacement(ModEntityTypes.NAUTILUS, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractNautilus::checkNautilusSpawnRules);
        event.registerPlacement(() -> EntityType.ZOMBIE_HORSE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkMonsterSpawnRules, SpawnPlacementStrategy.REPLACE);
        event.registerPlacement(ModEntityTypes.FROSTBITE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MobSpawns::checkColdVariantSpawnRules);
    }
    
    private static void registerAttributes(Event event) {
        event.registerAttributes(ModEntityTypes.CREAKING, Creaking::createAttributes);
        event.registerAttributes(ModEntityTypes.HAPPY_GHAST, HappyGhast::createAttributes);
        event.registerAttributes(ModEntityTypes.SULFUR_CUBE, SulfurCube::createSulfurCubeAttributes);
        event.registerAttributes(ModEntityTypes.COPPER_GOLEM, CopperGolem::createAttributes);
        event.registerAttributes(ModEntityTypes.PARCHED, Parched::createAttributes);
        event.registerAttributes(ModEntityTypes.CAMEL_HUSK, Camel::createAttributes);
        event.registerAttributes(ModEntityTypes.NAUTILUS, AbstractNautilus::createAttributes);
        event.registerAttributes(ModEntityTypes.ZOMBIE_NAUTILUS, ZombieNautilus::createAttributes);
        event.registerAttributes(ModEntityTypes.FROSTBITE, Frostbite::createAttributes);
    }
    
    private static void registerGoals(Event event) {
        event.registerGoal(EntityType.VINDICATOR, 1, mob -> new AvoidEntityGoal<>((PathfinderMob) mob, Creaking.class, 8.0F, 0.6, 1.2));
        event.registerGoal(EntityType.PILLAGER, 1, mob -> new AvoidEntityGoal<>((PathfinderMob) mob, Creaking.class, 8.0F, 0.6, 1.2));
        event.registerGoal(EntityType.ILLUSIONER, 3, mob -> new AvoidEntityGoal<>((PathfinderMob) mob, Creaking.class, 8.0F, 0.6, 1.2));
        event.registerGoal(EntityType.EVOKER, 3, mob -> new AvoidEntityGoal<>((PathfinderMob) mob, Creaking.class, 8.0F, 0.6, 1.2));
        
        event.registerGoal(EntityType.IRON_GOLEM, 5, mob -> new OfferCopperGolemFlowerGoal((IronGolem) mob));
        
        event.registerGoal(mob -> mob instanceof Zombie, 2, mob -> new SpearUseGoal<>((Monster) mob, 1.0, 1.0, 10.0F, 2.0F));
        event.registerGoal(mob -> mob instanceof ZombifiedPiglin, 1, mob -> new SpearUseGoal<>((Monster) mob, 1.0, 1.0, 10.0F, 2.0F));
        
        event.registerGoal(mob -> mob instanceof ZombieHorse, 0, FloatGoal::new);
        event.registerGoal(mob -> mob instanceof ZombieHorse, 3, mob -> new TemptGoal((PathfinderMob) mob, 1.25, Ingredient.of(ModItemTags.ZOMBIE_HORSE_FOOD), false));
    }
    
    public static void bootstrap(Event event) {
        registerInteractions(event);
        registerPlacements(event);
        registerAttributes(event);
        registerGoals(event);
    }
}