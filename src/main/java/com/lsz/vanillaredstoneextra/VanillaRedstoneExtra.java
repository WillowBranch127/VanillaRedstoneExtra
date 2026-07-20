package com.lsz.vanillaredstoneextra;

import com.lsz.vanillaredstoneextra.block.Placer;
import com.lsz.vanillaredstoneextra.block.PlacerBlock;
import com.lsz.vanillaredstoneextra.block.entity.ModBlockEntities;
import com.lsz.vanillaredstoneextra.registry.ModMenuTypes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.resources.Identifier;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VanillaRedstoneExtra implements ModInitializer {
	public static final String MOD_ID = "vanilla_redstone_extra";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		LOGGER.info("Hello VanillaRedstoneExtra!");
		Placer.initialize();
		ModBlockEntities.initialize();
		ModMenuTypes.register();


		CreativeModeTabEvents.modifyOutputEvent(
				CreativeModeTabs.REDSTONE_BLOCKS
		).register(entries -> {

			entries.insertAfter(
					Items.DROPPER,
					Placer.PLACER
			);

		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
