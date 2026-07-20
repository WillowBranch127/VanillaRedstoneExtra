package com.lsz.vanillaredstoneextra.util;

import com.mojang.authlib.GameProfile;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.minecraft.server.level.ServerLevel;

import java.util.UUID;


public class PlacerFakePlayer {


    private static final GameProfile PROFILE =
            new GameProfile(
                    UUID.fromString(
                            "00000000-0000-0000-0000-000000000001"
                    ),
                    "Placer"
            );


    private static FakePlayer player;


    public static FakePlayer get(ServerLevel level) {


        if (player == null
                || player.level() != level) {


            player =
                    FakePlayer.get(
                            level,
                            PROFILE
                    );

        }


        return player;

    }


}