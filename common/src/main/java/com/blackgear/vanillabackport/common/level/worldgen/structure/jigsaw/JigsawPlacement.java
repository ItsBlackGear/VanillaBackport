package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw;

import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias.PoolAliasLookup;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.JigsawBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pools.EmptyPoolElement;
import net.minecraft.world.level.levelgen.structure.pools.JigsawJunction;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.apache.commons.lang3.mutable.MutableObject;
import org.slf4j.Logger;

public class JigsawPlacement {
	static final Logger LOGGER = LogUtils.getLogger();

	public static Optional<Structure.GenerationStub> addPieces(
		Structure.GenerationContext context,
		Holder<StructureTemplatePool> startPool,
		Optional<ResourceLocation> startJigsaw,
		int maxDepth,
		BlockPos pos,
		boolean useExpansionHack,
		Optional<Heightmap.Types> projectStartToHeightmap,
		JigsawStructure.MaxDistance maxDistanceFromCenter,
		PoolAliasLookup aliasLookup,
		DimensionPadding dimensionPadding
	) {
		RegistryAccess registry = context.registryAccess();
		ChunkGenerator chunkGenerator = context.chunkGenerator();
		StructureTemplateManager structureTemplateManager = context.structureTemplateManager();
		LevelHeightAccessor level = context.heightAccessor();
		WorldgenRandom random = context.random();
		Registry<StructureTemplatePool> pools = registry.registryOrThrow(Registries.TEMPLATE_POOL);
		Rotation rotation = Rotation.getRandom(random);
		StructureTemplatePool centerPool = startPool.unwrapKey()
			.flatMap(key -> pools.getOptional(aliasLookup.lookup(key)))
			.orElse(startPool.value());
		StructurePoolElement centerElement = centerPool.getRandomTemplate(random);
		if (centerElement == EmptyPoolElement.INSTANCE) {
			return Optional.empty();
		} else {
			BlockPos anchoredPosition;
			if (startJigsaw.isPresent()) {
				ResourceLocation targetJigsawId = startJigsaw.get();
				Optional<BlockPos> anchor = getRandomNamedJigsaw(centerElement, targetJigsawId, pos, rotation, structureTemplateManager, random);
				if (anchor.isEmpty()) {
					LOGGER.error(
						"No starting jigsaw {} found in start pool {}",
						targetJigsawId,
						startPool.unwrapKey().map(resourceKey -> resourceKey.location().toString()).orElse("<unregistered>")
					);
					return Optional.empty();
				}

				anchoredPosition = anchor.get();
			} else {
				anchoredPosition = pos;
			}

			Vec3i localAnchorPosition = anchoredPosition.subtract(pos);
			BlockPos adjustedPosition = pos.subtract(localAnchorPosition);
			PoolElementStructurePiece centerPiece = new PoolElementStructurePiece(
				structureTemplateManager,
				centerElement,
				adjustedPosition,
				centerElement.getGroundLevelDelta(),
				rotation,
				centerElement.getBoundingBox(structureTemplateManager, adjustedPosition, rotation)
			);
			BoundingBox box = centerPiece.getBoundingBox();
			int centerX = (box.maxX() + box.minX()) / 2;
			int centerZ = (box.maxZ() + box.minZ()) / 2;
			int bottomY = projectStartToHeightmap
				.map(types -> pos.getY() + chunkGenerator.getFirstFreeHeight(centerX, centerZ, types, level, context.randomState()))
				.orElseGet(adjustedPosition::getY);

			int oldAbsoluteGroundY = box.minY() + centerPiece.getGroundLevelDelta();
			centerPiece.move(0, bottomY - oldAbsoluteGroundY, 0);
			if (isStartTooCloseToWorldHeightLimits(level, dimensionPadding, centerPiece.getBoundingBox())) {
				LOGGER.debug("Center piece {} with bounding box {} does not fit dimension padding {}", centerElement, centerPiece.getBoundingBox(), dimensionPadding);
				return Optional.empty();
			} else {
				int centerY = bottomY + localAnchorPosition.getY();
				return Optional.of(
					new Structure.GenerationStub(
						new BlockPos(centerX, centerY, centerZ),
						builder -> {
							List<PoolElementStructurePiece> pieces = Lists.newArrayList();
							pieces.add(centerPiece);
							if (maxDepth > 0) {
								AABB aabb = new AABB(
									centerX - maxDistanceFromCenter.horizontal(),
									Math.max(centerY - maxDistanceFromCenter.vertical(), level.getMinBuildHeight() + dimensionPadding.bottom()),
									centerZ - maxDistanceFromCenter.horizontal(),
									centerX + maxDistanceFromCenter.horizontal() + 1,
									Math.min(centerY + maxDistanceFromCenter.vertical() + 1, level.getMaxBuildHeight() + 1 - dimensionPadding.top()),
									centerZ + maxDistanceFromCenter.horizontal() + 1
								);
								VoxelShape shape = Shapes.join(Shapes.create(aabb), Shapes.create(AABB.of(box)), BooleanOp.ONLY_FIRST);
								addPieces(
									context.randomState(),
									maxDepth,
									useExpansionHack,
									chunkGenerator,
									structureTemplateManager,
									level,
									random,
									pools,
									centerPiece,
									pieces,
									shape,
									aliasLookup
								);
								pieces.forEach(builder::addPiece);
							}
						}
					)
				);
			}
		}
	}
	
	private static boolean isStartTooCloseToWorldHeightLimits(LevelHeightAccessor level, DimensionPadding dimensionPadding, BoundingBox centerPieceBb) {
		if (dimensionPadding == DimensionPadding.ZERO) {
			return false;
		} else {
			int minYWithPadding = level.getMinBuildHeight() + dimensionPadding.bottom();
			int maxYWithPadding = level.getMaxBuildHeight() - dimensionPadding.top();
			return centerPieceBb.minY() < minYWithPadding || centerPieceBb.maxY() > maxYWithPadding;
		}
	}
	
	private static Optional<BlockPos> getRandomNamedJigsaw(
		StructurePoolElement element,
		ResourceLocation startJigsawName,
		BlockPos pos,
		Rotation rotation,
		StructureTemplateManager structureTemplateManager,
		WorldgenRandom random
	) {
		for (StructureTemplate.StructureBlockInfo jigsaw : element.getShuffledJigsawBlocks(structureTemplateManager, pos, rotation, random)) {
			if (startJigsawName.equals(ResourceLocation.tryParse(jigsaw.nbt().getString("name")))) {
				return Optional.of(jigsaw.pos());
			}
		}

		return Optional.empty();
	}

	private static void addPieces(
		RandomState randomState,
		int maxDepth,
		boolean useExpansionHack,
		ChunkGenerator chunkGenerator,
		StructureTemplateManager structureTemplateManager,
		LevelHeightAccessor level,
		RandomSource random,
		Registry<StructureTemplatePool> pools,
		PoolElementStructurePiece centerPiece,
		List<PoolElementStructurePiece> pieces,
		VoxelShape shape,
		PoolAliasLookup poolAliasLookup
	) {
		JigsawPlacement.Placer placer = new JigsawPlacement.Placer(pools, maxDepth, chunkGenerator, structureTemplateManager, pieces, random);
		placer.tryPlacingChildren(centerPiece, new MutableObject<>(shape), 0, useExpansionHack, level, randomState, poolAliasLookup);

		while (!placer.placing.isEmpty()) {
			JigsawPlacement.PieceState state = placer.placing.removeFirst();
			placer.tryPlacingChildren(state.piece, state.free, state.depth, useExpansionHack, level, randomState, poolAliasLookup);
		}
	}
	
	record PieceState(PoolElementStructurePiece piece, MutableObject<VoxelShape> free, int depth) {}

	static final class Placer {
		private final Registry<StructureTemplatePool> pools;
		private final int maxDepth;
		private final ChunkGenerator chunkGenerator;
		private final StructureTemplateManager structureTemplateManager;
		private final List<? super PoolElementStructurePiece> pieces;
		private final RandomSource random;
		final Deque<JigsawPlacement.PieceState> placing = Queues.newArrayDeque();

		Placer(
			Registry<StructureTemplatePool> pools,
			int maxDepth,
			ChunkGenerator chunkGenerator,
			StructureTemplateManager structureTemplateManager,
			List<? super PoolElementStructurePiece> pieces,
			RandomSource random
		) {
			this.pools = pools;
			this.maxDepth = maxDepth;
			this.chunkGenerator = chunkGenerator;
			this.structureTemplateManager = structureTemplateManager;
			this.pieces = pieces;
			this.random = random;
		}

		void tryPlacingChildren(
			PoolElementStructurePiece sourcePiece,
			MutableObject<VoxelShape> contextFree,
			int depth,
			boolean useExpansionHack,
			LevelHeightAccessor level,
			RandomState randomState,
			PoolAliasLookup poolAliasLookup
		) {
			StructurePoolElement element = sourcePiece.getElement();
			BlockPos position = sourcePiece.getPosition();
			Rotation rotation = sourcePiece.getRotation();
			StructureTemplatePool.Projection projection = element.getProjection();
			boolean sourceRigid = projection == StructureTemplatePool.Projection.RIGID;
			MutableObject<VoxelShape> sourceFree = new MutableObject<>();
			BoundingBox sourceBB = sourcePiece.getBoundingBox();
			int sourceBoxY = sourceBB.minY();

			label129:
			for (StructureTemplate.StructureBlockInfo sourceJigsaw : element.getShuffledJigsawBlocks(this.structureTemplateManager, position, rotation, this.random)) {
				Direction sourceDirection = JigsawBlock.getFrontFacing(sourceJigsaw.state());
				BlockPos sourceJigsawPos = sourceJigsaw.pos();
				BlockPos targetJigsawPos = sourceJigsawPos.relative(sourceDirection);
				int sourceJigsawLocalY = sourceJigsawPos.getY() - sourceBoxY;
				int sourceJigsawBaseHeight = Integer.MIN_VALUE;
				ResourceKey<StructureTemplatePool> poolName = readPoolKey(sourceJigsaw, poolAliasLookup);
				Optional<? extends Holder<StructureTemplatePool>> maybeTargetPool = this.pools.getHolder(poolName);
				if (maybeTargetPool.isEmpty()) {
					JigsawPlacement.LOGGER.warn("Empty or non-existent pool: {}", poolName.location());
				} else {
					Holder<StructureTemplatePool> targetPool = maybeTargetPool.get();
					if (targetPool.value().size() == 0 && !targetPool.is(Pools.EMPTY)) {
						JigsawPlacement.LOGGER.warn("Empty or non-existent pool: {}", poolName.location());
					} else {
						Holder<StructureTemplatePool> fallback = targetPool.value().getFallback();
						if (fallback.value().size() == 0 && !fallback.is(Pools.EMPTY)) {
							JigsawPlacement.LOGGER
								.warn("Empty or non-existent fallback pool: {}", fallback.unwrapKey().map(key -> key.location().toString()).orElse("<unregistered>"));
						} else {
							boolean attachInsideSource = sourceBB.isInside(targetJigsawPos);
							MutableObject<VoxelShape> childrenFree;
							if (attachInsideSource) {
								childrenFree = sourceFree;
								if (sourceFree.getValue() == null) {
									sourceFree.setValue(Shapes.create(AABB.of(sourceBB)));
								}
							} else {
								childrenFree = contextFree;
							}

							List<StructurePoolElement> targetPieces = Lists.newArrayList();
							if (depth != this.maxDepth) {
								targetPieces.addAll(targetPool.value().getShuffledTemplates(this.random));
							}

							targetPieces.addAll(fallback.value().getShuffledTemplates(this.random));

							for (StructurePoolElement targetElement : targetPieces) {
								if (targetElement == EmptyPoolElement.INSTANCE) {
									break;
								}

								for (Rotation targetRotation : Rotation.getShuffled(this.random)) {
									List<StructureTemplate.StructureBlockInfo> targetJigsaws = targetElement.getShuffledJigsawBlocks(
										this.structureTemplateManager, BlockPos.ZERO, targetRotation, this.random
									);
									BoundingBox hackBox = targetElement.getBoundingBox(this.structureTemplateManager, BlockPos.ZERO, targetRotation);
									int expandTo;
									if (useExpansionHack && hackBox.getYSpan() <= 16) {
										expandTo = targetJigsaws.stream().mapToInt(jigsaw -> {
											if (!hackBox.isInside(jigsaw.pos().relative(JigsawBlock.getFrontFacing(jigsaw.state())))) {
												return 0;
											} else {
												ResourceKey<StructureTemplatePool> childPoolName = readPoolKey(jigsaw, poolAliasLookup);
												Optional<? extends Holder<StructureTemplatePool>> childPool = this.pools.getHolder(childPoolName);
												Optional<Holder<StructureTemplatePool>> childFallbackPool = childPool.map(p -> p.value().getFallback());
												int childPoolSize = childPool.map(p -> p.value().getMaxSize(this.structureTemplateManager)).orElse(0);
												int childFallbackSize = childFallbackPool.map(p -> p.value().getMaxSize(this.structureTemplateManager)).orElse(0);
												return Math.max(childPoolSize, childFallbackSize);
											}
										}).max().orElse(0);
									} else {
										expandTo = 0;
									}

									for (StructureTemplate.StructureBlockInfo targetJigsaw : targetJigsaws) {
										if (JigsawBlock.canAttach(sourceJigsaw, targetJigsaw)) {
											BlockPos targetJigsawLocalPos = targetJigsaw.pos();
											BlockPos rawTargetBoxPos = targetJigsawPos.subtract(targetJigsawLocalPos);
											BoundingBox rawTargetBB = targetElement.getBoundingBox(this.structureTemplateManager, rawTargetBoxPos, targetRotation);
											int rawTargetY = rawTargetBB.minY();
											StructureTemplatePool.Projection targetProjection = targetElement.getProjection();
											boolean targetRigid = targetProjection == StructureTemplatePool.Projection.RIGID;
											int targetJigsawLocalY = targetJigsawLocalPos.getY();
											int deltaY = sourceJigsawLocalY - targetJigsawLocalY + JigsawBlock.getFrontFacing(sourceJigsaw.state()).getStepY();
											int targetBoxY;
											if (sourceRigid && targetRigid) {
												targetBoxY = sourceBoxY + deltaY;
											} else {
												if (sourceJigsawBaseHeight == Integer.MIN_VALUE) {
													sourceJigsawBaseHeight = this.chunkGenerator.getFirstFreeHeight(sourceJigsawPos.getX(), sourceJigsawPos.getZ(), Heightmap.Types.WORLD_SURFACE_WG, level, randomState);
												}

												targetBoxY = sourceJigsawBaseHeight - targetJigsawLocalY;
											}

											int yOffset = targetBoxY - rawTargetY;
											BoundingBox targetBB = rawTargetBB.moved(0, yOffset, 0);
											BlockPos targetBoxPosition = rawTargetBoxPos.offset(0, yOffset, 0);
											if (expandTo > 0) {
												int newSize = Math.max(expandTo + 1, targetBB.maxY() - targetBB.minY());
												targetBB.encapsulate(new BlockPos(targetBB.minX(), targetBB.minY() + newSize, targetBB.minZ()));
											}

											if (!Shapes.joinIsNotEmpty(childrenFree.getValue(), Shapes.create(AABB.of(targetBB).deflate(0.25)), BooleanOp.ONLY_SECOND)) {
												childrenFree.setValue(Shapes.joinUnoptimized(childrenFree.getValue(), Shapes.create(AABB.of(targetBB)), BooleanOp.ONLY_FIRST));
												int sourceGroundLevelDelta = sourcePiece.getGroundLevelDelta();
												int targetGroundLevelDelta;
												if (targetRigid) {
													targetGroundLevelDelta = sourceGroundLevelDelta - deltaY;
												} else {
													targetGroundLevelDelta = targetElement.getGroundLevelDelta();
												}

												PoolElementStructurePiece targetPiece = new PoolElementStructurePiece(
													this.structureTemplateManager, targetElement, targetBoxPosition, targetGroundLevelDelta, targetRotation, targetBB
												);
												int junctionY;
												if (sourceRigid) {
													junctionY = sourceBoxY + sourceJigsawLocalY;
												} else if (targetRigid) {
													junctionY = targetBoxY + targetJigsawLocalY;
												} else {
													if (sourceJigsawBaseHeight == Integer.MIN_VALUE) {
														sourceJigsawBaseHeight = this.chunkGenerator.getFirstFreeHeight(sourceJigsawPos.getX(), sourceJigsawPos.getZ(), Heightmap.Types.WORLD_SURFACE_WG, level, randomState);
													}

													junctionY = sourceJigsawBaseHeight + deltaY / 2;
												}

												sourcePiece.addJunction(new JigsawJunction(targetJigsawPos.getX(), junctionY - sourceJigsawLocalY + sourceGroundLevelDelta, targetJigsawPos.getZ(), deltaY, targetProjection));
												targetPiece.addJunction(new JigsawJunction(sourceJigsawPos.getX(), junctionY - targetJigsawLocalY + targetGroundLevelDelta, sourceJigsawPos.getZ(), -deltaY, projection));
												this.pieces.add(targetPiece);
												if (depth + 1 <= this.maxDepth) {
													this.placing.addLast(new JigsawPlacement.PieceState(targetPiece, childrenFree, depth + 1));
												}
												continue label129;
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}

		private static ResourceKey<StructureTemplatePool> readPoolKey(StructureTemplate.StructureBlockInfo blockInfo, PoolAliasLookup aliasLookup) {
			CompoundTag tag = Objects.requireNonNull(blockInfo.nbt(), () -> blockInfo + " nbt was null");
			ResourceKey<StructureTemplatePool> key = ResourceKey.create(Registries.TEMPLATE_POOL, new ResourceLocation(tag.getString("pool")));
			return aliasLookup.lookup(key);
		}
	}
}
