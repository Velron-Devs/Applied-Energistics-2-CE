package appeng.integration.modules.occultism.summoner;

import java.util.EnumMap;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import appeng.api.orientation.IOrientationStrategy;
import appeng.api.orientation.OrientationStrategies;
import appeng.block.AEBaseEntityBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class RitualTerminalBlock extends AEBaseEntityBlock<RitualTerminalBlockEntity> {
    /** By the side that its screen looks to. */
    private static final Map<Direction, VoxelShape> SHAPES = new EnumMap<>(Map.of(
            Direction.NORTH, Block.box(2, 2, 13, 14, 14, 16),
            Direction.SOUTH, Block.box(2, 2, 0, 14, 14, 3),
            Direction.WEST, Block.box(13, 2, 2, 16, 14, 14),
            Direction.EAST, Block.box(0, 2, 2, 3, 14, 14),
            Direction.UP, Block.box(2, 0, 2, 14, 3, 14),
            Direction.DOWN, Block.box(2, 13, 2, 14, 16, 14)));

    public RitualTerminalBlock() {
        super(metalProps().noOcclusion());
    }

    @Override
    public IOrientationStrategy getOrientationStrategy() {
        return OrientationStrategies.facing();
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(BlockStateProperties.FACING));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var terminal = getBlockEntity(level, pos);
        if (terminal == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(RitualTerminalMenu.TYPE, player, MenuLocators.forBlockEntity(terminal));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
