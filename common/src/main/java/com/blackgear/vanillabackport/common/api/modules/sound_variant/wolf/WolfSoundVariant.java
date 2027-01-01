package com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf;

import com.blackgear.vanillabackport.common.api.modules.sound_variant.AgeableSoundVariant;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

public record WolfSoundVariant(WolfSoundSet adultSounds, WolfSoundSet babySounds) implements AgeableSoundVariant<WolfSoundVariant.WolfSoundSet> {
    public static final Codec<WolfSoundVariant> CODEC = AgeableSoundVariant.codec(WolfSoundSet.CODEC, WolfSoundVariant::new);
    
    public record WolfSoundSet(
        Optional<Holder<SoundEvent>> ambientSound,
        Optional<Holder<SoundEvent>> deathSound,
        Optional<Holder<SoundEvent>> growlSound,
        Optional<Holder<SoundEvent>> hurtSound,
        Optional<Holder<SoundEvent>> pantSound,
        Optional<Holder<SoundEvent>> whineSound,
        Optional<Holder<SoundEvent>> stepSound
    ) {
        public WolfSoundSet(SoundEvent ambientSound, SoundEvent deathSound, SoundEvent growlSound, SoundEvent hurtSound, SoundEvent pantSound, SoundEvent whineSound, SoundEvent stepSound) {
            this(Optional.of(Holder.direct(ambientSound)), Optional.of(Holder.direct(deathSound)), Optional.of(Holder.direct(growlSound)), Optional.of(Holder.direct(hurtSound)), Optional.of(Holder.direct(pantSound)), Optional.of(Holder.direct(whineSound)), Optional.of(Holder.direct(stepSound)));
        }
        
        public static final Codec<WolfSoundSet> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("ambient_sound").forGetter(WolfSoundSet::ambientSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("death_sound").forGetter(WolfSoundSet::deathSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("growl_sound").forGetter(WolfSoundSet::growlSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hurt_sound").forGetter(WolfSoundSet::hurtSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("pant_sound").forGetter(WolfSoundSet::pantSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("whine_sound").forGetter(WolfSoundSet::pantSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("step_sound").forGetter(WolfSoundSet::whineSound)
        ).apply(instance, WolfSoundSet::new));
    }
}