package com.lsz.vanillaredstoneextra.client.screen;

import com.lsz.vanillaredstoneextra.block.menu.PlacerMenu;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;


public class PlacerScreen extends AbstractContainerScreen<PlacerMenu> {


    private static final Identifier TEXTURE =
            Identifier.withDefaultNamespace(
                    "textures/gui/container/dispenser.png"
            );


    public PlacerScreen(
            PlacerMenu menu,
            Inventory inventory,
            Component title
    ) {

        super(menu, inventory, title);
        this.titleLabelX =
                (this.imageWidth - this.font.width(this.title)) / 2;

    }


    @Override
    public void extractBackground(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {

        super.extractBackground(graphics, mouseX, mouseY, delta);


        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                TEXTURE,
                this.leftPos,
                this.topPos,
                0,
                0,
                this.imageWidth,
                this.imageHeight,
                256,
                256
        );

    }

}