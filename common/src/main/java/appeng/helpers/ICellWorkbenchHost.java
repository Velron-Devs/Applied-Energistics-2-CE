package appeng.helpers;

import org.jetbrains.annotations.Nullable;

import appeng.api.inventories.ISegmentedInventory;
import appeng.api.storage.cells.ICellWorkbenchItem;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.util.IConfigurableObject;

/**
 * A place to set up storage cells: the cell workbench or its portable version.
 */
public interface ICellWorkbenchHost
        extends IUpgradeableObject, IConfigurableObject, IConfigInvHost, ISegmentedInventory {
    /**
     * @return Null if there is no cell in it.
     */
    @Nullable
    ICellWorkbenchItem getCell();

    /**
     * Call this after changing the cell.
     */
    void saveChanges();
}
