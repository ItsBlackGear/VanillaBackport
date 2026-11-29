package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface PoolAliasLookup {
	PoolAliasLookup EMPTY = key -> key;

	ResourceKey<StructureTemplatePool> lookup(ResourceKey<StructureTemplatePool> alias);

	static PoolAliasLookup create(List<PoolAliasBinding> bindings, BlockPos pos, long seed) {
		if (bindings.isEmpty()) {
			return EMPTY;
		} else {
			RandomSource random = RandomSource.create(seed).forkPositional().at(pos);
			ImmutableMap.Builder<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> builder = ImmutableMap.builder();
			bindings.forEach(binding -> binding.forEachResolved(random, builder::put));
			Map<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> mappings = builder.build();
			return key -> Objects.requireNonNull(mappings.getOrDefault(key, key), () -> "alias " + key.location() + " was mapped to null value");
		}
	}
}
