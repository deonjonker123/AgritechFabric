package com.misterd.agritech.compat.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlanterClientProvider implements IBlockComponentProvider {
    INSTANCE;

    @Override
    public ResourceLocation getUid() {
        return PlanterProvider.UID;
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (!data.getBoolean("hasCrop")) return;

        String cropName = data.getString("cropName");
        float progress = data.getFloat("progressPercent");
        if (progress >= 100.0F) {
            tooltip.add(Component.translatable("jade.agritech.crop_ready", cropName)
                    .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD));
        } else {
            tooltip.add(Component.translatable("jade.agritech.crop_progress",
                            cropName, data.getInt("currentStage"), data.getInt("maxStage"), Math.round(progress))
                    .withStyle(ChatFormatting.DARK_GREEN));
        }

        tooltip.add(Component.translatable("jade.agritech.soil_info",
                        data.getString("soilName"), format(data.getFloat("growthModifier")))
                .withStyle(ChatFormatting.GRAY));

        if (data.getBoolean("hasFertilizer")) {
            tooltip.add(Component.translatable("jade.agritech.fertilizer_info",
                            data.getString("fertilizerName"),
                            format(data.getFloat("fertilizerSpeedModifier")),
                            format(data.getFloat("fertilizerYieldModifier")))
                    .withStyle(ChatFormatting.GOLD));
        }

        if (data.getBoolean("isCloched")) {
            tooltip.add(Component.translatable("jade.agritech.cloche_installed",
                            format(data.getFloat("clocheSpeedModifier")),
                            format(data.getFloat("clocheYieldModifier")))
                    .withStyle(ChatFormatting.AQUA));
        }
    }

    private static String format(float value) {
        return String.format("%.2fx", value);
    }
}