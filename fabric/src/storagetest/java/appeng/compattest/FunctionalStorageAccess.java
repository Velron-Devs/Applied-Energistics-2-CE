package appeng.compattest;

import com.koudesuk.functionalstorage.block.tile.CompactingDrawerTile;
import com.koudesuk.functionalstorage.block.tile.StorageControllerTile;
import com.koudesuk.functionalstorage.item.LinkingToolItem;
import com.koudesuk.functionalstorage.util.CompactingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * What players do by hand with the blocks of Functional Storage.
 */
final class FunctionalStorageAccess {
    static final String DRAWER = "functionalstorage:oak_drawer_1";

    private FunctionalStorageAccess() {
    }

    /** Chooses what a compacting drawer is for. */
    static void setup(BlockEntity drawer, ItemStack item) {
        var util = new CompactingUtil(drawer.getLevel(), 3);
        util.setup(item);
        ((CompactingDrawerTile) drawer).handler.setup(util);
    }

    static void link(BlockEntity controller, BlockPos drawer) {
        ((StorageControllerTile) controller).addConnectedDrawers(LinkingToolItem.ActionMode.ADD, drawer);
    }
}
