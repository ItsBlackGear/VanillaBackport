package com.blackgear.vanillabackport.core.mixin.common.extension.entity;

import com.blackgear.vanillabackport.common.api.extensions.entity.mounts.ModBoatTypes;
import net.minecraft.world.entity.vehicle.Boat.Type;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Mixin(Type.class)
public class BoatTypeMixin {
    @Mutable @Shadow @Final private static Type[] $VALUES;
    
    @Invoker("<init>")
    public static Type create(String id, int ordinal, Block block, String name) {
        throw new AssertionError();
    }

    @Inject(
        method = "<clinit>",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/world/entity/vehicle/Boat$Type;$VALUES:[Lnet/minecraft/world/entity/vehicle/Boat$Type;",
            shift = At.Shift.AFTER,
            opcode = Opcodes.PUTSTATIC
        ))
    private static void vb$addCustomAction(CallbackInfo ci) {
        List<Type> values = new ArrayList<>(Arrays.asList($VALUES));
        for (ModBoatTypes addition : ModBoatTypes.values()) {
            values.add(create(addition.name(), values.size(), Blocks.OAK_PLANKS, addition.getName()));
        }
        
        $VALUES = values.toArray(new Type[0]);
    }
    
    @Inject(method = "getPlanks", at = @At("HEAD"), cancellable = true)
    private void vb$getPlanks(CallbackInfoReturnable<Block> cir) {
        for (ModBoatTypes type : ModBoatTypes.values()) {
            if (((Type)(Object) this) == type.get()) {
                cir.setReturnValue(type.getPlanks().get());
                return;
            }
        }
    }
}