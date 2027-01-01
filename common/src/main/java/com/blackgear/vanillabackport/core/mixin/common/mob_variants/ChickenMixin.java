package com.blackgear.vanillabackport.core.mixin.common.mob_variants;

import com.blackgear.vanillabackport.common.api.extensions.access.entity.EntityDataHolder;
import com.blackgear.vanillabackport.common.api.extensions.access.entity.MobBehaviorAccess;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantSpawner;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.SoundVariantHolder;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import com.blackgear.vanillabackport.core.util.WorldUtilities.LootUtils;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Chicken.class)
public abstract class ChickenMixin extends Animal implements SoundVariantHolder<ChickenSoundVariant>, VariantDataHolder<ChickenVariant>, EntityDataHolder, MobBehaviorAccess {
    protected ChickenMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void setVariantData(ChickenVariant variant) {
        VariantUtils.setVariant(this, variant, ChickenVariants.REGISTRIES, ModSyncedEntityData.CHICKEN_VARIANTS);
    }
    
    @Override
    public Optional<ChickenVariant> getVariantData() {
        return Optional.ofNullable(VariantUtils.getVariant(this, ChickenVariants.REGISTRIES, ModSyncedEntityData.CHICKEN_VARIANTS));
    }
    
    @Override
    public void vb$setSoundVariant(ChickenSoundVariant variant) {
        VariantUtils.setVariant(this, variant, ChickenSoundVariants.REGISTRIES, ModSyncedEntityData.CHICKEN_SOUND_VARIANTS);
    }
    
    @Override
    public ChickenSoundVariant vb$getSoundVariant() {
        return VariantUtils.getVariant(this, ChickenSoundVariants.REGISTRIES, ModSyncedEntityData.CHICKEN_SOUND_VARIANTS);
    }
    
    @Unique
    private ChickenSoundVariant.ChickenSoundSet vb$getSoundSet() {
        return this.isBaby() ? this.vb$getSoundVariant().babySounds() : this.vb$getSoundVariant().adultSounds();
    }
    
    @Override
    public void vb$addAdditionalSaveData(CompoundTag tag) {
        VariantUtils.addVariantSaveData(this, tag, ChickenVariants.REGISTRIES);
        VariantUtils.addSoundVariantSaveData(this, tag, ChickenSoundVariants.REGISTRIES);
    }
    
    @Override
    public void vb$readAdditionalSaveData(CompoundTag tag) {
        VariantUtils.readVariantSaveData(this, tag, ChickenVariants.REGISTRIES);
        VariantUtils.readSoundVariantSaveData(this, tag, ChickenSoundVariants.REGISTRIES);
    }
    
    @Override
    public SpawnGroupData vb$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        this.vb$setSoundVariant(ChickenSoundVariants.pickRandomSoundVariant(level.getRandom()));
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), ChickenVariants.REGISTRIES, VariantSpawner.FARM_ANIMALS).ifPresent(this::setVariantData);
        return spawnData;
    }
    
    @Inject(
        method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/Chicken;",
        at = @At("RETURN")
    )
    private void vb$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Chicken> cir) {
        Chicken child = cir.getReturnValue();
        if (child != null && otherParent instanceof Chicken mate) {
            SoundVariantHolder.trySetOffspringVariant(child, this, ChickenSoundVariants.REGISTRIES);
            VariantDataHolder.trySetOffspringVariant(child, this, mate);
        }
    }
    
    @ModifyArg(
        method = "aiStep",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Chicken;spawnAtLocation(Lnet/minecraft/world/level/ItemLike;)Lnet/minecraft/world/entity/item/ItemEntity;"),
        index = 0
    )
    private ItemLike vb$modifyEggDrop(ItemLike originalItem) {
        Optional<ChickenVariant> variant = this.getVariantData();

        if (variant.isPresent() && !VariantUtils.matches(ChickenVariants.REGISTRIES, variant.get(), ChickenVariants.TEMPERATE)) {
            if (LootUtils.dropFromGiftLootTable(this, (ServerLevel) this.level(), ModBuiltInLootTables.CHICKEN_LAY, (level, stack) -> this.spawnAtLocation(stack))) {
                return Items.AIR;
            }
        }

        return originalItem;
    }
    
    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    public void vb$getAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasChickenSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().ambientSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    public void vb$getHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasChickenSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().hurtSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    public void vb$getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasChickenSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().deathSound().map(Holder::value).orElse(null));
    }
    
    @WrapOperation(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Chicken;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$playStepSound(Chicken instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasChickenSoundVariants.get()) {
            sound = this.vb$getSoundSet().stepSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
}