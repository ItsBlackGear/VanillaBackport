package com.blackgear.vanillabackport.common.triggers;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;

public class CrafterRecipeCraftedTrigger extends SimpleCriterionTrigger<CrafterRecipeCraftedTrigger.TriggerInstance> {
	static final ResourceLocation ID = new ResourceLocation("crafter_recipe_crafted");

	@Override
	public ResourceLocation getId() {
		return ID;
	}

	protected TriggerInstance createInstance(JsonObject json, ContextAwarePredicate predicate, DeserializationContext deserializationContext) {
		ResourceLocation recipeId = new ResourceLocation(GsonHelper.getAsString(json, "recipe_id"));
		ItemPredicate[] ingredients = ItemPredicate.fromJsonArray(json.get("ingredients"));
		return new TriggerInstance(predicate, recipeId, List.of(ingredients));
	}

	public void trigger(ServerPlayer player, ResourceLocation recipeId, List<ItemStack> items) {
		this.trigger(player, triggerInstance -> triggerInstance.matches(recipeId, items));
	}

	public static class TriggerInstance extends AbstractCriterionTriggerInstance {
		private final ResourceLocation recipeId;
		private final List<ItemPredicate> ingredients;

		public TriggerInstance(ContextAwarePredicate player, ResourceLocation recipeId, List<ItemPredicate> ingredients) {
			super(ID, player);
			this.recipeId = recipeId;
			this.ingredients = ingredients;
		}

		public static TriggerInstance craftedItem(ResourceLocation recipeId, List<ItemPredicate> ingredients) {
			return new TriggerInstance(ContextAwarePredicate.ANY, recipeId, ingredients);
		}

		public static TriggerInstance craftedItem(ResourceLocation recipeId) {
			return new TriggerInstance(ContextAwarePredicate.ANY, recipeId, List.of());
		}

		boolean matches(ResourceLocation recipeId, List<ItemStack> items) {
			if (!recipeId.equals(this.recipeId)) {
				return false;
			} else {
				List<ItemStack> remaining = new ArrayList<>(items);

				for (ItemPredicate ingredient : this.ingredients) {
					boolean found = false;
					Iterator<ItemStack> iterator = remaining.iterator();

					while (iterator.hasNext()) {
						if (ingredient.matches(iterator.next())) {
							iterator.remove();
							found = true;
							break;
						}
					}

					if (!found) {
						return false;
					}
				}

				return true;
			}
		}

		@Override
		public JsonObject serializeToJson(SerializationContext context) {
			JsonObject json = super.serializeToJson(context);
			json.addProperty("recipe_id", this.recipeId.toString());
			if (!this.ingredients.isEmpty()) {
				JsonArray array = new JsonArray();

				for (ItemPredicate ingredient : this.ingredients) {
					array.add(ingredient.serializeToJson());
				}

				json.add("ingredients", array);
			}

			return json;
		}
	}
}
