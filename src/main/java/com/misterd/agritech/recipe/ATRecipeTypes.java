package com.misterd.agritech.recipe;

import com.misterd.agritech.Agritech;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class ATRecipeTypes {
    public static final RecipeType<CropRecipe> CROP_TYPE = registerType("crop");
    public static final RecipeType<TreeRecipe> TREE_TYPE = registerType("tree");

    public static final RecipeSerializer<CropRecipe> CROP_SERIALIZER =
            registerSerializer("crop", CropRecipe.CODEC, CropRecipe.STREAM_CODEC);
    public static final RecipeSerializer<TreeRecipe> TREE_SERIALIZER =
            registerSerializer("tree", TreeRecipe.CODEC, TreeRecipe.STREAM_CODEC);

    private static <T extends Recipe<?>> RecipeType<T> registerType(String name) {
        return Registry.register(BuiltInRegistries.RECIPE_TYPE, Agritech.id(name), new RecipeType<T>() {
            @Override
            public String toString() {
                return Agritech.MODID + ":" + name;
            }
        });
    }

    private static <T extends Recipe<?>> RecipeSerializer<T> registerSerializer(
            String name, MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        return Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, Agritech.id(name), new Serializer<>(codec, streamCodec));
    }

    public static void register() {
    }

    private record Serializer<T extends Recipe<?>>(MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec)
            implements RecipeSerializer<T> {
    }
}