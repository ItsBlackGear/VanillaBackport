package com.blackgear.vanillabackport.common.api.modules.sound_variant.pig;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant.PigSoundSet;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class PigSoundVariants {
    public static final BuiltInCoreRegistry<PigSoundVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("pig_sound_variants"), VanillaBackport.NAMESPACE);
    
    public static final RegistryKey<PigSoundVariant> CLASSIC = register(SoundSet.CLASSIC, ModSoundEvents.PIG_CLASSIC_SOUND_SET.get());
    public static final RegistryKey<PigSoundVariant> MINI = register(SoundSet.MINI, ModSoundEvents.PIG_MINI_SOUND_SET.get());
    public static final RegistryKey<PigSoundVariant> BIG = register(SoundSet.BIG, ModSoundEvents.PIG_BIG_SOUND_SET.get());

    private static RegistryKey<PigSoundVariant> register(SoundSet soundSet, PigSoundSet set) {
        return REGISTRIES.registerKey(soundSet.getIdentifier(), new PigSoundVariant(set, ModSoundEvents.BABY_PIG_SOUND_SET.get()));
    }
    
    public static PigSoundVariant pickRandomSoundVariant(RandomSource random) {
        return REGISTRIES.getRandomElement(random);
    }

    public enum SoundSet {
        CLASSIC("classic"),
        MINI("mini"),
        BIG("big");

        private final String identifier;
        
        SoundSet(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return this.identifier;
        }
        
    }
}