package com.blackgear.vanillabackport.client.integrations.rendering;

import com.blackgear.vanillabackport.client.level.renderer.block_entity.*;
import com.blackgear.vanillabackport.client.level.renderer.item.*;
import com.blackgear.vanillabackport.common.level.blocks.CopperChestBlock;
import com.blackgear.vanillabackport.common.level.blocks.CopperGolemStatueBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.Set;

import static com.blackgear.platform.client.GameRendering.*;

@Environment(EnvType.CLIENT)
public class ItemLikeRendering {
    public static void itemLikeRendering(ItemLikeRenderingEvent event) {
        event.simple(BundleRenderer.INSTANCE, BundleRenderer.BUNDLES);
        event.dynamic(SpawnEggRenderer.INSTANCE, SpawnEggRenderer.SPAWN_EGGS);
        event.simple(SpearRenderer.INSTANCE, SpearRenderer.SPEARS);
        event.dynamic(StrawBedItemRenderer.INSTANCE, ModBlocks.STRAW_BED.get());
        
        BuiltInRegistries.ITEM.stream().filter(item -> item instanceof DyeItem).forEach(item -> event.dynamic(DyePaletteRenderer.INSTANCE, item));
        
        BuiltInRegistries.BLOCK.forEach(block -> {
            if (block instanceof CopperChestBlock chest) event.builtin(new CopperChestItemRenderer(chest), chest);
            if (block instanceof CopperGolemStatueBlock statue) event.builtin(new CopperGolemStatueItemRenderer(statue), statue);
        });

        Set<Item> hayBlocks = Set.of(Items.HAY_BLOCK);
        event.simple(
            new BackportedItemRenderer(VanillaBackport.CLIENT_CONFIG.hasModernHayBaleTexture, hayBlocks),
            hayBlocks
        );

        Set<Item> redstoneTorches = Set.of(Items.REDSTONE_TORCH);
        event.simple(
            new BackportedItemRenderer(VanillaBackport.CLIENT_CONFIG.hasModernRedstoneTorchModels, redstoneTorches),
            redstoneTorches
        );
        
        Set<Item> jukeboxBlocks = Set.of(Items.JUKEBOX);
        event.simple(
            new BackportedItemRenderer(VanillaBackport.CLIENT_CONFIG.hasModernJukeboxTexture, jukeboxBlocks),
            jukeboxBlocks
        );

        BuiltInRegistries.ITEM.stream().filter(item -> item instanceof BannerPatternItem).forEach(item -> event.simple(BannerPatternRenderer.INSTANCE, item));

        Set<Item> maps = Set.of(Items.MAP, Items.FILLED_MAP);
        event.simple(new MapRenderer(VanillaBackport.CLIENT_CONFIG.hasModernMapTextures, maps), maps);
    }
    
    public static void blockEntityRendering(BlockEntityRendererEvent event) {
        event.register(ModBlockEntities.TRIAL_SPAWNER.get(), TrialSpawnerRenderer::new);
        event.register(ModBlockEntities.VAULT.get(), VaultRenderer::new);
        event.register(ModBlockEntities.COPPER_CHEST.get(), CopperChestRenderer::new);
        event.register(ModBlockEntities.COPPER_GOLEM_STATUE.get(), CopperGolemStatueRenderer::new);
        event.register(ModBlockEntities.SHELF.get(), ShelfRenderer::new);
    }

    public static void blockRendering(BlockRendererEvent event) {
        //TODO: rework
//        Set<Block> redstoneTorchBlocks = Set.of(Blocks.REDSTONE_TORCH, Blocks.REDSTONE_WALL_TORCH, Blocks.REPEATER, Blocks.COMPARATOR);
//        event.registerRenderer(
//            new BackportedBlockRenderer(VanillaBackport.CLIENT_CONFIG.hasModernRedstoneTorchModels, redstoneTorchBlocks),
//            redstoneTorchBlocks
//        );
//        DynamicBlockRenderingHandler.register(VanillaBackport.CLIENT_CONFIG.hasModernRedstoneTorchModels);
//
//        Set<Block> hayBlocks = Set.of(Blocks.HAY_BLOCK);
//        event.registerRenderer(
//            new BackportedBlockRenderer(VanillaBackport.CLIENT_CONFIG.hasModernHayBaleTexture, hayBlocks),
//            hayBlocks
//        );
//        DynamicBlockRenderingHandler.register(VanillaBackport.CLIENT_CONFIG.hasModernHayBaleTexture);
//
//        Set<Block> jukeboxBlocks = Set.of(Blocks.JUKEBOX);
//        event.registerRenderer(
//            new BackportedBlockRenderer(VanillaBackport.CLIENT_CONFIG.hasModernJukeboxTexture, jukeboxBlocks),
//            jukeboxBlocks
//        );
//        DynamicBlockRenderingHandler.register(VanillaBackport.CLIENT_CONFIG.hasModernJukeboxTexture);
    }

    public static void renderTypes(BlockRendererEvent event) {
        event.register(RenderType.cutoutMipped(),
            ModBlocks.PALE_OAK_LEAVES.get(),
            ModBlocks.RED_POPLAR_LEAVES.get(),
            ModBlocks.ORANGE_POPLAR_LEAVES.get(),
            ModBlocks.YELLOW_POPLAR_LEAVES.get()
        );
        event.register(RenderType.cutout(),
            // Tricky Trials
            ModBlocks.COPPER_GRATE.get(),
            ModBlocks.EXPOSED_COPPER_GRATE.get(),
            ModBlocks.WEATHERED_COPPER_GRATE.get(),
            ModBlocks.OXIDIZED_COPPER_GRATE.get(),
            ModBlocks.WAXED_COPPER_GRATE.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get(),
            ModBlocks.COPPER_DOOR.get(),
            ModBlocks.EXPOSED_COPPER_DOOR.get(),
            ModBlocks.WEATHERED_COPPER_DOOR.get(),
            ModBlocks.OXIDIZED_COPPER_DOOR.get(),
            ModBlocks.WAXED_COPPER_DOOR.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get(),
            ModBlocks.COPPER_TRAPDOOR.get(),
            ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(),
            ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(),
            ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get(),
            ModBlocks.TRIAL_SPAWNER.get(),
            ModBlocks.VAULT.get(),
            
            // The Garden Awakens
            ModBlocks.PALE_MOSS_CARPET.get(),
            ModBlocks.PALE_HANGING_MOSS.get(),
            ModBlocks.OPEN_EYEBLOSSOM.get(),
            ModBlocks.CLOSED_EYEBLOSSOM.get(),
            ModBlocks.POTTED_OPEN_EYEBLOSSOM.get(),
            ModBlocks.POTTED_CLOSED_EYEBLOSSOM.get(),
            ModBlocks.PALE_OAK_SAPLING.get(),
            ModBlocks.POTTED_PALE_OAK_SAPLING.get(),
            ModBlocks.RESIN_CLUMP.get(),
            ModBlocks.PALE_OAK_DOOR.get(),
            ModBlocks.PALE_OAK_TRAPDOOR.get(),
            // Spring to Life
            ModBlocks.BUSH.get(),
            ModBlocks.FIREFLY_BUSH.get(),
            ModBlocks.WILDFLOWERS.get(),
            ModBlocks.LEAF_LITTER.get(),
            ModBlocks.CACTUS_FLOWER.get(),
            ModBlocks.SHORT_DRY_GRASS.get(),
            ModBlocks.TALL_DRY_GRASS.get(),
            // Copper Age
            ModBlocks.COPPER_TORCH.getFirst().get(),
            ModBlocks.COPPER_TORCH.getSecond().get(),
            // Tiny Takeover
            ModBlocks.GOLDEN_DANDELION.get(),
            ModBlocks.POTTED_GOLDEN_DANDELION.get(),
            // Chaos Cubed
            ModBlocks.SULFUR_SPIKE.get(),
            // Wilderness Bound
            ModBlocks.POPLAR_DOOR.get(),
            ModBlocks.POPLAR_TRAPDOOR.get(),
            ModBlocks.POPLAR_SAPLING.get(),
            ModBlocks.POTTED_POPLAR_SAPLING.get(),
            ModBlocks.RED_SHRUB.get(),
            ModBlocks.STRAW_BED.get(),
            // Deep Freeze
            ModBlocks.ICE_CRYSTAL.get(),
            ModBlocks.ICICLE.get()
        );
        event.register(RenderType.translucent(),
            ModBlocks.BRITTLE_ICE.get()
        );
        
        ModBlocks.COPPER_LANTERN.forEach(holder -> event.register(RenderType.cutout(), holder.get()));
        ModBlocks.COPPER_BARS.forEach(holder -> event.register(RenderType.cutout(), holder.get()));
        ModBlocks.COPPER_CHAIN.forEach(holder -> event.register(RenderType.cutout(), holder.get()));
    }
}