package com.blackgear.vanillabackport.core.network.handlers;

import com.blackgear.vanillabackport.core.network.ClientboundLevelEventsPacket;
import com.blackgear.vanillabackport.core.network.NetworkHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public enum LevelEvents {
    CRAFTER_CRAFT,
    CRAFTER_FAIL,
    SHOOT_WHITE_SMOKE,
    
    TRIAL_SPAWNER_SPAWN,
    TRIAL_SPAWNER_SPAWN_MOB_AT,
    TRIAL_SPAWNER_DETECT_PLAYER,
    TRIAL_SPAWNER_EJECT_ITEM,
    TRIAL_SPAWNER_DETECT_PLAYER_OMINOUS,
    TRIAL_SPAWNER_BECOME_OMINOUS,
    TRIAL_SPAWNER_SPAWN_ITEM,
    
    VAULT_ACTIVATE,
    VAULT_DEACTIVATE,
    VAULT_EJECT_ITEM,
    
    MACE_SMASH,
    
    SOUND_SULFUR_SPIKE_LAND,
    SOUND_ICICLE_LAND,
    
    CONVERT_ZOMBIE_TO_FROSTBITE,
    CONVERT_FROSTBITE_TO_ZOMBIE,
    CONVERT_DROWNED_TO_ZOMBIE;
    
    public void trigger(Level level, BlockPos pos, int data) {
        this.trigger(level, null, pos, data);
    }
    
    public void trigger(Level level, @Nullable Player exclude, BlockPos pos, int data) {
        if (level instanceof ServerLevel server) {
            PlayerList list = server.getServer().getPlayerList();
            for (int i = 0; i < list.getPlayers().size(); i++) {
                ServerPlayer player = list.getPlayers().get(i);
                if (player != exclude && player.level().dimension() == server.dimension()) {
                    double x = pos.getX() - player.getX();
                    double y = pos.getY() - player.getY();
                    double z = pos.getZ() - player.getZ();
                    if (x * x + y * y + z * z < 64.0 * 64.0) {
                        NetworkHandler.DEFAULT_CHANNEL.sendToPlayer(new ClientboundLevelEventsPacket(this, pos, data), player);
                    }
                }
            }
        }
    }
}