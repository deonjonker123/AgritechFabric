package com.misterd.agritech.item;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.item.custom.ClocheItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class ATItems {
    public static final Item CLOCHE = Registry.register(BuiltInRegistries.ITEM, Agritech.id("cloche_dome"), new ClocheItem(new Item.Properties()));

    public static void registerATItems() {
    }
}