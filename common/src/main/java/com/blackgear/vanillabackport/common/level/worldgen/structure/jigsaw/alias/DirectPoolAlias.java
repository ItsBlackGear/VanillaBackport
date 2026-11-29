package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

public record DirectPoolAlias(ResourceKey<StructureTemplatePool> alias, ResourceKey<StructureTemplatePool> target) implements PoolAliasBinding {
	public static final Codec<DirectPoolAlias> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		ResourceKey.codec(Registries.TEMPLATE_POOL).fieldOf("alias").forGetter(DirectPoolAlias::alias),
		ResourceKey.codec(Registries.TEMPLATE_POOL).fieldOf("target").forGetter(DirectPoolAlias::target)
	).apply(instance, DirectPoolAlias::new));

	@Override
	public void forEachResolved(RandomSource random, BiConsumer<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> aliasAndTargetConsumer) {
		aliasAndTargetConsumer.accept(this.alias, this.target);
	}

	@Override
	public Stream<ResourceKey<StructureTemplatePool>> allTargets() {
		return Stream.of(this.target);
	}

	@Override
	public Codec<DirectPoolAlias> codec() {
		return CODEC;
	}
}
