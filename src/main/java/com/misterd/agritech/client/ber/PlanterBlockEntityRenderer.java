package com.misterd.agritech.client.ber;

import com.misterd.agritech.blockentity.custom.PlanterBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;

public class PlanterBlockEntityRenderer implements BlockEntityRenderer<PlanterBlockEntity> {
    private static final ResourceLocation WATER_STILL = ResourceLocation.withDefaultNamespace("block/water_still");

    private final ItemRenderer itemRenderer;
    private final BlockRenderDispatcher blockRenderer;

    public PlanterBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(PlanterBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay) {
        ItemStack soil = be.getItem(PlanterBlockEntity.SLOT_SOIL);
        if (soil.isEmpty()) return;

        if (soil.is(Items.WATER_BUCKET)) {
            renderWater(poseStack, buffers, light);
        } else {
            renderSoil(be, soil, poseStack, buffers, light);
        }

        if (be.getItem(PlanterBlockEntity.SLOT_PLANT).getItem() instanceof BlockItem plant) {
            renderPlant(be, plant.getBlock().defaultBlockState(), poseStack, buffers, light);
        }
    }

    private void renderSoil(PlanterBlockEntity be, ItemStack soil, PoseStack poseStack, MultiBufferSource buffers, int light) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.4F, 0.5F);
        poseStack.scale(1.3F, 0.65F, 1.3F);
        itemRenderer.renderStatic(soil, ItemDisplayContext.FIXED, light, OverlayTexture.NO_OVERLAY, poseStack, buffers, be.getLevel(), 0);
        poseStack.popPose();
    }

    private void renderPlant(PlanterBlockEntity be, BlockState state, PoseStack poseStack, MultiBufferSource buffers, int light) {
        IntegerProperty age = findAgeProperty(state);

        poseStack.pushPose();
        if (age == null) {
            float scale = 0.3F + be.getGrowthProgress() * 0.4F;
            poseStack.translate(0.5F, 0.58F, 0.5F);
            poseStack.scale(scale, scale, scale);
            poseStack.translate(-0.5F, 0.0F, -0.5F);
        } else {
            int max = Collections.max(age.getPossibleValues());
            state = state.setValue(age, Math.min(be.getGrowthStage(), max));
            poseStack.translate(0.1725F, 0.58F, 0.1725F);
            poseStack.scale(0.65F, 0.65F, 0.65F);
        }
        blockRenderer.renderSingleBlock(state, poseStack, buffers, light, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }

    @Nullable
    private static IntegerProperty findAgeProperty(BlockState state) {
        for (Property<?> property : state.getProperties()) {
            if (property instanceof IntegerProperty integer && property.getName().equals("age")) return integer;
        }
        return null;
    }

    private static void renderWater(PoseStack poseStack, MultiBufferSource buffers, int light) {
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(WATER_STILL);
        VertexConsumer consumer = buffers.getBuffer(RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS));
        PoseStack.Pose pose = poseStack.last();
        float min = 0.175F;
        float max = 0.825F;
        float y = 0.57F;

        addWaterVertex(consumer, pose, min, y, min, sprite.getU0(), sprite.getV0(), light);
        addWaterVertex(consumer, pose, min, y, max, sprite.getU0(), sprite.getV1(), light);
        addWaterVertex(consumer, pose, max, y, max, sprite.getU1(), sprite.getV1(), light);
        addWaterVertex(consumer, pose, max, y, min, sprite.getU1(), sprite.getV0(), light);
    }

    private static void addWaterVertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int light) {
        consumer.addVertex(pose, x, y, z)
                .setColor(0x3F, 0x76, 0xE4, 0xA0)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0F, 1.0F, 0.0F);
    }
}