/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.block.oritech;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import appeng.blockentity.oritech.MEAddonBlockEntity;
import appeng.core.localization.OritechText;

/** A provider or interface attached to any face of a block. */
public abstract class MEAddonBlock extends OritechAddonBlock {
    public static final DirectionProperty ORIENTATION = BlockStateProperties.FACING;
    private static final Map<Direction, VoxelShape> SHAPES = createShapes();

    protected MEAddonBlock(Properties properties, OritechText tooltip) {
        super(properties.noOcclusion(), AddonSettings.getDefaultSettings().withNeedsSupport(false), tooltip);
        registerDefaultState(defaultBlockState().setValue(ORIENTATION, Direction.UP));
    }

    private static Map<Direction, VoxelShape> createShapes() {
        var shapes = new EnumMap<Direction, VoxelShape>(Direction.class);
        for (var direction : Direction.values()) {
            shapes.put(direction, Shapes.or(
                    box(direction, 4, 0, 4, 12, 1, 12),
                    box(direction, 4, 1, 6, 6, 4, 10),
                    box(direction, 10, 1, 6, 12, 3, 10),
                    box(direction, 2, 3, 2, 14, 5, 14),
                    box(direction, 3, 5, 3, 13, 6, 13),
                    box(direction, 1, 3, 4, 3, 8, 12),
                    box(direction, 13, 3, 4, 15, 8, 12),
                    box(direction, 5, 3, 1, 11, 6, 3),
                    box(direction, 5, 3, 13, 11, 6, 15))
                    .optimize());
        }
        return shapes;
    }

    private static VoxelShape box(Direction direction, double x1, double y1, double z1, double x2, double y2,
            double z2) {
        return switch (direction) {
            case UP -> Block.box(x1, y1, z1, x2, y2, z2);
            case DOWN -> Block.box(x1, 16 - y2, 16 - z2, x2, 16 - y1, 16 - z1);
            case NORTH -> Block.box(x1, z1, 16 - y2, x2, z2, 16 - y1);
            case SOUTH -> Block.box(16 - x2, z1, y1, 16 - x1, z2, y2);
            case EAST -> Block.box(y1, z1, x1, y2, z2, x2);
            case WEST -> Block.box(16 - y2, z1, 16 - x2, 16 - y1, z2, 16 - x1);
        };
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(ORIENTATION));
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(ORIENTATION));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ORIENTATION);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var state = defaultBlockState().setValue(ORIENTATION, context.getClickedFace());
        return state.canSurvive(context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return canAttach(level, pos, state.getValue(ORIENTATION).getOpposite());
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level,
            BlockPos pos, BlockPos neighborPos) {
        if (direction == state.getValue(ORIENTATION).getOpposite() && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(ORIENTATION, rotation.rotate(state.getValue(ORIENTATION)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return rotate(state, mirror.getRotation(state.getValue(ORIENTATION)));
    }

    /** Patterns, stock and cards are not in a container, so loot tables cannot drop them. */
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!level.isClientSide() && !state.is(newState.getBlock())
                && level.getBlockEntity(pos) instanceof MEAddonBlockEntity addon) {
            var drops = new ArrayList<ItemStack>();
            addon.addAdditionalDrops(drops);
            for (var drop : drops) {
                Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, drop);
            }
            addon.clearLogicContent();
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hit) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        if (!(level.getBlockEntity(pos) instanceof MEAddonBlockEntity addon)) {
            return InteractionResult.PASS;
        }
        if (!addon.isAttachedToMachine()) {
            player.displayClientMessage(OritechText.NotAttached.text(), true);
        } else if (addon.getDock() == null) {
            player.displayClientMessage(OritechText.NoDock.text(), true);
        } else {
            addon.open(player);
        }
        return InteractionResult.CONSUME;
    }
}
