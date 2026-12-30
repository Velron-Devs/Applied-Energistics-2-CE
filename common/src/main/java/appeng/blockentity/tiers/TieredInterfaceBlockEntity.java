package appeng.blockentity.tiers;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.block.tiers.TieredInterfaceBlock;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.helpers.InterfaceLogic;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.InterfaceMenu;
import appeng.menu.locator.MenuHostLocator;

/**
 * An interface with several pages of slots.
 */
public class TieredInterfaceBlockEntity extends InterfaceBlockEntity {
    public TieredInterfaceBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected InterfaceLogic createLogic() {
        var block = (TieredInterfaceBlock) getBlockState().getBlock();
        return new InterfaceLogic(getMainNode(), this, block.asItem(), block.tier().interfaceSlots());
    }

    @Override
    public void openMenu(Player player, MenuHostLocator locator) {
        MenuOpener.open(InterfaceMenu.TIERED_TYPE, player, locator);
    }

    @Override
    public void returnToMainMenu(Player player, ISubMenu subMenu) {
        MenuOpener.returnTo(InterfaceMenu.TIERED_TYPE, player, subMenu.getLocator());
    }
}
