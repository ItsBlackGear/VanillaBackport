package com.blackgear.vanillabackport.common.registries.blocks;

import com.blackgear.platform.core.helper.BlockRegistry;
import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.client.registries.ModSoundTypes;
import com.blackgear.vanillabackport.common.level.blocks.*;
import com.blackgear.vanillabackport.common.level.blocks.properties.SharedBlockProperties;
import com.blackgear.vanillabackport.common.level.sounds.AmbientLeavesBlockSoundPlayer;
import com.blackgear.vanillabackport.common.registries.worldgen.tree.ModTreeGrowers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModBlockTags;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class ModBlocks {
    public static final BlockRegistry REGISTRIES = BlockRegistry.create(VanillaBackport.NAMESPACE);

    // Tricky Trials
    public static final Supplier<Block> CRAFTER = REGISTRIES.register("crafter",
        CrafterBlock::new,
        Properties.of()
            .mapColor(MapColor.STONE)
            .strength(1.5F, 3.5F));
    
    public static final Supplier<Block> COPPER_BULB = REGISTRIES.register("copper_bulb",
        properties -> new WeatheringCopperBulbBlock(WeatherState.UNAFFECTED, properties),
        SharedBlockProperties.copperBulb(Blocks.COPPER_BLOCK.defaultMapColor(), litBlockEmission(15)));
    public static final Supplier<Block> EXPOSED_COPPER_BULB = REGISTRIES.register("exposed_copper_bulb",
        properties -> new WeatheringCopperBulbBlock(WeatherState.EXPOSED, properties),
        SharedBlockProperties.copperBulb(MapColor.TERRACOTTA_LIGHT_GRAY, litBlockEmission(12)));
    public static final Supplier<Block> WEATHERED_COPPER_BULB = REGISTRIES.register("weathered_copper_bulb",
        properties -> new WeatheringCopperBulbBlock(WeatherState.WEATHERED, properties),
        SharedBlockProperties.copperBulb(MapColor.WARPED_STEM, litBlockEmission(8)));
    public static final Supplier<Block> OXIDIZED_COPPER_BULB = REGISTRIES.register("oxidized_copper_bulb",
        properties -> new WeatheringCopperBulbBlock(WeatherState.OXIDIZED, properties),
        SharedBlockProperties.copperBulb(MapColor.WARPED_NYLIUM, litBlockEmission(4)));
    public static final Supplier<Block> WAXED_COPPER_BULB = REGISTRIES.register("waxed_copper_bulb",
        CopperBulbBlock::new,
        SharedBlockProperties.copperBulb(Blocks.COPPER_BLOCK.defaultMapColor(), litBlockEmission(15)));
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_BULB = REGISTRIES.register("waxed_exposed_copper_bulb",
        CopperBulbBlock::new,
        SharedBlockProperties.copperBulb(MapColor.TERRACOTTA_LIGHT_GRAY, litBlockEmission(12)));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_BULB = REGISTRIES.register("waxed_weathered_copper_bulb",
        CopperBulbBlock::new,
        SharedBlockProperties.copperBulb(MapColor.WARPED_STEM, litBlockEmission(8)));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_BULB = REGISTRIES.register("waxed_oxidized_copper_bulb",
        CopperBulbBlock::new,
        SharedBlockProperties.copperBulb(MapColor.WARPED_NYLIUM, litBlockEmission(4)));
    
    public static final Supplier<Block> CHISELED_COPPER = REGISTRIES.register("chiseled_copper",
        properties -> new WeatheringCopperFullBlock(WeatherState.UNAFFECTED, properties),
        Properties.copy(Blocks.COPPER_BLOCK));
    public static final Supplier<Block> EXPOSED_CHISELED_COPPER = REGISTRIES.register("exposed_chiseled_copper",
        properties -> new WeatheringCopperFullBlock(WeatherState.EXPOSED, properties),
        Properties.copy(Blocks.EXPOSED_COPPER));
    public static final Supplier<Block> WEATHERED_CHISELED_COPPER = REGISTRIES.register("weathered_chiseled_copper",
        properties -> new WeatheringCopperFullBlock(WeatherState.WEATHERED, properties),
        Properties.copy(Blocks.WEATHERED_COPPER));
    public static final Supplier<Block> OXIDIZED_CHISELED_COPPER = REGISTRIES.register("oxidized_chiseled_copper",
        properties -> new WeatheringCopperFullBlock(WeatherState.OXIDIZED, properties),
        Properties.copy(Blocks.OXIDIZED_COPPER));
    
    public static final Supplier<Block> WAXED_CHISELED_COPPER = REGISTRIES.register("waxed_chiseled_copper",
        Block::new,
        Properties.copy(Blocks.COPPER_BLOCK));
    public static final Supplier<Block> WAXED_EXPOSED_CHISELED_COPPER = REGISTRIES.register("waxed_exposed_chiseled_copper",
        Block::new,
        Properties.copy(Blocks.EXPOSED_COPPER));
    public static final Supplier<Block> WAXED_WEATHERED_CHISELED_COPPER = REGISTRIES.register("waxed_weathered_chiseled_copper",
        Block::new,
        Properties.copy(Blocks.WEATHERED_COPPER));
    public static final Supplier<Block> WAXED_OXIDIZED_CHISELED_COPPER = REGISTRIES.register("waxed_oxidized_chiseled_copper",
        Block::new,
        Properties.copy(Blocks.OXIDIZED_COPPER));
    
    public static final Supplier<Block> COPPER_GRATE = REGISTRIES.register("copper_grate",
        properties -> new WeatheringCopperGrateBlock(WeatherState.UNAFFECTED, properties),
        SharedBlockProperties.COPPER_GRATE);
    public static final Supplier<Block> EXPOSED_COPPER_GRATE = REGISTRIES.register("exposed_copper_grate",
        properties -> new WeatheringCopperGrateBlock(WeatherState.EXPOSED, properties),
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Supplier<Block> WEATHERED_COPPER_GRATE = REGISTRIES.register("weathered_copper_grate",
        properties -> new WeatheringCopperGrateBlock(WeatherState.WEATHERED, properties),
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.WARPED_STEM));
    public static final Supplier<Block> OXIDIZED_COPPER_GRATE = REGISTRIES.register("oxidized_copper_grate",
        properties -> new WeatheringCopperGrateBlock(WeatherState.OXIDIZED, properties),
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.WARPED_NYLIUM));
    
    public static final Supplier<Block> WAXED_COPPER_GRATE = REGISTRIES.register("waxed_copper_grate",
        WaterloggedTransparentBlock::new,
        SharedBlockProperties.COPPER_GRATE);
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_GRATE = REGISTRIES.register("waxed_exposed_copper_grate",
        WaterloggedTransparentBlock::new,
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_GRATE = REGISTRIES.register("waxed_weathered_copper_grate",
        WaterloggedTransparentBlock::new,
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.WARPED_STEM));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_GRATE = REGISTRIES.register("waxed_oxidized_copper_grate",
        WaterloggedTransparentBlock::new,
        SharedBlockProperties.COPPER_GRATE.mapColor(MapColor.WARPED_NYLIUM));
    
    public static final Supplier<Block> COPPER_DOOR = REGISTRIES.register("copper_door",
        properties -> new WeatheringCopperDoorBlock(WeatherState.UNAFFECTED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR);
    public static final Supplier<Block> EXPOSED_COPPER_DOOR = REGISTRIES.register("exposed_copper_door",
        properties -> new WeatheringCopperDoorBlock(WeatherState.EXPOSED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.EXPOSED_COPPER.defaultMapColor()));
    public static final Supplier<Block> OXIDIZED_COPPER_DOOR = REGISTRIES.register("oxidized_copper_door",
        properties -> new WeatheringCopperDoorBlock(WeatherState.OXIDIZED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.OXIDIZED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WEATHERED_COPPER_DOOR = REGISTRIES.register("weathered_copper_door",
        properties -> new WeatheringCopperDoorBlock(WeatherState.WEATHERED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.WEATHERED_COPPER.defaultMapColor()));
    
    public static final Supplier<Block> WAXED_COPPER_DOOR = REGISTRIES.register("waxed_copper_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR);
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_DOOR = REGISTRIES.register("waxed_exposed_copper_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.EXPOSED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_DOOR = REGISTRIES.register("waxed_oxidized_copper_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.OXIDIZED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_DOOR = REGISTRIES.register("waxed_weathered_copper_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_DOOR.mapColor(Blocks.WEATHERED_COPPER.defaultMapColor()));
    
    public static final Supplier<Block> COPPER_TRAPDOOR = REGISTRIES.register("copper_trapdoor",
        properties -> new WeatheringCopperTrapDoorBlock(WeatherState.UNAFFECTED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR);
    public static final Supplier<Block> EXPOSED_COPPER_TRAPDOOR = REGISTRIES.register("exposed_copper_trapdoor",
        properties -> new WeatheringCopperTrapDoorBlock(WeatherState.EXPOSED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.EXPOSED_COPPER.defaultMapColor()));
    public static final Supplier<Block> OXIDIZED_COPPER_TRAPDOOR = REGISTRIES.register("oxidized_copper_trapdoor",
        properties -> new WeatheringCopperTrapDoorBlock(WeatherState.OXIDIZED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.OXIDIZED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WEATHERED_COPPER_TRAPDOOR = REGISTRIES.register("weathered_copper_trapdoor",
        properties -> new WeatheringCopperTrapDoorBlock(WeatherState.WEATHERED, properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.WEATHERED_COPPER.defaultMapColor()));
    
    public static final Supplier<Block> WAXED_COPPER_TRAPDOOR = REGISTRIES.register("waxed_copper_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR);
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_TRAPDOOR = REGISTRIES.register("waxed_exposed_copper_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.EXPOSED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_TRAPDOOR = REGISTRIES.register("waxed_oxidized_copper_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.OXIDIZED_COPPER.defaultMapColor()));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_TRAPDOOR = REGISTRIES.register("waxed_weathered_copper_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.COPPER.get()),
        SharedBlockProperties.COPPER_TRAPDOOR.mapColor(Blocks.WEATHERED_COPPER.defaultMapColor()));
    
    public static final Supplier<Block> TUFF_SLAB = REGISTRIES.register("tuff_slab", SlabBlock::new, Properties.copy(Blocks.TUFF));
    public static final Supplier<Block> TUFF_STAIRS = REGISTRIES.register("tuff_stairs", properties -> new StairBlock(Blocks.TUFF.defaultBlockState(), properties), Properties.copy(Blocks.TUFF));
    public static final Supplier<Block> TUFF_WALL = REGISTRIES.register("tuff_wall", WallBlock::new, Properties.copy(Blocks.TUFF));
    
    public static final Supplier<Block> POLISHED_TUFF = REGISTRIES.register("polished_tuff", Properties.copy(Blocks.TUFF).sound(ModSoundTypes.POLISHED_TUFF));
    public static final Supplier<Block> POLISHED_TUFF_SLAB = REGISTRIES.register("polished_tuff_slab", SlabBlock::new, Properties.copy(Blocks.TUFF).sound(ModSoundTypes.POLISHED_TUFF));
    public static final Supplier<Block> POLISHED_TUFF_STAIRS = REGISTRIES.register("polished_tuff_stairs", properties -> new StairBlock(Blocks.TUFF.defaultBlockState(), properties), Properties.copy(Blocks.TUFF).sound(ModSoundTypes.POLISHED_TUFF));
    public static final Supplier<Block> POLISHED_TUFF_WALL = REGISTRIES.register("polished_tuff_wall", WallBlock::new, Properties.copy(Blocks.TUFF).sound(ModSoundTypes.POLISHED_TUFF));
    
    public static final Supplier<Block> CHISELED_TUFF = REGISTRIES.register("chiseled_tuff", Properties.copy(Blocks.TUFF));
    
    public static final Supplier<Block> TUFF_BRICKS = REGISTRIES.register("tuff_bricks", Properties.copy(Blocks.TUFF).sound(ModSoundTypes.TUFF_BRICKS));
    public static final Supplier<Block> TUFF_BRICK_SLAB = REGISTRIES.register("tuff_brick_slab", SlabBlock::new, Properties.copy(Blocks.TUFF).sound(ModSoundTypes.TUFF_BRICKS));
    public static final Supplier<Block> TUFF_BRICK_STAIRS = REGISTRIES.register("tuff_brick_stairs", properties -> new StairBlock(Blocks.TUFF.defaultBlockState(), properties), Properties.copy(Blocks.TUFF).sound(ModSoundTypes.TUFF_BRICKS));
    public static final Supplier<Block> TUFF_BRICK_WALL = REGISTRIES.register("tuff_brick_wall", WallBlock::new, Properties.copy(Blocks.TUFF).sound(ModSoundTypes.TUFF_BRICKS));
    
    public static final Supplier<Block> CHISELED_TUFF_BRICKS = REGISTRIES.register("chiseled_tuff_bricks", Properties.copy(Blocks.TUFF).sound(ModSoundTypes.TUFF_BRICKS));
    
    public static final Supplier<Block> TRIAL_SPAWNER = REGISTRIES.register("trial_spawner",
        TrialSpawnerBlock::new,
        Properties.of()
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .lightLevel(state -> state.getValue(TrialSpawnerBlock.STATE).lightLevel())
            .strength(50.0F)
            .sound(ModSoundTypes.TRIAL_SPAWNER)
            .isViewBlocking(REGISTRIES::never)
            .noOcclusion());
    
    public static final Supplier<Block> VAULT = REGISTRIES.register("vault",
        VaultBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .noOcclusion()
            .sound(ModSoundTypes.VAULT)
            .lightLevel(state -> state.getValue(VaultBlock.STATE).lightLevel())
            .strength(50.0F));
    
    public static final Supplier<Block> HEAVY_CORE = REGISTRIES.register("heavy_core",
        HeavyCoreBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .instrument(NoteBlockInstrument.SNARE)
            .sound(ModSoundTypes.HEAVY_CORE)
            .strength(10.0F)
            .explosionResistance(1200.0F));
    
    // The Garden Awakens
    
    public static final Supplier<Block> CREAKING_HEART = REGISTRIES.register("creaking_heart",
        CreakingHeartBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_ORANGE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .strength(10.0F)
            .sound(ModSoundTypes.CREAKING_HEART));
    
    public static final Supplier<Block> PALE_OAK_LOG = REGISTRIES.register("pale_oak_log",
        RotatedPillarBlock::new,
        SharedBlockProperties.logProperties(MapColor.QUARTZ, MapColor.STONE, SoundType.WOOD));
    public static final Supplier<Block> STRIPPED_PALE_OAK_LOG = REGISTRIES.register("stripped_pale_oak_log",
        RotatedPillarBlock::new,
        SharedBlockProperties.logProperties(MapColor.QUARTZ, MapColor.QUARTZ, SoundType.WOOD));
    public static final Supplier<Block> PALE_OAK_WOOD = REGISTRIES.register("pale_oak_wood",
        RotatedPillarBlock::new,
        Properties.of()
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    public static final Supplier<Block> STRIPPED_PALE_OAK_WOOD = REGISTRIES.register("stripped_pale_oak_wood",
        RotatedPillarBlock::new,
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    
    public static final Supplier<Block> PALE_OAK_PLANKS = REGISTRIES.register("pale_oak_planks", SharedBlockProperties.PALE_OAK);
    public static final Supplier<Block> PALE_OAK_SLAB = REGISTRIES.register("pale_oak_slab", SlabBlock::new, SharedBlockProperties.PALE_OAK);
    public static final Supplier<Block> PALE_OAK_STAIRS = REGISTRIES.register("pale_oak_stairs", () -> new StairBlock(PALE_OAK_PLANKS.get().defaultBlockState(), SharedBlockProperties.PALE_OAK));
    
    public static final Pair<Supplier<Block>, Supplier<Block>> PALE_OAK_SIGN = sign("pale_oak",
        ModWoodTypes.PALE_OAK,
        MapColor.QUARTZ);
    public static final Pair<Supplier<Block>, Supplier<Block>> PALE_OAK_HANGING_SIGN = hangingSign("pale_oak",
        ModWoodTypes.PALE_OAK,
        MapColor.QUARTZ);
    public static final Supplier<Block> PALE_OAK_BUTTON = REGISTRIES.register("pale_oak_button",
        properties -> new ButtonBlock(properties, ModBlockSetTypes.PALE_OAK.get(), 30, true),
        SharedBlockProperties.buttonProperties());
    public static final Supplier<Block> PALE_OAK_PRESSURE_PLATE = REGISTRIES.register("pale_oak_pressure_plate",
        properties -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, properties, ModBlockSetTypes.PALE_OAK.get()),
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollission()
            .strength(0.5F)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> PALE_OAK_DOOR = REGISTRIES.register("pale_oak_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.PALE_OAK.get()),
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> PALE_OAK_FENCE = REGISTRIES.register("pale_oak_fence",
        FenceBlock::new,
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    public static final Supplier<Block> PALE_OAK_FENCE_GATE = REGISTRIES.register("pale_oak_fence_gate",
        properties -> new FenceGateBlock(properties, ModWoodTypes.PALE_OAK),
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .ignitedByLava());
    public static final Supplier<Block> PALE_OAK_TRAPDOOR = REGISTRIES.register("pale_oak_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.PALE_OAK.get()),
        Properties.of()
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .isValidSpawn(REGISTRIES::never)
            .ignitedByLava());
    
    public static final Supplier<Block> PALE_HANGING_MOSS = REGISTRIES.register("pale_hanging_moss",
        HangingMossBlock::new,
        Properties.of()
            .ignitedByLava()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .noCollission()
            .sound(SoundType.MOSS_CARPET)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> PALE_MOSS_BLOCK = REGISTRIES.register("pale_moss_block",
        PaleMossBlock::new,
        Properties.of()
            .ignitedByLava()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .strength(0.1F)
            .sound(SoundType.MOSS)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> PALE_MOSS_CARPET = REGISTRIES.register("pale_moss_carpet",
        MossyCarpetBlock::new,
        Properties.of()
            .ignitedByLava()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .strength(0.1F)
            .sound(SoundType.MOSS)
            .pushReaction(PushReaction.DESTROY)
            .noOcclusion());
    
    public static final Supplier<Block> PALE_OAK_LEAVES = REGISTRIES.register("pale_oak_leaves",
        properties -> new ParticleLeavesBlock(0.02F, ModParticles.PALE_OAK_LEAVES, properties),
        Properties.of()
            .mapColor(MapColor.TERRACOTTA_GREEN)
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.GRASS)
            .noOcclusion()
            .isValidSpawn(REGISTRIES::ocelotOrParrot)
            .isSuffocating(REGISTRIES::never)
            .isViewBlocking(REGISTRIES::never)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isRedstoneConductor(REGISTRIES::never));
    
    public static final Supplier<Block> PALE_OAK_SAPLING = REGISTRIES.register("pale_oak_sapling",
        properties -> new SaplingBlock(ModTreeGrowers.PALE_OAK, properties),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .noCollission()
            .randomTicks()
            .instabreak()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> POTTED_PALE_OAK_SAPLING = REGISTRIES.registerNoItem("potted_pale_oak_sapling",
        properties -> new FlowerPotBlock(PALE_OAK_SAPLING.get(), properties),
        SharedBlockProperties.flowerPotProperties());
    
    public static final Supplier<Block> CLOSED_EYEBLOSSOM = REGISTRIES.register("closed_eyeblossom",
        properties -> new EyeblossomBlock(EyeblossomBlock.Type.CLOSED, properties),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
            .randomTicks());
    public static final Supplier<Block> POTTED_CLOSED_EYEBLOSSOM = REGISTRIES.registerNoItem("potted_closed_eyeblossom",
        properties -> new EyeblossomPotBlock(CLOSED_EYEBLOSSOM.get(), properties),
        SharedBlockProperties.flowerPotProperties().randomTicks());
    
    public static final Supplier<Block> OPEN_EYEBLOSSOM = REGISTRIES.register("open_eyeblossom",
        properties -> new EyeblossomBlock(EyeblossomBlock.Type.OPEN, properties),
        Properties.of()
            .mapColor(MapColor.COLOR_ORANGE)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
            .randomTicks());
    public static final Supplier<Block> POTTED_OPEN_EYEBLOSSOM = REGISTRIES.registerNoItem("potted_open_eyeblossom",
        properties -> new EyeblossomPotBlock(OPEN_EYEBLOSSOM.get(), properties),
        SharedBlockProperties.flowerPotProperties().randomTicks());
    
    public static final Supplier<Block> RESIN_BLOCK = REGISTRIES.register("resin_block",
        Properties.of()
            .mapColor(MapColor.TERRACOTTA_ORANGE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .sound(ModSoundTypes.RESIN));
    
    public static final Supplier<Block> RESIN_BRICKS = REGISTRIES.register("resin_bricks", SharedBlockProperties.RESIN_BRICKS);
    public static final Supplier<Block> CHISELED_RESIN_BRICKS = REGISTRIES.register("chiseled_resin_bricks", SharedBlockProperties.RESIN_BRICKS);
    public static final Supplier<Block> RESIN_BRICK_SLAB = REGISTRIES.register("resin_brick_slab", SlabBlock::new, SharedBlockProperties.RESIN_BRICKS);
    public static final Supplier<Block> RESIN_BRICK_STAIRS = REGISTRIES.register("resin_brick_stairs", () -> new StairBlock(RESIN_BRICKS.get().defaultBlockState(), SharedBlockProperties.RESIN_BRICKS));
    public static final Supplier<Block> RESIN_BRICK_WALL = REGISTRIES.register("resin_brick_wall", WallBlock::new, SharedBlockProperties.RESIN_BRICKS);
    
    public static final Supplier<Block> RESIN_CLUMP = REGISTRIES.register("resin_clump",
        ResinClumpBlock::new,
        Properties.of()
            .mapColor(MapColor.TERRACOTTA_ORANGE)
            .replaceable()
            .noCollission()
            .sound(ModSoundTypes.RESIN)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    
    // Spring to Life
    
    public static final Supplier<Block> LEAF_LITTER = REGISTRIES.register("leaf_litter",
        LeafLitterBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_BROWN)
            .replaceable()
            .noCollission()
            .sound(ModSoundTypes.LEAF_LITTER)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> WILDFLOWERS = REGISTRIES.register("wildflowers",
        PinkPetalsBlock::new,
        Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .sound(SoundType.PINK_PETALS)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> BUSH = REGISTRIES.register("bush",
        ActualBushBlock::new,
        Properties.of()
            .mapColor(MapColor.PLANT)
            .replaceable()
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> FIREFLY_BUSH = REGISTRIES.register("firefly_bush",
        FireflyBushBlock::new,
        Properties.of()
            .mapColor(MapColor.PLANT)
            .ignitedByLava()
            .lightLevel(state -> 2)
            .noCollission()
            .instabreak()
            .sound(SoundType.SWEET_BERRY_BUSH)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> CACTUS_FLOWER = REGISTRIES.register("cactus_flower",
        CactusFlowerBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_PINK)
            .noCollission()
            .instabreak()
            .ignitedByLava()
            .sound(ModSoundTypes.CACTUS_FLOWER)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> SHORT_DRY_GRASS = REGISTRIES.register("short_dry_grass",
        ShortDryGrassBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_YELLOW)
            .replaceable()
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .ignitedByLava()
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> TALL_DRY_GRASS = REGISTRIES.register("tall_dry_grass",
        TallDryGrassBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_YELLOW)
            .replaceable()
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .ignitedByLava()
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY));
    
    // Chase the Skies
    
    public static final Supplier<Block> DRIED_GHAST = REGISTRIES.register("dried_ghast",
        DriedGhastBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_GRAY)
            .instabreak()
            .sound(ModSoundTypes.DRIED_GHAST)
            .noOcclusion()
            .randomTicks());
    
    // Copper Age
    
    public static final Supplier<Block> COPPER_CHEST = REGISTRIES.register("copper_chest",
        () -> new WeatheringCopperChestBlock(
            WeatherState.UNAFFECTED,
            ModSoundEvents.COPPER_CHEST_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(Blocks.COPPER_BLOCK.defaultMapColor())));
    public static final Supplier<Block> EXPOSED_COPPER_CHEST = REGISTRIES.register("exposed_copper_chest",
        () -> new WeatheringCopperChestBlock(
            WeatherState.EXPOSED,
            ModSoundEvents.COPPER_CHEST_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> WEATHERED_COPPER_CHEST = REGISTRIES.register("weathered_copper_chest",
        () -> new WeatheringCopperChestBlock(
            WeatherState.WEATHERED,
            ModSoundEvents.COPPER_CHEST_WEATHERED_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_WEATHERED_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.WARPED_STEM)));
    public static final Supplier<Block> OXIDIZED_COPPER_CHEST = REGISTRIES.register("oxidized_copper_chest",
        () -> new WeatheringCopperChestBlock(
            WeatherState.OXIDIZED,
            ModSoundEvents.COPPER_CHEST_OXIDIZED_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_OXIDIZED_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.WARPED_NYLIUM)));
    
    public static final Supplier<Block> WAXED_COPPER_CHEST = REGISTRIES.register("waxed_copper_chest",
        () -> new CopperChestBlock(
            WeatherState.UNAFFECTED,
            ModSoundEvents.COPPER_CHEST_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(Blocks.COPPER_BLOCK.defaultMapColor())));
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_CHEST = REGISTRIES.register("waxed_exposed_copper_chest",
        () -> new CopperChestBlock(
            WeatherState.EXPOSED,
            ModSoundEvents.COPPER_CHEST_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_CHEST = REGISTRIES.register("waxed_weathered_copper_chest",
        () -> new CopperChestBlock(
            WeatherState.WEATHERED,
            ModSoundEvents.COPPER_CHEST_WEATHERED_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_WEATHERED_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.WARPED_STEM)));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_CHEST = REGISTRIES.register("waxed_oxidized_copper_chest",
        () -> new CopperChestBlock(
            WeatherState.OXIDIZED,
            ModSoundEvents.COPPER_CHEST_OXIDIZED_OPEN.get(),
            ModSoundEvents.COPPER_CHEST_OXIDIZED_CLOSE.get(),
            SharedBlockProperties.COPPER_CHEST.mapColor(MapColor.WARPED_NYLIUM)));
    
    public static final Supplier<Block> ACACIA_SHELF = REGISTRIES.register("acacia_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.ACACIA_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> BAMBOO_SHELF = REGISTRIES.register("bamboo_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.BAMBOO_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> BIRCH_SHELF = REGISTRIES.register("birch_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.BIRCH_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> CHERRY_SHELF = REGISTRIES.register("cherry_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.CHERRY_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> CRIMSON_SHELF = REGISTRIES.register("crimson_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.CRIMSON_PLANKS.defaultMapColor()));
    public static final Supplier<Block> DARK_OAK_SHELF = REGISTRIES.register("dark_oak_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.DARK_OAK_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> JUNGLE_SHELF = REGISTRIES.register("jungle_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.JUNGLE_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> MANGROVE_SHELF = REGISTRIES.register("mangrove_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.MANGROVE_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> OAK_SHELF = REGISTRIES.register("oak_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.OAK_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> PALE_OAK_SHELF = REGISTRIES.register("pale_oak_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(MapColor.QUARTZ)
            .ignitedByLava());
    public static final Supplier<Block> SPRUCE_SHELF = REGISTRIES.register("spruce_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.SPRUCE_PLANKS.defaultMapColor())
            .ignitedByLava());
    public static final Supplier<Block> WARPED_SHELF = REGISTRIES.register("warped_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF
            .mapColor(Blocks.WARPED_PLANKS.defaultMapColor()));
    
    public static final Supplier<Block> EXPOSED_LIGHTNING_ROD = REGISTRIES.register("exposed_lightning_rod",
        properties -> new WeatheringLightningRodBlock(WeatherState.EXPOSED, properties),
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Supplier<Block> WEATHERED_LIGHTNING_ROD = REGISTRIES.register("weathered_lightning_rod",
        properties -> new WeatheringLightningRodBlock(WeatherState.WEATHERED, properties),
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.WARPED_STEM));
    public static final Supplier<Block> OXIDIZED_LIGHTNING_ROD = REGISTRIES.register("oxidized_lightning_rod",
        properties -> new WeatheringLightningRodBlock(WeatherState.OXIDIZED, properties),
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.WARPED_NYLIUM));
    
    public static final Supplier<Block> WAXED_LIGHTNING_ROD = REGISTRIES.register("waxed_lightning_rod",
        LightningRodBlock::new,
        Properties.copy(Blocks.LIGHTNING_ROD));
    public static final Supplier<Block> WAXED_EXPOSED_LIGHTNING_ROD = REGISTRIES.register("waxed_exposed_lightning_rod",
        LightningRodBlock::new,
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Supplier<Block> WAXED_WEATHERED_LIGHTNING_ROD = REGISTRIES.register("waxed_weathered_lightning_rod",
        LightningRodBlock::new,
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.WARPED_STEM));
    public static final Supplier<Block> WAXED_OXIDIZED_LIGHTNING_ROD = REGISTRIES.register("waxed_oxidized_lightning_rod",
        LightningRodBlock::new,
        Properties.copy(Blocks.LIGHTNING_ROD).mapColor(MapColor.WARPED_NYLIUM));
    
    public static final Supplier<Block> COPPER_GOLEM_STATUE = REGISTRIES.register("copper_golem_statue",
        () -> new WeatheringCopperGolemStatueBlock(
            WeatherState.UNAFFECTED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(Blocks.COPPER_BLOCK.defaultMapColor())));
    public static final Supplier<Block> EXPOSED_COPPER_GOLEM_STATUE = REGISTRIES.register("exposed_copper_golem_statue",
        () -> new WeatheringCopperGolemStatueBlock(
            WeatherState.EXPOSED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> WEATHERED_COPPER_GOLEM_STATUE = REGISTRIES.register("weathered_copper_golem_statue",
        () -> new WeatheringCopperGolemStatueBlock(
            WeatherState.WEATHERED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.WARPED_STEM)));
    public static final Supplier<Block> OXIDIZED_COPPER_GOLEM_STATUE = REGISTRIES.register("oxidized_copper_golem_statue",
        () -> new WeatheringCopperGolemStatueBlock(
            WeatherState.OXIDIZED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.WARPED_NYLIUM)));
    
    public static final Supplier<Block> WAXED_COPPER_GOLEM_STATUE = REGISTRIES.register("waxed_copper_golem_statue",
        () -> new CopperGolemStatueBlock(
            WeatherState.UNAFFECTED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(Blocks.COPPER_BLOCK.defaultMapColor())));
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_GOLEM_STATUE = REGISTRIES.register("waxed_exposed_copper_golem_statue",
        () -> new CopperGolemStatueBlock(
            WeatherState.EXPOSED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_GOLEM_STATUE = REGISTRIES.register("waxed_weathered_copper_golem_statue",
        () -> new CopperGolemStatueBlock(
            WeatherState.WEATHERED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.WARPED_STEM)));
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_GOLEM_STATUE = REGISTRIES.register("waxed_oxidized_copper_golem_statue",
        () -> new CopperGolemStatueBlock(
            WeatherState.OXIDIZED,
            SharedBlockProperties.COPPER_GOLEM_STATUE.mapColor(MapColor.WARPED_NYLIUM)));
    
    public static final Pair<Supplier<Block>, Supplier<Block>> COPPER_TORCH = torch("copper", ModParticles.COPPER_FIRE_FLAME);
    public static final WeatheringCopperBlocks COPPER_LANTERN = WeatheringCopperBlocks.create("copper_lantern",
        REGISTRIES::register,
        LanternBlock::new,
        WeatheringLanternBlock::new,
        properties -> Properties.of()
            .mapColor(MapColor.METAL)
            .forceSolidOn()
            .strength(3.5F)
            .sound(SoundType.LANTERN)
            .lightLevel(state -> 15)
            .noOcclusion()
            .pushReaction(PushReaction.DESTROY));
    public static final WeatheringCopperBlocks COPPER_BARS = WeatheringCopperBlocks.create("copper_bars",
        REGISTRIES::register,
        IronBarsBlock::new,
        WeatheringCopperBarsBlock::new,
        properties -> Properties.of()
            .requiresCorrectToolForDrops()
            .strength(5.0F, 6.0F)
            .sound(SoundType.COPPER)
            .noOcclusion());
    public static final WeatheringCopperBlocks COPPER_CHAIN = WeatheringCopperBlocks.create("copper_chain",
        REGISTRIES::register,
        ChainBlock::new,
        WeatheringCopperChainBlock::new,
        properties -> Properties.of()
            .forceSolidOn()
            .requiresCorrectToolForDrops()
            .strength(5.0F, 6.0F)
            .sound(SoundType.CHAIN)
            .noOcclusion());
    
    // Tiny Takeover
    
    public static final Supplier<Block> GOLDEN_DANDELION = REGISTRIES.register("golden_dandelion",
        properties -> new FlowerBlock(MobEffects.SATURATION, 7, properties),
        Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
    );
    public static final Supplier<Block> POTTED_GOLDEN_DANDELION = REGISTRIES.registerNoItem("potted_golden_dandelion",
        properties -> new FlowerPotBlock(GOLDEN_DANDELION.get(), properties),
        SharedBlockProperties.flowerPotProperties());
    
    // Chaos Cubed
    
    public static final Supplier<Block> CINNABAR = REGISTRIES.register("cinnabar", SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CINNABAR_SLAB = REGISTRIES.register("cinnabar_slab", SlabBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CINNABAR_STAIRS = REGISTRIES.register("cinnabar_stairs", () -> new StairBlock(CINNABAR.get().defaultBlockState(), SharedBlockProperties.CINNABAR));
    public static final Supplier<Block> CINNABAR_WALL = REGISTRIES.register("cinnabar_wall", WallBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> POLISHED_CINNABAR = REGISTRIES.register("polished_cinnabar", SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> POLISHED_CINNABAR_SLAB = REGISTRIES.register("polished_cinnabar_slab", SlabBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> POLISHED_CINNABAR_STAIRS = REGISTRIES.register("polished_cinnabar_stairs", () -> new StairBlock(POLISHED_CINNABAR.get().defaultBlockState(), SharedBlockProperties.CINNABAR));
    public static final Supplier<Block> POLISHED_CINNABAR_WALL = REGISTRIES.register("polished_cinnabar_wall", WallBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CINNABAR_BRICKS = REGISTRIES.register("cinnabar_bricks", SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CINNABAR_BRICK_SLAB = REGISTRIES.register("cinnabar_brick_slab", SlabBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CINNABAR_BRICK_STAIRS = REGISTRIES.register("cinnabar_brick_stairs", () -> new StairBlock(CINNABAR_BRICKS.get().defaultBlockState(), SharedBlockProperties.CINNABAR));
    public static final Supplier<Block> CINNABAR_BRICK_WALL = REGISTRIES.register("cinnabar_brick_wall", WallBlock::new, SharedBlockProperties.CINNABAR);
    public static final Supplier<Block> CHISELED_CINNABAR = REGISTRIES.register("chiseled_cinnabar", SharedBlockProperties.CINNABAR);

    public static final Supplier<Block> SULFUR = REGISTRIES.register("sulfur", SharedBlockProperties.SULFUR);
    public static final Supplier<Block> SULFUR_SLAB = REGISTRIES.register("sulfur_slab", SlabBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> SULFUR_STAIRS = REGISTRIES.register("sulfur_stairs", () -> new StairBlock(SULFUR.get().defaultBlockState(), SharedBlockProperties.SULFUR));
    public static final Supplier<Block> SULFUR_WALL = REGISTRIES.register("sulfur_wall", WallBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> POLISHED_SULFUR = REGISTRIES.register("polished_sulfur", SharedBlockProperties.SULFUR);
    public static final Supplier<Block> POLISHED_SULFUR_SLAB = REGISTRIES.register("polished_sulfur_slab", SlabBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> POLISHED_SULFUR_STAIRS = REGISTRIES.register("polished_sulfur_stairs", () -> new StairBlock(POLISHED_SULFUR.get().defaultBlockState(), SharedBlockProperties.SULFUR));
    public static final Supplier<Block> POLISHED_SULFUR_WALL = REGISTRIES.register("polished_sulfur_wall", WallBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> SULFUR_BRICKS = REGISTRIES.register("sulfur_bricks", SharedBlockProperties.SULFUR);
    public static final Supplier<Block> SULFUR_BRICK_SLAB = REGISTRIES.register("sulfur_brick_slab", SlabBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> SULFUR_BRICK_STAIRS = REGISTRIES.register("sulfur_brick_stairs", () -> new StairBlock(SULFUR_BRICKS.get().defaultBlockState(), SharedBlockProperties.SULFUR));
    public static final Supplier<Block> SULFUR_BRICK_WALL = REGISTRIES.register("sulfur_brick_wall", WallBlock::new, SharedBlockProperties.SULFUR);
    public static final Supplier<Block> CHISELED_SULFUR = REGISTRIES.register("chiseled_sulfur", SharedBlockProperties.SULFUR);

    public static final Supplier<Block> POTENT_SULFUR = REGISTRIES.register("potent_sulfur", PotentSulfurBlock::new, SharedBlockProperties.SULFUR.sound(ModSoundTypes.POTENT_SULFUR));
    public static final Supplier<Block> SULFUR_SPIKE = REGISTRIES.register("sulfur_spike",
        () -> new SulfurSpikeBlock(
            SULFUR.get().defaultBlockState(),
            Properties.of()
                .mapColor(MapColor.COLOR_YELLOW)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASEDRUM)
                .noOcclusion()
                .sound(SoundType.POINTED_DRIPSTONE)
                .randomTicks()
                .strength(1.5F, 3.0F)
                .dynamicShape()
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.DESTROY)
                .isRedstoneConductor(REGISTRIES::never)
                .noOcclusion()));
    
    // Wilderness Bound
    
    public static final Supplier<Block> POPLAR_LOG = REGISTRIES.register("poplar_log",
        RotatedPillarBlock::new,
        SharedBlockProperties.logProperties(MapColor.COLOR_LIGHT_GRAY, MapColor.PODZOL, SoundType.WOOD));
    public static final Supplier<Block> STRIPPED_POPLAR_LOG = REGISTRIES.register("stripped_poplar_log",
        RotatedPillarBlock::new,
        SharedBlockProperties.logProperties(MapColor.COLOR_LIGHT_GRAY, MapColor.COLOR_LIGHT_GRAY, SoundType.WOOD));
    public static final Supplier<Block> POPLAR_WOOD = REGISTRIES.register("poplar_wood",
        RotatedPillarBlock::new,
        Properties.of()
            .mapColor(MapColor.PODZOL)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    public static final Supplier<Block> STRIPPED_POPLAR_WOOD = REGISTRIES.register("stripped_poplar_wood",
        RotatedPillarBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    
    public static final Supplier<Block> POPLAR_PLANKS = REGISTRIES.register("poplar_planks", SharedBlockProperties.POPLAR);
    public static final Supplier<Block> POPLAR_SLAB = REGISTRIES.register("poplar_slab", SlabBlock::new, SharedBlockProperties.POPLAR);
    public static final Supplier<Block> POPLAR_STAIRS = REGISTRIES.register("poplar_stairs", () -> new StairBlock(POPLAR_PLANKS.get().defaultBlockState(), SharedBlockProperties.POPLAR));
    
    public static final Pair<Supplier<Block>, Supplier<Block>> POPLAR_SIGN = sign("poplar",
        ModWoodTypes.POPLAR,
        MapColor.COLOR_LIGHT_GRAY);
    public static final Pair<Supplier<Block>, Supplier<Block>> POPLAR_HANGING_SIGN = hangingSign("poplar",
        ModWoodTypes.POPLAR,
        MapColor.COLOR_LIGHT_GRAY);
    public static final Supplier<Block> POPLAR_BUTTON = REGISTRIES.register("poplar_button",
        properties -> new ButtonBlock(properties, ModBlockSetTypes.POPLAR.get(), 30, true),
        SharedBlockProperties.buttonProperties());
    public static final Supplier<Block> POPLAR_PRESSURE_PLATE = REGISTRIES.register("poplar_pressure_plate",
        properties -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, properties, ModBlockSetTypes.POPLAR.get()),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollission()
            .strength(0.5F)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> POPLAR_DOOR = REGISTRIES.register("poplar_door",
        properties -> new DoorBlock(properties, ModBlockSetTypes.POPLAR.get()),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> POPLAR_FENCE = REGISTRIES.register("poplar_fence",
        FenceBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava());
    public static final Supplier<Block> POPLAR_FENCE_GATE = REGISTRIES.register("poplar_fence_gate",
        properties -> new FenceGateBlock(properties, ModWoodTypes.POPLAR),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .ignitedByLava());
    public static final Supplier<Block> POPLAR_TRAPDOOR = REGISTRIES.register("poplar_trapdoor",
        properties -> new TrapDoorBlock(properties, ModBlockSetTypes.POPLAR.get()),
        Properties.of()
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .isValidSpawn(REGISTRIES::never)
            .ignitedByLava());
    
    public static final Supplier<Block> POPLAR_SHELF = REGISTRIES.register("poplar_shelf",
        ShelfBlock::new,
        SharedBlockProperties.SHELF.mapColor(MapColor.COLOR_LIGHT_GRAY));
    
    public static final Supplier<Block> RED_POPLAR_LEAVES = REGISTRIES.register("red_poplar_leaves",
        properties -> new AtmosphericLeavesBlock(0.01F, ModParticles.RED_POPLAR_LEAVES, properties, AmbientLeavesBlockSoundPlayer.of(ModSoundEvents.POPLAR_LEAVES_AMBIENT, ModBlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE)),
        SharedBlockProperties.leavesProperties(ModSoundTypes.POPLAR_LEAVES).mapColor(MapColor.COLOR_RED));
    public static final Supplier<Block> ORANGE_POPLAR_LEAVES = REGISTRIES.register("orange_poplar_leaves",
        properties -> new AtmosphericLeavesBlock(0.01F, ModParticles.ORANGE_POPLAR_LEAVES, properties, AmbientLeavesBlockSoundPlayer.of(ModSoundEvents.POPLAR_LEAVES_AMBIENT, ModBlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE)),
        SharedBlockProperties.leavesProperties(ModSoundTypes.POPLAR_LEAVES).mapColor(MapColor.COLOR_ORANGE));
    public static final Supplier<Block> YELLOW_POPLAR_LEAVES = REGISTRIES.register("yellow_poplar_leaves",
        properties -> new AtmosphericLeavesBlock(0.01F, ModParticles.YELLOW_POPLAR_LEAVES, properties, AmbientLeavesBlockSoundPlayer.of(ModSoundEvents.POPLAR_LEAVES_AMBIENT, ModBlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE)),
        SharedBlockProperties.leavesProperties(ModSoundTypes.POPLAR_LEAVES).mapColor(MapColor.COLOR_YELLOW));
    
    public static final Supplier<Block> POPLAR_SAPLING = REGISTRIES.register("poplar_sapling",
        properties -> new SaplingBlock(ModTreeGrowers.POPLAR, properties),
        Properties.of()
            .mapColor(MapColor.METAL)
            .noCollission()
            .randomTicks()
            .instabreak()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> POTTED_POPLAR_SAPLING = REGISTRIES.registerNoItem("potted_poplar_sapling",
        properties -> new FlowerPotBlock(POPLAR_SAPLING.get(), properties),
        SharedBlockProperties.flowerPotProperties());
    
    public static final Supplier<Block> RED_SHRUB = REGISTRIES.register("red_shrub",
        ActualBushBlock::new,
        Properties.of()
            .mapColor(MapColor.CRIMSON_NYLIUM)
            .replaceable()
            .noCollission()
            .instabreak()
            .sound(ModSoundTypes.RED_SHRUB)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> SHELF_MUSHROOM = REGISTRIES.register("shelf_mushroom",
        ShelfMushroomBlock::new,
        Properties.of()
            .mapColor(MapColor.TERRACOTTA_YELLOW)
            .sound(ModSoundTypes.SHELF_MUSHROOM)
            .noOcclusion()
            .pushReaction(PushReaction.DESTROY));
    
    public static final Supplier<Block> STRAW_BED = REGISTRIES.register("straw_bed",
        StrawBedBlock::new,
        Properties.of()
            .mapColor(MapColor.COLOR_YELLOW)
            .sound(ModSoundTypes.STRAW_BED)
            .strength(0.2F)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY),
        BlockItem::new,
        new Item.Properties().stacksTo(16)
    );
    
    public static final Supplier<Block> WHITE_WOOL_STAIRS = REGISTRIES.register("white_wool_stairs",
        properties -> new StairBlock(Blocks.WHITE_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.WHITE_WOOL));
    public static final Supplier<Block> ORANGE_WOOL_STAIRS = REGISTRIES.register("orange_wool_stairs",
        properties -> new StairBlock(Blocks.ORANGE_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.ORANGE_WOOL));
    public static final Supplier<Block> MAGENTA_WOOL_STAIRS = REGISTRIES.register("magenta_wool_stairs",
        properties -> new StairBlock(Blocks.MAGENTA_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.MAGENTA_WOOL));
    public static final Supplier<Block> LIGHT_BLUE_WOOL_STAIRS = REGISTRIES.register("light_blue_wool_stairs",
        properties -> new StairBlock(Blocks.LIGHT_BLUE_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.LIGHT_BLUE_WOOL));
    public static final Supplier<Block> YELLOW_WOOL_STAIRS = REGISTRIES.register("yellow_wool_stairs",
        properties -> new StairBlock(Blocks.YELLOW_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.YELLOW_WOOL));
    public static final Supplier<Block> LIME_WOOL_STAIRS = REGISTRIES.register("lime_wool_stairs",
        properties -> new StairBlock(Blocks.LIME_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.LIME_WOOL));
    public static final Supplier<Block> PINK_WOOL_STAIRS = REGISTRIES.register("pink_wool_stairs",
        properties -> new StairBlock(Blocks.PINK_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.PINK_WOOL));
    public static final Supplier<Block> GRAY_WOOL_STAIRS = REGISTRIES.register("gray_wool_stairs",
        properties -> new StairBlock(Blocks.GRAY_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.GRAY_WOOL));
    public static final Supplier<Block> LIGHT_GRAY_WOOL_STAIRS = REGISTRIES.register("light_gray_wool_stairs",
        properties -> new StairBlock(Blocks.LIGHT_GRAY_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.LIGHT_GRAY_WOOL));
    public static final Supplier<Block> CYAN_WOOL_STAIRS = REGISTRIES.register("cyan_wool_stairs",
        properties -> new StairBlock(Blocks.CYAN_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.CYAN_WOOL));
    public static final Supplier<Block> PURPLE_WOOL_STAIRS = REGISTRIES.register("purple_wool_stairs",
        properties -> new StairBlock(Blocks.PURPLE_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.PURPLE_WOOL));
    public static final Supplier<Block> BLUE_WOOL_STAIRS = REGISTRIES.register("blue_wool_stairs",
        properties -> new StairBlock(Blocks.BLUE_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.BLUE_WOOL));
    public static final Supplier<Block> BROWN_WOOL_STAIRS = REGISTRIES.register("brown_wool_stairs",
        properties -> new StairBlock(Blocks.BROWN_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.BROWN_WOOL));
    public static final Supplier<Block> GREEN_WOOL_STAIRS = REGISTRIES.register("green_wool_stairs",
        properties -> new StairBlock(Blocks.GREEN_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.GREEN_WOOL));
    public static final Supplier<Block> RED_WOOL_STAIRS = REGISTRIES.register("red_wool_stairs",
        properties -> new StairBlock(Blocks.RED_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.RED_WOOL));
    public static final Supplier<Block> BLACK_WOOL_STAIRS = REGISTRIES.register("black_wool_stairs",
        properties -> new StairBlock(Blocks.BLACK_WOOL.defaultBlockState(), properties),
        Properties.copy(Blocks.BLACK_WOOL));
    
    public static final Supplier<Block> WHITE_WOOL_SLAB = REGISTRIES.register("white_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.WHITE_WOOL));
    public static final Supplier<Block> ORANGE_WOOL_SLAB = REGISTRIES.register("orange_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.ORANGE_WOOL));
    public static final Supplier<Block> MAGENTA_WOOL_SLAB = REGISTRIES.register("magenta_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.MAGENTA_WOOL));
    public static final Supplier<Block> LIGHT_BLUE_WOOL_SLAB = REGISTRIES.register("light_blue_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.LIGHT_BLUE_WOOL));
    public static final Supplier<Block> YELLOW_WOOL_SLAB = REGISTRIES.register("yellow_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.YELLOW_WOOL));
    public static final Supplier<Block> LIME_WOOL_SLAB = REGISTRIES.register("lime_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.LIME_WOOL));
    public static final Supplier<Block> PINK_WOOL_SLAB = REGISTRIES.register("pink_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.PINK_WOOL));
    public static final Supplier<Block> GRAY_WOOL_SLAB = REGISTRIES.register("gray_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.GRAY_WOOL));
    public static final Supplier<Block> LIGHT_GRAY_WOOL_SLAB = REGISTRIES.register("light_gray_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.LIGHT_GRAY_WOOL));
    public static final Supplier<Block> CYAN_WOOL_SLAB = REGISTRIES.register("cyan_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.CYAN_WOOL));
    public static final Supplier<Block> PURPLE_WOOL_SLAB = REGISTRIES.register("purple_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.PURPLE_WOOL));
    public static final Supplier<Block> BLUE_WOOL_SLAB = REGISTRIES.register("blue_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.BLUE_WOOL));
    public static final Supplier<Block> BROWN_WOOL_SLAB = REGISTRIES.register("brown_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.BROWN_WOOL));
    public static final Supplier<Block> GREEN_WOOL_SLAB = REGISTRIES.register("green_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.GREEN_WOOL));
    public static final Supplier<Block> RED_WOOL_SLAB = REGISTRIES.register("red_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.RED_WOOL));
    public static final Supplier<Block> BLACK_WOOL_SLAB = REGISTRIES.register("black_wool_slab",
        SlabBlock::new, Properties.copy(Blocks.BLACK_WOOL));

    public static final Supplier<Block> BLACK_CONCRETE_STAIRS = REGISTRIES.register("black_concrete_stairs",
        properties -> new StairBlock(Blocks.BLACK_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.BLACK_CONCRETE));
    public static final Supplier<Block> BLUE_CONCRETE_STAIRS = REGISTRIES.register("blue_concrete_stairs",
        properties -> new StairBlock(Blocks.BLUE_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.BLUE_CONCRETE));
    public static final Supplier<Block> BROWN_CONCRETE_STAIRS = REGISTRIES.register("brown_concrete_stairs",
        properties -> new StairBlock(Blocks.BROWN_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.BROWN_CONCRETE));
    public static final Supplier<Block> CYAN_CONCRETE_STAIRS = REGISTRIES.register("cyan_concrete_stairs",
        properties -> new StairBlock(Blocks.CYAN_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.CYAN_CONCRETE));
    public static final Supplier<Block> GRAY_CONCRETE_STAIRS = REGISTRIES.register("gray_concrete_stairs",
        properties -> new StairBlock(Blocks.GRAY_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.GRAY_CONCRETE));
    public static final Supplier<Block> GREEN_CONCRETE_STAIRS = REGISTRIES.register("green_concrete_stairs",
        properties -> new StairBlock(Blocks.GREEN_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.GREEN_CONCRETE));
    public static final Supplier<Block> LIGHT_BLUE_CONCRETE_STAIRS = REGISTRIES.register("light_blue_concrete_stairs",
        properties -> new StairBlock(Blocks.LIGHT_BLUE_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.LIGHT_BLUE_CONCRETE));
    public static final Supplier<Block> LIGHT_GRAY_CONCRETE_STAIRS = REGISTRIES.register("light_gray_concrete_stairs",
        properties -> new StairBlock(Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.LIGHT_GRAY_CONCRETE));
    public static final Supplier<Block> LIME_CONCRETE_STAIRS = REGISTRIES.register("lime_concrete_stairs",
        properties -> new StairBlock(Blocks.LIME_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.LIME_CONCRETE));
    public static final Supplier<Block> MAGENTA_CONCRETE_STAIRS = REGISTRIES.register("magenta_concrete_stairs",
        properties -> new StairBlock(Blocks.MAGENTA_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.MAGENTA_CONCRETE));
    public static final Supplier<Block> ORANGE_CONCRETE_STAIRS = REGISTRIES.register("orange_concrete_stairs",
        properties -> new StairBlock(Blocks.ORANGE_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.ORANGE_CONCRETE));
    public static final Supplier<Block> PINK_CONCRETE_STAIRS = REGISTRIES.register("pink_concrete_stairs",
        properties -> new StairBlock(Blocks.PINK_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.PINK_CONCRETE));
    public static final Supplier<Block> PURPLE_CONCRETE_STAIRS = REGISTRIES.register("purple_concrete_stairs",
        properties -> new StairBlock(Blocks.PURPLE_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.PURPLE_CONCRETE));
    public static final Supplier<Block> RED_CONCRETE_STAIRS = REGISTRIES.register("red_concrete_stairs",
        properties -> new StairBlock(Blocks.RED_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.RED_CONCRETE));
    public static final Supplier<Block> YELLOW_CONCRETE_STAIRS = REGISTRIES.register("yellow_concrete_stairs",
        properties -> new StairBlock(Blocks.YELLOW_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.YELLOW_CONCRETE));
    public static final Supplier<Block> WHITE_CONCRETE_STAIRS = REGISTRIES.register("white_concrete_stairs",
        properties -> new StairBlock(Blocks.WHITE_CONCRETE.defaultBlockState(), properties),
        Properties.copy(Blocks.WHITE_CONCRETE));

    public static final Supplier<Block> BLACK_CONCRETE_SLAB = REGISTRIES.register("black_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.BLACK_CONCRETE));
    public static final Supplier<Block> BLUE_CONCRETE_SLAB = REGISTRIES.register("blue_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.BLUE_CONCRETE));
    public static final Supplier<Block> BROWN_CONCRETE_SLAB = REGISTRIES.register("brown_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.BROWN_CONCRETE));
    public static final Supplier<Block> CYAN_CONCRETE_SLAB = REGISTRIES.register("cyan_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.CYAN_CONCRETE));
    public static final Supplier<Block> GRAY_CONCRETE_SLAB = REGISTRIES.register("gray_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.GRAY_CONCRETE));
    public static final Supplier<Block> GREEN_CONCRETE_SLAB = REGISTRIES.register("green_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.GREEN_CONCRETE));
    public static final Supplier<Block> LIGHT_BLUE_CONCRETE_SLAB = REGISTRIES.register("light_blue_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.LIGHT_BLUE_CONCRETE));
    public static final Supplier<Block> LIGHT_GRAY_CONCRETE_SLAB = REGISTRIES.register("light_gray_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.LIGHT_GRAY_CONCRETE));
    public static final Supplier<Block> LIME_CONCRETE_SLAB = REGISTRIES.register("lime_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.LIME_CONCRETE));
    public static final Supplier<Block> MAGENTA_CONCRETE_SLAB = REGISTRIES.register("magenta_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.MAGENTA_CONCRETE));
    public static final Supplier<Block> ORANGE_CONCRETE_SLAB = REGISTRIES.register("orange_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.ORANGE_CONCRETE));
    public static final Supplier<Block> PINK_CONCRETE_SLAB = REGISTRIES.register("pink_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.PINK_CONCRETE));
    public static final Supplier<Block> PURPLE_CONCRETE_SLAB = REGISTRIES.register("purple_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.PURPLE_CONCRETE));
    public static final Supplier<Block> RED_CONCRETE_SLAB = REGISTRIES.register("red_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.RED_CONCRETE));
    public static final Supplier<Block> YELLOW_CONCRETE_SLAB = REGISTRIES.register("yellow_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.YELLOW_CONCRETE));
    public static final Supplier<Block> WHITE_CONCRETE_SLAB = REGISTRIES.register("white_concrete_slab",
        SlabBlock::new, Properties.copy(Blocks.WHITE_CONCRETE));
    
    // Miscellaneous
    public static final Supplier<Block> BRITTLE_ICE = REGISTRIES.register("brittle_ice",
        BrittleIceBlock::new,
        Properties.of()
            .mapColor(MapColor.ICE)
            .friction(0.98F)
            .strength(0.5F)
            .sound(ModSoundTypes.BRITTLE_ICE)
            .noOcclusion()
            .instrument(NoteBlockInstrument.CHIME)
            .isValidSpawn((state, level, pos, type) -> type == EntityType.POLAR_BEAR)
            .isRedstoneConductor(REGISTRIES::never)
            .pushReaction(PushReaction.DESTROY));
    public static final Supplier<Block> ICICLE = REGISTRIES.register("icicle",
        properties -> new IcicleBlock(Blocks.PACKED_ICE.defaultBlockState(), properties),
        Properties.of()
            .mapColor(MapColor.ICE)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.CHIME)
            .noOcclusion()
            .sound(ModSoundTypes.ICICLE)
            .randomTicks()
            .strength(0.5F)
            .dynamicShape()
            .pushReaction(PushReaction.DESTROY)
            .isRedstoneConductor(REGISTRIES::never));
    public static final Supplier<Block> ICE_CRYSTAL = REGISTRIES.register("ice_crystal",
        IceCrystalBlock::new,
        Properties.of()
            .mapColor(MapColor.ICE)
            .sound(ModSoundTypes.ICE_CRYSTAL)
            .instrument(NoteBlockInstrument.CHIME)
            .strength(1.5F)
            .lightLevel(state -> 4)
            .pushReaction(PushReaction.DESTROY)
            .isRedstoneConductor(REGISTRIES::never)
            .noOcclusion());
    
    public static final Supplier<Block> PACKED_ICE_BRICKS = REGISTRIES.register("packed_ice_bricks", SharedBlockProperties.PACKED_ICE_BRICKS);
    public static final Supplier<Block> PACKED_ICE_BRICK_SLAB = REGISTRIES.register("packed_ice_brick_slab", SlabBlock::new, SharedBlockProperties.PACKED_ICE_BRICKS);
    public static final Supplier<Block> PACKED_ICE_BRICK_STAIRS = REGISTRIES.register("packed_ice_brick_stairs", () -> new StairBlock(PACKED_ICE_BRICKS.get().defaultBlockState(), SharedBlockProperties.PACKED_ICE_BRICKS));
    public static final Supplier<Block> PACKED_ICE_BRICK_WALL = REGISTRIES.register("packed_ice_brick_wall", WallBlock::new, SharedBlockProperties.PACKED_ICE_BRICKS);
    public static final Supplier<Block> CHISELED_PACKED_ICE = REGISTRIES.register("chiseled_packed_ice", SharedBlockProperties.PACKED_ICE_BRICKS);
    
    public static final Supplier<Block> SNOW_BRICKS = REGISTRIES.register("snow_bricks", SharedBlockProperties.SNOW_BRICKS);
    public static final Supplier<Block> SNOW_BRICK_SLAB = REGISTRIES.register("snow_brick_slab", SlabBlock::new, SharedBlockProperties.SNOW_BRICKS);
    public static final Supplier<Block> SNOW_BRICK_STAIRS = REGISTRIES.register("snow_brick_stairs", () -> new StairBlock(SNOW_BRICKS.get().defaultBlockState(), SharedBlockProperties.SNOW_BRICKS));
    public static final Supplier<Block> SNOW_BRICK_WALL = REGISTRIES.register("snow_brick_wall", WallBlock::new, SharedBlockProperties.SNOW_BRICKS);
    
    public static final Supplier<Block> CALCITE_PILLAR = REGISTRIES.register("calcite_pillar", RotatedPillarBlock::new, Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> CALCITE_SLAB = REGISTRIES.register("calcite_slab", SlabBlock::new, Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> CALCITE_STAIRS = REGISTRIES.register("calcite_stairs", () -> new StairBlock(Blocks.CALCITE.defaultBlockState(), Properties.copy(Blocks.CALCITE)));
    public static final Supplier<Block> CALCITE_WALL = REGISTRIES.register("calcite_wall", WallBlock::new, Properties.copy(Blocks.CALCITE));
    
    public static final Supplier<Block> POLISHED_CALCITE = REGISTRIES.register("polished_calcite", Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> POLISHED_CALCITE_SLAB = REGISTRIES.register("polished_calcite_slab", SlabBlock::new, Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> POLISHED_CALCITE_STAIRS = REGISTRIES.register("polished_calcite_stairs", () -> new StairBlock(POLISHED_CALCITE.get().defaultBlockState(), Properties.copy(Blocks.CALCITE)));
    public static final Supplier<Block> POLISHED_CALCITE_WALL = REGISTRIES.register("polished_calcite_wall", WallBlock::new, Properties.copy(Blocks.CALCITE));
    
    public static final Supplier<Block> POLISHED_CALCITE_BRICKS = REGISTRIES.register("polished_calcite_bricks", Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> POLISHED_CALCITE_BRICK_SLAB = REGISTRIES.register("polished_calcite_brick_slab", SlabBlock::new, Properties.copy(Blocks.CALCITE));
    public static final Supplier<Block> POLISHED_CALCITE_BRICK_STAIRS = REGISTRIES.register("polished_calcite_brick_stairs", () -> new StairBlock(POLISHED_CALCITE_BRICKS.get().defaultBlockState(), Properties.copy(Blocks.CALCITE)));
    public static final Supplier<Block> POLISHED_CALCITE_BRICK_WALL = REGISTRIES.register("polished_calcite_brick_wall", WallBlock::new, Properties.copy(Blocks.CALCITE));
    
    public static final Supplier<Block> CHISELED_SOULSHALE = REGISTRIES.register("chiseled_soulshale",
        Properties.of()
            .mapColor(MapColor.WARPED_STEM)
            .strength(2.0F, 6.0F)
            .sound(ModSoundTypes.CHISELED_SOULSHALE));
    
    // Helper
    
    public static Pair<Supplier<Block>, Supplier<Block>> sign(String name, WoodType woodType, MapColor color) {
        Properties properties = Properties.of()
            .mapColor(color)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollission()
            .strength(1.0F)
            .ignitedByLava();
        Supplier<Block> standing = REGISTRIES.registerNoItem(name + "_sign", () -> new StandingSignBlock(properties, woodType));
        Supplier<Block> wall = REGISTRIES.registerNoItem(name + "_wall_sign", () -> new WallSignBlock(properties.dropsLike(standing.get()), woodType));
        REGISTRIES.registerItem(name + "_sign", () -> new SignItem(new Item.Properties().stacksTo(16), standing.get(), wall.get()));
        return new Pair<>(standing, wall);
    }
    
    public static Pair<Supplier<Block>, Supplier<Block>> hangingSign(String name, WoodType woodType, MapColor color) {
        Properties properties = Properties.of()
            .mapColor(color)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollission()
            .strength(1.0F)
            .ignitedByLava();

        Supplier<Block> ceiling = REGISTRIES.registerNoItem(name + "_hanging_sign", () -> new CeilingHangingSignBlock(properties, woodType));
        Supplier<Block> wall = REGISTRIES.registerNoItem(name + "_wall_hanging_sign", () -> new WallHangingSignBlock(properties.dropsLike(ceiling.get()), woodType));
        REGISTRIES.registerItem(name + "_hanging_sign", () -> new HangingSignItem(ceiling.get(), wall.get(), new Item.Properties().stacksTo(16)));
        return new Pair<>(ceiling, wall);
    }
    
    public static Pair<Supplier<Block>, Supplier<Block>> torch(String name, Supplier<SimpleParticleType> particle) {
        Properties properties = Properties.of()
            .noCollission()
            .instabreak()
            .lightLevel(state -> 14)
            .sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY);
        
        Supplier<Block> torch = REGISTRIES.registerNoItem(name + "_torch", () -> new LazyTorchBlock(particle, properties));
        Supplier<Block> wall_torch = REGISTRIES.registerNoItem(name + "_wall_torch", () -> new LazyWallTorchBlock(particle, properties.dropsLike(torch.get())));
        REGISTRIES.registerItem(name + "_torch", () -> new StandingAndWallBlockItem(torch.get(), wall_torch.get(), new Item.Properties(), Direction.DOWN));
        return new Pair<>(torch, wall_torch);
    }
    
    private static ToIntFunction<BlockState> litBlockEmission(int value) {
        return state -> state.getValue(BlockStateProperties.LIT) ? value : 0;
    }
}