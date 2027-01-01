package com.blackgear.vanillabackport.common;

import com.blackgear.platform.common.data.LootModifier;
import com.blackgear.platform.common.events.CommandRegistrar;
import com.blackgear.platform.common.integration.BlockIntegration;
import com.blackgear.platform.common.integration.MobIntegration;
import com.blackgear.platform.common.integration.TradeIntegration;
import com.blackgear.platform.common.v2.recipe.DynamicRecipeManager;
import com.blackgear.platform.common.worldgen.modifier.BiomeManager;
import com.blackgear.platform.common.worldgen.placement.BiomePlacement;
import com.blackgear.platform.core.ParallelDispatch;
import com.blackgear.platform.core.events.ResourceReloadManager;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.SpawnEquipmentRegistry;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.tiny_takeover.DynamicEntityDimensions;
import com.blackgear.vanillabackport.common.commands.WaypointCommand;
import com.blackgear.vanillabackport.common.integrations.LootIntegrations;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariants;
import com.blackgear.vanillabackport.common.integrations.BlockIntegrations;
import com.blackgear.vanillabackport.common.integrations.MobIntegrations;
import com.blackgear.vanillabackport.common.integrations.TradeIntegrations;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerConfig;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerConfigs;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.frog.FrogDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.frog.FrogDataVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilusVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilusVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.sulfur_cube.SulfurCubeArchetype;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.sulfur_cube.SulfurCubeArchetypes;
import com.blackgear.vanillabackport.common.level.recipes.VanillaDynamicRecipes;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import com.blackgear.vanillabackport.common.integrations.worldgen.BiomeGeneration;
import com.blackgear.vanillabackport.common.integrations.worldgen.WorldGeneration;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Parrot;

public class CommonSetup {
    public static void setup() {
        ResourceReloadManager.registerServer(event -> {
            event.register(VanillaBackport.resource("wolf_sound_variant"), WolfSoundVariants.REGISTRIES, WolfSoundVariant.CODEC);
            event.register(VanillaBackport.resource("trial_spawner"), TrialSpawnerConfigs.REGISTRIES, TrialSpawnerConfig.CODEC);
            event.register(VanillaBackport.resource("cow_variant"), CowVariants.REGISTRIES, CowVariant.CODEC);
            event.register(VanillaBackport.resource("chicken_variant"), ChickenVariants.REGISTRIES, ChickenVariant.CODEC);
            event.register(VanillaBackport.resource("pig_variant"), PigVariants.REGISTRIES, PigVariant.CODEC);
            event.register(VanillaBackport.resource("wolf_variant"), WolfVariants.REGISTRIES, WolfVariant.CODEC);
            event.register(VanillaBackport.resource("frog_variant"), FrogDataVariants.REGISTRIES, FrogDataVariant.CODEC);
            event.register(VanillaBackport.resource("cat_variant"), CatDataVariants.REGISTRIES, CatDataVariant.CODEC);
            event.register(VanillaBackport.resource("zombie_nautilus_variant"), ZombieNautilusVariants.REGISTRIES, ZombieNautilusVariant.CODEC);
            event.register(VanillaBackport.resource("sulfur_cube_archetype"), SulfurCubeArchetypes.REGISTRIES, SulfurCubeArchetype.CODEC);
            event.register(VanillaBackport.resource("chicken_sound_variant"), ChickenSoundVariants.REGISTRIES, ChickenSoundVariant.CODEC);
            event.register(VanillaBackport.resource("cow_sound_variant"), CowSoundVariants.REGISTRIES, CowSoundVariant.CODEC);
            event.register(VanillaBackport.resource("pig_sound_variant"), PigSoundVariants.REGISTRIES, PigSoundVariant.CODEC);
            event.register(VanillaBackport.resource("cat_sound_variant"), CatSoundVariants.REGISTRIES, CatSoundVariant.CODEC);
        });
        
        MobIntegration.registerIntegrations(MobIntegrations::bootstrap);
        CommandRegistrar.EVENT.register((dispatcher, context, selection) -> WaypointCommand.register(dispatcher, context));
    }

    public static void asyncSetup(ParallelDispatch dispatch) {
        dispatch.enqueueWork(() -> {
            BiomeManager.add(WorldGeneration::bootstrap);
            BiomePlacement.registerBiomePlacements(BiomeGeneration::bootstrap);
            BlockIntegration.registerIntegrations(BlockIntegrations::bootstrap);
            TradeIntegration.registerVillagerTrades(TradeIntegrations::bootstrap);
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.BOGGED.get(), ModSoundEvents.PARROT_IMITATE_BOGGED.get());
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.BREEZE.get(), ModSoundEvents.PARROT_IMITATE_BREEZE.get());
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.CREAKING.get(), ModSoundEvents.PARROT_IMITATE_CREAKING.get());
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.PARCHED.get(), ModSoundEvents.PARROT_IMITATE_PARCHED.get());
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.CAMEL_HUSK.get(), ModSoundEvents.PARROT_IMITATE_CAMEL_HUSK.get());
            Parrot.MOB_SOUND_MAP.put(ModEntityTypes.ZOMBIE_NAUTILUS.get(), ModSoundEvents.PARROT_IMITATE_ZOMBIE_NAUTILUS.get());
            
            DynamicRecipeManager.register(new VanillaDynamicRecipes(), VanillaBackport.MOD_ID);
            
            if (VanillaBackport.COMMON_CONFIG.hasCopperToolSet.get()) {
                SpawnEquipmentRegistry.register(EquipmentSlot.HEAD, 1, 0.4F, ModItems.COPPER_HELMET);
                SpawnEquipmentRegistry.register(EquipmentSlot.CHEST, 1, 0.4F, ModItems.COPPER_CHESTPLATE);
                SpawnEquipmentRegistry.register(EquipmentSlot.LEGS, 1, 0.4F, ModItems.COPPER_LEGGINGS);
                SpawnEquipmentRegistry.register(EquipmentSlot.FEET, 1, 0.4F, ModItems.COPPER_BOOTS);
            }
            
            DynamicEntityDimensions.bootstrap();
        });

        LootModifier.modify(LootIntegrations.INSTANCE);
    }
}