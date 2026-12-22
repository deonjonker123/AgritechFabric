package com.misterd.agritech.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PlantIndex {
    public record Plant(boolean tree, Set<Item> soils, List<DropEntry> drops) {
        public boolean acceptsSoil(ItemStack soil) {
            return !soil.isEmpty() && soils.contains(soil.getItem());
        }
    }

    private static final StreamCodec<RegistryFriendlyByteBuf, Plant> PLANT_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, Plant::tree,
            ByteBufCodecs.registry(Registries.ITEM).apply(ByteBufCodecs.collection(HashSet<Item>::new)), (Plant p) -> new HashSet<>(p.soils()),
            (tree, soils) -> new Plant(tree, Set.copyOf(soils), List.of())
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PlantIndex> STREAM_CODEC =
            ByteBufCodecs.map(HashMap<Item, Plant>::new, ByteBufCodecs.registry(Registries.ITEM), PLANT_STREAM_CODEC)
                    .map(PlantIndex::new, index -> new HashMap<>(index.plants));

    public static final PlantIndex EMPTY = new PlantIndex(Map.of());

    @Nullable
    private static volatile RecipeManager serverSource = null;
    private static volatile PlantIndex server = EMPTY;
    private static volatile PlantIndex client = EMPTY;

    private final Map<Item, Plant> plants;
    private final Set<Item> allSoils;

    private PlantIndex(Map<Item, Plant> plants) {
        this.plants = Map.copyOf(plants);
        Set<Item> soils = new HashSet<>();
        for (Plant plant : plants.values()) soils.addAll(plant.soils());
        this.allSoils = Set.copyOf(soils);
    }

    public static PlantIndex get(@Nullable Level level) {
        if (level instanceof ServerLevel serverLevel) return forServer(serverLevel.getRecipeManager());
        return client;
    }

    public static PlantIndex forServer(RecipeManager manager) {
        if (manager == serverSource) return server;
        synchronized (PlantIndex.class) {
            if (manager != serverSource) {
                server = build(manager);
                serverSource = manager;
            }
            return server;
        }
    }

    public static void setClient(PlantIndex index) {
        client = index;
    }

    private static PlantIndex build(RecipeManager manager) {
        Map<Item, Plant> plants = new HashMap<>();
        for (RecipeHolder<CropRecipe> holder : manager.getAllRecipesFor(ATRecipeTypes.CROP_TYPE)) {
            CropRecipe crop = holder.value();
            add(plants, crop.getSeed(), false, crop.getSoils(), crop.getDrops());
        }
        for (RecipeHolder<TreeRecipe> holder : manager.getAllRecipesFor(ATRecipeTypes.TREE_TYPE)) {
            TreeRecipe tree = holder.value();
            add(plants, tree.getSapling(), true, tree.getSoils(), tree.getDrops());
        }
        return new PlantIndex(plants);
    }

    private static void add(Map<Item, Plant> plants, Ingredient plant, boolean tree,
                            List<Ingredient> soilIngredients, List<DropEntry> drops) {
        Set<Item> soils = new HashSet<>();
        for (Ingredient ingredient : soilIngredients) {
            for (ItemStack stack : ingredient.getItems()) soils.add(stack.getItem());
        }
        Plant entry = new Plant(tree, Set.copyOf(soils), List.copyOf(drops));
        for (ItemStack stack : plant.getItems()) plants.putIfAbsent(stack.getItem(), entry);
    }

    @Nullable
    public Plant find(ItemStack stack) {
        return stack.isEmpty() ? null : plants.get(stack.getItem());
    }

    public boolean isPlant(ItemStack stack) {
        return find(stack) != null;
    }

    public boolean isSoil(ItemStack stack) {
        return !stack.isEmpty() && allSoils.contains(stack.getItem());
    }

    public boolean isValidCombination(ItemStack plant, ItemStack soil) {
        Plant found = find(plant);
        return found != null && found.acceptsSoil(soil);
    }

    public int size() {
        return plants.size();
    }
}