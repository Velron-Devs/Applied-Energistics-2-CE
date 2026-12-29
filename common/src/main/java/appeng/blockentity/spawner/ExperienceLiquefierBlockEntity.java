/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.blockentity.spawner;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

import appeng.api.config.Actionable;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.ExperienceFluids;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.helpers.externalstorage.GenericStackInv;

/**
 * Turns experience crystals (9 per bucket) and experience crystal blocks (1 per bucket) into experience fluid.
 */
public class ExperienceLiquefierBlockEntity extends SpawnerMachineBlockEntity {
    public static final int INPUT_SLOT = 0;
    public static final int TANK_SLOT = 1;
    /**
     * 1000 stacks, the most that AE2 drops when a block is broken.
     */
    public static final int MAX_CRYSTALS = 64_000;
    public static final int TANK_BUCKETS = 64_000;
    private static final TagKey<Fluid> EXPERIENCE = TagKey.create(Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("c", "experience"));
    private static final long PROCESS_COST = 10_000;
    private static final int BASE_COOLDOWN = 200;
    private static final int CRYSTALS_PER_BUCKET = 9;

    /** The crystals and the tank. Pipes and buses reach it from every side. */
    private final GenericStackInv storage = new Storage();

    private final InternalInventory inputInventory = new InputInventory();

    private int tickCounter;
    private long lastWork;
    /** Picked with the differentiation card. Null means the experience fluid of AE2. */
    @Nullable
    private ResourceLocation targetFluid;

    public ExperienceLiquefierBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, 5);
    }

    private static boolean isInput(@Nullable AEKey key) {
        return key instanceof AEItemKey item && (item.getItem() == SpawnerModule.EXPERIENCE_CRYSTAL.asItem()
                || item.getItem() == SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.asItem());
    }

    public static long getTankCapacity() {
        return (long) TANK_BUCKETS * AEFluidKey.AMOUNT_BUCKET;
    }

    public GenericStackInv getStorage() {
        return storage;
    }

    /**
     * For the menu: the crystals as an item stack, no matter how many there are.
     */
    public InternalInventory getInputInventory() {
        return inputInventory;
    }

    public long getTankAmount() {
        return storage.getAmount(TANK_SLOT);
    }

    public boolean hasDifferentiationCard() {
        return getUpgrades().isInstalled(SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD.get());
    }

    /** The experience fluid of AE2 and every other source fluid in c:experience. */
    private static List<Fluid> getTargetFluids() {
        var own = ExperienceFluids.SOURCE.get();
        var fluids = new ArrayList<Fluid>();
        fluids.add(own);
        for (var holder : BuiltInRegistries.FLUID.getTagOrEmpty(EXPERIENCE)) {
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
        return ExperienceFluids.SOURCE.get();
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

    private int getInterval() {
        // Every speed card quarters the interval
        return Math.max(1, BASE_COOLDOWN >> getUpgrades().getInstalledUpgrades(AEItems.SPEED_CARD) * 2);
    }

    /** 0 = idle, 1 = working, 2 = missing power. */
    public int getStatus() {
        if (storage.getStack(INPUT_SLOT) == null) {
            return 0;
        }
        return hasPower(PROCESS_COST) ? 1 : 2;
    }

    @Override
    protected void serverTick(ServerLevel level, int ticksSinceLastCall) {
        pushFluidOut();
        convert(level, ticksSinceLastCall);
        updateOnlineState();
    }

    private void convert(ServerLevel level, int ticksSinceLastCall) {
        tickCounter = Math.min(BASE_COOLDOWN, tickCounter + ticksSinceLastCall);
        var interval = getInterval();
        var now = level.getGameTime();
        // Tick accelerators cannot make it faster than its interval
        if (tickCounter < interval || lastWork != 0 && now - lastWork < interval) {
            return;
        }
        tickCounter = 0;
        lastWork = now;

        var input = storage.getStack(INPUT_SLOT);
        if (input == null) {
            return;
        }
        var perBucket = ((AEItemKey) input.what()).getItem() == SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.asItem() ? 1
                : CRYSTALS_PER_BUCKET;
        var fluid = AEFluidKey.of(getTargetFluid());
        var tank = storage.getStack(TANK_SLOT);
        if (tank != null && !tank.what().equals(fluid)) {
            // Another fluid was picked, and the tank still has the previous one
            return;
        }

        var room = getTankCapacity() - getTankAmount();
        var buckets = Math.min(input.amount() / perBucket, room / AEFluidKey.AMOUNT_BUCKET);
        if (buckets <= 0 || !consumePower(PROCESS_COST)) {
            return;
        }
        var left = input.amount() - buckets * perBucket;
        storage.setStack(INPUT_SLOT, left <= 0 ? null : new GenericStack(input.what(), left));
        storage.setStack(TANK_SLOT, new GenericStack(fluid, getTankAmount() + buckets * AEFluidKey.AMOUNT_BUCKET));
        pushFluidOut();
    }

    /** What does not fit into the network or the adjacent containers stays in the tank. */
    private void pushFluidOut() {
        var stack = storage.getStack(TANK_SLOT);
        if (stack == null) {
            return;
        }
        var grid = activeGrid();
        var moved = grid != null && isExportToNetwork()
                ? grid.getStorageService().getInventory().insert(stack.what(), stack.amount(), Actionable.MODULATE,
                        source)
                : exportToAdjacent(stack.what(), stack.amount());
        if (moved > 0) {
            storage.extract(TANK_SLOT, stack.what(), moved, Actionable.MODULATE);
        }
    }

    // ===== Persistence =====

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        storage.writeToChildTag(data, "storage", registries);
        if (targetFluid != null) {
            data.putString("targetFluid", targetFluid.toString());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        storage.readFromChildTag(data, "storage", registries);
        targetFluid = data.contains("targetFluid") ? ResourceLocation.tryParse(data.getString("targetFluid")) : null;
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        var input = storage.getStack(INPUT_SLOT);
        if (input != null) {
            input.what().addDrops(input.amount(), drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        storage.clear();
    }

    private class Storage extends GenericStackInv {
        Storage() {
            super(Set.of(AEKeyType.items(), AEKeyType.fluids()), ExperienceLiquefierBlockEntity.this::saveChanges,
                    Mode.STORAGE, 2);
            // Only the machine fills the tank
            setFilter((slot, what) -> slot == INPUT_SLOT && isInput(what));
        }

        @Override
        public long getCapacity(AEKeyType space) {
            return space == AEKeyType.items() ? MAX_CRYSTALS : getTankCapacity();
        }

        @Override
        public long getMaxAmount(AEKey key) {
            return getCapacity(key.getType());
        }
    }

    private class InputInventory implements InternalInventory {
        @Override
        public int size() {
            return 1;
        }

        @Override
        public int getSlotLimit(int slot) {
            return MAX_CRYSTALS;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            var stack = storage.getStack(INPUT_SLOT);
            return stack == null ? ItemStack.EMPTY : ((AEItemKey) stack.what()).toStack((int) stack.amount());
        }

        @Override
        public void setItemDirect(int slot, ItemStack stack) {
            storage.setStack(INPUT_SLOT, GenericStack.fromItemStack(stack));
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return isInput(AEItemKey.of(stack));
        }
    }
}
