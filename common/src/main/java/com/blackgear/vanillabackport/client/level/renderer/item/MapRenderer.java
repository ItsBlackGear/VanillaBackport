package com.blackgear.vanillabackport.client.level.renderer.item;

import com.blackgear.platform.core.util.config.ConfigBuilder;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapDecoration;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapRenderer extends BackportedItemRenderer {
  private static final ModelResourceLocation MAP_LOCATION
      = getLocationFromPath("map");
  private static final ModelResourceLocation FILLED_MAP_LOCATION
      = getLocationFromPath("filled_map");
  private static final ModelResourceLocation COLORED_MAP_LOCATION
      = getLocationFromPath("colored_map");
  private static final ModelResourceLocation RED_X_MAP_LOCATION
      = getLocationFromPath("buried_treasure_map");

  private static final Map<MapDecoration.Type, ModelResourceLocation> EXPLORER_MAP_LOCATIONS = Map.ofEntries(
      Map.entry(MapDecoration.Type.RED_X, RED_X_MAP_LOCATION),
      Map.entry(MapDecoration.Type.MANSION, getLocationFromPath("woodland_mansion_map")),
      Map.entry(MapDecoration.Type.MONUMENT, getLocationFromPath("ocean_monument_map"))
//      Map.entry(MapDecoration.Type.DESERT_VILLAGE, getLocationFromPath("desert_village_map")),
//      Map.entry(MapDecoration.Type.PLAINS_VILLAGE, getLocationFromPath("plains_village_map")),
//      Map.entry(MapDecoration.Type.SAVANNA_VILLAGE, getLocationFromPath("savanna_village_map")),
//      Map.entry(MapDecoration.Type.SNOWY_VILLAGE, getLocationFromPath("snowy_village_map")),
//      Map.entry(MapDecoration.Type.TAIGA_VILLAGE, getLocationFromPath("taiga_village_map")),
//      Map.entry(MapDecoration.Type.JUNGLE_TEMPLE, getLocationFromPath("jungle_pyramid_map")),
//      Map.entry(MapDecoration.Type.SWAMP_HUT, getLocationFromPath("swamp_hut_map")),
//      Map.entry(MapDecoration.Type.TRIAL_CHAMBERS, getLocationFromPath("buried_trial_chambers_map")),
//      Map.entry(ModMapDecoration.Type.ABANDONED_CAMP, getLocationFromPath("abandoned_camp_map")),
//      Map.entry(ModMapDecoration.Type.ANCIENT_CITY, getLocationFromPath("buried_ancient_city_map")),
//      Map.entry(ModMapDecoration.Type.DESERT_PYRAMID, getLocationFromPath("desert_pyramid_map")),
//      Map.entry(ModMapDecoration.Type.MINESHAFT, getLocationFromPath("buried_mineshaft_map")),
//      Map.entry(ModMapDecoration.Type.OCEAN_RUIN_WARM, getLocationFromPath("warm_ocean_ruins_map"))
  );

  private static ModelResourceLocation getLocationFromPath(String path) {
    return new ModelResourceLocation(VanillaBackport.resource(path), "inventory");
  }

  public MapRenderer(ConfigBuilder.ConfigValue<Boolean> configValue, Set<Item> items) {
    super(configValue, items);
  }

  @Override
  protected ModelResourceLocation getModelResourceLocation(ItemStack itemStack) {
    if (Items.MAP.equals(itemStack.getItem())) return MAP_LOCATION;

    ModelResourceLocation decorationLocation = getLocationFromMapLocation(itemStack);
    if (decorationLocation != null) return decorationLocation;

    int mapColor = MapItem.getColor(itemStack);
    if (mapColor != MapItem.DEFAULT_MAP_COLOR) return COLORED_MAP_LOCATION;

    return FILLED_MAP_LOCATION;
  }

  private static ModelResourceLocation getLocationFromMapLocation(ItemStack itemStack) {
    CompoundTag tag = itemStack.getTag();
    if (tag == null) return null;

    ListTag decorations = tag.getList("Decorations", ListTag.TAG_COMPOUND);
    for (Tag decoration : decorations) {
      if (!(decoration instanceof CompoundTag decoTag) || !decoTag.getString("id").equals("+")) continue;
      byte decoTypeId = decoTag.getByte("type");
      return EXPLORER_MAP_LOCATIONS.getOrDefault(MapDecoration.Type.byIcon(decoTypeId), RED_X_MAP_LOCATION);
    }

    return null;
  }

  @Override
  public Set<ModelResourceLocation> registerModels() {
    HashSet<ModelResourceLocation> set = new HashSet<>(EXPLORER_MAP_LOCATIONS.values());
    set.add(MAP_LOCATION);
    set.add(FILLED_MAP_LOCATION);
    set.add(COLORED_MAP_LOCATION);
    return set;
  }
}
