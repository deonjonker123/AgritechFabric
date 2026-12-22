package com.misterd.agritech.client;

import com.misterd.agritech.datamap.ATDataMaps;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public class DataMapTooltipHandler {
    public static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, type, tooltip) -> {
            var soil = ATDataMaps.getSoilModifier(stack.getItem());
            if (soil != null) {
                tooltip.add(line("tooltip.agritech.soil_type"));
                tooltip.add(line("tooltip.agritech.soil_growth_modifier", format(soil.growthModifier())));
            }

            var fertilizer = ATDataMaps.getFertilizer(stack.getItem());
            if (fertilizer != null) {
                tooltip.add(line("tooltip.agritech.fertilizer_type"));
                tooltip.add(line("tooltip.agritech.fertilizer_speed", format(fertilizer.speedMultiplier())));
                tooltip.add(line("tooltip.agritech.fertilizer_yield", format(fertilizer.yieldMultiplier())));
            }
        });
    }

    private static Component line(String key, Object... args) {
        return Component.translatable(key, args).withStyle(ChatFormatting.DARK_GRAY);
    }

    private static String format(float value) {
        return String.format("%.2fx", value);
    }
}