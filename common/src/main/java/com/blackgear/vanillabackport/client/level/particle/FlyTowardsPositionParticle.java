package com.blackgear.vanillabackport.client.level.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

@Environment(EnvType.CLIENT)
public class FlyTowardsPositionParticle extends TextureSheetParticle {
	private final double xStart;
	private final double yStart;
	private final double zStart;
	private final boolean isGlowing;
	private final LifetimeAlpha lifetimeAlpha;

	FlyTowardsPositionParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
		this(level, x, y, z, xSpeed, ySpeed, zSpeed, false, LifetimeAlpha.ALWAYS_OPAQUE);
	}

	FlyTowardsPositionParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, boolean isGlowing, LifetimeAlpha lifetimeAlpha) {
		super(level, x, y, z);
		this.isGlowing = isGlowing;
		this.lifetimeAlpha = lifetimeAlpha;
		this.setAlpha(lifetimeAlpha.startAlpha());
		this.xd = xSpeed;
		this.yd = ySpeed;
		this.zd = zSpeed;
		this.xStart = x;
		this.yStart = y;
		this.zStart = z;
		this.xo = x + xSpeed;
		this.yo = y + ySpeed;
		this.zo = z + zSpeed;
		this.x = this.xo;
		this.y = this.yo;
		this.z = this.zo;
		this.quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.2F);
		float colorShift = this.random.nextFloat() * 0.6F + 0.4F;
		this.rCol = 0.9F * colorShift;
		this.gCol = 0.9F * colorShift;
		this.bCol = colorShift;
		this.hasPhysics = false;
		this.lifetime = (int)(Math.random() * 10.0) + 30;
	}

	@Override
	public ParticleRenderType getRenderType() {
		return this.lifetimeAlpha.isOpaque() ? ParticleRenderType.PARTICLE_SHEET_OPAQUE : ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

	@Override
	public void move(double x, double y, double z) {
		this.setBoundingBox(this.getBoundingBox().move(x, y, z));
		this.setLocationFromBoundingbox();
	}

	@Override
	public int getLightColor(float partialTick) {
		if (this.isGlowing) {
			return 240;
		} else {
			int lightCoords = super.getLightColor(partialTick);
			float brightness = (float) this.age / this.lifetime;
			brightness *= brightness;
			brightness *= brightness;
			int smoothBlock = lightCoords & 0xFF;
			int smoothSky = lightCoords >> 16 & 0xFF;
			smoothSky += (int) (brightness * 15.0F * 16.0F);
			if (smoothSky > 240) {
				smoothSky = 240;
			}

			return smoothBlock | smoothSky << 16;
		}
	}

	@Override
	public void tick() {
		this.xo = this.x;
		this.yo = this.y;
		this.zo = this.z;
		if (this.age++ >= this.lifetime) {
			this.remove();
		} else {
			float pos = (float)this.age / this.lifetime;
			pos = 1.0F - pos;
			float pp = 1.0F - pos;
			pp *= pp;
			pp *= pp;
			this.x = this.xStart + this.xd * pos;
			this.y = this.yStart + this.yd * pos - pp * 1.2F;
			this.z = this.zStart + this.zd * pos;
		}
	}

	@Override
	public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
		this.setAlpha(this.lifetimeAlpha.currentAlphaForAge(this.age, this.lifetime, partialTicks));
		super.render(buffer, camera, partialTicks);
	}

	@Environment(EnvType.CLIENT)
	public static class VaultConnectionProvider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet sprite;

		public VaultConnectionProvider(SpriteSet sprite) {
			this.sprite = sprite;
		}

		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			FlyTowardsPositionParticle particle = new FlyTowardsPositionParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, true, new LifetimeAlpha(0.0F, 0.6F, 0.25F, 1.0F));
			particle.scale(1.5F);
			particle.pickSprite(this.sprite);
			return particle;
		}
	}

	@Environment(EnvType.CLIENT)
	public record LifetimeAlpha(float startAlpha, float endAlpha, float startAtNormalizedAge, float endAtNormalizedAge) {
		public static final LifetimeAlpha ALWAYS_OPAQUE = new LifetimeAlpha(1.0F, 1.0F, 0.0F, 1.0F);
		
		public boolean isOpaque() {
			return this.startAlpha >= 1.0F && this.endAlpha >= 1.0F;
		}
		
		public float currentAlphaForAge(int age, int lifetime, float partialTick) {
			if (Mth.equal(this.startAlpha, this.endAlpha)) {
				return this.startAlpha;
			} else {
				float timeNormalized = Mth.inverseLerp((age + partialTick) / lifetime, this.startAtNormalizedAge, this.endAtNormalizedAge);
				return Mth.clampedLerp(this.startAlpha, this.endAlpha, timeNormalized);
			}
		}
	}
}