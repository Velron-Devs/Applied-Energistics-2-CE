package appeng.resourcecells.compat.soul;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

/** The Soul Broadcast block: see {@link SoulBroadcastBlockEntity}. Right-click opens its Range Card slots. */
public class SoulBroadcastBlock extends AEBaseEntityBlock<SoulBroadcastBlockEntity> {
    public SoulBroadcastBlock() {
        super(metalProps());
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        var be = getBlockEntity(level, pos);
        if (be == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(SoulBroadcastMenu.TYPE, player, MenuLocators.forBlockEntity(be));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!newState.is(this) && getBlockEntity(level, pos) instanceof SoulBroadcastBlockEntity broadcast) {
            broadcast.unlinkAll();
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }
}
