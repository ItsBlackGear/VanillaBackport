package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.alias;

import com.blackgear.platform.core.CoreRegistry;
import com.blackgear.vanillabackport.core.registries.ModRegistries;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.List;
import java.util.function.Supplier;

public class PoolAliasBindings {
	public static final CoreRegistry<Codec<? extends PoolAliasBinding>> REGISTRIES = CoreRegistry.create(ModRegistries.POOL_ALIAS_BINDING_TYPE.get(), ResourceLocation.DEFAULT_NAMESPACE);
	
	public static final Supplier<Codec<RandomPoolAlias>> RANDOM = REGISTRIES.register("random", () -> RandomPoolAlias.CODEC);
	public static final Supplier<Codec<RandomGroupPoolAlias>> RANDOM_GROUP = REGISTRIES.register("random_group", () -> RandomGroupPoolAlias.CODEC);
	public static final Supplier<Codec<DirectPoolAlias>> DIRECT = REGISTRIES.register("direct", () -> DirectPoolAlias.CODEC);

	public static void registerTargetsAsPools(BootstapContext<StructureTemplatePool> context, Holder<StructureTemplatePool> pool, List<PoolAliasBinding> poolAliasBindings) {
		poolAliasBindings.stream()
			.flatMap(PoolAliasBinding::allTargets)
			.map(resourceKey -> resourceKey.location().getPath())
			.forEach(
				string -> Pools.register(
					context, string, new StructureTemplatePool(pool, List.of(Pair.of(StructurePoolElement.single(string), 1)), StructureTemplatePool.Projection.RIGID)
				)
			);
	}
}
