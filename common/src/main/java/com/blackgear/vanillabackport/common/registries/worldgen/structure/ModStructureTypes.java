package com.blackgear.vanillabackport.common.registries.worldgen.structure;

import com.blackgear.platform.core.CoreRegistry;
import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.JigsawStructure;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.function.Supplier;

public class ModStructureTypes {
    public static final CoreRegistry<StructureType<?>> REGISTRIES = CoreRegistry.create(BuiltInRegistries.STRUCTURE_TYPE, VanillaBackport.MOD_ID);
    
    public static final Supplier<StructureType<JigsawStructure>> JIGSAW = REGISTRIES.register("jigsaw", () -> () -> JigsawStructure.CODEC);
}