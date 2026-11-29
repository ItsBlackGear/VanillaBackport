package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class BreezeUtil {
    public static Vec3 randomPointBehindTarget(LivingEntity enemy, RandomSource random) {
        float viewAngle = enemy.yHeadRot + 180.0F + (float) random.nextGaussian() * 90.0F / 2.0F;
        float scale = Mth.lerp(random.nextFloat(), 4.0F, 8.0F);
        Vec3 direction = Vec3.directionFromRotation(0.0F, viewAngle).scale(scale);
        return enemy.position().add(direction);
    }
    
    public static boolean hasLineOfSight(Breeze breeze, Vec3 target) {
        Vec3 from = new Vec3(breeze.getX(), breeze.getY(), breeze.getZ());
        return target.distanceTo(from) <= getMaxLineOfSightTestRange(breeze) &&
            breeze.level().clip(new ClipContext(from, target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, breeze)).getType() == HitResult.Type.MISS;
    }
    
    private static double getMaxLineOfSightTestRange(Breeze breeze) {
        return Math.max(50.0, breeze.getAttributeValue(Attributes.FOLLOW_RANGE));
    }
}