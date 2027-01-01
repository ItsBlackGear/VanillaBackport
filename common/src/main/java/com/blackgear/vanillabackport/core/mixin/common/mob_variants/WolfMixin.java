package com.blackgear.vanillabackport.core.mixin.common.mob_variants;

import com.blackgear.vanillabackport.common.api.extensions.access.entity.MobBehaviorAccess;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.SoundVariantHolder;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant.WolfSoundSet;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfDataVariants;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.mixin.common.access.WolfAccessor;
import com.blackgear.vanillabackport.core.util.Utilities.ColorUtils;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Wolf.class)
public abstract class WolfMixin extends TamableAnimal implements SoundVariantHolder<WolfSoundVariant>, VariantDataHolder<WolfDataVariant>, MobBehaviorAccess {
    @Shadow public abstract DyeColor getCollarColor();
    @Shadow protected abstract boolean canArmorAbsorb(DamageSource damageSource);
    
    protected WolfMixin(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }
    
    @Override
    public void setVariantData(WolfDataVariant variant) {
        VariantUtils.setVariant(this, variant, WolfDataVariants.REGISTRIES, ModSyncedEntityData.WOLF_VARIANTS);
    }
    
    @Override
    public Optional<WolfDataVariant> getVariantData() {
        return Optional.ofNullable(VariantUtils.getVariant(this, WolfDataVariants.REGISTRIES, ModSyncedEntityData.WOLF_VARIANTS));
    }
    
    @Override
    public void vb$setSoundVariant(WolfSoundVariant variant) {
        VariantUtils.setVariant(this, variant, WolfSoundVariants.REGISTRIES, ModSyncedEntityData.WOLF_SOUND_VARIANTS);
    }
    
    @Override
    public WolfSoundVariant vb$getSoundVariant() {
        return VariantUtils.getVariant(this, WolfSoundVariants.REGISTRIES, ModSyncedEntityData.WOLF_SOUND_VARIANTS);
    }
    
    @Unique
    private WolfSoundSet vb$getSoundSet() {
        return this.isBaby() ? this.vb$getSoundVariant().babySounds() : this.vb$getSoundVariant().adultSounds();
    }
    
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void vb$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        VariantUtils.addVariantSaveData(this, tag, WolfDataVariants.REGISTRIES);
        VariantUtils.addSoundVariantSaveData(this, tag, WolfSoundVariants.REGISTRIES);
    }
    
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void vb$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        VariantUtils.readVariantSaveData(this, tag, WolfDataVariants.REGISTRIES);
        VariantUtils.readSoundVariantSaveData(this, tag, WolfSoundVariants.REGISTRIES);
    }
    
    @Override
    public SpawnGroupData vb$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        this.vb$setSoundVariant(WolfSoundVariants.pickRandomSoundVariant(level.getRandom()));
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), WolfDataVariants.REGISTRIES).ifPresent(this::setVariantData);
        return spawnData;
    }
    
    @Inject(
        method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/Wolf;",
        at = @At("RETURN")
    )
    private void vb$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Wolf> cir) {
        Wolf child = cir.getReturnValue();
        if (child != null && otherParent instanceof Wolf mate) {
            if (this.isTame()) {
                DyeColor fatherColor = this.getCollarColor();
                DyeColor motherColor = mate.getCollarColor();
                ((WolfAccessor) child).callSetCollarColor(ColorUtils.getMixedColor(level, fatherColor, motherColor));
            }
            
            SoundVariantHolder.trySetOffspringVariant(child, this, WolfSoundVariants.REGISTRIES);
            VariantDataHolder.trySetOffspringVariant(child, this, mate);
        }
    }
    
    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    public void vb$getAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasWolfSoundVariants.get()) return;
        
        Wolf wolf = (Wolf)(Object) this;
        if (wolf.isAngry()) {
            cir.setReturnValue(this.vb$getSoundSet().growlSound().map(Holder::value).orElse(null));
        } else if (wolf.getRandom().nextInt(3) == 0) {
            cir.setReturnValue(
                wolf.isTame() && wolf.getHealth() < 20.0F
                    ? this.vb$getSoundSet().whineSound().map(Holder::value).orElse(null)
                    : this.vb$getSoundSet().pantSound().map(Holder::value).orElse(null)
            );
        } else {
            cir.setReturnValue(this.vb$getSoundSet().ambientSound().map(Holder::value).orElse(null));
        }
    }
    
    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    private void vb$getHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasWolfSoundVariants.get() || this.canArmorAbsorb(source)) return;
        cir.setReturnValue(this.vb$getSoundSet().hurtSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    private void vb$getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasWolfSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().deathSound().map(Holder::value).orElse(null));
    }
    
    @WrapOperation(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Wolf;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$playStepSound(Wolf instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasWolfSoundVariants.get()) {
            sound = this.vb$getSoundSet().stepSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
}