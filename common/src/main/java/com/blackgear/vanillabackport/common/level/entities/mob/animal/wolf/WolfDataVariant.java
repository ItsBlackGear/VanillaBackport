package com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf;

import com.blackgear.vanillabackport.common.api.modules.mob_variant.ClientAsset;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.PriorityProvider;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnCondition;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnPrioritySelectors;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.Optional;

public record WolfDataVariant(AssetInfo adultAssetInfo, Optional<AssetInfo> babyAssetInfo, SpawnPrioritySelectors spawnConditions) implements PriorityProvider<SpawnContext, SpawnCondition> {
    public static final Codec<WolfDataVariant> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        AssetInfo.CODEC.fieldOf("assets").forGetter(WolfDataVariant::adultAssetInfo),
        AssetInfo.CODEC.optionalFieldOf("baby_assets").forGetter(WolfDataVariant::babyAssetInfo),
        SpawnPrioritySelectors.CODEC.fieldOf("spawn_conditions").forGetter(WolfDataVariant::spawnConditions)
    ).apply(instance, WolfDataVariant::new));
    
    public WolfDataVariant(AssetInfo clientAsset, SpawnPrioritySelectors selectors) {
        this(clientAsset, Optional.empty(), selectors);
    }
    
    public WolfDataVariant(AssetInfo clientAsset) {
        this(clientAsset, SpawnPrioritySelectors.EMPTY);
    }
    
    @Override
    public List<Selector<SpawnContext, SpawnCondition>> selectors() {
        return this.spawnConditions.selectors();
    }

    public record AssetInfo(ClientAsset wild, ClientAsset tame, ClientAsset angry) {
        public static final Codec<AssetInfo> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ClientAsset.CODEC.fieldOf("wild").forGetter(AssetInfo::wild),
            ClientAsset.CODEC.fieldOf("tame").forGetter(AssetInfo::tame),
            ClientAsset.CODEC.fieldOf("angry").forGetter(AssetInfo::angry)
        ).apply(instance, AssetInfo::new));
    }
}