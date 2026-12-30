package appeng.integration.modules.occultism.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import appeng.block.AEBaseEntityBlock;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;
import appeng.util.InteractionUtil;

public class SpiritMachineBlock extends AEBaseEntityBlock<SpiritMachineBlockEntity> {
    private final SpiritMachineKind kind;

    public SpiritMachineBlock(SpiritMachineKind kind) {
        super(metalProps().noOcclusion().lightLevel(state -> 7));
        this.kind = kind;
    }

    public SpiritMachineKind getKind() {
        return kind;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var machine = getBlockEntity(level, pos);
        if (machine == null) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            if (InteractionUtil.isInAlternateUseMode(player) && machine.getSpirit() != null) {
                machine.releaseSpirit(player);
            } else {
                MenuOpener.open(SpiritMachineMenu.TYPE, player, MenuLocators.forBlockEntity(machine));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
