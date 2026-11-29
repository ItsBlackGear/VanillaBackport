package com.blackgear.vanillabackport.common.level.entities.mob.monster.skeleton;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.modifiers.SkeletonAttackIntervalModifier;
import com.blackgear.vanillabackport.common.registries.loot.ModLootContextParamSets;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.jetbrains.annotations.Nullable;

public class Bogged extends AbstractSkeleton implements Shearable, SkeletonAttackIntervalModifier {
    private static final EntityDataAccessor<Boolean> DATA_SHEARED = SynchedEntityData.defineId(Bogged.class, EntityDataSerializers.BOOLEAN);
    
    public Bogged(EntityType<? extends AbstractSkeleton> entityType, Level level) {
        super(entityType, level);
    }
    
    public static AttributeSupplier.Builder createAttributes() {
        return AbstractSkeleton.createAttributes().add(Attributes.MAX_HEALTH, 16.0);
    }
    
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SHEARED, false);
    }
    
    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("sheared", this.isSheared());
    }
    
    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSheared(compound.getBoolean("sheared"));
    }
    
    public boolean isSheared() {
        return this.entityData.get(DATA_SHEARED);
    }
    
    public void setSheared(boolean sheared) {
        this.entityData.set(DATA_SHEARED, sheared);
    }
    
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.SHEARS) && this.readyForShearing()) {
            this.shear(SoundSource.PLAYERS);
            this.gameEvent(GameEvent.SHEAR, player);
            if (!this.level().isClientSide) {
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            }
            
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        } else {
            return super.mobInteract(player, hand);
        }
    }
    
    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return ModSoundEvents.BOGGED_AMBIENT.get();
    }
    
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSoundEvents.BOGGED_HURT.get();
    }
    
    @Override
    protected SoundEvent getDeathSound() {
        return ModSoundEvents.BOGGED_DEATH.get();
    }
    
    @Override
    protected SoundEvent getStepSound() {
        return ModSoundEvents.BOGGED_STEP.get();
    }
    
    @Override
    protected AbstractArrow getArrow(ItemStack arrowStack, float velocity) {
        AbstractArrow projectile = super.getArrow(arrowStack, velocity);
        if (projectile instanceof Arrow arrow) {
            arrow.addEffect(new MobEffectInstance(MobEffects.POISON, 100));
        }
        
        return projectile;
    }
    
    @Override
    public int getHardAttackInterval() {
        return 50;
    }
    
    @Override
    public int getAttackInterval() {
        return 70;
    }
    
    @Override
    public void shear(SoundSource source) {
        this.level().playSound(null, this, ModSoundEvents.BOGGED_SHEAR.get(), source, 1.0F, 1.0F);
        this.spawnShearedMushrooms();
        this.setSheared(true);
    }
    
    private void spawnShearedMushrooms() {
        if (this.level() instanceof ServerLevel level) {
            LootTable lootTable = level.getServer().getLootData().getLootTable(ModBuiltInLootTables.BOGGED_SHEAR);
            LootParams lootParams = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, this.position())
                .withParameter(LootContextParams.THIS_ENTITY, this)
                .create(ModLootContextParamSets.SHEARING);
            
            for (ItemStack stack : lootTable.getRandomItems(lootParams)) {
                this.spawnAtLocation(stack, this.getBbHeight());
            }
        }
    }
    
    @Override
    public boolean readyForShearing() {
        return !this.isSheared() && this.isAlive();
    }
}