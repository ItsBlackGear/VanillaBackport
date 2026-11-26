package com.blackgear.vanillabackport.common.level.block_entities.trial_spawner;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public interface PlayerDetector {
	PlayerDetector NO_CREATIVE_PLAYERS = (level, selector, origin, requiredPlayerRange, requireLineOfSight) ->
		selector.getPlayers(level, player -> player.blockPosition().closerThan(origin, requiredPlayerRange) && !player.isCreative() && !player.isSpectator())
			.stream()
			.filter(player -> !requireLineOfSight || inLineOfSight(level, origin.getCenter(), player.getEyePosition()))
			.map(Entity::getUUID)
			.toList();
	PlayerDetector INCLUDING_CREATIVE_PLAYERS = (level, selector, origin, requiredPlayerRange, requireLineOfSight) ->
		selector.getPlayers(level, player -> player.blockPosition().closerThan(origin, requiredPlayerRange) && !player.isSpectator())
			.stream()
			.filter(player -> !requireLineOfSight || inLineOfSight(level, origin.getCenter(), player.getEyePosition()))
			.map(Entity::getUUID)
			.toList();
	PlayerDetector SHEEP = (level, selector, origin, requiredPlayerRange, requireLineOfSight) -> {
		AABB aABB = new AABB(origin).inflate(requiredPlayerRange);
		return selector.getEntities(level, EntityType.SHEEP, aABB, LivingEntity::isAlive)
			.stream()
			.filter(sheep -> !requireLineOfSight || inLineOfSight(level, origin.getCenter(), sheep.getEyePosition()))
			.map(Entity::getUUID)
			.toList();
	};

	List<UUID> detect(ServerLevel level, EntitySelector selector, BlockPos origin, double requiredPlayerRange, boolean requireLineOfSight);

	private static boolean inLineOfSight(Level level, Vec3 origin, Vec3 destination) {
		BlockHitResult hitResult = level.clip(new ClipContext(destination, origin, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, null));
		return hitResult.getBlockPos().equals(BlockPos.containing(origin)) || hitResult.getType() == HitResult.Type.MISS;
	}

	interface EntitySelector {
		EntitySelector SELECT_FROM_LEVEL = new EntitySelector() {
			@Override
			public List<ServerPlayer> getPlayers(ServerLevel level, Predicate<? super Player> selector) {
				return level.getPlayers(selector);
			}

			@Override
			public <T extends Entity> List<T> getEntities(ServerLevel level, EntityTypeTest<Entity, T> type, AABB aabb, Predicate<? super T> selector) {
				return level.getEntities(type, aabb, selector);
			}
		};

		List<? extends Player> getPlayers(ServerLevel level, Predicate<? super Player> selector);

		<T extends Entity> List<T> getEntities(ServerLevel level, EntityTypeTest<Entity, T> type, AABB aabb, Predicate<? super T> selector);

		static EntitySelector onlySelectPlayer(Player player) {
			return onlySelectPlayers(List.of(player));
		}

		static EntitySelector onlySelectPlayers(List<Player> players) {
			return new EntitySelector() {
				@Override
				public List<Player> getPlayers(ServerLevel level, Predicate<? super Player> selector) {
					return players.stream().filter(selector).toList();
				}

				@Override
				public <T extends Entity> List<T> getEntities(ServerLevel level, EntityTypeTest<Entity, T> type, AABB aabb, Predicate<? super T> selector) {
					return players.stream().map(type::tryCast).filter(Objects::nonNull).filter(selector).toList();
				}
			};
		}
	}
}
