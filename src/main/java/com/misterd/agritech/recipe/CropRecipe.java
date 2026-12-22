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

public class CropRecipe implements Recipe<SingleRecipeInput> {
    public static final MapCodec<CropRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ATIngredientCodec.CODEC.fieldOf("seed").forGetter(CropRecipe::getSeed),
            ATIngredientCodec.CODEC.listOf().fieldOf("soils").forGetter(CropRecipe::getSoils),
            DropEntry.CODEC.listOf().fieldOf("drops").forGetter(CropRecipe::getDrops)
    ).apply(instance, CropRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CropRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, CropRecipe::getSeed,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), CropRecipe::getSoils,
            DropEntry.STREAM_CODEC.apply(ByteBufCodecs.list()), CropRecipe::getDrops,
            CropRecipe::new
    );

    private final Ingredient seed;
    private final List<Ingredient> soils;
    private final List<DropEntry> drops;

    public CropRecipe(Ingredient seed, List<Ingredient> soils, List<DropEntry> drops) {
        this.seed = seed;
        this.soils = soils;
        this.drops = drops;
    }

    public Ingredient getSeed() {
        return seed;
    }

    public List<Ingredient> getSoils() {
        return soils;
    }

    public List<DropEntry> getDrops() {
        return drops;
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return seed.test(input.item());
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
        return ATRecipeTypes.CROP_SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return ATRecipeTypes.CROP_TYPE;
    }
}