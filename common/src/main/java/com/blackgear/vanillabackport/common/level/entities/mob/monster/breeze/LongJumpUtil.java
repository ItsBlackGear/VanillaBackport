package com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze;

import java.util.Optional;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public final class LongJumpUtil {
	public static Optional<Vec3> calculateJumpVectorForAngle(Mob mob, Vec3 target, float maxJumpVelocity, int angle, boolean checkCollision) {
		Vec3 mobPos = mob.position();
		Vec3 directionVectorPlane = new Vec3(target.x - mobPos.x, 0.0, target.z - mobPos.z).normalize().scale(0.5);
		Vec3 targetPosition = target.subtract(directionVectorPlane);
		Vec3 directionVector = targetPosition.subtract(mobPos);
		float angrad = angle * Mth.DEG_TO_RAD;
		double xzAng = Math.atan2(directionVector.z, directionVector.x);
		double r2 = directionVector.subtract(0.0, directionVector.y, 0.0).lengthSqr();
		double r = Math.sqrt(r2);
		double y = directionVector.y;
		double g = mob.isNoGravity() ? 0.0 : 0.08;
		double sin2ang = Math.sin(2.0F * angrad);
		double cosangsqr = Math.pow(Math.cos(angrad), 2.0);
		double sinangrad = Math.sin(angrad);
		double cosangrad = Math.cos(angrad);
		double sinxzAng = Math.sin(xzAng);
		double cosxzAng = Math.cos(xzAng);
		double v0sqr = r2 * g / (r * sin2ang - 2.0 * y * cosangsqr);
		if (v0sqr < 0.0) {
			return Optional.empty();
		} else {
			double v0 = Math.sqrt(v0sqr);
			if (v0 > maxJumpVelocity) {
				return Optional.empty();
			} else {
				double v0r = v0 * cosangrad;
				double v0y = v0 * sinangrad;
				if (checkCollision) {
					int samples = Mth.ceil(r / v0r) * 2;
					double ri = 0.0;
					Vec3 previousPos = null;
					EntityDimensions dimensions = mob.getDimensions(Pose.LONG_JUMPING);

					for (int i = 0; i < samples - 1; i++) {
						ri += r / samples;
						double yi = sinangrad / cosangrad * ri - Math.pow(ri, 2.0) * g / (2.0 * v0sqr * Math.pow(cosangrad, 2.0));
						double xi = ri * cosxzAng;
						double zi = ri * sinxzAng;
						Vec3 samplePos = new Vec3(mobPos.x + xi, mobPos.y + yi, mobPos.z + zi);
						if (previousPos != null && !isClearTransition(mob, dimensions, previousPos, samplePos)) {
							return Optional.empty();
						}

						previousPos = samplePos;
					}
				}

				return Optional.of(new Vec3(v0r * cosxzAng, v0y, v0r * sinxzAng).scale(0.95F));
			}
		}
	}

	private static boolean isClearTransition(Mob mob, EntityDimensions dimensions, Vec3 startPos, Vec3 endPos) {
		Vec3 direction = endPos.subtract(startPos);
		double minDimension = Math.min(dimensions.width, dimensions.height);
		int checks = Mth.ceil(direction.length() / minDimension);
		Vec3 normalizedDirection = direction.normalize();
		Vec3 nextPointToCheck = startPos;

		for (int i = 0; i < checks; i++) {
			nextPointToCheck = i == checks - 1 ? endPos : nextPointToCheck.add(normalizedDirection.scale(minDimension * 0.9F));
			if (!mob.level().noCollision(mob, dimensions.makeBoundingBox(nextPointToCheck))) {
				return false;
			}
		}

		return true;
	}
}
