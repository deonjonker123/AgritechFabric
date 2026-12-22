package com.misterd.agritech.compat.jei;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import com.misterd.agritech.gui.custom.PlanterScreen;
import com.misterd.agritech.recipe.ATRecipeTypes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGuiClickableArea;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.recipe.IFocusFactory;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IRecipesGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@JeiPlugin
public class ATJeiPlugin implements IModPlugin {
    private static final ResourceLocation PLUGIN_ID = Agritech.id("jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new PlanterRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;

        RecipeManager manager = level.getRecipeManager();
        List<PlanterRecipe> recipes = new ArrayList<>();
        manager.getAllRecipesFor(ATRecipeTypes.CROP_TYPE).forEach(holder -> recipes.add(PlanterRecipe.fromCrop(holder)));
        manager.getAllRecipesFor(ATRecipeTypes.TREE_TYPE).forEach(holder -> recipes.add(PlanterRecipe.fromTree(holder)));
        registration.addRecipes(PlanterRecipeCategory.TYPE, recipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalysts(PlanterRecipeCategory.TYPE, ATBlocks.PLANTERS.toArray(Block[]::new));
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiContainerHandler(PlanterScreen.class, new IGuiContainerHandler<PlanterScreen>() {
            @Override
            public Collection<IGuiClickableArea> getGuiClickableAreas(PlanterScreen screen, double mouseX, double mouseY) {
                return List.of(new ProgressBarArea());
            }
        });
    }

    private static class ProgressBarArea implements IGuiClickableArea {
        @Override
        public Rect2i getArea() {
            return new Rect2i(PlanterScreen.BAR_X, PlanterScreen.BAR_Y, PlanterScreen.BAR_WIDTH, PlanterScreen.BAR_HEIGHT);
        }

        @Override
        public boolean isTooltipEnabled() {
            return false;
        }

        @Override
        public void onClick(IFocusFactory focusFactory, IRecipesGui recipesGui) {
            recipesGui.showTypes(List.of(PlanterRecipeCategory.TYPE));
        }
    }
}