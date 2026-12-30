package appeng.integration.modules.occultism.cable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import appeng.block.AEBaseEntityBlock;

/**
 * Nobody sees or touches it without the Third Eye. The renderer draws it for those who have it.
 */
public class EtherealCableBlock extends AEBaseEntityBlock<EtherealCableBlockEntity> {
    private final boolean dense;
    /** By {@link EtherealCableBlockEntity.Connections}. */
    private final VoxelShape[] shapes = new VoxelShape[1 << 12];

    public EtherealCableBlock(boolean dense) {
        super(Properties.of().strength(1.0F, 6.0F).noOcclusion().noCollission().sound(SoundType.AMETHYST)
                .pushReaction(PushReaction.BLOCK).dynamicShape());
        this.dense = dense;
    }

    public boolean isDense() {
        return dense;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (!(context instanceof EntityCollisionContext entity) || !ThirdEye.isOpen(entity.getEntity())) {
            return Shapes.empty();
        }
        var connections = EtherealCableBlockEntity.Connections.find(level, pos);
        // Several threads may ask, but they all get the same
        var shape = shapes[connections.getIndex()];
        if (shape == null) {
            shape = createShape(connections);
            shapes[connections.getIndex()] = shape;
        }
        return shape;
    }

    private VoxelShape createShape(EtherealCableBlockEntity.Connections connections) {
        var core = dense ? 4 : 5;
        var shape = box(core, core, core, 16 - core, 16 - core, 16 - core);
        for (var side : Direction.values()) {
            if (connections.hasCable(side)) {
                shape = Shapes.or(shape, createArm(side, core, core));
            } else if (connections.hasDevice(side)) {
                shape = Shapes.or(shape, createArm(side, core + 1, core));
            }
        }
        return shape;
    }

    private static VoxelShape createArm(Direction side, int from, int core) {
        var to = 16 - from;
        var positive = side.getAxisDirection() == Direction.AxisDirection.POSITIVE;
        var start = positive ? 16 - core : 0;
        var end = positive ? 16 : core;
        return switch (side.getAxis()) {
            case X -> box(start, from, from, end, to, to);
            case Y -> box(from, start, from, to, end, to);
            case Z -> box(from, from, start, to, to, end);
        };
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }

    @Override
    protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }
}
