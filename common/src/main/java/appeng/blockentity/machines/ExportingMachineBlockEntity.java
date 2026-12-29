package appeng.blockentity.machines;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.core.definitions.AEItems;
import appeng.helpers.OutputSides;
import appeng.util.inv.AppEngInternalInventory;

/**
 * A machine with speed cards that can push its products into the containers next to it.
 */
public abstract class ExportingMachineBlockEntity extends MachineBlockEntity {
    private final IUpgradeInventory upgrades;
    private final OutputSides outputSides = new OutputSides(this::onSettingsChanged);
    private boolean autoExport;

    protected ExportingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, BUFFER);
        upgrades = UpgradeInventories.forMachine(state.getBlock(), 4, this::onSettingsChanged);
    }

    protected final void onSettingsChanged() {
        saveChanges();
        wake();
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    protected final int getSpeedCards() {
        return upgrades.getInstalledUpgrades(AEItems.SPEED_CARD);
    }

    public OutputSides getOutputSides() {
        return outputSides;
    }

    public boolean isAutoExport() {
        return autoExport;
    }

    public void setAutoExport(boolean autoExport) {
        this.autoExport = autoExport;
        onSettingsChanged();
    }

    public abstract AppEngInternalInventory getOutput();

    protected final void export() {
        var output = getOutput();
        if (!autoExport || output.isEmpty()) {
            return;
        }
        for (var side : outputSides) {
            var pos = worldPosition.relative(side);
            var target = level.isLoaded(pos) ? InternalInventory.wrapExternal(level, pos, side.getOpposite()) : null;
            if (target == null) {
                continue;
            }
            for (var slot = 0; slot < output.size(); slot++) {
                var stack = output.getStackInSlot(slot);
                if (!stack.isEmpty()) {
                    var rest = target.addItems(stack.copy());
                    if (rest.getCount() != stack.getCount()) {
                        output.setItemDirect(slot, rest);
                    }
                }
            }
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        data.putBoolean("autoExport", autoExport);
        data.putByte("outputSides", (byte) outputSides.getMask());
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        autoExport = data.getBoolean("autoExport");
        if (data.contains("outputSides")) {
            outputSides.setMask(data.getByte("outputSides"));
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        upgrades.forEach(drops::add);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
    }
}
