package com.misterd.agritech.datagen.custom;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import com.misterd.agritech.item.ATItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.recipe.v1.ingredient.DefaultCustomIngredients;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class ATRecipeProvider extends FabricRecipeProvider {
    public ATRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ATItems.CLOCHE, 4)
                .pattern("III")
                .pattern("IGI")
                .pattern("III")
                .define('G', ConventionalItemTags.GLASS_BLOCKS)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);

        planter(output, ATBlocks.ACACIA_PLANTER, Items.ACACIA_PLANKS, "has_acacia_log", Items.ACACIA_LOG);
        planter(output, ATBlocks.BAMBOO_PLANTER, Items.BAMBOO_PLANKS, "has_bamboo_block", Items.BAMBOO_BLOCK);
        planter(output, ATBlocks.BIRCH_PLANTER, Items.BIRCH_PLANKS, "has_birch_log", Items.BIRCH_LOG);
        planter(output, ATBlocks.CHERRY_PLANTER, Items.CHERRY_PLANKS, "has_cherry_log", Items.CHERRY_LOG);
        planter(output, ATBlocks.CRIMSON_PLANTER, Items.CRIMSON_PLANKS, "has_crimson_stem", Items.CRIMSON_STEM);
        planter(output, ATBlocks.DARK_OAK_PLANTER, Items.DARK_OAK_PLANKS, "has_dark_oak_log", Items.DARK_OAK_LOG);
        planter(output, ATBlocks.JUNGLE_PLANTER, Items.JUNGLE_PLANKS, "has_jungle_log", Items.JUNGLE_LOG);
        planter(output, ATBlocks.MANGROVE_PLANTER, Items.MANGROVE_PLANKS, "has_mangrove_log", Items.MANGROVE_LOG);
        planter(output, ATBlocks.OAK_PLANTER, Items.OAK_PLANKS, "has_oak_log", Items.OAK_LOG);
        planter(output, ATBlocks.SPRUCE_PLANTER, Items.SPRUCE_PLANKS, "has_spruce_log", Items.SPRUCE_LOG);
        planter(output, ATBlocks.WARPED_PLANTER, Items.WARPED_PLANKS, "has_warped_stem", Items.WARPED_STEM);

        Ingredient otherPlanks = DefaultCustomIngredients.difference(
                Ingredient.of(ItemTags.PLANKS),
                Ingredient.of(
                        Items.ACACIA_PLANKS,
                        Items.BAMBOO_PLANKS,
                        Items.BIRCH_PLANKS,
                        Items.CHERRY_PLANKS,
                        Items.CRIMSON_PLANKS,
                        Items.DARK_OAK_PLANKS,
                        Items.JUNGLE_PLANKS,
                        Items.MANGROVE_PLANKS,
                        Items.OAK_PLANKS,
                        Items.SPRUCE_PLANKS,
                        Items.WARPED_PLANKS
                )
        );
        planterBuilder(ATBlocks.OAK_PLANTER, otherPlanks)
                .unlockedBy("has_hopper", has(Items.HOPPER))
                .save(output, Agritech.id("oak_planter_from_other_planks"));
    }

    private static void planter(RecipeOutput output, ItemLike planter, ItemLike planks, String criterion, ItemLike unlockItem) {
        planterBuilder(planter, Ingredient.of(planks))
                .unlockedBy(criterion, has(unlockItem))
                .save(output);
    }

    private static ShapedRecipeBuilder planterBuilder(ItemLike planter, Ingredient planks) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.MISC, planter)
                .pattern("PHP")
                .pattern("PPP")
                .define('P', planks)
                .define('H', Items.HOPPER);
    }
}