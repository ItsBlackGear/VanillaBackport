package com.blackgear.vanillabackport.core.mixin.common.extension.entity;

import com.blackgear.vanillabackport.common.api.extensions.entity.pose.ModPoses;
import net.minecraft.world.entity.Pose;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Mixin(Pose.class)
public class PoseMixin {
    @Mutable @Shadow @Final private static Pose[] $VALUES;
    
    @Invoker("<init>")
    public static Pose create(String name, int ordinal) {
        throw new AssertionError();
    }

    @Inject(
        method = "<clinit>",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/world/entity/Pose;$VALUES:[Lnet/minecraft/world/entity/Pose;",
            shift = At.Shift.AFTER,
            opcode = Opcodes.PUTSTATIC
        ))
    private static void vb$addCustomAction(CallbackInfo ci) {
        List<Pose> values = new ArrayList<>(Arrays.asList($VALUES));
        for (ModPoses addition : ModPoses.values()) {
            values.add(create(addition.name(), values.size()));
        }
        
        $VALUES = values.toArray(new Pose[0]);
    }
}