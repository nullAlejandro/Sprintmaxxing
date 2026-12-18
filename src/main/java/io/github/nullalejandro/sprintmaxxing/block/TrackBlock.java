package io.github.nullalejandro.sprintmaxxing.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;

public class TrackBlock extends Block {

    public enum TrackShape implements StringIdentifiable {
        STRAIGHT("straight"),
        CORNER("corner");

        private final String name;

        TrackShape(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return this.name;
        }
    }

    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    public static final EnumProperty<TrackShape> SHAPE = EnumProperty.of("shape", TrackShape.class);

    public TrackBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(SHAPE, TrackShape.STRAIGHT));
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction playerFacing = ctx.getHorizontalPlayerFacing();
        return updateShape(ctx.getWorld(), ctx.getBlockPos(), this.getDefaultState().with(FACING, playerFacing));
    }

    @Override
    public BlockState getStateForNeighborUpdate(
            BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos
    ) {
        if (direction.getAxis().isHorizontal()) {
            return updateShape(world, pos, state);
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, SHAPE);
    }

    private BlockState updateShape(WorldAccess world, BlockPos pos, BlockState currentState) {
        boolean north = world.getBlockState(pos.north()).isOf(this);
        boolean east = world.getBlockState(pos.east()).isOf(this);
        boolean south = world.getBlockState(pos.south()).isOf(this);
        boolean west = world.getBlockState(pos.west()).isOf(this);

        if (south && east && !north && !west) {
            return currentState.with(SHAPE, TrackShape.CORNER).with(FACING, Direction.NORTH);
        }
        if (south && west && !north && !east) {
            return currentState.with(SHAPE, TrackShape.CORNER).with(FACING, Direction.EAST);
        }
        if (north && east && !south && !west) {
            return currentState.with(SHAPE, TrackShape.CORNER).with(FACING, Direction.WEST);
        }
        if (north && west && !south && !east) {
            return currentState.with(SHAPE, TrackShape.CORNER).with(FACING, Direction.SOUTH);
        }
        if ((north || south) && !east && !west) {
            return currentState.with(SHAPE, TrackShape.STRAIGHT).with(FACING, Direction.NORTH);
        }
        if ((east || west) && !north && !south) {
            return currentState.with(SHAPE, TrackShape.STRAIGHT).with(FACING, Direction.EAST);
        }
        return currentState;
    }
}

