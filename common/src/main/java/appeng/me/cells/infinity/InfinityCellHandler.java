/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.me.cells.infinity;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.ItemStack;

import appeng.api.storage.cells.ICellHandler;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.storage.cells.StorageCell;
import appeng.items.storage.infinity.InfinityCellItem;

public final class InfinityCellHandler implements ICellHandler {
    public static final InfinityCellHandler INSTANCE = new InfinityCellHandler();

    private InfinityCellHandler() {
    }

    @Override
    public boolean isCell(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof InfinityCellItem cell && cell.content() != null;
    }

    @Nullable
    @Override
    public StorageCell getCellInventory(ItemStack stack, @Nullable ISaveProvider host) {
        if (!isCell(stack)) {
            return null;
        }
        return new InfinityCellInventory(stack, ((InfinityCellItem) stack.getItem()).content());
    }
}
