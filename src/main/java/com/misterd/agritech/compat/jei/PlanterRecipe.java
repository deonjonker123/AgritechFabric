package com.misterd.agritech.compat.jei;

import com.misterd.agritech.recipe.CropRecipe;
import com.misterd.agritech.recipe.DropEntry;
import com.misterd.agritech.recipe.TreeRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;

public record PlanterRecipe(ResourceLocation id, Ingredient plant, List<Ingredient> soils, List<DropEntry> drops) {
    public static PlanterRecipe fromCrop(RecipeHolder<CropRecipe> holder) {
        CropRecipe crop = holder.value();
        return new PlanterRecipe(holder.id(), crop.getSeed(), crop.getSoils(), visibleDrops(crop.getDrops()));
    }

    public static PlanterRecipe fromTree(RecipeHolder<TreeRecipe> holder) {
        TreeRecipe tree = holder.value();
        return new PlanterRecipe(holder.id(), tree.getSapling(), tree.getSoils(), visibleDrops(tree.getDrops()));
    }

    private static List<DropEntry> visibleDrops(List<DropEntry> drops) {
        return drops.stream().filter(drop -> drop.chance() > 0.0F).toList();
    }
}