package com.blackgear.vanillabackport.common.level.blocks.properties;

import com.blackgear.vanillabackport.client.registries.ModSoundTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.ToIntFunction;

public class SharedBlockProperties {
    
    // Miscellaneous
    
    public static final Properties COPPER_BULB = Properties.of()
        .mapColor(Blocks.COPPER_BLOCK.defaultMapColor())
        .strength(3.0F, 6.0F)
        .sound(ModSoundTypes.COPPER_BULB)
        .requiresCorrectToolForDrops()
        .isRedstoneConductor(SharedBlockProperties::never);
    
    public static final Properties COPPER_GRATE = Properties.of()
        .strength(3.0F, 6.0F)
        .sound(ModSoundTypes.COPPER_GRATE)
        .mapColor(MapColor.COLOR_ORANGE)
        .noOcclusion()
        .requiresCorrectToolForDrops()
        .isValidSpawn(SharedBlockProperties::never)
        .isRedstoneConductor(SharedBlockProperties::never)
        .isSuffocating(SharedBlockProperties::never)
        .isViewBlocking(SharedBlockProperties::never);
    
    public static final Properties COPPER_DOOR = Properties.of()
        .mapColor(Blocks.COPPER_BLOCK.defaultMapColor())
        .strength(3.0F, 6.0F)
        .noOcclusion()
        .requiresCorrectToolForDrops()
        .pushReaction(PushReaction.DESTROY);
    
    public static final Properties COPPER_TRAPDOOR = Properties.of()
        .mapColor(Blocks.COPPER_BLOCK.defaultMapColor())
        .strength(3.0F, 6.0F)
        .requiresCorrectToolForDrops()
        .noOcclusion()
        .isValidSpawn(SharedBlockProperties::never);
    
    // The Garden Awakens
    
    public static final Properties PALE_OAK = Properties.of()
        .mapColor(MapColor.QUARTZ)
        .instrument(NoteBlockInstrument.BASS)
        .strength(2.0F, 3.0F)
        .sound(SoundType.WOOD)
        .ignitedByLava();
    
    public static final Properties RESIN_BRICKS = Properties.of()
        .mapColor(MapColor.TERRACOTTA_ORANGE)
        .instrument(NoteBlockInstrument.BASEDRUM)
        .requiresCorrectToolForDrops()
        .sound(ModSoundTypes.RESIN_BRICKS)
        .strength(1.5F, 6.0F);
    
    // Copper Age
    
    public static final Properties COPPER_CHEST = Properties.of()
        .strength(3.0F, 6.0F)
        .sound(SoundType.COPPER)
        .requiresCorrectToolForDrops();
    
    public static final Properties COPPER_GOLEM_STATUE = Properties.of()
        .strength(3.0F, 6.0F)
        .sound(ModSoundTypes.COPPER_GOLEM_STATUE)
        .pushReaction(PushReaction.DESTROY)
        .noOcclusion();
    
    public static final Properties SHELF = Properties.of()
        .instrument(NoteBlockInstrument.BASS)
        .sound(ModSoundTypes.WOODEN_SHELF)
        .strength(2.0F, 3.0F);
    
    // Chaos Cubed
    
    public static final Properties SULFUR = Properties.of()
        .sound(ModSoundTypes.SULFUR)
        .mapColor(MapColor.COLOR_YELLOW)
        .instrument(NoteBlockInstrument.BASEDRUM)
        .requiresCorrectToolForDrops()
        .strength(1.5F, 6.0F);

    public static final Properties CINNABAR = Properties.of()
        .sound(ModSoundTypes.CINNABAR)
        .mapColor(MapColor.COLOR_RED)
        .instrument(NoteBlockInstrument.BASEDRUM)
        .requiresCorrectToolForDrops()
        .strength(1.5F, 6.0F);
    
    // Wilderness Bound
    
    public static final Properties POPLAR = Properties.of()
        .mapColor(MapColor.COLOR_LIGHT_GRAY)
        .instrument(NoteBlockInstrument.BASS)
        .strength(2.0F, 3.0F)
        .sound(SoundType.WOOD)
        .ignitedByLava();
    
    // Miscellaneous
    
    public static final Properties PACKED_ICE_BRICKS = Properties.of()
        .mapColor(MapColor.ICE)
        .instrument(NoteBlockInstrument.CHIME)
        .requiresCorrectToolForDrops()
        .friction(0.6F)
        .strength(0.5F)
        .sound(ModSoundTypes.PACKED_ICE);
    
    public static final Properties SNOW_BRICKS = Properties.of()
        .mapColor(MapColor.SNOW)
        .friction(0.6F)
        .requiresCorrectToolForDrops()
        .strength(0.6F)
        .sound(SoundType.SNOW);
    
    
    // Shared Properties
    
    public static Properties logProperties(MapColor topColor, MapColor sideColor, SoundType sound) {
        return Properties.of()
            .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? topColor : sideColor)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(sound)
            .ignitedByLava();
    }
    
    public static Properties copperBulb(MapColor topColor, ToIntFunction<BlockState> lightEmission) {
        return Properties.of()
            .mapColor(topColor)
            .strength(3.0F, 6.0F)
            .sound(ModSoundTypes.COPPER_BULB)
            .requiresCorrectToolForDrops()
            .isRedstoneConductor(SharedBlockProperties::never)
            .lightLevel(lightEmission);
    }
    
    public static Properties buttonProperties() {
        return Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY);
    }
    
    public static Properties flowerPotProperties() {
        return Properties.of()
            .instabreak()
            .noOcclusion()
            .pushReaction(PushReaction.DESTROY);
    }
    
    public static Properties leavesProperties(SoundType sound) {
        return Properties.of()
            .mapColor(MapColor.COLOR_ORANGE)
            .strength(0.2F)
            .randomTicks()
            .sound(sound)
            .noOcclusion()
            .isValidSpawn(SharedBlockProperties::ocelotOrParrot)
            .isSuffocating(SharedBlockProperties::never)
            .isViewBlocking(SharedBlockProperties::never)
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isRedstoneConductor(SharedBlockProperties::never);
    }
    
    private static Boolean never(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> type) {
        return false;
    }
    
    private static Boolean always(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> type) {
        return true;
    }
    
    private static Boolean ocelotOrParrot(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> type) {
        return type == EntityType.OCELOT || type == EntityType.PARROT;
    }
    
    private static boolean always(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }
    
    private static boolean never(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }
}