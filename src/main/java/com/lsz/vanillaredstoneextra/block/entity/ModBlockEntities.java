package com.lsz.vanillaredstoneextra.block.entity;

import com.lsz.vanillaredstoneextra.VanillaRedstoneExtra;
import com.lsz.vanillaredstoneextra.block.Placer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

public class ModBlockEntities {


    public static final BlockEntityType<PlacerBlockEntity> PLACER =
            register(
                    "placer",
                    FabricBlockEntityTypeBuilder.create(
                            PlacerBlockEntity::new,
                            Placer.PLACER
                    )
            );


    private static <T extends net.minecraft.world.level.block.entity.BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder<T> builder
    ) {

        return net.minecraft.core.Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                net.minecraft.resources.Identifier.fromNamespaceAndPath(
                        VanillaRedstoneExtra.MOD_ID,
                        name
                ),
                builder.build()
        );
    }


    public static void initialize() {

    }
}