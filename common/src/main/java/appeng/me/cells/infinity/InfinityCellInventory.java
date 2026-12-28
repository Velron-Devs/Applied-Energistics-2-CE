/*
 * Ported from AE2 Additional Solutions (MIT License, Copyright (c) 2026 Velron-Devs).
 */

package appeng.me.cells.infinity;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import appeng.core.AEConfig;

/**
 * Inserting the content of the cell voids it, extracting it never uses anything up, everything else is rejected.
 */
final class InfinityCellInventory implements StorageCell {
    private final ItemStack stack;
    private final AEKey content;

    InfinityCellInventory(ItemStack stack, AEKey content) {
        this.stack = stack;
        this.content = content;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        return content.equals(what) ? amount : 0;
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        return content.equals(what) ? amount : 0;
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        // Other storage may already have saturated the total, do not overflow the long
        out.add(content, Math.min(Integer.MAX_VALUE, Long.MAX_VALUE - Math.max(0, out.get(content))));
    }

    @Override
    public boolean isPreferredStorageFor(AEKey what, IActionSource source) {
        return content.equals(what);
    }

    @Override
    public CellState getStatus() {
        return CellState.NOT_EMPTY;
    }

    @Override
    public double getIdleDrain() {
        return AEConfig.instance().getInfinityCellPowerDrain();
    }

    @Override
    public Component getDescription() {
        return stack.getHoverName();
    }

    @Override
    public void persist() {
    }
}
