/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.blockentity.spawner;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.IItemHandler;

import appeng.api.config.Actionable;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.me.helpers.MachineSource;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Turns experience crystals (9 per bucket) and experience crystal blocks (1 per bucket) into experience fluid.
 */
public class ExperienceLiquefierBlockEntity extends SpawnerMachineBlockEntity {
    public static final int CAPACITY = 2_100_000_000;
    private static final long PROCESS_COST = 10_000;
    private static final int BASE_COOLDOWN = 200;
    private static final int CRYSTALS_PER_BUCKET = 9;
    private static final int BUCKET = 1000;

    private final AppEngInternalInventory inputSlot = new AppEngInternalInventory(this, 1, CAPACITY,
            new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return isInput(stack);
                }
            });
    /** Shows the content of the tank in the menu. */
    private final AppEngInternalInventory displayTank = new AppEngInternalInventory(null, 1, Integer.MAX_VALUE);

    private final FluidTank tank = new FluidTank(CAPACITY) {
        @Override
        protected void onContentsChanged() {
            refreshDisplayTank();
            saveChanges();
        }
    };

    /**
     * Pipes see many slots, so that they can push more than one stack at once. All of them lead into the single input
     * slot.
     */
    private final IItemHandler inputHandler = new IItemHandler() {
        @Override
        public int getSlots() {
            return 1000;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return slot == 0 ? inputSlot.getStackInSlot(0) : ItemStack.EMPTY;
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            var current = inputSlot.getStackInSlot(0);
            if (!isInput(stack) || !current.isEmpty() && !ItemStack.isSameItemSameComponents(current, stack)) {
                return stack;
            }
            var inserted = Math.min(stack.getCount(), CAPACITY - current.getCount());
            if (inserted <= 0) {
                return stack;
            }
            var leftover = stack.copy();
            leftover.shrink(inserted);
            if (!simulate) {
                inputSlot.setItemDirect(0, stack.copyWithCount(current.getCount() + inserted));
                saveChanges();
            }
            return leftover;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return slot == 0 ? inputSlot.extractItem(0, amount, simulate) : ItemStack.EMPTY;
        }

        @Override
        public int getSlotLimit(int slot) {
            return slot == 0 ? CAPACITY : 64;
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return isInput(stack);
        }
    };

    private int tickCounter;
    private long lastWorkNanos;
    /** Picked with the differentiation card. Null means the experience fluid of AE2. */
    @Nullable
    private ResourceLocation targetFluid;

    public ExperienceLiquefierBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, 5);
    }

    private static boolean isInput(ItemStack stack) {
        return stack.is(SpawnerModule.EXPERIENCE_CRYSTAL.get())
                || stack.is(SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.get());
    }

    public InternalInventory getInputSlot() {
        return inputSlot;
    }

    public InternalInventory getDisplayTank() {
        return displayTank;
    }

    @Override
    public IItemHandler getExposedItemHandler(@Nullable Direction side) {
        return inputHandler;
    }

    public IFluidHandler getFluidHandler() {
        return tank;
    }

    public int getTankAmount() {
        return tank.getFluidAmount();
    }

    public boolean hasDifferentiationCard() {
        return getUpgrades().isInstalled(SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD.get());
    }

    /** The experience fluid of AE2 and every other source fluid in c:experience. */
    private static List<Fluid> getTargetFluids() {
        var own = SpawnerModule.EXPERIENCE.get();
        var fluids = new ArrayList<Fluid>();
        fluids.add(own);
        for (var holder : BuiltInRegistries.FLUID.getTagOrEmpty(Tags.Fluids.EXPERIENCE)) {
            var fluid = holder.value();
            if (fluid != own && fluid.isSource(fluid.defaultFluidState())) {
                fluids.add(fluid);
            }
        }
        return fluids;
    }

    public Fluid getTargetFluid() {
        if (targetFluid != null && hasDifferentiationCard()) {
            var fluid = BuiltInRegistries.FLUID.get(targetFluid);
            if (getTargetFluids().contains(fluid)) {
                return fluid;
            }
        }
        return SpawnerModule.EXPERIENCE.get();
    }

    public void cycleTargetFluid() {
        if (!hasDifferentiationCard()) {
            return;
        }
        var fluids = getTargetFluids();
        var next = fluids.get((fluids.indexOf(getTargetFluid()) + 1) % fluids.size());
        targetFluid = BuiltInRegistries.FLUID.getKey(next);
        saveChanges();
    }

    private void refreshDisplayTank() {
        var fluid = tank.getFluid();
        displayTank.setItemDirect(0, fluid.isEmpty() ? ItemStack.EMPTY
                : GenericStack.wrapInItemStack(AEFluidKey.of(fluid.getFluid()), fluid.getAmount()));
    }

    private int getInterval() {
        // Every speed card quarters the interval
        return Math.max(1, BASE_COOLDOWN >> getUpgrades().getInstalledUpgrades(AEItems.SPEED_CARD) * 2);
    }

    /** 0 = idle, 1 = working, 2 = missing power. */
    public int getStatus() {
        if (inputSlot.getStackInSlot(0).isEmpty()) {
            return 0;
        }
        return hasPower(PROCESS_COST) ? 1 : 2;
    }

    @Override
    protected void serverTick(ServerLevel level, int ticksSinceLastCall) {
        pushFluidOut();
        convert(ticksSinceLastCall);
        updateOnlineState();
    }

    private void convert(int ticksSinceLastCall) {
        tickCounter += ticksSinceLastCall;
        var interval = getInterval();
        if (tickCounter < interval) {
            return;
        }
        tickCounter = 0;

        // Tick accelerators cannot make it faster than its interval in real time
        var now = System.nanoTime();
        if (lastWorkNanos != 0 && now - lastWorkNanos < interval * 50_000_000L * 95 / 100) {
            return;
        }
        lastWorkNanos = now;

        var stack = inputSlot.getStackInSlot(0);
        if (!isInput(stack)) {
            return;
        }
        var perBucket = stack.is(SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.get()) ? 1 : CRYSTALS_PER_BUCKET;
        long buckets = stack.getCount() / perBucket;
        if (buckets <= 0) {
            return;
        }

        var grid = activeGrid();
        var fluid = getTargetFluid();
        if (grid != null && isExportToNetwork()) {
            var storage = grid.getStorageService().getInventory();
            var source = new MachineSource(this);
            var key = AEFluidKey.of(fluid);
            buckets = storage.insert(key, buckets * BUCKET, Actionable.SIMULATE, source) / BUCKET;
            if (buckets <= 0 || !consumePower(PROCESS_COST)) {
                return;
            }
            buckets = storage.insert(key, buckets * BUCKET, Actionable.MODULATE, source) / BUCKET;
        } else {
            var filled = tank.fill(new FluidStack(fluid, (int) Math.min(buckets * BUCKET, CAPACITY)),
                    FluidAction.SIMULATE);
            buckets = filled / BUCKET;
            if (buckets <= 0 || !consumePower(PROCESS_COST)) {
                return;
            }
            tank.fill(new FluidStack(fluid, (int) (buckets * BUCKET)), FluidAction.EXECUTE);
        }

        // Not extractItem, which stops at the max stack size
        var remaining = stack.getCount() - (int) (buckets * perBucket);
        inputSlot.setItemDirect(0, remaining <= 0 ? ItemStack.EMPTY : stack.copyWithCount(remaining));
        saveChanges();
    }

    private void pushFluidOut() {
        var fluid = tank.getFluid();
        if (fluid.isEmpty()) {
            return;
        }
        var grid = activeGrid();
        if (grid != null && isExportToNetwork()) {
            var inserted = grid.getStorageService().getInventory().insert(AEFluidKey.of(fluid.getFluid()),
                    fluid.getAmount(), Actionable.MODULATE, new MachineSource(this));
            if (inserted > 0) {
                tank.drain((int) inserted, FluidAction.EXECUTE);
            }
            return;
        }
        for (var side : getOutputSides()) {
            var handler = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(side),
                    side.getOpposite());
            if (handler != null && !tank.getFluid().isEmpty()) {
                var filled = handler.fill(tank.getFluid().copy(), FluidAction.EXECUTE);
                if (filled > 0) {
                    tank.drain(filled, FluidAction.EXECUTE);
                }
            }
        }
    }

    // ===== Persistence =====

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        // Item stacks can only be saved with up to 99 items, the count is stored next to it
        var stack = inputSlot.getStackInSlot(0);
        if (!stack.isEmpty()) {
            data.put("inputStack", stack.copyWithCount(1).save(registries));
            data.putInt("inputCount", stack.getCount());
        }
        tank.writeToNBT(registries, data);
        if (targetFluid != null) {
            data.putString("targetFluid", targetFluid.toString());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        var stack = ItemStack.parseOptional(registries, data.getCompound("inputStack"));
        if (!stack.isEmpty()) {
            stack.setCount(data.getInt("inputCount"));
        }
        inputSlot.setItemDirect(0, stack);
        tank.readFromNBT(registries, data);
        refreshDisplayTank();
        targetFluid = data.contains("targetFluid") ? ResourceLocation.tryParse(data.getString("targetFluid")) : null;
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        var stack = inputSlot.getStackInSlot(0);
        for (var left = stack.getCount(); left > 0; left -= stack.getMaxStackSize()) {
            drops.add(stack.copyWithCount(Math.min(left, stack.getMaxStackSize())));
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        inputSlot.setItemDirect(0, ItemStack.EMPTY);
    }
}
