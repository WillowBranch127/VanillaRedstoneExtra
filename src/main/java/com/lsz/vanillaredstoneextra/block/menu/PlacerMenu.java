package com.lsz.vanillaredstoneextra.block.menu;

import com.lsz.vanillaredstoneextra.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class PlacerMenu extends AbstractContainerMenu {

    private final Container container;

    public PlacerMenu(
            int syncId,
            Inventory playerInventory
    ) {

        this(
                syncId,
                playerInventory,
                new SimpleContainer(9)
        );


    }

    public PlacerMenu(
            int syncId,
            Inventory playerInventory,
            Container container
    ) {

        super(ModMenuTypes.PLACER, syncId);

        this.container = container;

        for (int y = 0; y < 3; y++) {


            // x代表第几列
            for (int x = 0; x < 3; x++) {


                // 计算这是第几个物品格
                int slot = x + y * 3;


                // 添加一个格子
                this.addSlot(
                        new Slot(
                                container,   // 连接哪个库存
                                slot,        // 第几个格子
                                62 + x * 18,// GUI里的横坐标
                                17 + y * 18 // GUI里的纵坐标
                        )
                );


            }

        }

        for (int y = 0; y < 3; y++) {

            for (int x = 0; x < 9; x++) {

                this.addSlot(
                        new Slot(
                                playerInventory,
                                x + y * 9 + 9,
                                8 + x * 18,
                                84 + y * 18
                        )
                );

            }

        }

        for (int x = 0; x < 9; x++) {

            this.addSlot(
                    new Slot(
                            playerInventory,
                            x,
                            8 + x * 18,
                            142
                    )
            );

        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {

        Slot slot = this.slots.get(index);

        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack original = slot.getItem();

        ItemStack copy = original.copy();


        // 点的是 Placer 的9个格子
        if (index < 9) {

            // 从 Placer 移到玩家背包
            if (!this.moveItemStackTo(
                    original,
                    9,
                    this.slots.size(),
                    true
            )) {
                return ItemStack.EMPTY;
            }


        } else {

            // 点的是玩家背包
            // 移到 Placer
            if (!this.moveItemStackTo(
                    original,
                    0,
                    9,
                    false
            )) {
                return ItemStack.EMPTY;
            }

        }


        if (original.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }


        return copy;
    }

    @Override
    public boolean stillValid(
            net.minecraft.world.entity.player.Player player
    ) {

        return true;

    }
}