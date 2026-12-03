package com.blackgear.vanillabackport.client.registries;

import com.blackgear.platform.core.helper.SoundRegistry;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public class ModSoundTypes {
    public static final SoundRegistry REGISTRIES = SoundRegistry.create(VanillaBackport.NAMESPACE);
    
    
    // Tricky Trials
    
    public static final SoundType COPPER_BULB = REGISTRIES.soundType(
        ModSoundEvents.COPPER_BULB_BREAK,
        ModSoundEvents.COPPER_BULB_STEP,
        ModSoundEvents.COPPER_BULB_PLACE,
        ModSoundEvents.COPPER_BULB_HIT,
        ModSoundEvents.COPPER_BULB_FALL
    );
    public static final SoundType COPPER_GRATE = REGISTRIES.soundType(
        ModSoundEvents.COPPER_GRATE_BREAK,
        ModSoundEvents.COPPER_GRATE_STEP,
        ModSoundEvents.COPPER_GRATE_PLACE,
        ModSoundEvents.COPPER_GRATE_HIT,
        ModSoundEvents.COPPER_GRATE_FALL
    );
    public static final SoundType HEAVY_CORE = REGISTRIES.soundType(
        ModSoundEvents.HEAVY_CORE_BREAK,
        ModSoundEvents.HEAVY_CORE_STEP,
        ModSoundEvents.HEAVY_CORE_PLACE,
        ModSoundEvents.HEAVY_CORE_HIT,
        ModSoundEvents.HEAVY_CORE_FALL
    );
    public static final SoundType POLISHED_TUFF = REGISTRIES.soundType(
        ModSoundEvents.POLISHED_TUFF_BREAK,
        ModSoundEvents.POLISHED_TUFF_STEP,
        ModSoundEvents.POLISHED_TUFF_PLACE,
        ModSoundEvents.POLISHED_TUFF_HIT,
        ModSoundEvents.POLISHED_TUFF_FALL
    );
    public static final SoundType TRIAL_SPAWNER = REGISTRIES.soundType(
        ModSoundEvents.TRIAL_SPAWNER_BREAK,
        ModSoundEvents.TRIAL_SPAWNER_STEP,
        ModSoundEvents.TRIAL_SPAWNER_PLACE,
        ModSoundEvents.TRIAL_SPAWNER_HIT,
        ModSoundEvents.TRIAL_SPAWNER_FALL
    );
    public static final SoundType TUFF_BRICKS = REGISTRIES.soundType(
        ModSoundEvents.TUFF_BRICKS_BREAK,
        ModSoundEvents.TUFF_BRICKS_STEP,
        ModSoundEvents.TUFF_BRICKS_PLACE,
        ModSoundEvents.TUFF_BRICKS_HIT,
        ModSoundEvents.TUFF_BRICKS_FALL
    );
    public static final SoundType VAULT = REGISTRIES.soundType(
        ModSoundEvents.VAULT_BREAK,
        ModSoundEvents.VAULT_STEP,
        ModSoundEvents.VAULT_PLACE,
        ModSoundEvents.VAULT_HIT,
        ModSoundEvents.VAULT_FALL
    );
    
    
    // The Garden Awakens
    
    public static final SoundType CREAKING_HEART = REGISTRIES.soundType(
        ModSoundEvents.CREAKING_HEART_BREAK,
        ModSoundEvents.CREAKING_HEART_STEP,
        ModSoundEvents.CREAKING_HEART_PLACE,
        ModSoundEvents.CREAKING_HEART_HIT,
        ModSoundEvents.CREAKING_HEART_FALL
    );
    public static final SoundType RESIN = REGISTRIES.soundType(
        ModSoundEvents.RESIN_BREAK,
        ModSoundEvents.RESIN_STEP,
        ModSoundEvents.RESIN_PLACE,
        () -> SoundEvents.EMPTY,
        ModSoundEvents.RESIN_FALL
    );
    public static final SoundType RESIN_BRICKS = REGISTRIES.soundType(
        ModSoundEvents.RESIN_BRICKS_BREAK,
        ModSoundEvents.RESIN_BRICKS_STEP,
        ModSoundEvents.RESIN_BRICKS_PLACE,
        ModSoundEvents.RESIN_BRICKS_HIT,
        ModSoundEvents.RESIN_BRICKS_FALL
    );
    
    
    // Spring to Life
    
    public static final SoundType CACTUS_FLOWER = REGISTRIES.soundType(
        ModSoundEvents.CACTUS_FLOWER_BREAK,
        () -> SoundEvents.EMPTY,
        ModSoundEvents.CACTUS_FLOWER_PLACE,
        () -> SoundEvents.EMPTY,
        () -> SoundEvents.EMPTY
    );
    public static final SoundType LEAF_LITTER = REGISTRIES.soundType(
        ModSoundEvents.LEAF_LITTER_BREAK,
        ModSoundEvents.LEAF_LITTER_STEP,
        ModSoundEvents.LEAF_LITTER_PLACE,
        ModSoundEvents.LEAF_LITTER_HIT,
        ModSoundEvents.LEAF_LITTER_FALL
    );
    
    
    // Chase the Skies
    
    public static final SoundType DRIED_GHAST = REGISTRIES.soundType(
        ModSoundEvents.DRIED_GHAST_BREAK,
        ModSoundEvents.DRIED_GHAST_STEP,
        () -> SoundEvents.EMPTY,
        () -> SoundEvents.EMPTY,
        ModSoundEvents.DRIED_GHAST_FALL
    );
    
    
    // Copper Age
    
    public static final SoundType COPPER_GOLEM_STATUE = REGISTRIES.soundType(
        ModSoundEvents.COPPER_GOLEM_STATUE_BREAK,
        ModSoundEvents.COPPER_GOLEM_STATUE_STEP,
        ModSoundEvents.COPPER_GOLEM_STATUE_PLACE,
        ModSoundEvents.COPPER_GOLEM_STATUE_HIT,
        ModSoundEvents.COPPER_GOLEM_STATUE_FALL
    );
    public static final SoundType WOODEN_SHELF = REGISTRIES.soundType(
        ModSoundEvents.SHELF_BREAK,
        ModSoundEvents.SHELF_STEP,
        ModSoundEvents.SHELF_PLACE,
        ModSoundEvents.SHELF_HIT,
        ModSoundEvents.SHELF_FALL
    );
    
    
    // Chaos Cubed
    
    public static final SoundType CINNABAR = REGISTRIES.soundType(
        ModSoundEvents.CINNABAR_BREAK,
        ModSoundEvents.CINNABAR_STEP,
        ModSoundEvents.CINNABAR_PLACE,
        ModSoundEvents.CINNABAR_HIT,
        ModSoundEvents.CINNABAR_FALL
    );
    public static final SoundType SULFUR = REGISTRIES.soundType(
        ModSoundEvents.SULFUR_BREAK,
        ModSoundEvents.SULFUR_STEP,
        ModSoundEvents.SULFUR_PLACE,
        ModSoundEvents.SULFUR_HIT,
        ModSoundEvents.SULFUR_FALL
    );
    public static final SoundType SULFUR_SPIKE = REGISTRIES.soundType(
        ModSoundEvents.SULFUR_SPIKE_BREAK,
        ModSoundEvents.SULFUR_SPIKE_STEP,
        ModSoundEvents.SULFUR_SPIKE_PLACE,
        ModSoundEvents.SULFUR_SPIKE_HIT,
        ModSoundEvents.SULFUR_SPIKE_FALL
    );
    public static final SoundType POTENT_SULFUR = REGISTRIES.soundType(
        ModSoundEvents.POTENT_SULFUR_BREAK,
        ModSoundEvents.POTENT_SULFUR_STEP,
        ModSoundEvents.POTENT_SULFUR_PLACE,
        ModSoundEvents.POTENT_SULFUR_HIT,
        ModSoundEvents.POTENT_SULFUR_FALL
    );
    
    
    // Wilderness Bound
    
    public static final SoundType POPLAR_LEAVES = REGISTRIES.soundType(
        ModSoundEvents.POPLAR_LEAVES_BREAK,
        ModSoundEvents.POPLAR_LEAVES_STEP,
        ModSoundEvents.POPLAR_LEAVES_PLACE,
        ModSoundEvents.POPLAR_LEAVES_HIT,
        ModSoundEvents.POPLAR_LEAVES_FALL
    );
    public static final SoundType RED_SHRUB = REGISTRIES.soundType(
        ModSoundEvents.RED_SHRUB_BREAK,
        () -> SoundEvents.EMPTY,
        ModSoundEvents.RED_SHRUB_PLACE,
        () -> SoundEvents.EMPTY,
        () -> SoundEvents.EMPTY
    );
    public static final SoundType SHELF_MUSHROOM = REGISTRIES.soundType(
        ModSoundEvents.SHELF_MUSHROOM_BREAK,
        ModSoundEvents.SHELF_MUSHROOM_STEP,
        ModSoundEvents.SHELF_MUSHROOM_PLACE,
        () -> SoundEvents.EMPTY,
        ModSoundEvents.SHELF_MUSHROOM_FALL
    );
    public static final SoundType STRAW_BED = REGISTRIES.soundType(
        ModSoundEvents.STRAW_BED_BREAK,
        ModSoundEvents.STRAW_BED_STEP,
        ModSoundEvents.STRAW_BED_PLACE,
        ModSoundEvents.STRAW_BED_HIT,
        ModSoundEvents.STRAW_BED_FALL
    );
    
    
    // Deep Freeze
    
    public static final SoundType BLUE_ICE = REGISTRIES.soundType(
        ModSoundEvents.BLUE_ICE_BREAK,
        ModSoundEvents.BLUE_ICE_STEP,
        ModSoundEvents.BLUE_ICE_PLACE,
        ModSoundEvents.BLUE_ICE_HIT,
        ModSoundEvents.BLUE_ICE_FALL
    );
    public static final SoundType BRITTLE_ICE = REGISTRIES.soundType(
        ModSoundEvents.BRITTLE_ICE_BREAK,
        ModSoundEvents.BRITTLE_ICE_STEP,
        ModSoundEvents.BRITTLE_ICE_PLACE,
        ModSoundEvents.BRITTLE_ICE_HIT,
        ModSoundEvents.BRITTLE_ICE_FALL
    );
    public static final SoundType CHISELED_SOULSHALE = REGISTRIES.soundType(
        ModSoundEvents.CHISELED_SOULSHALE_BREAK,
        ModSoundEvents.CHISELED_SOULSHALE_STEP,
        ModSoundEvents.CHISELED_SOULSHALE_PLACE,
        ModSoundEvents.CHISELED_SOULSHALE_HIT,
        ModSoundEvents.CHISELED_SOULSHALE_FALL
    );
    public static final SoundType FROSTED_ICE = REGISTRIES.soundType(
        ModSoundEvents.FROSTED_ICE_BREAK,
        ModSoundEvents.FROSTED_ICE_STEP,
        ModSoundEvents.FROSTED_ICE_PLACE,
        ModSoundEvents.FROSTED_ICE_HIT,
        ModSoundEvents.FROSTED_ICE_FALL
    );
    public static final SoundType ICE = REGISTRIES.soundType(
        ModSoundEvents.ICE_BREAK,
        ModSoundEvents.ICE_STEP,
        ModSoundEvents.ICE_PLACE,
        ModSoundEvents.ICE_HIT,
        ModSoundEvents.ICE_FALL
    );
    public static final SoundType ICE_CRYSTAL = REGISTRIES.soundType(
        ModSoundEvents.ICE_CRYSTAL_BREAK,
        ModSoundEvents.ICE_CRYSTAL_STEP,
        ModSoundEvents.ICE_CRYSTAL_PLACE,
        ModSoundEvents.ICE_CRYSTAL_HIT,
        ModSoundEvents.ICE_CRYSTAL_FALL
    );
    public static final SoundType ICICLE = REGISTRIES.soundType(
        ModSoundEvents.ICICLE_BREAK,
        ModSoundEvents.ICICLE_STEP,
        ModSoundEvents.ICICLE_PLACE,
        ModSoundEvents.ICICLE_HIT,
        ModSoundEvents.ICICLE_FALL
    );
    public static final SoundType PACKED_ICE = REGISTRIES.soundType(
        ModSoundEvents.PACKED_ICE_BREAK,
        ModSoundEvents.PACKED_ICE_STEP,
        ModSoundEvents.PACKED_ICE_PLACE,
        ModSoundEvents.PACKED_ICE_HIT,
        ModSoundEvents.PACKED_ICE_FALL
    );
}