package com.misterd.agritech;

import com.misterd.agritech.datamap.ATDataMaps;
import com.misterd.agritech.network.ATSyncPacket;
import com.misterd.agritech.recipe.PlantIndex;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class AgritechClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ATSyncPacket.TYPE, (payload, context) -> {
            PlantIndex.setClient(payload.plants());
            ATDataMaps.applySnapshot(payload.dataMaps());
            Agritech.LOGGER.info("Synced {} plants", payload.plants().size());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> PlantIndex.setClient(PlantIndex.EMPTY));
    }
}