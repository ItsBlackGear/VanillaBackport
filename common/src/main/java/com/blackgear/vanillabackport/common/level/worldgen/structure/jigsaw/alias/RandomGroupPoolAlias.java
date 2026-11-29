package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

public record RandomGroupPoolAlias(SimpleWeightedRandomList<List<PoolAliasBinding>> groups) implements PoolAliasBinding {
	public static final Codec<RandomGroupPoolAlias> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		SimpleWeightedRandomList.wrappedCodec(Codec.list(PoolAliasBinding.CODEC)).fieldOf("groups").forGetter(RandomGroupPoolAlias::groups)
	).apply(instance, RandomGroupPoolAlias::new));

	@Override
	public void forEachResolved(RandomSource random, BiConsumer<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> aliasAndTargetConsumer) {
		this.groups.getRandomValue(random).orElseThrow().forEach(binding -> binding.forEachResolved(random, aliasAndTargetConsumer));
		
	}

	@Override
	public Stream<ResourceKey<StructureTemplatePool>> allTargets() {
		return this.groups.unwrap().stream().flatMap(wrapper -> wrapper.getData().stream()).flatMap(PoolAliasBinding::allTargets);
	}

	@Override
	public Codec<RandomGroupPoolAlias> codec() {
		return CODEC;
	}
}
