package com.blackgear.vanillabackport.client.api.modules.mob_rendering;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public record Skin<M>(@Nullable ResourceLocation texture, @Nullable M model, boolean suppressYouth, boolean suppressScale) {
    public static <M> Builder<M> builder() {
        return new Builder<>();
    }
    
    public static class Builder<M> {
        private @Nullable ResourceLocation texture;
        private @Nullable M model;
        private boolean suppressYouth;
        private boolean suppressScale;
        
        public Builder<M> texture(@Nullable ResourceLocation texture) {
            this.texture = texture;
            return this;
        }
        
        public Builder<M> model(@Nullable M model) {
            this.model = model;
            return this;
        }
        
        public Builder<M> suppressYouth() {
            this.suppressYouth = true;
            return this;
        }
        
        public Builder<M> suppressScale() {
            this.suppressScale = true;
            return this;
        }
        
        public Skin<M> build() {
            return new Skin<>(this.texture, this.model, this.suppressYouth, this.suppressScale);
        }
    }
}