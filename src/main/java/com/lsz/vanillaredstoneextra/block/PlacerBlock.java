package com.lsz.vanillaredstoneextra.block;

import com.lsz.vanillaredstoneextra.block.entity.PlacerBlockEntity;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;


public class PlacerBlock extends BaseEntityBlock {


    //facing
    public static final Property<Direction> FACING =
            BlockStateProperties.FACING;


    //placement
    public static final EnumProperty<Placement> PLACEMENT =
            EnumProperty.create(
                    "placement",
                    Placement.class
            );


    //triggered
    public static final Property<Boolean> TRIGGERED =
            BlockStateProperties.TRIGGERED;

    public PlacerBlock(BlockBehaviour.Properties properties) {
        super(properties);

        // 默认状态
        registerDefaultState(
                this.stateDefinition.any()
                        .setValue(FACING, Direction.NORTH)
                        .setValue(PLACEMENT, Placement.BOTTOM)
                        .setValue(TRIGGERED, false)
        );
    }


    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(PlacerBlock::new);
    }


    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PlacerBlockEntity(pos, state);
    }



    // 创建BlockState
    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {

        builder.add(
                FACING,
                PLACEMENT,
                TRIGGERED
        );

    }



    // 放置时决定状态
    @Override
    public BlockState getStateForPlacement(
            net.minecraft.world.item.context.BlockPlaceContext context
    ) {


        Direction clicked =
                context.getClickedFace();

        Direction facing =
                context.getNearestLookingDirection().getOpposite();


        Placement placement;


        /*
         * 侧面：
         *
         * 点上面 -> bottom
         * 点下面 -> top
         *
         * 其它情况暂时默认
         */
        if (clicked == Direction.UP) {

            placement = Placement.BOTTOM;

        } else if (clicked == Direction.DOWN && facing != Direction.DOWN) {

            placement = Placement.TOP;

        } else if (facing != Direction.DOWN) {
            placement = Placement.BOTTOM;

        } else {
            placement = Placement.TOP;
        }


        return defaultBlockState()
                .setValue(
                        FACING,
                        facing
                )
                .setValue(
                        PLACEMENT,
                        placement
                );
    }


    @Override
    protected void neighborChanged(
            BlockState state,
            Level level,
            BlockPos pos,
            Block sourceBlock,
            net.minecraft.world.level.redstone.Orientation orientation,
            boolean moved
    ) {

        if (level.isClientSide()) {
            return;
        }


        boolean powered = isPowered(level, pos);
        boolean triggered = state.getValue(TRIGGERED);


        if (powered && !triggered) {


            System.out.println(
                    "[VanillaRedstoneExtra] Placer activated at "
                            + pos
            );


            level.scheduleTick(
                    pos,
                    this,
                    4
            );


            level.setBlock(
                    pos,
                    state.setValue(TRIGGERED, true),
                    Block.UPDATE_ALL
            );


        } else if (!powered && triggered) {


            level.setBlock(
                    pos,
                    state.setValue(TRIGGERED, false),
                    Block.UPDATE_ALL
            );

        }
    }

    private boolean isPowered(Level level, BlockPos pos) {

        return level.hasNeighborSignal(pos)
                || level.hasNeighborSignal(pos.above());

    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {

        if (!level.isClientSide()
                && level.getBlockEntity(pos) instanceof PlacerBlockEntity placer
                && !player.isShiftKeyDown()) {

            player.openMenu(placer);

        }
        else if(!level.isClientSide()
                && level.getBlockEntity(pos) instanceof PlacerBlockEntity placer
                && player.isShiftKeyDown()){
            Placement placement =
                    state.getValue(PLACEMENT);


            level.setBlock(
                    pos,
                    state.setValue(
                            PLACEMENT,
                            placement == Placement.TOP
                                    ? Placement.BOTTOM
                                    : Placement.TOP
                    ),
                    Block.UPDATE_ALL
            );

        }


        return InteractionResult.SUCCESS;
    }

    @Override
    protected void tick(
            BlockState state,
            net.minecraft.server.level.ServerLevel level,
            BlockPos pos,
            net.minecraft.util.RandomSource random
    ) {
        BlockEntity blockEntity = level.getBlockEntity(pos);

        if (blockEntity instanceof PlacerBlockEntity placer) {
            placer.activate();
        }


    }
}