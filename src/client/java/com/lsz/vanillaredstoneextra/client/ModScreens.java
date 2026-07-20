package com.lsz.vanillaredstoneextra.client;


import com.lsz.vanillaredstoneextra.registry.ModMenuTypes;
import com.lsz.vanillaredstoneextra.client.screen.PlacerScreen;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;


public class ModScreens implements ClientModInitializer {


    @Override
    public void onInitializeClient() {


        MenuScreens.register(
                ModMenuTypes.PLACER,
                PlacerScreen::new
        );


    }

}