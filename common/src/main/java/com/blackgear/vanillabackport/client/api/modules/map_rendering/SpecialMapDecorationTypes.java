package com.blackgear.vanillabackport.client.api.modules.map_rendering;

import net.minecraft.world.level.saveddata.maps.MapDecoration;

import java.util.Set;

public class SpecialMapDecorationTypes {
  public static final Set<MapDecoration.Type> PLAYER_TYPES = Set.of(
      MapDecoration.Type.PLAYER,
      MapDecoration.Type.PLAYER_OFF_LIMITS,
      MapDecoration.Type.PLAYER_OFF_MAP
  );
}
