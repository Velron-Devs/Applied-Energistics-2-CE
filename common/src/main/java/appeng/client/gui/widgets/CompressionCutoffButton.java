package appeng.client.gui.widgets;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.AEItemKey;
import appeng.client.gui.Icon;
import appeng.core.localization.GuiText;
import appeng.items.storage.BulkCellItem;
import appeng.me.cells.bulk.BulkCellInventory;

/**
 * Shows the form that a bulk cell with a compression card shows its content as, and changes it.
 */
public class CompressionCutoffButton extends IconButton {
    @Nullable
    private AEItemKey item;

    public CompressionCutoffButton(Runnable cycle) {
        super(btn -> cycle.run());
        setVisibility(false);
    }

    public void update(ItemStack cell) {
        item = null;
        if (cell.getItem() instanceof BulkCellItem) {
            var inventory = new BulkCellInventory(cell, null);
            if (inventory.isCompressionEnabled()) {
                item = inventory.getCutoffItem();
            }
        }
        setVisibility(item != null);
    }

    @Override
    protected Icon getIcon() {
        return null;
    }

    @Override
    protected Item getItemOverlay() {
        return item == null ? null : item.getItem();
    }

    @Override
    public List<Component> getTooltipMessage() {
        var title = GuiText.BulkCellCutoffButton.text();
        return item == null ? List.of(title) : List.of(title, item.getDisplayName());
    }
}
