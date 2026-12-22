package com.misterd.agritech.blockentity;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import com.misterd.agritech.blockentity.custom.PlanterBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ATBlockEntities {
    public static final BlockEntityType<PlanterBlockEntity> PLANTER_BE = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Agritech.id("planter_be"),
            BlockEntityType.Builder.of(PlanterBlockEntity::new, ATBlocks.PLANTERS.toArray(Block[]::new)).build(null)
    );

    public static void registerBlockEntities() {
    }
}