package com.lsz.vanillaredstoneextra.block;

import net.minecraft.util.StringRepresentable;


public enum Placement implements StringRepresentable {

    BOTTOM,
    TOP;


    @Override
    public String getSerializedName() {

        return name().toLowerCase();

    }
}