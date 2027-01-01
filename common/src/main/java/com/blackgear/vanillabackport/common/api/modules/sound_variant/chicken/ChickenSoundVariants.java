package com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant.ChickenSoundSet;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class ChickenSoundVariants {
    public static final BuiltInCoreRegistry<ChickenSoundVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("chicken_sound_variants"), VanillaBackport.NAMESPACE);
    
    public static final RegistryKey<ChickenSoundVariant> CLASSIC = register(SoundSet.CLASSIC, ModSoundEvents.CHICKEN_CLASSIC_SOUND_SET.get());
    public static final RegistryKey<ChickenSoundVariant> PICKY = register(SoundSet.PICKY, ModSoundEvents.CHICKEN_PICKY_SOUND_SET.get());

    private static RegistryKey<ChickenSoundVariant> register(SoundSet soundSet, ChickenSoundSet set) {
        return REGISTRIES.registerKey(soundSet.getIdentifier(), new ChickenSoundVariant(set, ModSoundEvents.BABY_CHICKEN_SOUND_SET.get()));
    }
    
    public static ChickenSoundVariant pickRandomSoundVariant(RandomSource random) {
        return REGISTRIES.getRandomElement(random);
    }

    public enum SoundSet {
        CLASSIC("classic"),
        PICKY("picky");

        private final String identifier;
        
        SoundSet(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return this.identifier;
        }
        
    }
}