package com.misterd.agritech;

import com.misterd.agritech.datagen.custom.ATBlockTagProvider;
import com.misterd.agritech.datagen.custom.ATLootTableProvider;
import com.misterd.agritech.datagen.custom.ATModelProvider;
import com.misterd.agritech.datagen.custom.ATRecipeProvider;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class AgritechDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ATLootTableProvider::new);
        pack.addProvider(ATBlockTagProvider::new);
        pack.addProvider(ATRecipeProvider::new);
        pack.addProvider(ATModelProvider::new);
    }
}