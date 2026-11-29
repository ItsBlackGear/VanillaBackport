package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

public record RandomPoolAlias(ResourceKey<StructureTemplatePool> alias, SimpleWeightedRandomList<ResourceKey<StructureTemplatePool>> targets) implements PoolAliasBinding {
	public static final Codec<RandomPoolAlias> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		ResourceKey.codec(Registries.TEMPLATE_POOL).fieldOf("alias").forGetter(RandomPoolAlias::alias),
		SimpleWeightedRandomList.wrappedCodec(ResourceKey.codec(Registries.TEMPLATE_POOL)).fieldOf("targets").forGetter(RandomPoolAlias::targets)
	).apply(instance, RandomPoolAlias::new));

	@Override
	public void forEachResolved(RandomSource random, BiConsumer<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> aliasAndTargetConsumer) {
		aliasAndTargetConsumer.accept(this.alias, this.targets.getRandomValue(random).orElseThrow());
	}

	@Override
	public Stream<ResourceKey<StructureTemplatePool>> allTargets() {
		return this.targets.unwrap().stream().map(WeightedEntry.Wrapper::getData);
	}

	@Override
	public Codec<RandomPoolAlias> codec() {
		return CODEC;
	}
}
