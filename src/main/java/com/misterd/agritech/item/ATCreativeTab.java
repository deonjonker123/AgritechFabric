package com.misterd.agritech.item;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.block.ATBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ATCreativeTab {
    public static final CreativeModeTab AGRITECH = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Agritech.id("agritech_creativetab"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ATBlocks.OAK_PLANTER))
                    .title(Component.translatable("creativetab.agritech"))
                    .displayItems((parameters, output) -> {
                        ATBlocks.PLANTERS.forEach(output::accept);
                        output.accept(ATItems.CLOCHE);
                    })
                    .build()
    );

    public static void registerCreativeModeTabs() {
    }
}