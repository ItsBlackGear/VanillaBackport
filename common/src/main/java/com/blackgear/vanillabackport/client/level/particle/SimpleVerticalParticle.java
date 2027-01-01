package com.blackgear.vanillabackport.client.level.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

@Environment(EnvType.CLIENT)
public class SimpleVerticalParticle extends TextureSheetParticle {
	private SimpleVerticalParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, boolean upwards) {
		super(level, x, y, z, xSpeed, ySpeed, zSpeed);
		this.xd = xSpeed;
		this.zd = zSpeed;
		this.yd = ySpeed;
		this.gravity = 0.0F;
		this.yd += upwards ? 0.03 : -0.03;
		this.quadSize = this.quadSize * (this.random.nextFloat() * 0.6F + 0.5F);
		this.lifetime = 8;
	}

	@Override
	public ParticleRenderType getRenderType() {
		return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
	}
	
	@Environment(EnvType.CLIENT)
	public record PauseMobGrowthProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
		@Override
		public Particle createParticle(
			SimpleParticleType options,
			ClientLevel level,
			double x,
			double y,
			double z,
			double xSpeed,
			double ySpeed,
			double zSpeed
		) {
			SimpleVerticalParticle particle = new SimpleVerticalParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, false);
			particle.pickSprite(this.sprite);
			return particle;
		}
	}

	@Environment(EnvType.CLIENT)
	public record ResetMobGrowthProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
		@Override
		public Particle createParticle(
			SimpleParticleType type,
			ClientLevel level,
			double x,
			double y,
			double z,
			double xSpeed,
			double ySpeed,
			double zSpeed
		) {
			SimpleVerticalParticle particle = new SimpleVerticalParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, true);
			particle.pickSprite(this.sprite);
			return particle;
		}
	}
}
