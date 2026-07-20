package com.lsz.vanillaredstoneextra.block;

import com.lsz.vanillaredstoneextra.VanillaRedstoneExtra;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;


public class Placer {

    public static final Block PLACER = register("placer");


    private static Block register(String name) {

        Identifier id = Identifier.fromNamespaceAndPath(
                VanillaRedstoneExtra.MOD_ID,
                name
        );

        ResourceKey<Block> key =
                ResourceKey.create(
                        Registries.BLOCK,
                        id
                );


        Block block = new PlacerBlock(
                BlockBehaviour.Properties
                        .ofFullCopy(Blocks.DISPENSER)
                        .setId(key)
        );


        Registry.register(
                BuiltInRegistries.BLOCK,
                key,
                block
        );


        ResourceKey<Item> itemKey =
                ResourceKey.create(
                        Registries.ITEM,
                        id
                );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new BlockItem(
                        block,
                        new Item.Properties()
                                .setId(itemKey)
                )
        );


        return block;
    }


    public static void initialize() {

    }
}

