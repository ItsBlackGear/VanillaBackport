package com.blackgear.vanillabackport.client.integrations.rendering;

import com.blackgear.vanillabackport.client.level.particle.*;
import com.blackgear.vanillabackport.client.registries.ModParticles;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.SpellParticle;

import static com.blackgear.platform.client.GameRendering.*;

@Environment(EnvType.CLIENT)
public class ParticleRendering {
    public static void factories(ParticleFactoryEvent event) {
        event.register(ModParticles.DUST_PLUME, DustPlumeParticle.Provider::new);
        
        event.register(ModParticles.WHITE_SMOKE, WhiteSmokeParticle.Provider::new);
        event.register(ModParticles.GUST, GustParticle.Provider::new);
        event.register(ModParticles.SMALL_GUST, GustParticle.SmallProvider::new);
        event.register(ModParticles.GUST_EMITTER_LARGE, new GustSeedParticle.Provider(3.0, 7, 0));
        event.register(ModParticles.GUST_EMITTER_SMALL, new GustSeedParticle.Provider(1.0, 3, 2));
        event.register(ModParticles.DUST_PILLAR, new DustPillarProvider());
        event.register(ModParticles.TRIAL_SPAWNER_DETECTED_PLAYER, TrialSpawnerDetectionParticle.Provider::new);
        event.register(ModParticles.TRIAL_SPAWNER_DETECTED_PLAYER_OMINOUS, TrialSpawnerDetectionParticle.Provider::new);
        event.register(ModParticles.VAULT_CONNECTION, FlyTowardsPositionParticle.VaultConnectionProvider::new);
        event.register(ModParticles.RAID_OMEN, SpellParticle.Provider::new);
        event.register(ModParticles.TRIAL_OMEN, SpellParticle.Provider::new);
        event.register(ModParticles.OMINOUS_SPAWNING, FlyStraightTowardsParticle.OminousSpawnProvider::new);
        
        event.register(ModParticles.PALE_OAK_LEAVES, FallingLeavesParticle.PaleOakProvider::new);
        event.register(ModParticles.TRAIL, TrailParticle.Provider::new);
        
        event.register(ModParticles.FIREFLY, FireflyParticle.Provider::new);
        event.register(ModParticles.TINTED_LEAVES, FallingLeavesParticle.TintedLeavesProvider::new);
        event.register(ModParticles.TINTED_NEEDLES, FallingLeavesParticle.TintedLeavesProvider::new);
        
        event.register(ModParticles.COPPER_FIRE_FLAME, FlameParticle.Provider::new);
        
        event.register(ModParticles.PAUSE_MOB_GROWTH, SimpleVerticalParticle.PauseMobGrowthProvider::new);
        event.register(ModParticles.RESET_MOB_GROWTH, SimpleVerticalParticle.ResetMobGrowthProvider::new);
        
        event.register(ModParticles.SULFUR_BUBBLES, SulfurBubbleParticle.Provider::new);
        event.register(ModParticles.NOXIOUS_GAS, NoxiousGasParticle.Provider::new);
        event.register(ModParticles.NOXIOUS_GAS_CLOUD, new NoxiousGasCloudParticle.Provider());
        event.register(ModParticles.SULFUR_CUBE_GOO, SulfurCubeParticle.Provider::new);
        event.register(ModParticles.GEYSER, GeyserEruptionParticle.Provider::new);
        event.register(ModParticles.GEYSER_BASE, GeyserBaseParticle.Provider::new);
        event.register(ModParticles.GEYSER_POOF, GeyserBaseParticle.Provider::new);
        event.register(ModParticles.GEYSER_PLUME, GeyserPlumeParticle.Provider::new);
        
        event.register(ModParticles.RED_POPLAR_LEAVES, FallingLeavesParticle.PoplarProvider::new);
        event.register(ModParticles.ORANGE_POPLAR_LEAVES, FallingLeavesParticle.PoplarProvider::new);
        event.register(ModParticles.YELLOW_POPLAR_LEAVES, FallingLeavesParticle.PoplarProvider::new);
    }
}
