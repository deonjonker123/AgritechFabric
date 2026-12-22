package com.misterd.agritech.gui;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.gui.custom.PlanterMenu;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public class ATMenuTypes {
    public static final MenuType<PlanterMenu> PLANTER_MENU = Registry.register(
            BuiltInRegistries.MENU,
            Agritech.id("planter_menu"),
            new ExtendedScreenHandlerType<PlanterMenu, BlockPos>(PlanterMenu::new, BlockPos.STREAM_CODEC)
    );

    public static void registerATMenuTypes() {
    }
}