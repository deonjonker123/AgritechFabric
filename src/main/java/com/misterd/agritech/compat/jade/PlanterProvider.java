package com.misterd.agritech.compat.jade;

import com.misterd.agritech.Agritech;
import com.misterd.agritech.blockentity.custom.PlanterBlockEntity;
import com.misterd.agritech.config.ATConfig;
import com.misterd.agritech.datamap.ATDataMaps;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IServerDataProvider;

public enum PlanterProvider implements IServerDataProvider<BlockAccessor> {
    INSTANCE;

    static final ResourceLocation UID = Agritech.id("planter_info");

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (!(accessor.getBlockEntity() instanceof PlanterBlockEntity planter)) return;

        ItemStack plant = planter.getItem(PlanterBlockEntity.SLOT_PLANT);
        ItemStack soil = planter.getItem(PlanterBlockEntity.SLOT_SOIL);
        if (plant.isEmpty() || soil.isEmpty()) return;

        data.putBoolean("hasCrop", true);
        data.putString("cropName", plant.getDisplayName().getString());
        data.putInt("currentStage", planter.getGrowthStage());
        data.putInt("maxStage", planter.isTree() ? 1 : 8);
        data.putFloat("progressPercent", planter.getGrowthProgress() * 100.0F);
        data.putString("soilName", soil.getDisplayName().getString());
        data.putFloat("growthModifier", planter.getSoilGrowthModifier(soil));

        ItemStack fertilizer = planter.getItem(PlanterBlockEntity.SLOT_FERTILIZER);
        if (!fertilizer.isEmpty()) {
            var fertilizerData = ATDataMaps.getFertilizer(fertilizer.getItem());
            data.putBoolean("hasFertilizer", true);
            data.putString("fertilizerName", fertilizer.getDisplayName().getString());
            data.putFloat("fertilizerSpeedModifier", fertilizerData != null ? fertilizerData.speedMultiplier() : 1.0F);
            data.putFloat("fertilizerYieldModifier", fertilizerData != null ? fertilizerData.yieldMultiplier() : 1.0F);
        }

        if (planter.isCloched()) {
            data.putBoolean("isCloched", true);
            data.putFloat("clocheSpeedModifier", (float) ATConfig.get().clocheSpeedMultiplier);
            data.putFloat("clocheYieldModifier", (float) ATConfig.get().clocheYieldMultiplier);
        }
    }
}