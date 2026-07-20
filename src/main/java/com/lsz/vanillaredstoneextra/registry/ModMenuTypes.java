package com.lsz.vanillaredstoneextra.registry;

import com.lsz.vanillaredstoneextra.block.menu.PlacerMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {

    public static final MenuType<PlacerMenu> PLACER =
            Registry.register(
                    BuiltInRegistries.MENU,
                    Identifier.fromNamespaceAndPath(
                            "vanilla_redstone_extra",
                            "placer"
                    ),
                    new MenuType<>(
                            PlacerMenu::new,
                            FeatureFlagSet.of()
                    )
            );


    public static void register() {

    }
}