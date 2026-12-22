package com.misterd.agritech.datagen.custom;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import com.misterd.agritech.block.custom.PlanterBlock;
import com.misterd.agritech.item.ATItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.Condition;
import net.minecraft.data.models.blockstates.MultiPartGenerator;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public class ATModelProvider extends FabricModelProvider {
    private static final ResourceLocation CLOCHE_DOME_MODEL = Agritech.id("block/cloche_dome");

    public ATModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generators) {
        for (Block block : ATBlocks.PLANTERS) {
            ResourceLocation model = ModelLocationUtils.getModelLocation(block);
            generators.blockStateOutput.accept(MultiPartGenerator.multiPart(block)
                    .with(Variant.variant().with(VariantProperties.MODEL, model))
                    .with(Condition.condition().term(PlanterBlock.CLOCHED, true),
                            Variant.variant().with(VariantProperties.MODEL, CLOCHE_DOME_MODEL)));
            generators.delegateItemModel(block, model);
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerators generators) {
        generators.generateFlatItem(ATItems.CLOCHE, ModelTemplates.FLAT_ITEM);
    }
}