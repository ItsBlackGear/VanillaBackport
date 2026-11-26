package com.blackgear.vanillabackport.common.level.entities;

import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.projectile_items.DispenseConfig;
import com.blackgear.vanillabackport.common.api.modules.projectile_items.ItemSpawner;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;

public class OminousItemSpawner extends Entity {
    private static final EntityDataAccessor<ItemStack> DATA_ITEM = SynchedEntityData.defineId(OminousItemSpawner.class, EntityDataSerializers.ITEM_STACK);
    private long spawnItemAfterTicks;
    
    public OminousItemSpawner(EntityType<?> entityType, Level level) {
        super(entityType, level);
        this.noPhysics = true;
    }
    
    public static OminousItemSpawner create(Level level, ItemStack item) {
        OminousItemSpawner spawner = new OminousItemSpawner(ModEntityTypes.OMINOUS_ITEM_SPAWNER.get(), level);
        spawner.spawnItemAfterTicks = level.random.nextIntBetweenInclusive(60, 120);
        spawner.setItem(item);
        return spawner;
    }
    
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.tickClient();
        } else {
            this.tickServer();
        }
    }
    
    private void tickServer() {
        if (this.tickCount == this.spawnItemAfterTicks - 36L) {
            this.level().playSound(null, this.blockPosition(), ModSoundEvents.TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM.get(), SoundSource.NEUTRAL);
        }
        
        if (this.tickCount >= this.spawnItemAfterTicks) {
            this.spawnItem();
            this.kill();
        }
    }
    
    private void tickClient() {
        if (this.level().getGameTime() % 5L == 0L) {
            this.addParticles();
        }
    }
    
    private void spawnItem() {
        if (this.level() instanceof ServerLevel level) {
            ItemStack item = this.getItem();
            if (!item.isEmpty()) {
                Entity spawnedEntity;
                if (ItemSpawner.getItem(item.getItem()).isPresent()) {
                    ItemSpawner.ProjectileItem projectileItem = ItemSpawner.getItem(item.getItem()).get();
                    Direction direction = Direction.DOWN;
                    Projectile projectile = projectileItem.asProjectile(level, this.position(), item, direction);
                    projectile.setOwner(this);
                    DispenseConfig dispenseConfig = projectileItem.createDispenseConfig();
                    projectileItem.shoot(projectile, direction.getStepX(), direction.getStepY(), direction.getStepZ(), dispenseConfig.power(), dispenseConfig.uncertainty());
                    dispenseConfig.overrideDispenseEvent().ifPresent(i -> level.levelEvent(i, this.blockPosition(), 0));
                    spawnedEntity = projectile;
                } else {
                    spawnedEntity = new ItemEntity(level, this.getX(), this.getY(), this.getZ(), item);
                }
                
                level.addFreshEntity(spawnedEntity);
                level.levelEvent(3021, this.blockPosition(), 1);
                level.gameEvent(spawnedEntity, GameEvent.ENTITY_PLACE, this.position());
                this.setItem(ItemStack.EMPTY);
            }
        }
    }
    
    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_ITEM, ItemStack.EMPTY);
    }
    
    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        ItemStack itemStack = compound.contains("item", 10)
            ? ItemStack.of(compound.getCompound("item"))
            : ItemStack.EMPTY;
        this.setItem(itemStack);
        this.spawnItemAfterTicks = compound.getLong("spawn_item_after_ticks");
    }
    
    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        if (!this.getItem().isEmpty()) {
            compound.put("item", this.getItem().save(new CompoundTag()).copy());
        }
        
        compound.putLong("spawn_item_after_ticks", this.spawnItemAfterTicks);
    }
    
    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return false;
    }
    
    @Override
    protected boolean couldAcceptPassenger() {
        return false;
    }
    
    @Override
    protected void addPassenger(Entity passenger) {
        throw new IllegalStateException("Should never addPassenger without checking couldAcceptPassenger()");
    }
    
    @Override
    public PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }
    
    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }
    
    public void addParticles() {
        Vec3 flyTowards = this.position();
        int particleCount = this.random.nextIntBetweenInclusive(1, 3);
        
        for (int i = 0; i < particleCount; i++) {
            Vec3 flyFrom = new Vec3(
                this.getX() + 0.4 * (this.random.nextGaussian() - this.random.nextGaussian()),
                this.getY() + 0.4 * (this.random.nextGaussian() - this.random.nextGaussian()),
                this.getZ() + 0.4 * (this.random.nextGaussian() - this.random.nextGaussian())
            );
            Vec3 randomDirection = flyTowards.vectorTo(flyFrom);
            this.level()
                .addParticle(ModParticles.OMINOUS_SPAWNING.get(), flyTowards.x(), flyTowards.y(), flyTowards.z(), randomDirection.x(), randomDirection.y(), randomDirection.z());
        }
    }
    
    public ItemStack getItem() {
        return this.getEntityData().get(DATA_ITEM);
    }
    
    private void setItem(final ItemStack itemStack) {
        this.getEntityData().set(DATA_ITEM, itemStack);
    }
    
    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }
}
