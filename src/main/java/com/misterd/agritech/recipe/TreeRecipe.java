package com.misterd.agritech.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import java.util.List;

public class TreeRecipe implements Recipe<SingleRecipeInput> {
    public static final MapCodec<TreeRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ATIngredientCodec.CODEC.fieldOf("sapling").forGetter(TreeRecipe::getSapling),
            ATIngredientCodec.CODEC.listOf().fieldOf("soils").forGetter(TreeRecipe::getSoils),
            DropEntry.CODEC.listOf().fieldOf("drops").forGetter(TreeRecipe::getDrops)
    ).apply(instance, TreeRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, TreeRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, TreeRecipe::getSapling,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), TreeRecipe::getSoils,
            DropEntry.STREAM_CODEC.apply(ByteBufCodecs.list()), TreeRecipe::getDrops,
            TreeRecipe::new
    );

    private final Ingredient sapling;
    private final List<Ingredient> soils;
    private final List<DropEntry> drops;

    public TreeRecipe(Ingredient sapling, List<Ingredient> soils, List<DropEntry> drops) {
        this.sapling = sapling;
        this.soils = soils;
        this.drops = drops;
    }

    public Ingredient getSapling() {
        return sapling;
    }

    public List<Ingredient> getSoils() {
        return soils;
    }

    public List<DropEntry> getDrops() {
        return drops;
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return sapling.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ATRecipeTypes.TREE_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ATRecipeTypes.TREE_TYPE;
    }
}