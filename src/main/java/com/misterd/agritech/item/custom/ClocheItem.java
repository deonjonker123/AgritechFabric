package com.misterd.agritech.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ClocheItem extends Item {
    public ClocheItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.agritech.cloche.tooltip.line1"));
        tooltip.add(Component.translatable("item.agritech.cloche.tooltip.line2"));
        tooltip.add(Component.translatable("item.agritech.cloche.tooltip.line3"));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}