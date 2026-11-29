package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw;

import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias.PoolAliasBinding;
import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias.PoolAliasLookup;
import com.blackgear.vanillabackport.common.registries.worldgen.structure.ModStructureTypes;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

public final class JigsawStructure extends Structure {
	public static final DimensionPadding DEFAULT_DIMENSION_PADDING = DimensionPadding.ZERO;
	public static final Codec<JigsawStructure> CODEC = ExtraCodecs.validate(RecordCodecBuilder.mapCodec(instance -> instance.group(
		settingsCodec(instance),
		StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.startPool),
		ResourceLocation.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(structure -> structure.startJigsawName),
		Codec.intRange(0, 20).fieldOf("size").forGetter(structure -> structure.maxDepth),
		HeightProvider.CODEC.fieldOf("start_height").forGetter(structure -> structure.startHeight),
		Codec.BOOL.fieldOf("use_expansion_hack").forGetter(structure -> structure.useExpansionHack),
		Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> structure.projectStartToHeightmap),
		MaxDistance.CODEC.fieldOf("max_distance_from_center").forGetter(structure -> structure.maxDistanceFromCenter),
		Codec.list(PoolAliasBinding.CODEC).optionalFieldOf("pool_aliases", List.of()).forGetter(structure -> structure.poolAliases),
		DimensionPadding.CODEC.optionalFieldOf("dimension_padding", DEFAULT_DIMENSION_PADDING).forGetter(structure -> structure.dimensionPadding)
	).apply(instance, JigsawStructure::new)), JigsawStructure::verifyRange).codec();
	
	private final Holder<StructureTemplatePool> startPool;
	private final Optional<ResourceLocation> startJigsawName;
	private final int maxDepth;
	private final HeightProvider startHeight;
	private final boolean useExpansionHack;
	private final Optional<Heightmap.Types> projectStartToHeightmap;
	private final MaxDistance maxDistanceFromCenter;
	private final List<PoolAliasBinding> poolAliases;
	private final DimensionPadding dimensionPadding;
	
	private static DataResult<JigsawStructure> verifyRange(JigsawStructure structure) {
		int edgeNeeded = switch (structure.terrainAdaptation()) {
			case NONE -> 0;
			case BURY, BEARD_THIN, BEARD_BOX -> 12;
		};
		return structure.maxDistanceFromCenter.horizontal() + edgeNeeded > 128
			? DataResult.error(() -> "Horizontal Structure size including terrain adaptation must not exceed 128")
			: DataResult.success(structure);
	}

	public JigsawStructure(
		Structure.StructureSettings settings,
		Holder<StructureTemplatePool> startPool,
		Optional<ResourceLocation> startJigsawName,
		int maxDepth,
		HeightProvider startHeight,
		boolean useExpansionHack,
		Optional<Heightmap.Types> projectStartToHeightmap,
		MaxDistance maxDistanceToCenter,
		List<PoolAliasBinding> poolAliases,
		DimensionPadding dimensionPadding
	) {
		super(settings);
		this.startPool = startPool;
		this.startJigsawName = startJigsawName;
		this.maxDepth = maxDepth;
		this.startHeight = startHeight;
		this.useExpansionHack = useExpansionHack;
		this.projectStartToHeightmap = projectStartToHeightmap;
		this.maxDistanceFromCenter = maxDistanceToCenter;
		this.poolAliases = poolAliases;
		this.dimensionPadding = dimensionPadding;
	}

	public JigsawStructure(
		Structure.StructureSettings settings,
		Holder<StructureTemplatePool> startPool,
		int maxDepth,
		HeightProvider startHeight,
		boolean useExpansionHack,
		Heightmap.Types projectStartToHeightmap
	) {
		this(
			settings,
			startPool,
			Optional.empty(),
			maxDepth,
			startHeight,
			useExpansionHack,
			Optional.of(projectStartToHeightmap),
			new MaxDistance(80),
			List.of(),
			DEFAULT_DIMENSION_PADDING
		);
	}

	public JigsawStructure(
		Structure.StructureSettings settings,
		Holder<StructureTemplatePool> startPool,
		int maxDepth,
		HeightProvider startHeight,
		boolean useExpansionHack
	) {
		this(
			settings,
			startPool,
			Optional.empty(),
			maxDepth,
			startHeight,
			useExpansionHack,
			Optional.empty(),
			new MaxDistance(80),
			List.of(),
			DEFAULT_DIMENSION_PADDING
		);
	}

	@Override
	public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
		ChunkPos chunkPos = context.chunkPos();
		int height = this.startHeight.sample(context.random(), new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor()));
		BlockPos startPos = new BlockPos(chunkPos.getMinBlockX(), height, chunkPos.getMinBlockZ());
		return JigsawPlacement.addPieces(
			context,
			this.startPool,
			this.startJigsawName,
			this.maxDepth,
			startPos,
			this.useExpansionHack,
			this.projectStartToHeightmap,
			this.maxDistanceFromCenter,
			PoolAliasLookup.create(this.poolAliases, startPos, context.seed()),
			this.dimensionPadding
		);
	}

	@Override
	public StructureType<?> type() {
		return ModStructureTypes.JIGSAW.get();
	}
	
	public record MaxDistance(int horizontal, int vertical) {
		private static final Codec<Integer> HORIZONTAL_VALUE_CODEC = Codec.intRange(1, 128);
		private static final Codec<MaxDistance> FULL_CODEC = RecordCodecBuilder.create(instance -> instance.group(
			HORIZONTAL_VALUE_CODEC.fieldOf("horizontal").forGetter(MaxDistance::horizontal),
			ExtraCodecs.intRange(1, DimensionType.Y_SIZE).optionalFieldOf("vertical", DimensionType.Y_SIZE).forGetter(MaxDistance::vertical)
		).apply(instance, MaxDistance::new));
		public static final Codec<MaxDistance> CODEC = Codec.either(FULL_CODEC, HORIZONTAL_VALUE_CODEC)
			.xmap(
				either -> either.map(Function.identity(), MaxDistance::new),
				distance -> distance.horizontal == distance.vertical ? Either.right(distance.horizontal) : Either.left(distance)
			);
		
		public MaxDistance(int value) {
			this(value, value);
		}
	}
}
