

package com.lsz.vanillaredstoneextra.block.entity;

import com.lsz.vanillaredstoneextra.block.Placement;
import com.lsz.vanillaredstoneextra.block.PlacerBlock;
import com.lsz.vanillaredstoneextra.block.menu.PlacerMenu;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import net.fabricmc.fabric.api.entity.FakePlayer;
import com.lsz.vanillaredstoneextra.util.PlacerFakePlayer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlacerBlockEntity extends BaseContainerBlockEntity {


    // 9个格子
    private NonNullList<ItemStack> items =
            NonNullList.withSize(9, ItemStack.EMPTY);






    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }


    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {

        return saveWithoutMetadata(registries);

    }

    public PlacerBlockEntity(BlockPos pos, BlockState state) {

        super(ModBlockEntities.PLACER, pos, state);

    }



    // 返回库存大小
    @Override
    public int getContainerSize() {

        return items.size();

    }



    // 返回某个格子的物品
    @Override
    public ItemStack getItem(int slot) {

        return items.get(slot);

    }



    // 设置某个格子的物品
    @Override
    public void setItem(int slot, ItemStack stack) {

        items.set(slot, stack);

        setChanged();

    }



    // 创建GUI
    @Override
    protected AbstractContainerMenu createMenu(
            int id,
            Inventory inventory
    ) {

        return new PlacerMenu(
                id,
                inventory,
                this
        );

    }




    @Override
    protected Component getDefaultName() {

        return Component.translatable(
                "container.vanilla_redstone_extra.placer"
        );

    }



    // 保存
    @Override
    protected void saveAdditional(ValueOutput output) {

        super.saveAdditional(output);

        saveItems(output);



    }


    public void activate() {

        if (level == null || level.isClientSide()) {
            return;
        }


        List<Integer> slots = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            if (!items.get(i).isEmpty()) {
                slots.add(i);
            }
        }

        Collections.shuffle(slots);


        for (int i : slots) {


            ItemStack stack = items.get(i);


            if (stack.isEmpty()) {
                continue;
            }


            if (!(stack.getItem() instanceof BlockItem blockItem)) {
                continue;
            }

            Direction facing =
                    getBlockState()
                            .getValue(
                                    PlacerBlock.FACING
                            );


            Block block = blockItem.getBlock();


            BlockPos targetPos =
                    worldPosition.relative(facing);



            if (!placeBlock(
                    blockItem,
                    stack,
                    targetPos
            )) {

                fail();

                return;

            }




            setChanged();


            level.playSound(
                    null,
                    worldPosition,
                    SoundEvents.DISPENSER_DISPENSE,
                    SoundSource.BLOCKS,
                    1.0F,
                    1.0F
            );


            return;

        }


        // 没找到物品
        fail();

    }


    private void fail() {

        level.playSound(
                null,
                worldPosition,
                SoundEvents.DISPENSER_FAIL,
                SoundSource.BLOCKS,
                1.0F,
                1.2F
        );

    }


    /*
    private Vec3 getClickLocation(BlockPos targetPos) {

        Placement placement =
                getBlockState()
                        .getValue(PlacerBlock.PLACEMENT);


        double x = 0.5;
        double y;
        double z = 0.5;


        if (placement == Placement.TOP) {
            y = 0.75;
        } else {
            y = 0.25;
        }


        return new Vec3(
                targetPos.getX()+x,
                targetPos.getY()+y,
                targetPos.getZ()+z
        );

    }

     */


    private Vec3 getClickLocation(BlockPos targetPos) {


        Direction facing =
                getBlockState()
                        .getValue(PlacerBlock.FACING);

        Placement placement =
                getBlockState()
                        .getValue(PlacerBlock.PLACEMENT);


        double y;


        if (placement == Placement.TOP) {

            y = 0.75;

        } else {

            y = 0.25;

        }



        return new Vec3(
                targetPos.getX()+0.5,
                targetPos.getY()+y,
                targetPos.getZ()+0.5
        );

    }

    private boolean placeBlock(
            BlockItem blockItem,
            ItemStack stack,
            BlockPos targetPos
    ) {


        Direction facing =
                getBlockState()
                        .getValue(
                                PlacerBlock.FACING
                        );


        Vec3 clickLocation =
                getClickLocation(targetPos);


        Placement placement =
                getBlockState()
                        .getValue(
                                PlacerBlock.PLACEMENT
                        );



        Direction clickFace;


        if (facing == Direction.UP) {


            if (placement == Placement.BOTTOM) {

                // 点击目标方块底面
                clickFace = Direction.UP;

            } else {

                // 点击目标方块顶面
                clickFace = Direction.DOWN;

            }


        } else if (facing == Direction.DOWN) {


            if (placement == Placement.BOTTOM) {

                // 点击目标方块底面
                clickFace = Direction.UP;

            } else {

                // 点击目标方块顶面
                clickFace = Direction.DOWN;

            }


        } else {


            clickFace = facing.getOpposite();

        }


        BlockHitResult hitResult =
                new BlockHitResult(
                        clickLocation,
                        clickFace,
                        targetPos,
                        false
                );



        FakePlayer fakePlayer =
                PlacerFakePlayer.get(
                        (ServerLevel) level
                );


        fakePlayer.setPos(
                worldPosition.getX() + 0.5,
                worldPosition.getY() + 0.5,
                worldPosition.getZ() + 0.5
        );


        // 防止上一次旋转残留
        fakePlayer.setYRot(0);
        fakePlayer.setXRot(0);


        switch (facing) {

            case NORTH ->
                    fakePlayer.setYRot(0);

            case SOUTH ->
                    fakePlayer.setYRot(180);

            case WEST ->
                    fakePlayer.setYRot(-90);

            case EAST ->
                    fakePlayer.setYRot(90);

            case UP ->
                    fakePlayer.setXRot(90);

            case DOWN ->
                    fakePlayer.setXRot(-90);

        }


        fakePlayer.setYHeadRot(
                fakePlayer.getYRot()
        );

        fakePlayer.yHeadRotO =
                fakePlayer.getYRot();

        fakePlayer.setItemInHand(
                InteractionHand.MAIN_HAND,
                stack
        );


        BlockPlaceContext context =
                new BlockPlaceContext(
                        fakePlayer,
                        InteractionHand.MAIN_HAND,
                        stack,
                        hitResult
                );




        return blockItem.place(context).consumesAction();

    }

    // 读取
    @Override
    protected void loadAdditional(ValueInput input) {

        super.loadAdditional(input);

        loadItems(input);


    }



    private void saveItems(ValueOutput output){

        net.minecraft.world.ContainerHelper.saveAllItems(
                output,
                items
        );

    }



    private void loadItems(ValueInput input){

        net.minecraft.world.ContainerHelper.loadAllItems(
                input,
                items
        );

    }



}