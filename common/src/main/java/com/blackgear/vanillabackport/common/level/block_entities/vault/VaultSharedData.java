package com.blackgear.vanillabackport.common.level.block_entities.vault;

import com.blackgear.vanillabackport.core.util.codec.AdditionalCodecs;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

public class VaultSharedData {
	public static final Codec<VaultSharedData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		ItemStack.CODEC.optionalFieldOf("display_item").xmap(stack -> stack.orElse(ItemStack.EMPTY), stack -> stack.isEmpty() ? Optional.empty() : Optional.of(stack)).forGetter(vault -> vault.displayItem),
		AdditionalCodecs.UUID_CODEC_LINKED_SET.optionalFieldOf("connected_players", Set.of()).forGetter(vault -> vault.connectedPlayers),
		Codec.DOUBLE.optionalFieldOf("connected_particles_range", VaultConfig.DEFAULT.deactivationRange()).forGetter(vault -> vault.connectedParticlesRange)
	).apply(instance, VaultSharedData::new));
	public ItemStack displayItem = ItemStack.EMPTY;
	public Set<UUID> connectedPlayers = new ObjectLinkedOpenHashSet<>();
	public double connectedParticlesRange = VaultConfig.DEFAULT.deactivationRange();
	public boolean isDirty;

	public VaultSharedData(ItemStack displayItem, Set<UUID> connectedPlayers, double connectedParticlesRange) {
		this.displayItem = displayItem;
		this.connectedPlayers.addAll(connectedPlayers);
		this.connectedParticlesRange = connectedParticlesRange;
	}

	public VaultSharedData() {}

	public ItemStack getDisplayItem() {
		return this.displayItem;
	}

	public boolean hasDisplayItem() {
		return !this.displayItem.isEmpty();
	}

	public void setDisplayItem(ItemStack stack) {
		if (!ItemStack.matches(this.displayItem, stack)) {
			this.displayItem = stack.copy();
			this.markDirty();
		}
	}

	public boolean hasConnectedPlayers() {
		return !this.connectedPlayers.isEmpty();
	}
	
	public Set<UUID> getConnectedPlayers() {
		return this.connectedPlayers;
	}
	
	public double connectedParticlesRange() {
		return this.connectedParticlesRange;
	}
	
	public void updateConnectedPlayersWithinRange(ServerLevel level, BlockPos pos, VaultServerData data, VaultConfig config, double limit) {
		Set<UUID> currentConnectedPlayers = config.playerDetector()
			.detect(level, config.entitySelector(), pos, limit, false)
			.stream()
			.filter(uuid -> !data.getRewardedPlayers().contains(uuid))
			.collect(Collectors.toSet());

		if (!this.connectedPlayers.equals(currentConnectedPlayers)) {
			this.connectedPlayers = currentConnectedPlayers;
			this.markDirty();
		}
	}

	private void markDirty() {
		this.isDirty = true;
	}
	
	public void set(VaultSharedData from) {
		this.displayItem = from.displayItem;
		this.connectedPlayers = from.connectedPlayers;
		this.connectedParticlesRange = from.connectedParticlesRange;
	}
}
