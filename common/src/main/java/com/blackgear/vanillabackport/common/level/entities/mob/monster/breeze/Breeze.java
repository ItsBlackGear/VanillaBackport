package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.extensions.entity.pose.ModPoses;
import com.mojang.serialization.Dynamic;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

import static com.blackgear.vanillabackport.core.util.Utilities.*;

public class Breeze extends Monster {
    public AnimationState idle = new AnimationState();
    public AnimationState slide = new AnimationState();
    public AnimationState slideBack = new AnimationState();
    public AnimationState longJump = new AnimationState();
    public AnimationState shoot = new AnimationState();
    public AnimationState inhale = new AnimationState();
    private int jumpTrailStartedTick = 0;
    private int soundTick = 0;
    
    public Breeze(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.setPathfindingMalus(BlockPathTypes.TRAPDOOR, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
        this.xpReward = 10;
    }
    
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.63F)
            .add(Attributes.MAX_HEALTH, 30.0)
            .add(Attributes.FOLLOW_RANGE, 24.0)
            .add(Attributes.ATTACK_DAMAGE, 3.0);
    }
    
    @Override
    protected Brain<?> makeBrain(Dynamic<?> dynamic) {
        return BreezeAi.makeBrain(this, this.brainProvider().makeBrain(dynamic));
    }
    
    @Override @SuppressWarnings("unchecked")
    public Brain<Breeze> getBrain() {
        return (Brain<Breeze>) super.getBrain();
    }
    
    @Override
    protected Brain.Provider<Breeze> brainProvider() {
        return Brain.provider(BreezeAi.MEMORY_TYPES, BreezeAi.SENSOR_TYPES);
    }
    
    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (this.level().isClientSide() && DATA_POSE.equals(key)) {
            this.resetAnimations();
            if (this.getPose() == ModPoses.SHOOTING.get()) {
                this.shoot.startIfStopped(this.tickCount);
            } else if (this.getPose() == ModPoses.INHALING.get()) {
                this.inhale.startIfStopped(this.tickCount);
            } else if (this.getPose() == ModPoses.SLIDING.get()) {
                this.slide.startIfStopped(this.tickCount);
            }
        }
        
        super.onSyncedDataUpdated(key);
    }
    
    private void resetAnimations() {
        this.shoot.stop();
        this.idle.stop();
        this.inhale.stop();
        this.longJump.stop();
    }
    
    @Override
    public void tick() {
        Pose pose = this.getPose();
        if (pose == ModPoses.SHOOTING.get() || pose == ModPoses.INHALING.get() || pose == Pose.STANDING) {
            this.resetJumpTrail().emitGroundParticles(1 + this.getRandom().nextInt(1));
        } else if (pose == ModPoses.SLIDING.get()) {
            this.emitGroundParticles(20);
        } else if (pose == Pose.LONG_JUMPING) {
            this.longJump.startIfStopped(this.tickCount);
            this.emitJumpTrailParticles();
        }
        
        this.idle.startIfStopped(this.tickCount);
        if (pose != ModPoses.SLIDING.get() && this.slide.isStarted()) {
            this.slideBack.start(this.tickCount);
            this.slide.stop();
        }
        
        this.soundTick = this.soundTick == 0 ? this.random.nextIntBetweenInclusive(1, 80) : this.soundTick - 1;
        if (this.soundTick == 0) {
            this.playWhirlSound();
        }
        
        super.tick();
    }
    
    public Breeze resetJumpTrail() {
        this.jumpTrailStartedTick = 0;
        return this;
    }
    
    public void emitJumpTrailParticles() {
        if (++this.jumpTrailStartedTick <= 5) {
            BlockState ground = !this.getFeetBlockState().isAir() ? this.getFeetBlockState() : this.getBlockStateOn();
            Vec3 movement = this.getDeltaMovement();
            Vec3 centered = this.position().add(movement).add(0.0, 0.1F, 0.0);
            
            for (int i = 0; i < 3; i++) {
                this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, ground), centered.x, centered.y, centered.z, 0.0, 0.0, 0.0);
            }
        }
    }
    
    public void emitGroundParticles(int amount) {
        if (!this.isPassenger()) {
            Vec3 boundingBoxCenter = this.getBoundingBox().getCenter();
            Vec3 position = new Vec3(boundingBoxCenter.x, this.position().y, boundingBoxCenter.z);
            BlockState ground = !this.getFeetBlockState().isAir() ? this.getFeetBlockState() : this.getBlockStateOn();
            if (ground.getRenderShape() != RenderShape.INVISIBLE) {
                for (int i = 0; i < amount; i++) {
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, ground), position.x, position.y, position.z, 0.0, 0.0, 0.0);
                }
            }
        }
    }
    
    @Override
    public void playAmbientSound() {
        if (this.getTarget() == null || !this.onGround()) {
            Vec3 pos = this.position();
            this.level().playLocalSound(pos.x(), pos.y(), pos.z(), this.getAmbientSound(), this.getSoundSource(), 1.0F, 1.0F, false);
        }
    }
    
    public void playWhirlSound() {
        float pitch = 0.7F + 0.4F * this.random.nextFloat();
        float volume = 0.8F + 0.2F * this.random.nextFloat();
        Vec3 pos = this.position();
        this.level().playLocalSound(pos.x(), pos.y(), pos.z(), ModSoundEvents.BREEZE_WHIRL.get(), this.getSoundSource(), volume, pitch, false);
    }
    
    @Override
    protected SoundEvent getDeathSound() {
        return ModSoundEvents.BREEZE_DEATH.get();
    }
    
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSoundEvents.BREEZE_HURT.get();
    }
    
    @Override
    protected SoundEvent getAmbientSound() {
        return this.onGround() ? ModSoundEvents.BREEZE_IDLE_GROUND.get() : ModSoundEvents.BREEZE_IDLE_AIR.get();
    }
    
    public Optional<LivingEntity> getHurtBy() {
        return this.getBrain()
            .getMemory(MemoryModuleType.HURT_BY)
            .map(DamageSource::getEntity)
            .filter(entity -> entity instanceof LivingEntity)
            .map(entity -> (LivingEntity)entity);
    }
    
    public boolean withinInnerCircleRange(Vec3 target) {
        Vec3 ourPosition = Vec3.atCenterOf(this.blockPosition());
        return VectorUtils.closerThan(target, ourPosition, 4.0, 10.0);
    }
    
    @Override
    protected void customServerAiStep() {
        ServerLevel level = (ServerLevel) this.level();
        level.getProfiler().push("breezeBrain");
        this.getBrain().tick(level, this);
        level.getProfiler().popPush("breezeActivityUpdate");
        BreezeAi.updateActivity(this);
        level.getProfiler().pop();
        super.customServerAiStep();
    }
    
    @Override
    public boolean canAttack(LivingEntity target) {
        return (target.getType() == EntityType.PLAYER || target.getType() == EntityType.IRON_GOLEM) && super.canAttack(target);
    }
    
    @Override
    public int getMaxHeadYRot() {
        return 30;
    }
    
    @Override
    public int getHeadRotSpeed() {
        return 25;
    }
    
    public double getFiringYPosition() {
        return this.getY() + this.getBbHeight() / 2.0F + 0.3F;
    }
    
    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.getEntity() instanceof Breeze || super.isInvulnerableTo(source);
    }
    
    @Override
    public double getFluidJumpThreshold() {
        return this.getEyeHeight();
    }
    
    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        if (fallDistance > 3.0F) {
            this.playSound(ModSoundEvents.BREEZE_LAND.get());
        }
        
        return super.causeFallDamage(fallDistance, multiplier, source);
    }
    
    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.EVENTS;
    }
}
