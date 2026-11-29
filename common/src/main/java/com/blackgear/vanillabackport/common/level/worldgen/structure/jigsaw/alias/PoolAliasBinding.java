package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.blackgear.vanillabackport.core.registries.ModRegistries;
import com.mojang.serialization.Codec;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

public interface PoolAliasBinding {
	Codec<PoolAliasBinding> CODEC = ModRegistries.POOL_ALIAS_BINDING_TYPE.get().byNameCodec().dispatch(PoolAliasBinding::codec, Function.identity());

	void forEachResolved(RandomSource random, BiConsumer<ResourceKey<StructureTemplatePool>, ResourceKey<StructureTemplatePool>> aliasAndTargetConsumer);

	Stream<ResourceKey<StructureTemplatePool>> allTargets();

	static DirectPoolAlias direct(String id, String target) {
		return direct(Pools.createKey(id), Pools.createKey(target));
	}

	static DirectPoolAlias direct(ResourceKey<StructureTemplatePool> alias, ResourceKey<StructureTemplatePool> target) {
		return new DirectPoolAlias(alias, target);
	}

	static RandomPoolAlias random(String id, SimpleWeightedRandomList<String> targets) {
		SimpleWeightedRandomList.Builder<ResourceKey<StructureTemplatePool>> targetPools = SimpleWeightedRandomList.builder();
		targets.unwrap().forEach(wrapper -> targetPools.add(Pools.createKey(wrapper.getData()), wrapper.getWeight().asInt()));
		return random(Pools.createKey(id), targetPools.build());
	}

	static RandomPoolAlias random(ResourceKey<StructureTemplatePool> id, SimpleWeightedRandomList<ResourceKey<StructureTemplatePool>> targets) {
		return new RandomPoolAlias(id, targets);
	}

	static RandomGroupPoolAlias randomGroup(SimpleWeightedRandomList<List<PoolAliasBinding>> combinations) {
		return new RandomGroupPoolAlias(combinations);
	}

	Codec<? extends PoolAliasBinding> codec();
}
