package com.blackgear.vanillabackport.core.mixin.common.abandoned_camp;

import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModStructureTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ExplorationMapFunction.class)
public class ExplorationMapFunctionMixin {
    @Shadow @Final private TagKey<Structure> destination;

    @Inject(method = "run", at = @At("HEAD"), cancellable = true)
    private void vb$disableMapsForDisabledBiomes(ItemStack stack, LootContext context, CallbackInfoReturnable<ItemStack> cir) {
        if (this.destination.equals(ModStructureTags.ON_ABANDONED_CAMP_DAPPLED_FOREST_MAPS) && !VanillaBackport.COMMON_CONFIG.hasDappledForest.get()) {
            cir.setReturnValue(ItemStack.EMPTY);
        } else if (this.destination.equals(ModStructureTags.ON_ABANDONED_CAMP_PALE_GARDEN_MAPS) && !VanillaBackport.COMMON_CONFIG.hasPaleGarden.get()) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
}
