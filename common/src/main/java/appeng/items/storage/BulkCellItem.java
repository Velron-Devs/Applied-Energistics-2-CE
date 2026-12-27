package appeng.items.storage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import appeng.api.config.FuzzyMode;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.cells.ICellHandler;
import appeng.api.storage.cells.ICellWorkbenchItem;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.items.AEBaseItem;
import appeng.items.contents.CellConfig;
import appeng.me.cells.bulk.BulkCellInventory;
import appeng.util.ConfigInventory;

/**
 * @see BulkCellInventory
 */
public class BulkCellItem extends AEBaseItem implements ICellWorkbenchItem {
    public static final ICellHandler HANDLER = new Handler();

    public BulkCellItem(Properties properties) {
        super(properties);
    }

    @Override
    public ConfigInventory getConfigInventory(ItemStack is) {
        return CellConfig.create(Set.of(AEKeyType.items()), is, 1);
    }

    @Override
    public IUpgradeInventory getUpgrades(ItemStack is) {
        return UpgradeInventories.forItem(is, 1);
    }

    @Override
    public FuzzyMode getFuzzyMode(ItemStack is) {
        return FuzzyMode.IGNORE_ALL;
    }

    @Override
    public void setFuzzyMode(ItemStack is, FuzzyMode fzMode) {
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        var cell = new BulkCellInventory(stack, null);
        var stored = cell.getStoredItem();
        var filter = cell.getFilterItem();

        if (stored != null) {
            lines.add(Tooltips.of(GuiText.BulkCellAmount.text(Tooltips.ofNumber(cell.getStoredAmount()),
                    stored.getDisplayName())));
            if (cell.isFilterMismatched()) {
                lines.add(GuiText.BulkCellMismatch.text().withStyle(ChatFormatting.RED));
            }
        } else if (filter != null) {
            lines.add(Tooltips.of(GuiText.BulkCellPartition.text(filter.getDisplayName())));
        } else {
            lines.add(Tooltips.of(GuiText.BulkCellNotPartitioned.text()));
        }

        if (cell.isCompressionEnabled()) {
            var remaining = stored != null ? cell.getRemainingUnits() : 0;
            if (remaining > 0) {
                lines.add(Tooltips.of(GuiText.BulkCellRemaining.text(Tooltips.ofNumber(remaining),
                        cell.getChain().getItem(0).getDisplayName())));
            }
            if (cell.isCutoffLowered()) {
                lines.add(Tooltips.of(GuiText.BulkCellCutoff.text(cell.getCutoffItem().getDisplayName())));
            }
        }
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        var cell = new BulkCellInventory(stack, null);
        var upgrades = new ArrayList<ItemStack>();
        var content = new ArrayList<GenericStack>();
        if (AEConfig.instance().isTooltipShowCellUpgrades() && cell.isCompressionEnabled()) {
            upgrades.add(AEItems.COMPRESSION_CARD.stack());
        }
        if (AEConfig.instance().isTooltipShowCellContent()) {
            if (cell.getStoredItem() != null) {
                content.add(new GenericStack(cell.getStoredItem(), cell.getStoredAmount()));
            } else if (cell.getFilterItem() != null) {
                content.add(new GenericStack(cell.getFilterItem(), 0));
            }
        }
        return Optional.of(new StorageCellTooltipComponent(upgrades, content, false, true));
    }

    private static final class Handler implements ICellHandler {
        @Override
        public boolean isCell(ItemStack is) {
            return is.getItem() instanceof BulkCellItem;
        }

        @Nullable
        @Override
        public BulkCellInventory getCellInventory(ItemStack is, @Nullable ISaveProvider host) {
            return isCell(is) ? new BulkCellInventory(is, host) : null;
        }
    }
}
