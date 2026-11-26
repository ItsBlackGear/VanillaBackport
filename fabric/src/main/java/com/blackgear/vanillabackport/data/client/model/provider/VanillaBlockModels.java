package com.blackgear.vanillabackport.data.client.model.provider;

import com.blackgear.vanillabackport.common.level.blocks.*;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockStateProperties;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.data.client.model.ModModelTemplates;
import com.blackgear.vanillabackport.data.client.model.ModTextureMappings;
import com.blackgear.vanillabackport.data.client.model.ModTexturedModels;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Pair;
import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.*;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class VanillaBlockModels extends BlockModelGenerators {
    private static final Map<Block, TexturedModel> TEXTURED_MODELS = ImmutableMap.<Block, TexturedModel>builder()
        .put(ModBlocks.CHISELED_TUFF_BRICKS.get(), TexturedModel.COLUMN_WITH_WALL.get(ModBlocks.CHISELED_TUFF_BRICKS.get()))
        .put(ModBlocks.CHISELED_TUFF.get(), TexturedModel.COLUMN_WITH_WALL.get(ModBlocks.CHISELED_TUFF.get()))
        .build();
    static final Map<BlockFamily.Variant, BiConsumer<BlockFamilyProvider, Block>> SHAPE_CONSUMERS = ImmutableMap.<BlockFamily.Variant, BiConsumer<BlockFamilyProvider, Block>>builder()
        .put(BlockFamily.Variant.BUTTON, BlockFamilyProvider::button)
        .put(BlockFamily.Variant.DOOR, BlockFamilyProvider::door)
        .put(BlockFamily.Variant.CHISELED, BlockFamilyProvider::fullBlockVariant)
        .put(BlockFamily.Variant.CRACKED, BlockFamilyProvider::fullBlockVariant)
        .put(BlockFamily.Variant.CUSTOM_FENCE, BlockFamilyProvider::customFence)
        .put(BlockFamily.Variant.FENCE, BlockFamilyProvider::fence)
        .put(BlockFamily.Variant.CUSTOM_FENCE_GATE, BlockFamilyProvider::customFenceGate)
        .put(BlockFamily.Variant.FENCE_GATE, BlockFamilyProvider::fenceGate)
        .put(BlockFamily.Variant.SIGN, BlockFamilyProvider::sign)
        .put(BlockFamily.Variant.SLAB, BlockFamilyProvider::slab)
        .put(BlockFamily.Variant.STAIRS, BlockFamilyProvider::stairs)
        .put(BlockFamily.Variant.PRESSURE_PLATE, BlockFamilyProvider::pressurePlate)
        .put(BlockFamily.Variant.TRAPDOOR, BlockFamilyProvider::trapdoor)
        .put(BlockFamily.Variant.WALL, BlockFamilyProvider::wall)
        .build();
    private static final ResourceLocation TEMPLATE_SPAWN_EGG = ModelLocationUtils.decorateItemModelLocation("template_spawn_egg");
    private static final List<Pair<Direction, Function<ResourceLocation, Variant>>> MULTIFACE_GENERATOR = List.of(
        Pair.of(Direction.NORTH, path -> Variant.variant().with(VariantProperties.MODEL, path)),
        Pair.of(Direction.EAST, path -> Variant.variant()
            .with(VariantProperties.MODEL, path)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, true)),
        Pair.of(Direction.SOUTH, path -> Variant.variant()
            .with(VariantProperties.MODEL, path)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
            .with(VariantProperties.UV_LOCK, true)),
        Pair.of(Direction.WEST, path -> Variant.variant()
            .with(VariantProperties.MODEL, path)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, true)),
        Pair.of(Direction.UP, path -> Variant.variant()
            .with(VariantProperties.MODEL, path)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, true)),
        Pair.of(Direction.DOWN, path -> Variant.variant()
            .with(VariantProperties.MODEL, path)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, true))
    );

    public VanillaBlockModels(Consumer<BlockStateGenerator> blockStateOutput, BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput, Consumer<Item> skippedAutoModelsOutput) {
        super(blockStateOutput, modelOutput, skippedAutoModelsOutput);
    }
    
    public BlockFamilyProvider familyBuilder(Block block) {
        TexturedModel texturedModel = TEXTURED_MODELS.getOrDefault(block, TexturedModel.CUBE.get(block));
        return new BlockFamilyProvider(texturedModel.getMapping()).fullBlock(block, texturedModel.getTemplate());
    }

    public void createSpawnEgg(ItemLike item) {
        this.delegateItemModel(item.asItem(), TEMPLATE_SPAWN_EGG);
    }

    public void createMossyCarpet(Block block) {
        ResourceLocation baseModel = TexturedModel.CARPET.create(block, this.modelOutput);
        ResourceLocation tallSideModel = ModTexturedModels.MOSSY_CARPET_SIDE
            .get(block)
            .updateTextures(mapping -> mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side_tall")))
            .createWithSuffix(block, "_side_tall", this.modelOutput);
        ResourceLocation shortSideModel = ModTexturedModels.MOSSY_CARPET_SIDE
            .get(block)
            .updateTextures(mapping -> mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side_small")))
            .createWithSuffix(block, "_side_small", this.modelOutput);

        MultiPartGenerator generator = MultiPartGenerator.multiPart(block);
        Condition.TerminalCondition terminal = Condition.condition().term(MossyCarpetBlock.BASE, false);
        generator.with(Condition.condition().term(MossyCarpetBlock.BASE, true), Variant.variant().with(VariantProperties.MODEL, baseModel));
        generator.with(terminal, Variant.variant().with(VariantProperties.MODEL, baseModel));

        MULTIFACE_GENERATOR.stream().map(Pair::getFirst).forEach(direction -> {
            EnumProperty<WallSide> property = MossyCarpetBlock.getPropertyForFace(direction);
            if (property != null && block.defaultBlockState().hasProperty(property)) {
                terminal.term(property, WallSide.NONE);
            }
        });

        for (Pair<Direction, Function<ResourceLocation, Variant>> pair : MULTIFACE_GENERATOR) {
            Direction direction = pair.getFirst();
            EnumProperty<WallSide> property = MossyCarpetBlock.getPropertyForFace(direction);

            if (property != null) {
                Function<ResourceLocation, Variant> function = pair.getSecond();
                generator.with(Condition.condition().term(property, WallSide.TALL), function.apply(tallSideModel));
                generator.with(Condition.condition().term(property, WallSide.LOW), function.apply(shortSideModel));
                generator.with(terminal, function.apply(tallSideModel));
            }
        }

        this.blockStateOutput.accept(generator);
    }

    public void createHangingMoss(Block block) {
        PropertyDispatch dispatch = PropertyDispatch.property(HangingMossBlock.TIP).generate(value -> {
            String suffix = value ? "_tip" : "";
            TextureMapping textureMapping = TextureMapping.cross(TextureMapping.getBlockTexture(block, suffix));
            ResourceLocation path = TintState.NOT_TINTED.getCross().createWithSuffix(block, suffix, textureMapping, this.modelOutput);
            return Variant.variant().with(VariantProperties.MODEL, path);
        });

        this.createSimpleFlatItemModel(block);
        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
    }

    public void createCreakingHeart(Block block) {
        ResourceLocation base = TexturedModel.COLUMN_ALT.create(block, this.modelOutput);
        ResourceLocation baseSide = TexturedModel.COLUMN_HORIZONTAL_ALT.create(block, this.modelOutput);
        ResourceLocation awake = this.createCreakingHeartModel(TexturedModel.COLUMN_ALT, block, "_awake");
        ResourceLocation awakeSide = this.createCreakingHeartModel(TexturedModel.COLUMN_HORIZONTAL_ALT, block, "_awake");
        ResourceLocation dormant = this.createCreakingHeartModel(TexturedModel.COLUMN_ALT, block, "_dormant");
        ResourceLocation dormantSide = this.createCreakingHeartModel(TexturedModel.COLUMN_HORIZONTAL_ALT, block, "_dormant");

        PropertyDispatch state = PropertyDispatch.properties(BlockStateProperties.AXIS, CreakingHeartBlock.STATE)
            .select(Direction.Axis.Y, CreakingHeartState.UPROOTED, createVariant(base, VariantProperties.Rotation.R0, VariantProperties.Rotation.R0))
            .select(Direction.Axis.Z, CreakingHeartState.UPROOTED, createVariant(baseSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R0))
            .select(Direction.Axis.X, CreakingHeartState.UPROOTED, createVariant(baseSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R90))
            .select(Direction.Axis.Y, CreakingHeartState.DORMANT, createVariant(dormant, VariantProperties.Rotation.R0, VariantProperties.Rotation.R0))
            .select(Direction.Axis.Z, CreakingHeartState.DORMANT, createVariant(dormantSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R0))
            .select(Direction.Axis.X, CreakingHeartState.DORMANT, createVariant(dormantSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R90))
            .select(Direction.Axis.Y, CreakingHeartState.AWAKE, createVariant(awake, VariantProperties.Rotation.R0, VariantProperties.Rotation.R0))
            .select(Direction.Axis.Z, CreakingHeartState.AWAKE, createVariant(awakeSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R0))
            .select(Direction.Axis.X, CreakingHeartState.AWAKE, createVariant(awakeSide, VariantProperties.Rotation.R90, VariantProperties.Rotation.R90));

        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(state));
    }

    private Variant createVariant(ResourceLocation model, VariantProperties.Rotation xRot, VariantProperties.Rotation yRot) {
        Variant variant = Variant.variant().with(VariantProperties.MODEL, model);

        if (xRot != VariantProperties.Rotation.R0) variant = variant.with(VariantProperties.X_ROT, xRot);
        if (yRot != VariantProperties.Rotation.R0) variant = variant.with(VariantProperties.Y_ROT, yRot);

        return variant;
    }

    private ResourceLocation createCreakingHeartModel(TexturedModel.Provider provider, Block block, String suffix) {
        return provider.updateTexture(mapping -> mapping
            .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, suffix))
            .put(TextureSlot.END, TextureMapping.getBlockTexture(block, "_top" + suffix))
        ).createWithSuffix(block, suffix, this.modelOutput);
    }

    public void createMultiface(Block block, Item item) {
        this.createSimpleFlatItemModel(item);
        ResourceLocation model = ModelLocationUtils.getModelLocation(block);
        MultiPartGenerator generator = MultiPartGenerator.multiPart(block);

        Condition.TerminalCondition terminalCondition = Util.make(
            Condition.condition(),
            condition -> BlockModelGenerators.MULTIFACE_GENERATOR.stream()
                .map(Pair::getFirst)
                .forEach((facingDirection) -> {
                    if (block.defaultBlockState().hasProperty(facingDirection)) {
                        condition.term(facingDirection, false);
                    }
                })
        );

        for(Pair<BooleanProperty, Function<ResourceLocation, Variant>> pair : BlockModelGenerators.MULTIFACE_GENERATOR) {
            BooleanProperty booleanProperty = pair.getFirst();
            Function<ResourceLocation, Variant> function = pair.getSecond();
            if (block.defaultBlockState().hasProperty(booleanProperty)) {
                generator.with(Condition.condition().term(booleanProperty, true), function.apply(model));
                generator.with(terminalCondition, function.apply(model));
            }
        }

        this.blockStateOutput.accept(generator);
    }

    public void createDriedGhastBlock() {
        ResourceLocation model = ModelLocationUtils.getModelLocation(ModBlocks.DRIED_GHAST.get(), "_hydration_0");
        this.delegateItemModel(ModBlocks.DRIED_GHAST.get(), model);
        Function<Integer, ResourceLocation> hydrationModel = level -> {
            String suffix = switch (level) {
                case 1 -> "_hydration_1";
                case 2 -> "_hydration_2";
                case 3 -> "_hydration_3";
                default -> "_hydration_0";
            };
            TextureMapping mapping = ModTextureMappings.driedGhast(suffix);
            return ModModelTemplates.DRIED_GHAST.createWithSuffix(ModBlocks.DRIED_GHAST.get(), suffix, mapping, this.modelOutput);
        };

        this.blockStateOutput
            .accept(
                MultiVariantGenerator.multiVariant(ModBlocks.DRIED_GHAST.get())
                    .with(PropertyDispatch.property(DriedGhastBlock.HYDRATION_LEVEL).generate(level -> Variant.variant().with(VariantProperties.MODEL, hydrationModel.apply(level))))
                    .with(BlockModelGenerators.createHorizontalFacingDispatch())
            );
    }

    public void createLeafLitter(Block block) {
        ResourceLocation resourceLocation = ModTexturedModels.LEAF_LITTER_1.create(block, this.modelOutput);
        ResourceLocation resourceLocation2 = ModTexturedModels.LEAF_LITTER_2.create(block, this.modelOutput);
        ResourceLocation resourceLocation3 = ModTexturedModels.LEAF_LITTER_3.create(block, this.modelOutput);
        ResourceLocation resourceLocation4 = ModTexturedModels.LEAF_LITTER_4.create(block, this.modelOutput);
        this.createSimpleFlatItemModel(block.asItem());
        this.blockStateOutput.accept(
            MultiPartGenerator.multiPart(block)
                .with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 1)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 1)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 1)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 1)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 2, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation2)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 2, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation2)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 2, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation2)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 2, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation2)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation3)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation3)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation3)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 3)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation3)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 4)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation4)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 4)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation4)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 4)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation4)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                ).with(
                    Condition.condition()
                        .term(ModBlockStateProperties.SEGMENT_AMOUNT, 4)
                        .term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
                    Variant.variant()
                        .with(VariantProperties.MODEL, resourceLocation4)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                )
        );
    }

    public void createSpeleothem(Block block) {
        this.skipAutoItemBlock(block);
        PropertyDispatch.C2<Direction, DripstoneThickness> generator = PropertyDispatch.properties(BlockStateProperties.VERTICAL_DIRECTION, BlockStateProperties.DRIPSTONE_THICKNESS);

        for (DripstoneThickness thickness : DripstoneThickness.values()) {
            generator.select(Direction.UP, thickness, this.createSpeleothemVariant(Direction.UP, thickness, block));
        }

        for (DripstoneThickness thickness : DripstoneThickness.values()) {
            generator.select(Direction.DOWN, thickness, this.createSpeleothemVariant(Direction.DOWN, thickness, block));
        }

        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(generator));
    }

    private Variant createSpeleothemVariant(Direction direction, DripstoneThickness thickness, Block block) {
        String suffix = "_" + direction.getSerializedName() + "_" + thickness.getSerializedName();
        TextureMapping texture = TextureMapping.cross(TextureMapping.getBlockTexture(block, suffix));
        return Variant.variant().with(VariantProperties.MODEL, net.minecraft.data.models.model.ModelTemplates.POINTED_DRIPSTONE.createWithSuffix(block, suffix, texture, this.modelOutput));
    }
    
    public void createIcicle() {
        Block block = ModBlocks.ICICLE.get();
        PropertyDispatch.C3<Direction, DripstoneThickness, Boolean> generator = PropertyDispatch.properties(BlockStateProperties.VERTICAL_DIRECTION, BlockStateProperties.DRIPSTONE_THICKNESS, BlockStateProperties.ATTACHED);
        ResourceLocation topTexture = TextureMapping.getBlockTexture(block, "_top");
        ResourceLocation sideTexture = TextureMapping.getBlockTexture(block, "_side");
        
        for (DripstoneThickness speleothemThickness : DripstoneThickness.values()) {
            String thicknessSuffix = "_" + Direction.DOWN.getSerializedName() + "_" + speleothemThickness.getSerializedName();
            ResourceLocation thicknessTexture = TextureMapping.getBlockTexture(block, thicknessSuffix);
            TextureMapping mapping = TextureMapping.cross(thicknessTexture);
            TextureMapping baseMapping = new TextureMapping()
                .put(TextureSlot.CROSS, thicknessTexture)
                .put(TextureSlot.TOP, topTexture)
                .put(TextureSlot.SIDE, sideTexture);
            ResourceLocation icicleTemplate = ModModelTemplates.ICICLE.createWithSuffix(block, thicknessSuffix, mapping, this.modelOutput);
            ResourceLocation icicleBaseTemplate = ModModelTemplates.ICICLE_BASE.createWithSuffix(block, thicknessSuffix + "_base", baseMapping, this.modelOutput);
            generator.select(Direction.DOWN, speleothemThickness, false, Variant.variant().with(VariantProperties.MODEL, icicleTemplate));
            generator.select(Direction.DOWN, speleothemThickness, true, Variant.variant().with(VariantProperties.MODEL, icicleBaseTemplate).with(VariantProperties.UV_LOCK, true));
            generator.select(Direction.UP, speleothemThickness, false, Variant.variant().with(VariantProperties.MODEL, icicleTemplate).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180));
            generator.select(Direction.UP, speleothemThickness, true, Variant.variant().with(VariantProperties.MODEL, icicleBaseTemplate).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180));
        }
        
        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(generator));
    }
    
    private void createCrackingIce(Block block) {
        this.blockStateOutput
            .accept(
                MultiVariantGenerator.multiVariant(block)
                    .with(
                        PropertyDispatch.property(BlockStateProperties.AGE_3)
                            .select(0, Variant.variant().with(VariantProperties.MODEL, this.createSuffixedVariant(block, "_0", ModelTemplates.CUBE_ALL, TextureMapping::cube)))
                            .select(1, Variant.variant().with(VariantProperties.MODEL, this.createSuffixedVariant(block, "_1", ModelTemplates.CUBE_ALL, TextureMapping::cube)))
                            .select(2, Variant.variant().with(VariantProperties.MODEL, this.createSuffixedVariant(block, "_2", ModelTemplates.CUBE_ALL, TextureMapping::cube)))
                            .select(3, Variant.variant().with(VariantProperties.MODEL, this.createSuffixedVariant(block, "_3", ModelTemplates.CUBE_ALL, TextureMapping::cube)))
                    )
            );
    }
    
    public void createBrittleIce() {
        this.createCrackingIce(ModBlocks.BRITTLE_ICE.get());
        this.delegateItemModel(ModBlocks.BRITTLE_ICE.get(), ModelLocationUtils.getModelLocation(ModBlocks.BRITTLE_ICE.get(), "_0"));
    }
    
    public void createChest(Block chest, Block particles) {
        BlockEntityModelGenerator generator = new BlockEntityModelGenerator(ModelLocationUtils.getModelLocation(chest), particles);
        generator.createWithoutBlockItem(chest);
        
        ModModelTemplates.CHEST.create(ModelLocationUtils.getModelLocation(chest.asItem()), TextureMapping.particle(particles), this.modelOutput);
    }
    
    public void createCopperGolemStatue(Block block, Block particle) {
        BlockEntityModelGenerator generator = new BlockEntityModelGenerator(ModelLocationUtils.getModelLocation(block), particle);
        generator.createWithoutBlockItem(block);
        
        ModModelTemplates.COPPER_GOLEM_STATUE.create(ModelLocationUtils.getModelLocation(block.asItem()), TextureMapping.particle(particle), this.modelOutput);
    }
    
    public void createCopperChain(Block unwaxed, Block waxed) {
        ResourceLocation block = ModTexturedModels.CHAIN.create(unwaxed, this.modelOutput);
        this.createAxisAlignedPillarBlockCustomModel(unwaxed, block);
        this.createAxisAlignedPillarBlockCustomModel(waxed, block);
        ResourceLocation item = ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(unwaxed.asItem()), TextureMapping.layer0(unwaxed.asItem()), this.modelOutput);
        this.delegateItemModel(waxed.asItem(), item);
    }
    
    public void createCopperBars(Block unwaxed, Block waxed) {
        TextureMapping textures = ModTextureMappings.bars(unwaxed);
        ResourceLocation postEndResource = ModModelTemplates.BARS_POST_ENDS.create(unwaxed, textures, this.modelOutput);
        ResourceLocation postResource = ModModelTemplates.BARS_POST.create(unwaxed, textures, this.modelOutput);
        ResourceLocation capResource = ModModelTemplates.BARS_CAP.create(unwaxed, textures, this.modelOutput);
        ResourceLocation capAltResource = ModModelTemplates.BARS_CAP_ALT.create(unwaxed, textures, this.modelOutput);
        ResourceLocation sideResource = ModModelTemplates.BARS_POST_SIDE.create(unwaxed, textures, this.modelOutput);
        ResourceLocation sideAltResource = ModModelTemplates.BARS_POST_SIDE_ALT.create(unwaxed, textures, this.modelOutput);
        this.createBars(unwaxed, postEndResource, postResource, capResource, capAltResource, sideResource, sideAltResource);
        this.createBars(waxed, postEndResource, postResource, capResource, capAltResource, sideResource, sideAltResource);
        this.createSimpleFlatItemModel(unwaxed);
        this.delegateItemModel(waxed, ModelLocationUtils.getModelLocation(unwaxed.asItem()));
    }
    
    private void createBars(Block block, ResourceLocation postEnd, ResourceLocation post, ResourceLocation cap, ResourceLocation capAlt, ResourceLocation side, ResourceLocation sideAlt) {
        this.blockStateOutput
            .accept(
                MultiPartGenerator.multiPart(block)
                    .with(Variant.variant().with(VariantProperties.MODEL, postEnd))
                    .with(
                        Condition.condition()
                            .term(BlockStateProperties.NORTH, false)
                            .term(BlockStateProperties.EAST, false)
                            .term(BlockStateProperties.SOUTH, false)
                            .term(BlockStateProperties.WEST, false),
                        Variant.variant().with(VariantProperties.MODEL, post)
                    )
                    .with(
                        Condition.condition()
                            .term(BlockStateProperties.NORTH, true)
                            .term(BlockStateProperties.EAST, false)
                            .term(BlockStateProperties.SOUTH, false)
                            .term(BlockStateProperties.WEST, false),
                        Variant.variant().with(VariantProperties.MODEL, cap)
                    )
                    .with(
                        Condition.condition()
                            .term(BlockStateProperties.NORTH, false)
                            .term(BlockStateProperties.EAST, true)
                            .term(BlockStateProperties.SOUTH, false)
                            .term(BlockStateProperties.WEST, false),
                        Variant.variant().with(VariantProperties.MODEL, cap).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                    )
                    .with(
                        Condition.condition()
                            .term(BlockStateProperties.NORTH, false)
                            .term(BlockStateProperties.EAST, false)
                            .term(BlockStateProperties.SOUTH, true)
                            .term(BlockStateProperties.WEST, false),
                        Variant.variant().with(VariantProperties.MODEL, capAlt)
                    )
                    .with(
                        Condition.condition()
                            .term(BlockStateProperties.NORTH, false)
                            .term(BlockStateProperties.EAST, false)
                            .term(BlockStateProperties.SOUTH, false)
                            .term(BlockStateProperties.WEST, true),
                        Variant.variant().with(VariantProperties.MODEL, capAlt).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                    )
                    .with(
                        Condition.condition().term(BlockStateProperties.NORTH, true),
                        Variant.variant().with(VariantProperties.MODEL, side)
                    )
                    .with(
                        Condition.condition().term(BlockStateProperties.EAST, true),
                        Variant.variant().with(VariantProperties.MODEL, side).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                    )
                    .with(
                        Condition.condition().term(BlockStateProperties.SOUTH, true),
                        Variant.variant().with(VariantProperties.MODEL, sideAlt)
                    )
                    .with(
                        Condition.condition().term(BlockStateProperties.WEST, true),
                        Variant.variant().with(VariantProperties.MODEL, sideAlt).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                    )
            );
    }
    
    public void createVault() {
        Block block = ModBlocks.VAULT.get();
        TextureMapping inactiveTextures = ModTextureMappings.vault(block, "_front_off", "_side_off", "_top", "_bottom");
        TextureMapping activeTextures = ModTextureMappings.vault(block, "_front_on", "_side_on", "_top", "_bottom");
        TextureMapping unlockingTextures = ModTextureMappings.vault(block, "_front_ejecting", "_side_on", "_top", "_bottom");
        TextureMapping ejectingRewardTextures = ModTextureMappings.vault(block, "_front_ejecting", "_side_on", "_top_ejecting", "_bottom");
        ResourceLocation inactive = ModModelTemplates.VAULT.create(block, inactiveTextures, this.modelOutput);
        ResourceLocation active = ModModelTemplates.VAULT.createWithSuffix(block, "_active", activeTextures, this.modelOutput);
        ResourceLocation unlocking = ModModelTemplates.VAULT.createWithSuffix(block, "_unlocking", unlockingTextures, this.modelOutput);
        ResourceLocation ejectingReward = ModModelTemplates.VAULT.createWithSuffix(block, "_ejecting_reward", ejectingRewardTextures, this.modelOutput);
        TextureMapping inactiveTexturesOminous = ModTextureMappings.vault(block, "_front_off_ominous", "_side_off_ominous", "_top_ominous", "_bottom_ominous");
        TextureMapping activeTextureOminous = ModTextureMappings.vault(block, "_front_on_ominous", "_side_on_ominous", "_top_ominous", "_bottom_ominous");
        TextureMapping unlockingTexturesOminous = ModTextureMappings.vault(block, "_front_ejecting_ominous", "_side_on_ominous", "_top_ominous", "_bottom_ominous");
        TextureMapping ejectingRewardTexturesOminous = ModTextureMappings.vault(block, "_front_ejecting_ominous", "_side_on_ominous", "_top_ejecting_ominous", "_bottom_ominous");
        ResourceLocation inactiveOminous = ModModelTemplates.VAULT.createWithSuffix(block, "_ominous", inactiveTexturesOminous, this.modelOutput);
        ResourceLocation activeOminous = ModModelTemplates.VAULT.createWithSuffix(block, "_active_ominous", activeTextureOminous, this.modelOutput);
        ResourceLocation unlockingOminous = ModModelTemplates.VAULT.createWithSuffix(block, "_unlocking_ominous", unlockingTexturesOminous, this.modelOutput);
        ResourceLocation ejectingRewardOminous = ModModelTemplates.VAULT.createWithSuffix(block, "_ejecting_reward_ominous", ejectingRewardTexturesOminous, this.modelOutput);
        this.delegateItemModel(block, inactive);
        this.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block)
                .with(createHorizontalFacingDispatch())
                .with(PropertyDispatch.properties(VaultBlock.STATE, VaultBlock.OMINOUS).generate((state, ominous) -> switch (state) {
                    case INACTIVE -> Variant.variant().with(VariantProperties.MODEL, ominous ? inactiveOminous : inactive);
                    case ACTIVE -> Variant.variant().with(VariantProperties.MODEL, ominous ? activeOminous : active);
                    case UNLOCKING -> Variant.variant().with(VariantProperties.MODEL, ominous ? unlockingOminous : unlocking);
                    case EJECTING -> Variant.variant().with(VariantProperties.MODEL, ominous ? ejectingRewardOminous : ejectingReward);
                }))
        );
    }
    
    public void createCrafterBlock() {
        ResourceLocation off = ModelLocationUtils.getModelLocation(ModBlocks.CRAFTER.get());
        ResourceLocation triggered = ModelLocationUtils.getModelLocation(ModBlocks.CRAFTER.get(), "_triggered");
        ResourceLocation crafting = ModelLocationUtils.getModelLocation(ModBlocks.CRAFTER.get(), "_crafting");
        ResourceLocation craftingTriggered = ModelLocationUtils.getModelLocation(ModBlocks.CRAFTER.get(), "_crafting_triggered");
        this.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(ModBlocks.CRAFTER.get())
                .with(PropertyDispatch.property(BlockStateProperties.ORIENTATION).generate(frontAndTop -> this.applyRotation(frontAndTop, Variant.variant())))
                .with(
                    PropertyDispatch.properties(BlockStateProperties.TRIGGERED, CrafterBlock.CRAFTING)
                        .select(false, false, Variant.variant().with(VariantProperties.MODEL, off))
                        .select(true, true, Variant.variant().with(VariantProperties.MODEL, craftingTriggered))
                        .select(true, false, Variant.variant().with(VariantProperties.MODEL, triggered))
                        .select(false, true, Variant.variant().with(VariantProperties.MODEL, crafting))
                )
        );
    }
    
    public void createTrialSpawner() {
        Block block = ModBlocks.TRIAL_SPAWNER.get();
        TextureMapping inactiveTextures = ModTextureMappings.trialSpawner(block, "_side_inactive", "_top_inactive");
        TextureMapping activeTextures = ModTextureMappings.trialSpawner(block, "_side_active", "_top_active");
        TextureMapping ejectingRewardTextures = ModTextureMappings.trialSpawner(block, "_side_active", "_top_ejecting_reward");
        TextureMapping ominousInactiveTextures = ModTextureMappings.trialSpawner(block, "_side_inactive_ominous", "_top_inactive_ominous");
        TextureMapping ominousActiveTextures = ModTextureMappings.trialSpawner(block, "_side_active_ominous", "_top_active_ominous");
        TextureMapping ominousEjectingRewardTextures = ModTextureMappings.trialSpawner(block, "_side_active_ominous", "_top_ejecting_reward_ominous");
        ResourceLocation inactive = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.create(block, inactiveTextures, this.modelOutput);
        ResourceLocation active = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.createWithSuffix(block, "_active", activeTextures, this.modelOutput);
        ResourceLocation ejectingReward = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.createWithSuffix(block, "_ejecting_reward", ejectingRewardTextures, this.modelOutput);
        ResourceLocation ominousInactive = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.createWithSuffix(block, "_inactive_ominous", ominousInactiveTextures, this.modelOutput);
        ResourceLocation ominousActive = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.createWithSuffix(block, "_active_ominous", ominousActiveTextures, this.modelOutput);
        ResourceLocation ominousEjectingReward = ModModelTemplates.CUBE_BOTTOM_TOP_INNER_FACES.createWithSuffix(block, "_ejecting_reward_ominous", ominousEjectingRewardTextures, this.modelOutput);
        this.delegateItemModel(block, inactive);
        this.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block)
                .with(
                    PropertyDispatch.properties(ModBlockStateProperties.TRIAL_SPAWNER_STATE, ModBlockStateProperties.OMINOUS)
                        .generate(
                            (state, ominous) -> switch (state) {
                                case INACTIVE, COOLDOWN -> Variant.variant().with(VariantProperties.MODEL, ominous ? ominousInactive : inactive);
                                case WAITING_FOR_PLAYERS, ACTIVE, WAITING_FOR_REWARD_EJECTION -> Variant.variant().with(VariantProperties.MODEL, ominous ? ominousActive : active);
                                case EJECTING_REWARD -> Variant.variant().with(VariantProperties.MODEL, ominous ? ominousEjectingReward : ejectingReward);
                            }
                        )
                )
        );
    }
    
    public void createCopperBulb(Block bulbBlock) {
        ResourceLocation baseModel = ModelTemplates.CUBE_ALL.create(bulbBlock, TextureMapping.cube(bulbBlock), this.modelOutput);
        ResourceLocation baseModelPowered = this.createSuffixedVariant(bulbBlock, "_powered", ModelTemplates.CUBE_ALL, TextureMapping::cube);
        ResourceLocation litModel = this.createSuffixedVariant(bulbBlock, "_lit", ModelTemplates.CUBE_ALL, TextureMapping::cube);
        ResourceLocation litModelPowered = this.createSuffixedVariant(bulbBlock, "_lit_powered", ModelTemplates.CUBE_ALL, TextureMapping::cube);
        this.blockStateOutput.accept(this.createCopperBulb(bulbBlock, baseModel, litModel, baseModelPowered, litModelPowered));
    }
    
    private BlockStateGenerator createCopperBulb(Block bulbBlock, ResourceLocation unlit, ResourceLocation unlitPowered, ResourceLocation lit, ResourceLocation litPowered) {
        return MultiVariantGenerator.multiVariant(bulbBlock)
            .with(PropertyDispatch.properties(BlockStateProperties.LIT, BlockStateProperties.POWERED)
                .generate((emittingLight, powered) -> emittingLight
                    ? Variant.variant().with(VariantProperties.MODEL, powered ? litPowered : unlitPowered)
                    : Variant.variant().with(VariantProperties.MODEL, powered ? lit : unlit)
                )
            );
    }
    
    public void copyCopperBulbModel(Block bulbBlock, Block sourceBlock) {
        ResourceLocation baseModel = ModelLocationUtils.getModelLocation(bulbBlock);
        ResourceLocation baseModelPowered = ModelLocationUtils.getModelLocation(bulbBlock, "_powered");
        ResourceLocation litModel = ModelLocationUtils.getModelLocation(bulbBlock, "_lit");
        ResourceLocation litModelPowered = ModelLocationUtils.getModelLocation(bulbBlock, "_lit_powered");
        this.delegateItemModel(sourceBlock, ModelLocationUtils.getModelLocation(bulbBlock.asItem()));
        this.blockStateOutput.accept(this.createCopperBulb(sourceBlock, baseModel, litModel, baseModelPowered, litModelPowered));
    }
    
    public void copyDoorModel(Block doorBlock, Block sourceBlock) {
        ResourceLocation doorBottomLeft = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_BOTTOM_LEFT.suffix.orElse(""));
        ResourceLocation doorBottomLeftOpen = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_BOTTOM_LEFT_OPEN.suffix.orElse(""));
        ResourceLocation doorBottomRight = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_BOTTOM_RIGHT.suffix.orElse(""));
        ResourceLocation doorBottomRightOpen = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_BOTTOM_RIGHT_OPEN.suffix.orElse(""));
        ResourceLocation doorTopLeft = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_TOP_LEFT.suffix.orElse(""));
        ResourceLocation doorTopLeftOpen = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_TOP_LEFT_OPEN.suffix.orElse(""));
        ResourceLocation doorTopRight = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_TOP_RIGHT.suffix.orElse(""));
        ResourceLocation doorTopRightOpen = ModelLocationUtils.getModelLocation(doorBlock, ModelTemplates.DOOR_TOP_RIGHT_OPEN.suffix.orElse(""));
        this.delegateItemModel(sourceBlock, ModelLocationUtils.getModelLocation(doorBlock.asItem()));
        this.blockStateOutput.accept(createDoor(sourceBlock, doorBottomLeft, doorBottomLeftOpen, doorBottomRight, doorBottomRightOpen, doorTopLeft, doorTopLeftOpen, doorTopRight, doorTopRightOpen));
    }
    
    public void copyTrapdoorModel(Block trapdoorBlock, Block sourceBlock) {
        ResourceLocation top = ModelLocationUtils.getModelLocation(trapdoorBlock, ModelTemplates.TRAPDOOR_TOP.suffix.orElse(""));
        ResourceLocation bottom = ModelLocationUtils.getModelLocation(trapdoorBlock, ModelTemplates.TRAPDOOR_BOTTOM.suffix.orElse(""));
        ResourceLocation open = ModelLocationUtils.getModelLocation(trapdoorBlock, ModelTemplates.TRAPDOOR_OPEN.suffix.orElse(""));
        this.delegateItemModel(sourceBlock, ModelLocationUtils.getModelLocation(trapdoorBlock.asItem()));
        this.blockStateOutput.accept(createTrapdoor(sourceBlock, top, bottom, open));
    }
    
    public void createLightningRod(Block unwaxed, Block waxed) {
        if (unwaxed == null) {
            ResourceLocation on = ModelLocationUtils.getModelLocation(Blocks.LIGHTNING_ROD, "_on");
            ResourceLocation off = ModelLocationUtils.getModelLocation(Blocks.LIGHTNING_ROD);
            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(waxed, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(waxed))).with(this.createColumnWithFacing()).with(createBooleanModelDispatch(BlockStateProperties.POWERED, on, off)));
            this.delegateItemModel(waxed, ModelLocationUtils.getModelLocation(Blocks.LIGHTNING_ROD.asItem()));
        } else {
            ResourceLocation on = ModelLocationUtils.getModelLocation(Blocks.LIGHTNING_ROD, "_on");
            ResourceLocation off = ModModelTemplates.LIGHTNING_ROD.create(unwaxed, TextureMapping.defaultTexture(unwaxed), this.modelOutput);
            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(unwaxed, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(unwaxed))).with(this.createColumnWithFacing()).with(createBooleanModelDispatch(BlockStateProperties.POWERED, on, off)));
            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(waxed, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(waxed))).with(this.createColumnWithFacing()).with(createBooleanModelDispatch(BlockStateProperties.POWERED, on, off)));
            this.delegateItemModel(waxed, ModelLocationUtils.getModelLocation(unwaxed.asItem()));
        }
    }
    
    public void createCopperLantern(Block unwaxed, Block waxed) {
        ResourceLocation ground = TexturedModel.LANTERN.create(unwaxed, this.modelOutput);
        ResourceLocation hanging = TexturedModel.HANGING_LANTERN.create(unwaxed, this.modelOutput);
        this.createSimpleFlatItemModel(unwaxed.asItem());
        this.delegateItemModel(waxed, ModelLocationUtils.getModelLocation(unwaxed.asItem()));
        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(unwaxed).with(createBooleanModelDispatch(BlockStateProperties.HANGING, hanging, ground)));
        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(waxed).with(createBooleanModelDispatch(BlockStateProperties.HANGING, hanging, ground)));
    }
    
    public final void createShelf(final Block block, final Block particle) {
        TextureMapping mapping = new TextureMapping()
            .put(TextureSlot.ALL, TextureMapping.getBlockTexture(block))
            .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particle));
        MultiPartGenerator generator = MultiPartGenerator.multiPart(block);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_BODY, null, null);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_UNPOWERED, false, null);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_UNCONNECTED, true, SideChainPart.UNCONNECTED);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_LEFT, true, SideChainPart.LEFT);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_CENTER, true, SideChainPart.CENTER);
        this.addShelfPart(block, mapping, generator, ModModelTemplates.SHELF_RIGHT, true, SideChainPart.RIGHT);
        this.blockStateOutput.accept(generator);
        this.delegateItemModel(block, ModModelTemplates.SHELF_INVENTORY.create(block, mapping, this.modelOutput));
    }
    
    public final void addShelfPart(
        final Block block,
        final TextureMapping mapping,
        final MultiPartGenerator generator,
        final ModelTemplate template,
        @Nullable final Boolean isPowered,
        @Nullable final SideChainPart sideChainPart
    ) {
        ResourceLocation modelLocation = template.create(block, mapping, this.modelOutput);
        forEachHorizontalDirection((direction, rotation) -> {
            Variant variant = Variant.variant()
                .with(VariantProperties.MODEL, modelLocation)
                .with(VariantProperties.Y_ROT, rotation);
            generator.with(shelfCondition(direction, isPowered, sideChainPart), variant);
        });
    }
    
    public static void forEachHorizontalDirection(BiConsumer<Direction, VariantProperties.Rotation> consumer) {
        List.of(Pair.of(Direction.NORTH, VariantProperties.Rotation.R0), Pair.of(Direction.EAST, VariantProperties.Rotation.R90), Pair.of(Direction.SOUTH, VariantProperties.Rotation.R180), Pair.of(Direction.WEST, VariantProperties.Rotation.R270))
            .forEach(pair -> {
                Direction direction = pair.getFirst();
                VariantProperties.Rotation rotation = pair.getSecond();
                consumer.accept(direction, rotation);
            });
    }
    
    public static Condition shelfCondition(Direction direction, @Nullable Boolean isPowered, @Nullable SideChainPart sideChainPart) {
        Condition.TerminalCondition facing = Condition.condition().term(BlockStateProperties.HORIZONTAL_FACING, direction);
        if (isPowered == null) {
            return facing;
        } else {
            Condition.TerminalCondition powered = Condition.condition().term(BlockStateProperties.POWERED, isPowered);
            return sideChainPart != null ? Condition.and(facing, powered, Condition.condition().term(ModBlockStateProperties.SIDE_CHAIN_PART, sideChainPart)) : Condition.and(facing, powered);
        }
    }
    
    public void createShelfMushroom() {
        ResourceLocation shelfMushroom = ModelLocationUtils.getModelLocation(ModBlocks.SHELF_MUSHROOM.get(), "_stage0");
        this.delegateItemModel(ModBlocks.SHELF_MUSHROOM.get(), shelfMushroom);
        this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(ModBlocks.SHELF_MUSHROOM.get())
            .with(PropertyDispatch.property(BlockStateProperties.AGE_1)
                .select(0, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(ModBlocks.SHELF_MUSHROOM.get(), "_stage0")))
                .select(1, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(ModBlocks.SHELF_MUSHROOM.get(), "_stage1"))))
            .with(createHorizontalFacingDispatch())
        );
    }
    
    public void createStrawBed() {
        Block strawBed = ModBlocks.STRAW_BED.get();
        ResourceLocation head = ModelLocationUtils.getModelLocation(strawBed, "_head");
        ResourceLocation foot = ModelLocationUtils.getModelLocation(strawBed, "_foot");
        this.skipAutoItemBlock(strawBed);
        this.blockStateOutput.accept(createStrawBed(strawBed, head, foot));
    }
    
    private static MultiVariantGenerator createStrawBed(Block block, ResourceLocation headModelLocation, ResourceLocation footModelLocation) {
        return MultiVariantGenerator.multiVariant(block)
            .with(
                PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.BED_PART)
                    .select(Direction.NORTH, BedPart.HEAD, Variant.variant().with(VariantProperties.MODEL, headModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, BedPart.HEAD, Variant.variant().with(VariantProperties.MODEL, headModelLocation))
                    .select(Direction.EAST, BedPart.HEAD, Variant.variant().with(VariantProperties.MODEL, headModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, BedPart.HEAD, Variant.variant().with(VariantProperties.MODEL, headModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                    .select(Direction.NORTH, BedPart.FOOT, Variant.variant().with(VariantProperties.MODEL, footModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, BedPart.FOOT, Variant.variant().with(VariantProperties.MODEL, footModelLocation))
                    .select(Direction.EAST, BedPart.FOOT, Variant.variant().with(VariantProperties.MODEL, footModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, BedPart.FOOT, Variant.variant().with(VariantProperties.MODEL, footModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
            );
    }
    
    public void createDoubleSlab(Block block, Block slab) {
        TextureMapping blockTextures = TextureMapping.cube(block);
        TextureMapping slabTextures = TextureMapping.column(TextureMapping.getBlockTexture(slab, "_side"), blockTextures.get(TextureSlot.TOP));
        ResourceLocation bottom = ModelTemplates.SLAB_BOTTOM.create(slab, slabTextures, this.modelOutput);
        ResourceLocation top = ModelTemplates.SLAB_TOP.create(slab, slabTextures, this.modelOutput);
        ResourceLocation doubleSlab = ModelTemplates.CUBE_COLUMN.createWithOverride(slab, "_double", slabTextures, this.modelOutput);
        this.blockStateOutput.accept(createSlab(slab, bottom, top, doubleSlab));
    }
    
    public class BlockFamilyProvider {
        private final TextureMapping mapping;
        private final Map<ModelTemplate, ResourceLocation> models = Maps.newHashMap();
        @Nullable
        private BlockFamily family;
        @Nullable
        private ResourceLocation fullBlock;
        
        public BlockFamilyProvider(TextureMapping mapping) {
            this.mapping = mapping;
        }
        
        public BlockFamilyProvider fullBlock(Block block, ModelTemplate modelTemplate) {
            this.fullBlock = modelTemplate.create(block, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, this.fullBlock));
            return this;
        }
        
        public BlockFamilyProvider fullBlockCopies(Block... blocks) {
            if (this.fullBlock == null) {
                throw new IllegalStateException("Full block not generated yet");
            } else {
                for (Block block : blocks) {
                    VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, this.fullBlock));
                    VanillaBlockModels.this.delegateItemModel(block, this.fullBlock);
                }
                
                return this;
            }
        }
        
        public BlockFamilyProvider button(Block buttonBlock) {
            ResourceLocation resourceLocation = ModelTemplates.BUTTON.create(buttonBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.BUTTON_PRESSED.create(buttonBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createButton(buttonBlock, resourceLocation, resourceLocation2));
            ResourceLocation resourceLocation3 = ModelTemplates.BUTTON_INVENTORY.create(buttonBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.delegateItemModel(buttonBlock, resourceLocation3);
            return this;
        }
        
        public BlockFamilyProvider wall(Block wallBlock) {
            ResourceLocation resourceLocation = ModelTemplates.WALL_POST.create(wallBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.WALL_LOW_SIDE.create(wallBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation3 = ModelTemplates.WALL_TALL_SIDE.create(wallBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createWall(wallBlock, resourceLocation, resourceLocation2, resourceLocation3));
            ResourceLocation resourceLocation4 = ModelTemplates.WALL_INVENTORY.create(wallBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.delegateItemModel(wallBlock, resourceLocation4);
            return this;
        }
        
        public BlockFamilyProvider customFence(Block fenceBlock) {
            TextureMapping textureMapping = TextureMapping.customParticle(fenceBlock);
            ResourceLocation resourceLocation = ModelTemplates.CUSTOM_FENCE_POST.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.CUSTOM_FENCE_SIDE_NORTH.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation3 = ModelTemplates.CUSTOM_FENCE_SIDE_EAST.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation4 = ModelTemplates.CUSTOM_FENCE_SIDE_SOUTH.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation5 = ModelTemplates.CUSTOM_FENCE_SIDE_WEST.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput
                .accept(BlockModelGenerators.createCustomFence(fenceBlock, resourceLocation, resourceLocation2, resourceLocation3, resourceLocation4, resourceLocation5));
            ResourceLocation resourceLocation6 = ModelTemplates.CUSTOM_FENCE_INVENTORY.create(fenceBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.delegateItemModel(fenceBlock, resourceLocation6);
            return this;
        }
        
        public BlockFamilyProvider fence(Block fenceBlock) {
            ResourceLocation resourceLocation = ModelTemplates.FENCE_POST.create(fenceBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.FENCE_SIDE.create(fenceBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createFence(fenceBlock, resourceLocation, resourceLocation2));
            ResourceLocation resourceLocation3 = ModelTemplates.FENCE_INVENTORY.create(fenceBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.delegateItemModel(fenceBlock, resourceLocation3);
            return this;
        }
        
        public BlockFamilyProvider customFenceGate(Block customFenceGateBlock) {
            TextureMapping textureMapping = TextureMapping.customParticle(customFenceGateBlock);
            ResourceLocation resourceLocation = ModelTemplates.CUSTOM_FENCE_GATE_OPEN
                .create(customFenceGateBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.CUSTOM_FENCE_GATE_CLOSED
                .create(customFenceGateBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation3 = ModelTemplates.CUSTOM_FENCE_GATE_WALL_OPEN
                .create(customFenceGateBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation4 = ModelTemplates.CUSTOM_FENCE_GATE_WALL_CLOSED
                .create(customFenceGateBlock, textureMapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput
                .accept(BlockModelGenerators.createFenceGate(customFenceGateBlock, resourceLocation, resourceLocation2, resourceLocation3, resourceLocation4, false));
            return this;
        }
        
        public BlockFamilyProvider fenceGate(Block fenceGateBlock) {
            ResourceLocation resourceLocation = ModelTemplates.FENCE_GATE_OPEN.create(fenceGateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation2 = ModelTemplates.FENCE_GATE_CLOSED.create(fenceGateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation3 = ModelTemplates.FENCE_GATE_WALL_OPEN.create(fenceGateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation resourceLocation4 = ModelTemplates.FENCE_GATE_WALL_CLOSED.create(fenceGateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput
                .accept(BlockModelGenerators.createFenceGate(fenceGateBlock, resourceLocation, resourceLocation2, resourceLocation3, resourceLocation4, true));
            return this;
        }
        
        public BlockFamilyProvider pressurePlate(Block pressurePlateBlock) {
            ResourceLocation pressurePlateUp = ModelTemplates.PRESSURE_PLATE_UP.create(pressurePlateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            ResourceLocation pressurePlateDown = ModelTemplates.PRESSURE_PLATE_DOWN.create(pressurePlateBlock, this.mapping, VanillaBlockModels.this.modelOutput);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(pressurePlateBlock, pressurePlateUp, pressurePlateDown));
            return this;
        }
        
        public BlockFamilyProvider sign(Block signBlock) {
            if (this.family == null) {
                throw new IllegalStateException("Family not defined");
            } else {
                Block block = this.family.getVariants().get(BlockFamily.Variant.WALL_SIGN);
                ResourceLocation particle = ModelTemplates.PARTICLE_ONLY.create(signBlock, this.mapping, VanillaBlockModels.this.modelOutput);
                VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(signBlock, particle));
                VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, particle));
                VanillaBlockModels.this.createSimpleFlatItemModel(signBlock.asItem());
                VanillaBlockModels.this.skipAutoItemBlock(block);
                return this;
            }
        }
        
        public BlockFamilyProvider slab(Block slabBlock) {
            if (this.fullBlock == null) {
                throw new IllegalStateException("Full block not generated yet");
            } else {
                ResourceLocation slabBottom = this.getOrCreateModel(ModelTemplates.SLAB_BOTTOM, slabBlock);
                ResourceLocation slabTop = this.getOrCreateModel(ModelTemplates.SLAB_TOP, slabBlock);
                VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSlab(slabBlock, slabBottom, slabTop, this.fullBlock));
                VanillaBlockModels.this.delegateItemModel(slabBlock, slabBottom);
                return this;
            }
        }
        
        public BlockFamilyProvider stairs(Block stairsBlock) {
            ResourceLocation stairsInner = this.getOrCreateModel(ModelTemplates.STAIRS_INNER, stairsBlock);
            ResourceLocation stairsStraight = this.getOrCreateModel(ModelTemplates.STAIRS_STRAIGHT, stairsBlock);
            ResourceLocation stairsOuter = this.getOrCreateModel(ModelTemplates.STAIRS_OUTER, stairsBlock);
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createStairs(stairsBlock, stairsInner, stairsStraight, stairsOuter));
            VanillaBlockModels.this.delegateItemModel(stairsBlock, stairsStraight);
            return this;
        }
        
        private BlockFamilyProvider fullBlockVariant(Block block) {
            TexturedModel model = TEXTURED_MODELS.getOrDefault(block, TexturedModel.CUBE.get(block));
            VanillaBlockModels.this.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, model.create(block, VanillaBlockModels.this.modelOutput)));
            return this;
        }
        
        private BlockFamilyProvider door(Block doorBlock) {
            VanillaBlockModels.this.createDoor(doorBlock);
            return this;
        }
        
        private void trapdoor(Block trapdoorBlock) {
            VanillaBlockModels.this.createOrientableTrapdoor(trapdoorBlock);
        }
        
        private ResourceLocation getOrCreateModel(ModelTemplate modelTemplate, Block block) {
            return this.models
                .computeIfAbsent(modelTemplate, modelTemplatex -> modelTemplatex.create(block, this.mapping, VanillaBlockModels.this.modelOutput));
        }
        
        public BlockFamilyProvider generateFor(BlockFamily family) {
            this.family = family;
            family.getVariants().forEach((variant, block) -> {
                BiConsumer<BlockFamilyProvider, Block> consumer = SHAPE_CONSUMERS.get(variant);
                if (consumer != null) {
                    consumer.accept(this, block);
                }
            });
            return this;
        }
    }
}