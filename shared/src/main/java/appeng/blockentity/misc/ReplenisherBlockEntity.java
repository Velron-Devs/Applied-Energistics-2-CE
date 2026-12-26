package appeng.blockentity.misc;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.ids.AEComponents;
import appeng.core.definitions.AEBlocks;
import appeng.helpers.InterfaceLogic;
import appeng.helpers.ReplenisherLogic;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.ReplenisherMenu;
import appeng.menu.locator.MenuHostLocator;
import appeng.util.SettingsFrom;

public class ReplenisherBlockEntity extends InterfaceBlockEntity {

    /**
     * Game time at which the contents were last handed out with a dropped block item.
     */
    private long contentsDroppedAt = -1;

    public ReplenisherBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected InterfaceLogic createLogic() {
        return new ReplenisherLogic(getMainNode(), this, getItemFromBlockEntity().asItem());
    }

    @Override
    public ReplenisherLogic getInterfaceLogic() {
        return (ReplenisherLogic) super.getInterfaceLogic();
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);

        if (mode == SettingsFrom.DISMANTLE_ITEM) {
            var contents = getInterfaceLogic().getStoredContents();
            if (!contents.isEmpty()) {
                builder.set(AEComponents.REPLENISHER_CONTENTS, contents);
            }
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
        super.importSettings(mode, input, player);

        if (mode == SettingsFrom.DISMANTLE_ITEM) {
            var contents = input.get(AEComponents.REPLENISHER_CONTENTS);
            if (contents != null) {
                getInterfaceLogic().restoreContents(contents);
            }
        }
    }

    @Override
    protected void applyImplicitComponents(DataComponentInput componentInput) {
        super.applyImplicitComponents(componentInput);
        // The contents are restored by importSettings. Reading them here marks the component as consumed, so that it
        // isn't additionally retained in the block entity data.
        componentInput.get(AEComponents.REPLENISHER_CONTENTS);
    }

    /**
     * Remembers that the contents are part of an item that is being dropped, so that removing the block in the same
     * tick doesn't drop them a second time.
     */
    public void markContentsDropped() {
        if (level != null) {
            contentsDroppedAt = level.getGameTime();
        }
    }

    public boolean wereContentsDropped() {
        return level != null && contentsDroppedAt == level.getGameTime();
    }

    @Override
    public ItemStack getMainMenuIcon() {
        return AEBlocks.REPLENISHER.stack();
    }

    @Override
    public void openMenu(Player player, MenuHostLocator locator) {
        MenuOpener.open(ReplenisherMenu.TYPE, player, locator);
    }

    @Override
    public void returnToMainMenu(Player player, ISubMenu subMenu) {
        MenuOpener.returnTo(ReplenisherMenu.TYPE, player, subMenu.getLocator());
    }
}
