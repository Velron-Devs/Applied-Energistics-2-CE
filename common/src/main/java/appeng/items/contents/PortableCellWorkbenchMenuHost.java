package appeng.items.contents;

import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import appeng.api.implementations.menuobjects.ItemMenuHost;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.storage.cells.ICellWorkbenchItem;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.util.IConfigManager;
import appeng.helpers.ICellWorkbenchHost;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.items.tools.PortableCellWorkbenchItem;
import appeng.menu.locator.ItemMenuHostLocator;

public class PortableCellWorkbenchMenuHost extends ItemMenuHost<PortableCellWorkbenchItem>
        implements ICellWorkbenchHost {
    private final Supplier<PortableCellWorkbenchInventory> inventory = new StackDependentSupplier<>(
            this::getItemStack, PortableCellWorkbenchInventory::new);

    public PortableCellWorkbenchMenuHost(PortableCellWorkbenchItem item, Player player, ItemMenuHostLocator locator) {
        super(item, player, locator);
    }

    @Nullable
    @Override
    public ICellWorkbenchItem getCell() {
        return inventory.get().getCell();
    }

    @Override
    public IConfigManager getConfigManager() {
        return inventory.get().getConfigManager();
    }

    @Override
    public GenericStackInv getConfig() {
        return inventory.get().getConfig();
    }

    /**
     * @return The upgrades of the cell, since the workbench itself has none.
     */
    @Override
    public IUpgradeInventory getUpgrades() {
        return inventory.get().getCellUpgrades();
    }

    @Override
    public void saveChanges() {
        inventory.get().save();
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(ISegmentedInventory.CELLS) ? inventory.get() : null;
    }
}
