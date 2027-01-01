package com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken;

import com.blackgear.vanillabackport.common.api.modules.sound_variant.AgeableSoundVariant;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

public record ChickenSoundVariant(ChickenSoundSet adultSounds, ChickenSoundSet babySounds) implements AgeableSoundVariant<ChickenSoundVariant.ChickenSoundSet> {
    public static final Codec<ChickenSoundVariant> CODEC = AgeableSoundVariant.codec(ChickenSoundSet.CODEC, ChickenSoundVariant::new);
    
    public record ChickenSoundSet(
        Optional<Holder<SoundEvent>> ambientSound,
        Optional<Holder<SoundEvent>> deathSound,
        Optional<Holder<SoundEvent>> hurtSound,
        Optional<Holder<SoundEvent>> stepSound
    ) {
        public ChickenSoundSet(SoundEvent ambientSound, SoundEvent deathSound, SoundEvent hurtSound, SoundEvent stepSound) {
            this(Optional.of(Holder.direct(ambientSound)), Optional.of(Holder.direct(deathSound)), Optional.of(Holder.direct(hurtSound)), Optional.of(Holder.direct(stepSound)));
        }
        
        public static final Codec<ChickenSoundSet> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("ambient_sound").forGetter(ChickenSoundSet::ambientSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("death_sound").forGetter(ChickenSoundSet::deathSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hurt_sound").forGetter(ChickenSoundSet::hurtSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("step_sound").forGetter(ChickenSoundSet::stepSound)
        ).apply(instance, ChickenSoundSet::new));
    }
}