package appeng.resourcecells.compat;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.ICellHandler;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.storage.cells.StorageCell;
import appeng.items.AEBaseItem;
import appeng.resourcecells.ResourceType;

/**
 * Has any amount of mana, and voids what is put in, like the normal creative cell.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593).
 */
public class CreativeManaCellItem extends AEBaseItem {
    static final ICellHandler HANDLER = new ICellHandler() {
        @Override
        public boolean isCell(ItemStack stack) {
            return stack.getItem() instanceof CreativeManaCellItem;
        }

        @Nullable
        @Override
        public StorageCell getCellInventory(ItemStack stack, @Nullable ISaveProvider host) {
            return isCell(stack) ? new Inventory(stack) : null;
        }
    };

    public CreativeManaCellItem(Properties properties) {
        super(properties.stacksTo(1).rarity(Rarity.EPIC));
    }

    private record Inventory(ItemStack stack) implements StorageCell {
        @Override
        public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
            return what.equals(ResourceType.MANA.key()) ? amount : 0;
        }

        @Override
        public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
            return what.equals(ResourceType.MANA.key()) ? amount : 0;
        }

        @Override
        public void getAvailableStacks(KeyCounter out) {
            // No other cell can hold more. Totals stop at this value instead of overflowing.
            out.add(ResourceType.MANA.key(), Long.MAX_VALUE);
        }

        @Override
        public CellState getStatus() {
            return CellState.TYPES_FULL;
        }

        @Override
        public double getIdleDrain() {
            return 0;
        }

        @Override
        public void persist() {
        }

        @Override
        public Component getDescription() {
            return stack.getHoverName();
        }
    }
}
