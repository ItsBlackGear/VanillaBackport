package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.platform.common.data.entity.SyncedDataHolder;
import com.blackgear.platform.common.data.entity.SyncedDataKey;
import com.blackgear.vanillabackport.common.api.extensions.entity.age.AgeLockable;
import com.blackgear.vanillabackport.common.api.extensions.entity.age.ModifiableBaby;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Squid.class)
public abstract class SquidMixin extends WaterAnimal implements ModifiableBaby, SyncedDataHolder {
    protected SquidMixin(EntityType<? extends WaterAnimal> entityType, Level level) {
        super(entityType, level);
    }
    
    @Override
    public boolean isBaby() {
        return SyncedDataHolder.get(this).get(ModSyncedEntityData.IS_BABY);
    }
    
    @Override
    public void vb$setBaby(boolean baby) {
        SyncedDataHolder.get(this).set(ModSyncedEntityData.IS_BABY, baby);
        if (baby) {
            ((AgeLockable) this).vb$setCustomAge(-24000);
        } else {
            ((AgeLockable) this).vb$setCustomAge(0);
        }
        
        this.refreshDimensions();
    }
    
    @Override
    public void vb$onSyncedDataUpdated(SyncedDataKey<?> key) {
        if (key == ModSyncedEntityData.IS_BABY) this.refreshDimensions();
    }
    
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsBaby", this.isBaby());
        tag.putInt("Age", ((AgeLockable) this).vb$getCustomAge());
    }
    
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.vb$setBaby(tag.getBoolean("IsBaby"));
        
        if (tag.contains("Age")) {
            ((AgeLockable) this).vb$setCustomAge(tag.getInt("Age"));
        }
    }
    
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
//        return super.mobInteract(player, hand);
        ItemStack itemstack = player.getItemInHand(hand);
        
        if (itemstack.getItem() instanceof SpawnEggItem egg && egg.spawnsEntity(itemstack, this.getType())) {
            if (!this.level().isClientSide()) {
                Squid babySquid = (Squid) this.getType().create(this.level());
                if (babySquid != null) {
                    ((ModifiableBaby) babySquid).vb$setBaby(true);
                    babySquid.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                    this.level().addFreshEntity(babySquid);
                    if (!player.getAbilities().instabuild) {
                        itemstack.shrink(1);
                    }
                }
            }
            
            return InteractionResult.SUCCESS;
        }
        
        return super.mobInteract(player, hand);
    }
    
    @Override
    protected EntityDimensions getDefaultDimensions(Pose pose) {
        return this.isBaby() ? EntityDimensions.scalable(0.5F, 0.5F).withEyeHeight(0.37F) : super.getDefaultDimensions(pose);
    }
}