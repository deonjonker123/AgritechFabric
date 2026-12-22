package com.misterd.agritech.block;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.custom.PlanterBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.List;

public class ATBlocks {
    public static final Block ACACIA_PLANTER = registerPlanter("acacia_planter");
    public static final Block BAMBOO_PLANTER = registerPlanter("bamboo_planter");
    public static final Block BIRCH_PLANTER = registerPlanter("birch_planter");
    public static final Block CHERRY_PLANTER = registerPlanter("cherry_planter");
    public static final Block CRIMSON_PLANTER = registerPlanter("crimson_planter");
    public static final Block DARK_OAK_PLANTER = registerPlanter("dark_oak_planter");
    public static final Block JUNGLE_PLANTER = registerPlanter("jungle_planter");
    public static final Block MANGROVE_PLANTER = registerPlanter("mangrove_planter");
    public static final Block OAK_PLANTER = registerPlanter("oak_planter");
    public static final Block SPRUCE_PLANTER = registerPlanter("spruce_planter");
    public static final Block WARPED_PLANTER = registerPlanter("warped_planter");

    public static final List<Block> PLANTERS = List.of(
            ACACIA_PLANTER,
            BAMBOO_PLANTER,
            BIRCH_PLANTER,
            CHERRY_PLANTER,
            CRIMSON_PLANTER,
            DARK_OAK_PLANTER,
            JUNGLE_PLANTER,
            MANGROVE_PLANTER,
            OAK_PLANTER,
            SPRUCE_PLANTER,
            WARPED_PLANTER
    );

    private static Block registerPlanter(String name) {
        Block block = new PlanterBlock(BlockBehaviour.Properties.of().noOcclusion().strength(2F, 6F).sound(SoundType.WOOD));
        Registry.register(BuiltInRegistries.BLOCK, Agritech.id(name), block);
        Registry.register(BuiltInRegistries.ITEM, Agritech.id(name), new BlockItem(block, new Item.Properties()));
        return block;
    }

    public static void registerATBlocks() {
    }
}