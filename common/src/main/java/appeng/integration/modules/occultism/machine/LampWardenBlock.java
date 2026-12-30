package appeng.integration.modules.occultism.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.integration.modules.occultism.ascension.AscendableBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;

public class LampWardenBlock extends AscendableBlock<LampWardenBlockEntity> {
    public LampWardenBlock() {
        super(metalProps());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var warden = getBlockEntity(level, pos);
        if (warden == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            MenuOpener.open(LampWardenMenu.TYPE, player, MenuLocators.forBlockEntity(warden));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
