/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.blockentity.machines;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.helpers.machines.FishingLoot;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Rolls the fishing loot table with a rod that does not wear out. It needs no water.
 */
public class FishingMachineBlockEntity extends ExportingMachineBlockEntity {
    public static final int ENERGY_PER_CATCH = 8_000;

    private final AppEngInternalInventory output = new AppEngInternalInventory(this, 27);
    private final AppEngInternalInventory rod = new AppEngInternalInventory(this, 1, 1, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return stack.getItem() instanceof FishingRodItem;
        }
    });
    private final InternalInventory inventory = new CombinedInternalInventory(output, rod);
    private final InternalInventory exposed = new FilteredInternalInventory(output, AEItemFilters.EXTRACT_ONLY);

    private FishingLoot.Mode mode = FishingLoot.Mode.ALL;
    private boolean skipUnstackable;
    private int progress;
    /** Paid for, but did not fit into the output yet. */
    private final List<ItemStack> pending = new ArrayList<>();

    public FishingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public InternalInventory getInternalInventory() {
        return inventory;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return exposed;
    }

    @Override
    public AppEngInternalInventory getOutput() {
        return output;
    }

    public AppEngInternalInventory getRod() {
        return rod;
    }

    public FishingLoot.Mode getMode() {
        return mode;
    }

    public void setMode(FishingLoot.Mode mode) {
        this.mode = mode;
        onSettingsChanged();
    }

    public boolean isSkipUnstackable() {
        return skipUnstackable;
    }

    public void setSkipUnstackable(boolean skipUnstackable) {
        this.skipUnstackable = skipUnstackable;
        onSettingsChanged();
    }

    public int getProgress() {
        return progress;
    }

    public int getDuration() {
        return 200 - 30 * getSpeedCards();
    }

    @Override
    protected boolean serverTick(ServerLevel level) {
        storePending();
        export();

        var catches = 1 + getSpeedCards();
        if (!isOnline() || !pending.isEmpty() || rod.isEmpty()
                || getInternalCurrentPower() < catches * ENERGY_PER_CATCH) {
            if (rod.isEmpty()) {
                progress = 0;
            }
            return false;
        }

        if (++progress >= getDuration()) {
            progress = 0;
            for (var i = 0; i < catches; i++) {
                var caught = FishingLoot.roll(level, worldPosition, rod.getStackInSlot(0), mode, skipUnstackable);
                if (!caught.isEmpty()) {
                    extractAEPower(ENERGY_PER_CATCH, Actionable.MODULATE, PowerMultiplier.ONE);
                    pending.addAll(caught);
                }
            }
            storePending();
        }
        saveChanges();
        return true;
    }

    private void storePending() {
        if (!pending.isEmpty()) {
            pending.replaceAll(output::addItems);
            pending.removeIf(ItemStack::isEmpty);
            saveChanges();
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.putString("mode", mode.name());
        data.putBoolean("skipUnstackable", skipUnstackable);
        data.putInt("progress", progress);
        var list = new ListTag();
        for (var stack : pending) {
            list.add(stack.save(registries));
        }
        data.put("pending", list);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        mode = FishingLoot.Mode.byName(data.getString("mode"));
        skipUnstackable = data.getBoolean("skipUnstackable");
        progress = data.getInt("progress");
        pending.clear();
        for (var tag : data.getList("pending", Tag.TAG_COMPOUND)) {
            ItemStack.parse(registries, tag).ifPresent(pending::add);
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        drops.addAll(pending);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        pending.clear();
    }
}
