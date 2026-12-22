package com.misterd.agritech.gui.custom;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.blockentity.custom.PlanterBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.util.List;

public class PlanterScreen extends AbstractContainerScreen<PlanterMenu> {
    private static final ResourceLocation GUI_TEXTURE = Agritech.id("textures/gui/planter_gui.png");
    private static final int BAR_X = 40;
    private static final int BAR_Y = 17;
    private static final int BAR_WIDTH = 6;
    private static final int BAR_HEIGHT = 54;

    public PlanterScreen(PlanterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 172;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(GUI_TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);

        int filled = (int) (BAR_HEIGHT * menu.getGrowthProgress());
        if (filled > 0) {
            int empty = BAR_HEIGHT - filled;
            graphics.blit(GUI_TEXTURE, leftPos + BAR_X, topPos + BAR_Y + empty, 176, empty, BAR_WIDTH, filled);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
        renderPlanterTooltips(graphics, mouseX, mouseY);
    }

    private void renderPlanterTooltips(GuiGraphics graphics, int mouseX, int mouseY) {
        if (isOverProgressBar(mouseX, mouseY)) {
            graphics.renderComponentTooltip(font, List.of(
                    Component.translatable("tooltip.agritech.growth_progress"),
                    Component.literal(String.format("%.1f%%", menu.getGrowthProgress() * 100.0F)).withStyle(ChatFormatting.GREEN)
            ), mouseX, mouseY);
            return;
        }
        renderEmptySlotTooltip(graphics, PlanterBlockEntity.SLOT_PLANT, "tooltip.agritech.slot.plant", mouseX, mouseY);
        renderEmptySlotTooltip(graphics, PlanterBlockEntity.SLOT_SOIL, "tooltip.agritech.slot.soil", mouseX, mouseY);
        renderEmptySlotTooltip(graphics, PlanterBlockEntity.SLOT_FERTILIZER, "tooltip.agritech.slot.fertilizer", mouseX, mouseY);
    }

    private void renderEmptySlotTooltip(GuiGraphics graphics, int index, String key, int mouseX, int mouseY) {
        if (!menu.getCarried().isEmpty()) return;
        var slot = menu.slots.get(index);
        if (slot.hasItem() || !isHovering(slot.x, slot.y, 16, 16, mouseX, mouseY)) return;
        graphics.renderTooltip(font, Component.translatable(key), mouseX, mouseY);
    }

    private boolean isOverProgressBar(double mouseX, double mouseY) {
        return isHovering(BAR_X, BAR_Y, BAR_WIDTH, BAR_HEIGHT, mouseX, mouseY);
    }
}