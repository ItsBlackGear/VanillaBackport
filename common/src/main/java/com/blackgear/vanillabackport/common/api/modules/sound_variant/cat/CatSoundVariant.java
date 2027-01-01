package com.blackgear.vanillabackport.common.api.modules.sound_variant.cat;

import com.blackgear.vanillabackport.common.api.modules.sound_variant.AgeableSoundVariant;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

public record CatSoundVariant(CatSoundSet adultSounds, CatSoundSet babySounds) implements AgeableSoundVariant<CatSoundVariant.CatSoundSet> {
    public static final Codec<CatSoundVariant> CODEC = AgeableSoundVariant.codec(CatSoundSet.CODEC, CatSoundVariant::new);
    
    public record CatSoundSet(
        Optional<Holder<SoundEvent>> ambientSound,
        Optional<Holder<SoundEvent>> strayAmbientSound,
        Optional<Holder<SoundEvent>> hissSound,
        Optional<Holder<SoundEvent>> hurtSound,
        Optional<Holder<SoundEvent>> deathSound,
        Optional<Holder<SoundEvent>> eatSound,
        Optional<Holder<SoundEvent>> bedForFoodSound,
        Optional<Holder<SoundEvent>> purrSound,
        Optional<Holder<SoundEvent>> purreowSound
    ) {
        public CatSoundSet(SoundEvent ambientSound, SoundEvent strayAmbientSound, SoundEvent hissSound, SoundEvent hurtSound, SoundEvent deathSound, SoundEvent eatSound, SoundEvent bedForFoodSound, SoundEvent purrSound, SoundEvent purreowSound) {
            this(Optional.of(Holder.direct(ambientSound)), Optional.of(Holder.direct(strayAmbientSound)), Optional.of(Holder.direct(hissSound)), Optional.of(Holder.direct(hurtSound)), Optional.of(Holder.direct(deathSound)), Optional.of(Holder.direct(eatSound)), Optional.of(Holder.direct(bedForFoodSound)), Optional.of(Holder.direct(purrSound)), Optional.of(Holder.direct(purreowSound)));
        }
        
        public static final Codec<CatSoundSet> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("ambient_sound").forGetter(CatSoundSet::ambientSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("stray_ambient_sound").forGetter(CatSoundSet::strayAmbientSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hiss_sound").forGetter(CatSoundSet::hissSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hurt_sound").forGetter(CatSoundSet::hurtSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("death_sound").forGetter(CatSoundSet::deathSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("eat_sound").forGetter(CatSoundSet::eatSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("beg_for_food_sound").forGetter(CatSoundSet::bedForFoodSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("purr_sound").forGetter(CatSoundSet::purrSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("purreow_sound").forGetter(CatSoundSet::purreowSound)
        ).apply(instance, CatSoundSet::new));
    }
}