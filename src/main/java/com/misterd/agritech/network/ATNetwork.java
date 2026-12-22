package com.misterd.agritech.network;

import com.misterd.agritech.datamap.ATDataMaps;
import com.misterd.agritech.recipe.PlantIndex;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class ATNetwork {
    public static void registerATNetwork() {
        PayloadTypeRegistry.playS2C().register(ATSyncPacket.TYPE, ATSyncPacket.STREAM_CODEC);

        ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register((player, joined) -> {
            if (!ServerPlayNetworking.canSend(player, ATSyncPacket.TYPE)) return;
            ServerPlayNetworking.send(player, new ATSyncPacket(PlantIndex.get(player.level()), ATDataMaps.snapshot()));
        });
    }
}