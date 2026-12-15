package com.misterd.agritech;

import com.misterd.agritech.blockentity.ATBlockEntities;
import com.misterd.agritech.client.DataMapTooltipHandler;
import com.misterd.agritech.client.ber.PlanterBlockEntityRenderer;
import com.misterd.agritech.client.ber.RaisedBedBlockEntityRenderer;
import com.misterd.agritech.datamap.ATDataMaps;
import com.misterd.agritech.gui.ATMenuTypes;
import com.misterd.agritech.gui.custom.CrateScreen;
import com.misterd.agritech.gui.custom.PlanterScreen;
import com.misterd.agritech.gui.custom.RaisedBedScreen;
import com.misterd.agritech.network.ATSyncPacket;
import com.misterd.agritech.recipe.PlantIndex;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class AgritechClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ber(ATBlockEntities.PLANTER_BE, PlanterBlockEntityRenderer::new);
        ber(ATBlockEntities.RAISED_BED_BE, RaisedBedBlockEntityRenderer::new);
        screen(ATMenuTypes.PLANTER_MENU, PlanterScreen::new);
        screen(ATMenuTypes.RAISED_BED_MENU, RaisedBedScreen::new);
        screen(ATMenuTypes.CRATE_MENU, CrateScreen::new);

        ClientPlayNetworking.registerGlobalReceiver(ATSyncPacket.TYPE, (payload, context) -> {
            PlantIndex.setClient(payload.plants());
            ATDataMaps.applySnapshot(payload.dataMaps());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> PlantIndex.setClient(PlantIndex.EMPTY));

        DataMapTooltipHandler.register();
    }

    private static <B extends BlockEntity, S extends BlockEntityRenderState> void ber(BlockEntityType<? extends B> type, BlockEntityRendererProvider<B, S> provider) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), provider);
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void screen(MenuType<M> type, MenuScreens.ScreenConstructor<M, U> constructor) {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type), constructor);
    }
}