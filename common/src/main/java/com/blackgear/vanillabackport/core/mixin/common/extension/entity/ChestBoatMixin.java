package com.blackgear.vanillabackport.core.mixin.common.extension.entity;

import com.blackgear.vanillabackport.common.api.extensions.entity.mounts.ModBoatTypes;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestBoat.class)
public abstract class ChestBoatMixin extends Boat {
    public ChestBoatMixin(EntityType<? extends Boat> entityType, Level level) {
        super(entityType, level);
    }
    
    @Inject(method = "getDropItem", at = @At("HEAD"), cancellable = true)
    private void vb$handleBoatDrops(CallbackInfoReturnable<Item> cir) {
        if (this.getVariant() == ModBoatTypes.PALE_OAK.get()) {
            cir.setReturnValue(ModItems.PALE_OAK_CHEST_BOAT.get());
        } else if (this.getVariant() == ModBoatTypes.POPLAR.get()) {
            cir.setReturnValue(ModItems.POPLAR_CHEST_BOAT.get());
        }
    }
}