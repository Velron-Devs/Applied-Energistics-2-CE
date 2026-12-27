package appeng.items.contents;

import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.ItemLike;

import appeng.api.config.CopyMode;
import appeng.api.config.Settings;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.InternalInventory;
import appeng.api.storage.cells.ICellWorkbenchItem;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.IConfigManager;
import appeng.blockentity.misc.CellWorkbenchBlockEntity;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.util.ConfigInventory;
import appeng.util.ConfigManager;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * The cell in a portable cell workbench, and the partition, which are both stored on the item. Works like
 * {@link CellWorkbenchBlockEntity}. Based on MEGA Cells (LGPL-3.0).
 */
public class PortableCellWorkbenchInventory extends AppEngInternalInventory implements InternalInventoryHost {
    private final ItemStack stack;
    private final GenericStackInv config = new GenericStackInv(this::onConfigChanged,
            GenericStackInv.Mode.CONFIG_TYPES, 63);
    private final ConfigManager settings = new ConfigManager(this::save);
    /**
     * Set while something is being copied, which would cause further changes otherwise.
     */
    private boolean locked = true;

    public PortableCellWorkbenchInventory(ItemStack stack) {
        super(null, 1, 1, new CellFilter());
        this.stack = stack;
        settings.registerSetting(Settings.COPY_MODE, CopyMode.CLEAR_ON_REMOVE);

        fromItemContainerContents(stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
        config.readFromList(stack.getOrDefault(AEComponents.EXPORTED_CONFIG_INV, List.of()));
        settings.importSettings(stack.getOrDefault(AEComponents.EXPORTED_SETTINGS, Map.of()));
        setHost(this);
        setEnableClientEvents(true);
        locked = false;
    }

    @Nullable
    ICellWorkbenchItem getCell() {
        return getStackInSlot(0).getItem() instanceof ICellWorkbenchItem cell ? cell : null;
    }

    GenericStackInv getConfig() {
        return config;
    }

    IConfigManager getConfigManager() {
        return settings;
    }

    IUpgradeInventory getCellUpgrades() {
        var cell = getCell();
        return cell == null ? UpgradeInventories.empty() : new CellUpgrades(cell.getUpgrades(getStackInSlot(0)));
    }

    @Nullable
    private ConfigInventory getCellConfig() {
        var cell = getCell();
        return cell == null ? null : cell.getConfigInventory(getStackInSlot(0));
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        if (locked) {
            return;
        }
        locked = true;
        try {
            var cellConfig = getCellConfig();
            if (cellConfig != null) {
                if (cellConfig.isEmpty()) {
                    // The cell may change what it is given, such as a tank into the fluid in it
                    CellWorkbenchBlockEntity.copy(config, cellConfig);
                }
                CellWorkbenchBlockEntity.copy(cellConfig, config);
            } else if (settings.getSetting(Settings.COPY_MODE) == CopyMode.CLEAR_ON_REMOVE) {
                config.clear();
            }
        } finally {
            locked = false;
        }
        save();
    }

    private void onConfigChanged() {
        if (locked) {
            return;
        }
        locked = true;
        try {
            var cellConfig = getCellConfig();
            if (cellConfig != null) {
                CellWorkbenchBlockEntity.copy(config, cellConfig);
                CellWorkbenchBlockEntity.copy(cellConfig, config);
            }
        } finally {
            locked = false;
        }
        save();
    }

    @Override
    public void saveChangedInventory(AppEngInternalInventory inv) {
        save();
    }

    void save() {
        if (locked) {
            return;
        }
        stack.set(DataComponents.CONTAINER, toItemContainerContents());
        stack.set(AEComponents.EXPORTED_CONFIG_INV, config.toList());
        stack.set(AEComponents.EXPORTED_SETTINGS, settings.exportSettings());
    }

    @Override
    public boolean isClientSide() {
        return false;
    }

    /**
     * Saves the cell on the workbench again when its upgrades change.
     */
    private class CellUpgrades extends AppEngInternalInventory implements IUpgradeInventory {
        private final IUpgradeInventory upgrades;

        private CellUpgrades(IUpgradeInventory upgrades) {
            super(null, upgrades.size(), 1);
            this.upgrades = upgrades;
        }

        @Override
        public ItemLike getUpgradableItem() {
            return upgrades.getUpgradableItem();
        }

        @Override
        public int getInstalledUpgrades(ItemLike u) {
            return upgrades.getInstalledUpgrades(u);
        }

        @Override
        public int getMaxInstalled(ItemLike u) {
            return upgrades.getMaxInstalled(u);
        }

        @Override
        public void readFromNBT(CompoundTag data, String subtag, HolderLookup.Provider registries) {
            upgrades.readFromNBT(data, subtag, registries);
        }

        @Override
        public void writeToNBT(CompoundTag data, String subtag, HolderLookup.Provider registries) {
            upgrades.writeToNBT(data, subtag, registries);
        }

        @Override
        public int size() {
            return upgrades.size();
        }

        @Override
        public ItemStack getStackInSlot(int slotIndex) {
            return upgrades.getStackInSlot(slotIndex);
        }

        @Override
        public void setItemDirect(int slot, ItemStack stack) {
            upgrades.setItemDirect(slot, stack);
            save();
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            var extracted = upgrades.extractItem(slot, amount, simulate);
            if (!simulate && !extracted.isEmpty()) {
                save();
            }
            return extracted;
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return upgrades.isItemValid(slot, stack);
        }
    }

    private static class CellFilter implements IAEItemFilter {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return stack.getItem() instanceof ICellWorkbenchItem;
        }
    }
}
