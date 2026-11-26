package com.blackgear.vanillabackport.common.level.block_entities.vault;

import com.blackgear.vanillabackport.core.util.codec.AdditionalCodecs;
import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class VaultServerData {
	public static final Codec<VaultServerData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
		AdditionalCodecs.UUID_CODEC_LINKED_SET.optionalFieldOf("rewarded_players", Set.of()).forGetter(vault -> vault.rewardedPlayers),
		Codec.LONG.optionalFieldOf("state_updating_resumes_at", 0L).forGetter(vault -> vault.stateUpdatingResumesAt),
		ItemStack.CODEC.listOf().optionalFieldOf("items_to_eject", List.of()).forGetter(vault -> vault.itemsToEject),
		Codec.INT.optionalFieldOf("total_ejections_needed", 0).forGetter(vault -> vault.totalEjectionsNeeded)
	).apply(instance, VaultServerData::new));
	private static final int MAX_REWARD_PLAYERS = 128;
	private final Set<UUID> rewardedPlayers = new ObjectLinkedOpenHashSet<>();
	private long stateUpdatingResumesAt;
	private final List<ItemStack> itemsToEject = new ObjectArrayList<>();
	private long lastInsertFailTimestamp;
	private int totalEjectionsNeeded;
	public boolean isDirty;

	public VaultServerData(Set<UUID> rewardedPlayers, long stateUpdatingResumesAt, List<ItemStack> itemsToEject, int totalEjectionsNeeded) {
		this.rewardedPlayers.addAll(rewardedPlayers);
		this.stateUpdatingResumesAt = stateUpdatingResumesAt;
		this.itemsToEject.addAll(itemsToEject);
		this.totalEjectionsNeeded = totalEjectionsNeeded;
	}

	public VaultServerData() {}
	
	public void setLastInsertFailTimestamp(long lastInsertFailTimestamp) {
		this.lastInsertFailTimestamp = lastInsertFailTimestamp;
	}
	
	public long getLastInsertFailTimestamp() {
		return this.lastInsertFailTimestamp;
	}
	
	public Set<UUID> getRewardedPlayers() {
		return this.rewardedPlayers;
	}
	
	public boolean hasRewardedPlayer(Player player) {
		return this.rewardedPlayers.contains(player.getUUID());
	}

	@VisibleForTesting
	public void addToRewardedPlayers(Player player) {
		this.rewardedPlayers.add(player.getUUID());
		
		if (this.rewardedPlayers.size() > MAX_REWARD_PLAYERS) {
			Iterator<UUID> players = this.rewardedPlayers.iterator();
			if (players.hasNext()) {
				players.next();
				players.remove();
			}
		}

		this.markChanged();
	}
	
	public long stateUpdatingResumesAt() {
		return this.stateUpdatingResumesAt;
	}
	
	public void pauseStateUpdatingUntil(long stateUpdatingResumesAt) {
		this.stateUpdatingResumesAt = stateUpdatingResumesAt;
		this.markChanged();
	}
	
	public List<ItemStack> getItemsToEject() {
		return this.itemsToEject;
	}
	
	public void markEjectionFinished() {
		this.totalEjectionsNeeded = 0;
		this.markChanged();
	}
	
	public void setItemsToEject(List<ItemStack> newItemsToEject) {
		this.itemsToEject.clear();
		this.itemsToEject.addAll(newItemsToEject);
		this.totalEjectionsNeeded = this.itemsToEject.size();
		this.markChanged();
	}
	
	public ItemStack getNextItemToEject() {
		return this.itemsToEject.isEmpty()
			? ItemStack.EMPTY
			: Objects.requireNonNullElse(this.itemsToEject.get(this.itemsToEject.size() - 1), ItemStack.EMPTY);
	}
	
	public ItemStack popNextItemToEject() {
		if (this.itemsToEject.isEmpty()) {
			return ItemStack.EMPTY;
		} else {
			this.markChanged();
			return Objects.requireNonNullElse(this.itemsToEject.remove(this.itemsToEject.size() - 1), ItemStack.EMPTY);
		}
	}
	
	public void set(VaultServerData from) {
		this.stateUpdatingResumesAt = from.stateUpdatingResumesAt();
		this.itemsToEject.clear();
		this.itemsToEject.addAll(from.itemsToEject);
		this.rewardedPlayers.clear();
		this.rewardedPlayers.addAll(from.rewardedPlayers);
	}

	private void markChanged() {
		this.isDirty = true;
	}

	public float ejectionProgress() {
		return this.totalEjectionsNeeded == 1
			? 1.0F
			: 1.0F - Mth.inverseLerp((float) this.getItemsToEject().size(), 1.0F, (float) this.totalEjectionsNeeded);
	}
}