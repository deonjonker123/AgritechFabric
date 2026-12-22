package com.misterd.agritech.compat.jei;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import com.misterd.agritech.recipe.DropEntry;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

public class PlanterRecipeCategory implements IRecipeCategory<PlanterRecipe> {
    public static final RecipeType<PlanterRecipe> TYPE = RecipeType.create(Agritech.MODID, "planter", PlanterRecipe.class);

    private static final ResourceLocation TEXTURE = Agritech.id("textures/gui/jei/jei_planters_gui.png");
    private static final int WIDTH = 134;
    private static final int HEIGHT = 72;
    private static final int MAX_OUTPUTS = 12;

    private final IDrawable background;
    private final IDrawable icon;

    public PlanterRecipeCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(TEXTURE, 0, 0, WIDTH, HEIGHT);
        this.icon = guiHelper.createDrawableItemLike(ATBlocks.OAK_PLANTER);
    }

    @Override
    public RecipeType<PlanterRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.agritech.planter.tooltip");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public ResourceLocation getRegistryName(PlanterRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, PlanterRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 10, 10).addIngredients(recipe.plant());

        IRecipeSlotBuilder soilSlot = builder.addSlot(RecipeIngredientRole.INPUT, 10, 46);
        for (Ingredient soil : recipe.soils()) soilSlot.addIngredients(soil);

        List<DropEntry> drops = recipe.drops();
        for (int i = 0; i < Math.min(drops.size(), MAX_OUTPUTS); i++) {
            DropEntry drop = drops.get(i);
            int count = Math.max(1, (drop.min() + drop.max()) / 2);
            builder.addSlot(RecipeIngredientRole.OUTPUT, 52 + i % 4 * 18, 10 + i / 4 * 18)
                    .addItemStack(new ItemStack(drop.item(), count))
                    .addRichTooltipCallback((view, tooltip) -> addDropTooltip(tooltip, drop));
        }
    }

    private static void addDropTooltip(ITooltipBuilder tooltip, DropEntry drop) {
        String count = drop.min() == drop.max() ? String.valueOf(drop.min()) : drop.min() + "–" + drop.max();
        tooltip.add(Component.literal("Count: " + count).withStyle(ChatFormatting.GRAY));
        if (drop.chance() < 1.0F) {
            tooltip.add(Component.literal(String.format("%.0f%% chance", drop.chance() * 100)).withStyle(ChatFormatting.GOLD));
        }
    }

    @Override
    public void draw(PlanterRecipe recipe, IRecipeSlotsView slots, GuiGraphics graphics, double mouseX, double mouseY) {
        background.draw(graphics);
    }
}