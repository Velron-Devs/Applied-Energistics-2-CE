package appeng.resourcecells.compat;

import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import velrondevs.botania.api.mana.ManaItem;

import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageCells;
import appeng.api.storage.StorageHelper;
import appeng.items.tools.powered.PortableCellItem;
import appeng.resourcecells.ResourceType;

/**
 * Makes a portable mana cell work like a mana tablet, as long as it has power.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
record ManaCellItem(MEStorage storage, IEnergySource energy) implements ManaItem {
    @Nullable
    static ManaItem of(ItemStack stack) {
        var storage = StorageCells.getCellInventory(stack, null);
        if (storage == null || !(stack.getItem() instanceof PortableCellItem cell)) {
            return null;
        }
        return new ManaCellItem(storage, (amount, mode, multiplier) -> {
            var power = multiplier.multiply(amount);
            return multiplier.divide(mode == Actionable.SIMULATE
                    ? Math.min(power, cell.getAECurrentPower(stack))
                    : cell.extractAEPower(stack, power, Actionable.MODULATE));
        });
    }

    private static AEKey key() {
        return ResourceType.MANA.key();
    }

    @Override
    public int getMana() {
        return (int) StorageHelper.poweredExtraction(energy, storage, key(), Integer.MAX_VALUE, IActionSource.empty(),
                Actionable.SIMULATE);
    }

    @Override
    public int getMaxMana() {
        return Ints.saturatedCast(getMana() + StorageHelper.poweredInsert(energy, storage, key(), Integer.MAX_VALUE,
                IActionSource.empty(), Actionable.SIMULATE));
    }

    @Override
    public void addMana(int mana) {
        if (mana > 0) {
            StorageHelper.poweredInsert(energy, storage, key(), mana, IActionSource.empty(), Actionable.MODULATE);
        } else if (mana < 0) {
            StorageHelper.poweredExtraction(energy, storage, key(), -mana, IActionSource.empty(), Actionable.MODULATE);
        }
    }

    @Override
    public boolean canReceiveManaFromPool(BlockEntity pool) {
        return true;
    }

    @Override
    public boolean canReceiveManaFromItem(ItemStack stack) {
        return true;
    }

    @Override
    public boolean canExportManaToPool(BlockEntity pool) {
        return true;
    }

    @Override
    public boolean canExportManaToItem(ItemStack stack) {
        return true;
    }

    @Override
    public boolean isNoExport() {
        return false;
    }
}
