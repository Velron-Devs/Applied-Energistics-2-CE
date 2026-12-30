package appeng.integration.modules.occultism.conclave;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Several of these on top of each other look like one column.
 */
public class ConclavePillarBlock extends RotatedPillarBlock {
    private static final VoxelShape SHAFT = Shapes.or(box(3, 0, 4, 13, 16, 12), box(4, 0, 3, 12, 16, 13));
    private static final VoxelShape BOTTOM = Shapes.or(SHAFT, box(1, 0, 1, 15, 3.5, 15));
    private static final VoxelShape TOP = Shapes.or(SHAFT, box(1, 12.5, 1, 15, 16, 15));
    private static final VoxelShape SINGLE = Shapes.or(BOTTOM, box(1, 13, 1, 15, 16, 15));
    private static final VoxelShape LYING_X = box(0, 3, 3, 16, 13, 13);
    private static final VoxelShape LYING_Z = box(3, 3, 0, 13, 13, 16);

    // After the shapes, which its values use
    public static final EnumProperty<Part> PART = EnumProperty.create("part", Part.class);

    public enum Part implements StringRepresentable {
        SINGLE("single", ConclavePillarBlock.SINGLE),
        BOTTOM("bottom", ConclavePillarBlock.BOTTOM),
        MIDDLE("middle", ConclavePillarBlock.SHAFT),
        TOP("top", ConclavePillarBlock.TOP);

        private final String name;
        private final VoxelShape shape;

        Part(String name, VoxelShape shape) {
            this.name = name;
            this.shape = shape;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public ConclavePillarBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(PART, Part.SINGLE));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PART);
    }

    private boolean isUpright(BlockState state) {
        return state.is(this) && state.getValue(AXIS) == Direction.Axis.Y;
    }

    private BlockState withPart(BlockState state, LevelReader level, BlockPos pos) {
        var part = Part.MIDDLE;
        if (isUpright(state)) {
            var below = isUpright(level.getBlockState(pos.below()));
            var above = isUpright(level.getBlockState(pos.above()));
            if (!below) {
                part = above ? Part.BOTTOM : Part.SINGLE;
            } else if (!above) {
                part = Part.TOP;
            }
        }
        return state.setValue(PART, part);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return withPart(super.getStateForPlacement(context), context.getLevel(), context.getClickedPos());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return withPart(state, level, pos);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(AXIS)) {
            case X -> LYING_X;
            case Z -> LYING_Z;
            case Y -> state.getValue(PART).shape;
        };
    }
}
