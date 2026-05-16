package net.neoforged.neoforge.common.crafting;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class ConditionalRecipe {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        public Builder addCondition(Object condition) {
            return this;
        }

        public Builder addRecipe(Consumer<RecipeOutput> recipe) {
            return this;
        }

        public void build(RecipeOutput consumer, ResourceLocation id) {
        }
    }
}
