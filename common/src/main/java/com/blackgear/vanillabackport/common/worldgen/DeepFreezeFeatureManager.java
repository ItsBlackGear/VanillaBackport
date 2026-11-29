package com.blackgear.vanillabackport.common.worldgen;

import com.blackgear.platform.common.worldgen.modifier.BiomeContext;
import com.blackgear.platform.common.worldgen.modifier.BiomeWriter;
import com.blackgear.platform.common.worldgen.modifier.FeatureManager;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.core.data.tags.ModBiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biomes;

public class DeepFreezeFeatureManager extends FeatureManager {
    public DeepFreezeFeatureManager(BiomeContext context, BiomeWriter writer) {
        super(context, writer);
    }

    @Override
    public void bootstrap() {
        this.addIf(true, (context, writer) -> {
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE FREQUENTLY
                    return
                        ctx.is(ModBiomes.ICE_CAVES);
                })
                .add(() -> writer.addSpawn(ModEntityTypes.FROSTBITE.get(), 50, 4, 4));
            
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE
                return
                    ctx.is(Biomes.SNOWY_PLAINS) ||
                    ctx.is(Biomes.FROZEN_OCEAN) ||
                    ctx.is(Biomes.DEEP_FROZEN_OCEAN) ||
                    ctx.is(Biomes.FROZEN_RIVER) ||
                    ctx.is(Biomes.FROZEN_PEAKS);
                    
            })
                .add(() -> writer.addSpawn(ModEntityTypes.FROSTBITE.get(), 25, 4, 4));
             
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE RARELY
                    return
                        ctx.is(Biomes.ICE_SPIKES) ||
                        ctx.is(Biomes.SNOWY_SLOPES) ||
                        ctx.is(Biomes.JAGGED_PEAKS);
                })
                .add(() -> writer.addSpawn(ModEntityTypes.FROSTBITE.get(), 10, 4, 4));
        });
        
        this.addIf(true, (context, writer) -> { // Extended Stray Spawns
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE
                    return
                        ctx.is(Biomes.FROZEN_OCEAN) ||
                        ctx.is(Biomes.DEEP_FROZEN_OCEAN) ||
                        ctx.is(Biomes.FROZEN_RIVER) ||
                        ctx.is(Biomes.SNOWY_SLOPES);
                })
                .add(() -> writer.addSpawn(EntityType.STRAY, 95, 4, 4));
            
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE RARELY
                    return
                        ctx.is(Biomes.JAGGED_PEAKS);
                    
                })
                .add(() -> writer.addSpawn(ModEntityTypes.FROSTBITE.get(), 25, 4, 4));
            
            this.getOrCreateBiomeBuilder(ctx -> { // SPAWNS FROSTBITE VERY RARELY
                    return
                        ctx.is(ModBiomes.ICE_CAVES);
                    
                })
                .add(() -> writer.addSpawn(ModEntityTypes.FROSTBITE.get(), 10, 4, 4));
        });
    }
}