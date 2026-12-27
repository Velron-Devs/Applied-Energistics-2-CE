package appeng.me.cells.bulk;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.nbt.CompoundTag;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.implementations.blockentities.IChestOrDrive;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridService;
import appeng.api.networking.IGridServiceProvider;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.crafting.ICraftingService;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.KeyCounter;
import appeng.parts.crafting.DecompressionModulePart;

/**
 * Lets autocrafting use every form of the items in bulk cells, as long as the network has a decompression module.
 */
public class DecompressionService implements IGridService, IGridServiceProvider, ICraftingProvider {
    private static final String TAG_PRIORITY = "decompressionPriority";

    private final IGrid grid;
    private final List<IChestOrDrive> cellHosts = new ArrayList<>();
    private int modules;
    private List<IPatternDetails> patterns = List.of();

    private final KeyCounter pendingOutputs = new KeyCounter();
    private int priority;
    private boolean prioritySet;

    public DecompressionService(IGrid grid, ICraftingService craftingService) {
        this.grid = grid;
        craftingService.addGlobalCraftingProvider(this);
    }

    @Override
    public void addNode(IGridNode node, @Nullable CompoundTag savedData) {
        if (node.getOwner() instanceof IChestOrDrive cellHost) {
            cellHosts.add(cellHost);
        } else if (node.getOwner() instanceof DecompressionModulePart) {
            modules++;
            if (!prioritySet && savedData != null && savedData.contains(TAG_PRIORITY)) {
                priority = savedData.getInt(TAG_PRIORITY);
                prioritySet = true;
            }
        }
    }

    @Override
    public void removeNode(IGridNode node) {
        if (node.getOwner() instanceof IChestOrDrive cellHost) {
            cellHosts.remove(cellHost);
        } else if (node.getOwner() instanceof DecompressionModulePart) {
            modules--;
        }
    }

    @Override
    public void saveNodeData(IGridNode node, CompoundTag savedData) {
        if (prioritySet && node.getOwner() instanceof DecompressionModulePart) {
            savedData.putInt(TAG_PRIORITY, priority);
        }
    }

    @Override
    public void onServerEndTick() {
        insertOutputs();

        var newPatterns = findPatterns();
        if (!newPatterns.equals(patterns)) {
            patterns = newPatterns;
            grid.getCraftingService().refreshGlobalCraftingProvider(this);
        }
    }

    private void insertOutputs() {
        if (pendingOutputs.isEmpty()) {
            return;
        }
        var storage = grid.getStorageService().getInventory();
        for (var output : pendingOutputs) {
            var inserted = storage.insert(output.getKey(), output.getLongValue(), Actionable.MODULATE,
                    IActionSource.empty());
            output.setValue(output.getLongValue() - inserted);
        }
        pendingOutputs.removeZeros();
    }

    private List<IPatternDetails> findPatterns() {
        if (modules <= 0) {
            return List.of();
        }
        var result = new LinkedHashSet<IPatternDetails>();
        for (var cellHost : cellHosts) {
            for (int i = 0; i < cellHost.getCellCount(); i++) {
                if (cellHost.getOriginalCellInventory(i) instanceof BulkCellInventory bulkCell) {
                    result.addAll(bulkCell.getPatterns());
                }
            }
        }
        return List.copyOf(result);
    }

    @Override
    public List<IPatternDetails> getAvailablePatterns() {
        return patterns;
    }

    @Override
    public int getPatternPriority() {
        return priority;
    }

    public void setPatternPriority(int priority) {
        this.priority = priority;
        this.prioritySet = true;
        grid.getCraftingService().refreshGlobalCraftingProvider(this);
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
        if (!(details instanceof DecompressionPattern)) {
            return false;
        }
        var output = details.getPrimaryOutput();
        pendingOutputs.add(output.what(), output.amount());
        for (var inputs : inputHolder) {
            inputs.clear();
        }
        return true;
    }

    @Override
    public boolean isBusy() {
        return false;
    }
}
