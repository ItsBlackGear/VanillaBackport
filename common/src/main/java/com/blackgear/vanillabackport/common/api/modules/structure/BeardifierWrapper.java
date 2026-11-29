package com.blackgear.vanillabackport.common.api.modules.structure;

import net.minecraft.world.level.levelgen.structure.BoundingBox;

public class BeardifierWrapper extends BoundingBox {
    public BeardifierWrapper(BoundingBox box) {
        super(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ());
    }
}