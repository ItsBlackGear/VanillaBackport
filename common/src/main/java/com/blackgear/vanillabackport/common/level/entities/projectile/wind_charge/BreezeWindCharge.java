package com.blackgear.vanillabackport.common.level.entities.projectile.wind_charge;

import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.level.entities.mob.monster.breeze.Breeze;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BreezeWindCharge extends AbstractWindCharge {
	public BreezeWindCharge(EntityType<? extends AbstractWindCharge> entityType, Level level) {
		super(entityType, level);
	}

	public BreezeWindCharge(Breeze breeze, Level level) {
		super(ModEntityTypes.BREEZE_WIND_CHARGE.get(), level, breeze, breeze.getX(), breeze.getFiringYPosition(), breeze.getZ());
	}

	@Override
	protected void explode(Vec3 pos) {
		WindBurst.explode(
			this.level(),
			this,
			null,
			EXPLOSION_DAMAGE_CALCULATOR,
			pos.x(),
			pos.y(),
			pos.z(),
			3.0F,
			false,
			Level.ExplosionInteraction.NONE,
			ModParticles.GUST_EMITTER_SMALL.get(),
			ModParticles.GUST_EMITTER_LARGE.get(),
			ModSoundEvents.BREEZE_WIND_CHARGE_BURST
		);
	}
}
