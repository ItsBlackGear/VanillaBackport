package com.blackgear.vanillabackport.core.data.tags.create;

import com.blackgear.platform.common.data.TagRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class CreateBlockTags {
    public static final TagRegistry<Block> TAGS = TagRegistry.create(Registries.BLOCK, "create");
    
    public static final TagKey<Block> TREE_ATTACHMENTS = TAGS.register("tree_attachments");
    public static final TagKey<Block> ROOTS = TAGS.register("roots");
}
