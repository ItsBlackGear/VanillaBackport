package com.blackgear.vanillabackport.core;

import com.blackgear.platform.core.Environment;
import com.blackgear.platform.core.ModInstance;
import com.blackgear.platform.core.events.ServerLifecycleEvents;
import com.blackgear.platform.core.util.config.ConfigLoader;
import com.blackgear.platform.core.util.config.ModConfig;
import com.blackgear.vanillabackport.client.ClientConfig;
import com.blackgear.vanillabackport.client.ClientSetup;
import com.blackgear.vanillabackport.client.registries.ModCreativeTabs;
import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.client.registries.ModSoundTypes;
import com.blackgear.vanillabackport.common.CommonConfig;
import com.blackgear.vanillabackport.common.CommonSetup;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnConditions;
import com.blackgear.vanillabackport.common.api.modules.waypoints.ServerWaypointManager;
import com.blackgear.vanillabackport.common.integrations.compat.everycompat.EveryCompatHandler;
import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias.PoolAliasBindings;
import com.blackgear.vanillabackport.common.registries.*;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.blocks.ModPoiTypes;
import com.blackgear.vanillabackport.common.registries.entities.*;
import com.blackgear.vanillabackport.common.registries.entities.ModAttributes;
import com.blackgear.vanillabackport.common.registries.items.ModEnchantments;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.common.registries.items.ModPaintingVariants;
import com.blackgear.vanillabackport.common.registries.items.ModPotions;
import com.blackgear.vanillabackport.common.registries.loot.ModLootItemFunctions;
import com.blackgear.vanillabackport.common.registries.loot.ModLootPoolEntries;
import com.blackgear.vanillabackport.common.registries.worldgen.*;
import com.blackgear.vanillabackport.common.registries.worldgen.structure.ModStructureTypes;
import com.blackgear.vanillabackport.common.registries.worldgen.surface.ModMaterialConditions;
import com.blackgear.vanillabackport.common.registries.worldgen.surface.ModMaterialRules;
import com.blackgear.vanillabackport.common.registries.worldgen.ModRuleTestTypes;
import com.blackgear.vanillabackport.common.registries.worldgen.tree.ModFoliagePlacers;
import com.blackgear.vanillabackport.common.registries.worldgen.tree.ModTreeDecorators;
import com.blackgear.vanillabackport.common.registries.worldgen.tree.ModTrunkPlacers;
import com.blackgear.vanillabackport.core.data.tags.*;
import com.blackgear.vanillabackport.core.network.NetworkHandler;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

public final class VanillaBackport {
    public static final String MOD_ID = "vanillabackport";
    public static final Logger LOGGER = LogUtils.getLogger();
    
    /**
     * [WARNING] for registering custom features, ALWAYS use your own ID instead.
     * <br><p>
     * This mod attempts to make responsible use of the vanilla namespace, but it's highly encouraged to avoid this.
     */
    public static final String NAMESPACE = "minecraft";
    
    public static final ClientConfig CLIENT_CONFIG = Environment.registerConfig(MOD_ID, ModConfig.Type.CLIENT, ClientConfig::new);
    public static final CommonConfig COMMON_CONFIG = Environment.registerConfig(MOD_ID, ModConfig.Type.COMMON, CommonConfig::new);
    
    public static final ModInstance INSTANCE = ModInstance.create(MOD_ID)
        .client(ClientSetup::setup)
        .postClient(ClientSetup::asyncSetup)
        .common(CommonSetup::setup)
        .postCommon(CommonSetup::asyncSetup)
        .build();

    public static void bootstrap() {
        INSTANCE.bootstrap();
        ConfigLoader.bootstrap();

        ModCriteriaTriggers.bootstrap();

        ModBlockTags.TAGS.register();
        ModItemTags.TAGS.register();
        ModBiomeTags.TAGS.register();
        ModBiomeTags.CONVENTIONAL.register();
        ModEntityTypeTags.TAGS.register();
        ModDamageTypeTags.TAGS.register();

        ModValueProviders.REGISTRIES.register();
        ModMaterialRules.REGISTRIES.registrar();
        ModMaterialConditions.REGISTRIES.registrar();
        ModArgumentTypes.REGISTRIES.register();
        
        ModEnchantments.REGISTRIES.register();
        ModAttributes.REGISTRIES.registrar();
        ModMobEffects.REGISTRIES.registrar();
        ModParticles.REGISTRIES.register();
        ModPotions.REGISTRIES.register();

        ModBlocks.REGISTRIES.register();
        ModItems.REGISTRIES.register();
        ModBlockEntities.REGISTRIES.register();
        
        ModPoiTypes.REGISTRIES.register();
        
        ModEntityTypes.REGISTRIES.register();
        ModMemoryModuleTypes.REGISTRIES.register();
        ModSensorTypes.REGISTRIES.register();
        
        ModSoundEvents.REGISTRIES.register();
        ModSoundTypes.REGISTRIES.register();

        ModRecipeSerializers.SERIALIZERS.register();
        ModCreativeTabs.TABS.register();
        ModPaintingVariants.REGISTRIES.register();
        SpawnConditions.REGISTRIES.registrar();

        ModFeatures.REGISTRIES.register();
        ModTreeDecorators.REGISTRIES.register();
        ModTrunkPlacers.REGISTRIES.register();
        ModFoliagePlacers.REGISTRIES.register();
        ModRuleTestTypes.REGISTRY.register();
        
        ModMenuTypes.REGISTRIES.register();
        ModBoatTypes.bootstrap();
        
        ModLootPoolEntries.REGISTRIES.register();
        ModLootItemFunctions.REGISTRIES.register();
        
        ModEntityDataSerializers.SERIALIZERS.register();
        ModSyncedEntityData.init();
        
        ModStructureTypes.REGISTRIES.register();
        PoolAliasBindings.REGISTRIES.register();
        
        ModGameRules.bootstrap();
        NetworkHandler.bootstrap();
        
        if (ModChecker.EVERY_COMPAT) EveryCompatHandler.bootstrap();
        ServerWaypointManager.bootstrap();
        ServerLifecycleEvents.STOPPING.register(server -> ServerWaypointManager.clearAll());
    }

    public static ResourceLocation resource(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}