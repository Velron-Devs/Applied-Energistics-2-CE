package appeng.integration.modules.occultism.chamber;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.orientation.IOrientationStrategy;
import appeng.api.orientation.OrientationStrategies;
import appeng.block.AEBaseEntityBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class RitualChamberBlock extends AEBaseEntityBlock<RitualChamberBlockEntity> {
    private final ChamberTier tier;

    public RitualChamberBlock(ChamberTier tier) {
        super(metalProps().lightLevel(state -> tier == ChamberTier.EMPTY ? 0 : 7));
        this.tier = tier;
    }

    public ChamberTier getTier() {
        return tier;
    }

    @Override
    public IOrientationStrategy getOrientationStrategy() {
        return OrientationStrategies.horizontalFacing();
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        // It keeps everything as it reaches the next tier
        if (!(newState.getBlock() instanceof RitualChamberBlock)) {
            super.onRemove(state, level, pos, newState, isMoving);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var chamber = getBlockEntity(level, pos);
        if (chamber == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(RitualChamberMenu.TYPE, player, MenuLocators.forBlockEntity(chamber));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
