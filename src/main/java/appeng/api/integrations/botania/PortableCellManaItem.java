package appeng.api.integrations.botania;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import velrondevs.botania.api.mana.ManaItem;

import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageCells;
import appeng.api.storage.StorageHelper;
import appeng.items.tools.powered.AbstractPortableCell;
import appeng.resourcecells.ResourceType;

/**
 * Lets Botania equipment use and fill the mana in a portable mana cell, at the cost of the cell's power.
 */
final class PortableCellManaItem implements ManaItem {
    private final MEStorage storage;
    private final IEnergySource energy;

    private PortableCellManaItem(MEStorage storage, IEnergySource energy) {
        this.storage = storage;
        this.energy = energy;
    }

    @Nullable
    static ManaItem of(ItemStack stack) {
        if (!(stack.getItem() instanceof AbstractPortableCell item) || stack.getCount() != 1) {
            return null;
        }
        var storage = StorageCells.getCellInventory(stack, null);
        if (storage == null) {
            return null;
        }
        return new PortableCellManaItem(storage, (amount, mode, multiplier) -> {
            var power = multiplier.multiply(amount);
            if (mode == Actionable.SIMULATE) {
                return multiplier.divide(Math.min(power, item.getAECurrentPower(stack)));
            }
            return multiplier.divide(item.extractAEPower(stack, power, Actionable.MODULATE));
        });
    }

    @Override
    public int getMana() {
        return (int) StorageHelper.poweredExtraction(energy, storage, ResourceType.MANA.key(), Integer.MAX_VALUE,
                IActionSource.empty(), Actionable.SIMULATE);
    }

    @Override
    public int getMaxMana() {
        long capacity = (long) getMana() + StorageHelper.poweredInsert(energy, storage, ResourceType.MANA.key(),
                Integer.MAX_VALUE, IActionSource.empty(), Actionable.SIMULATE);
        return (int) Math.min(Integer.MAX_VALUE, capacity);
    }

    @Override
    public void addMana(int mana) {
        if (mana > 0) {
            StorageHelper.poweredInsert(energy, storage, ResourceType.MANA.key(), mana, IActionSource.empty());
        } else if (mana < 0) {
            StorageHelper.poweredExtraction(energy, storage, ResourceType.MANA.key(), -(long) mana,
                    IActionSource.empty());
        }
    }

    @Override
    public boolean canReceiveManaFromPool(BlockEntity pool) {
        return true;
    }

    @Override
    public boolean canReceiveManaFromItem(ItemStack otherStack) {
        return true;
    }

    @Override
    public boolean canExportManaToPool(BlockEntity pool) {
        return true;
    }

    @Override
    public boolean canExportManaToItem(ItemStack otherStack) {
        return true;
    }

    @Override
    public boolean isNoExport() {
        return false;
    }
}
