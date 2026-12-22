package com.misterd.agritech.recipe;

import com.mojang.serialization.Codec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.crafting.Ingredient;

public class ATIngredientCodec {
    private static final Codec<Ingredient> VANILLA_OR_TAG = Codec.withAlternative(
            Ingredient.CODEC_NONEMPTY,
            TagKey.hashedCodec(Registries.ITEM),
            tag -> Ingredient.of(tag)
    );

    public static final Codec<Ingredient> CODEC = Codec.withAlternative(
            VANILLA_OR_TAG,
            BuiltInRegistries.ITEM.byNameCodec(),
            item -> Ingredient.of(item)
    );
}