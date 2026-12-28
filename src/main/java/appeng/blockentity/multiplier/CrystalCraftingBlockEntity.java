/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.blockentity.multiplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;

import appeng.api.inventories.InternalInventory;
import appeng.block.multiplier.MachineState;
import appeng.blockentity.AEBaseInvBlockEntity;
import appeng.blockentity.ServerTickingBlockEntity;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Crafts the vanilla crafting recipe of its 3x3 grid without power, taking one item from every used cell. The recipe can
 * be locked, and missing ingredients can be pulled from adjacent inventories.
 */
public class CrystalCraftingBlockEntity extends AEBaseInvBlockEntity
        implements ServerTickingBlockEntity, MachineState {
    public static final int GRID_SIZE = 9;
    private static final int CRAFT_TICKS = 5;
    private static final int INPUT_TICKS = 10;

    private final AppEngInternalInventory grid = new AppEngInternalInventory(this, GRID_SIZE, 64);
    private final AppEngInternalInventory output = new AppEngInternalInventory(this, 1);
    /** What each cell held when the recipe was locked. */
    private final AppEngInternalInventory template = new AppEngInternalInventory(null, GRID_SIZE, 1);
    private final InternalInventory internal = new CombinedInternalInventory(grid, output);
    private final InternalInventory exposed = new CombinedInternalInventory(
            new FilteredInternalInventory(grid, new IAEItemFilter() {
                @Override
                public boolean allowExtract(InternalInventory inv, int slot, int amount) {
                    return false;
                }

                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    var wanted = template.getStackInSlot(slot);
                    return !locked || lockedRecipe == null || ItemStack.isSameItem(wanted, stack);
                }
            }),
            new FilteredInternalInventory(output, new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return false;
                }
            }));

    private boolean locked;
    @Nullable
    private ResourceLocation lockedRecipe;
    private boolean autoInput = true;
    private int slotLimit = 64;
    private boolean working;
    private int craftTimer;
    private int inputTimer;

    private boolean dirty = true;
    private RecipeManager cachedManager;
    @Nullable
    private CraftingRecipe cachedRecipe;
    private ItemStack cachedResult = ItemStack.EMPTY;

    public CrystalCraftingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public AppEngInternalInventory grid() {
        return grid;
    }

    public AppEngInternalInventory output() {
        return output;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return internal;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return exposed;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        if (inv == grid) {
            dirty = true;
        }
        saveChanges();
    }

    @Override
    public boolean isWorking() {
        return working;
    }

    public boolean isLocked() {
        return locked;
    }

    public void toggleLocked() {
        locked = !locked;
        lockedRecipe = null;
        template.clear();
        dirty = true;
        saveChanges();
    }

    public boolean isAutoInput() {
        return autoInput;
    }

    public void toggleAutoInput() {
        autoInput = !autoInput;
        saveChanges();
    }

    public int slotLimit() {
        return slotLimit;
    }

    /** 64, 1, 4, 16 and again. Items over the new limit are dropped. */
    public void cycleSlotLimit() {
        setSlotLimit(slotLimit >= 64 ? 1 : slotLimit * 4);
        for (int slot = 0; slot < grid.size(); slot++) {
            var stack = grid.getStackInSlot(slot);
            if (stack.getCount() > slotLimit) {
                drop(stack.split(stack.getCount() - slotLimit));
                grid.setItemDirect(slot, stack);
            }
        }
        dirty = true;
        saveChanges();
    }

    private void setSlotLimit(int limit) {
        slotLimit = limit;
        for (int slot = 0; slot < grid.size(); slot++) {
            grid.setMaxStackSize(slot, limit);
        }
    }

    private void drop(ItemStack stack) {
        if (!stack.isEmpty() && level != null) {
            Containers.dropItemStack(level, worldPosition.getX() + 0.5, worldPosition.getY() + 1,
                    worldPosition.getZ() + 0.5, stack);
        }
    }

    @Override
    public void serverTick() {
        if (level == null) {
            return;
        }
        if (autoInput && ++inputTimer >= INPUT_TICKS) {
            inputTimer = 0;
            pullInputs();
        }
        exportOutput();

        if (dirty || cachedManager != level.getRecipeManager()) {
            refreshRecipe();
        }
        boolean canCraft = cachedRecipe != null && output.insertItem(0, cachedResult.copy(), true).isEmpty();
        if (canCraft) {
            if (++craftTimer >= CRAFT_TICKS) {
                craftTimer = 0;
                craft();
            }
        } else {
            craftTimer = 0;
        }
        if (working != canCraft) {
            working = canCraft;
            markForUpdate();
        }
    }

    private CraftingInput.Positioned craftingInput() {
        var items = new java.util.ArrayList<ItemStack>(GRID_SIZE);
        for (int slot = 0; slot < GRID_SIZE; slot++) {
            items.add(grid.getStackInSlot(slot).copy());
        }
        return CraftingInput.ofPositioned(3, 3, items);
    }

    private void refreshRecipe() {
        dirty = false;
        cachedManager = level.getRecipeManager();
        cachedRecipe = null;
        cachedResult = ItemStack.EMPTY;
        var input = craftingInput().input();
        var found = cachedManager.getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(RecipeHolder::id)
                .orElse(null);
        if (found == null) {
            return;
        }
        if (locked) {
            if (lockedRecipe == null) {
                lockedRecipe = found;
                for (int slot = 0; slot < GRID_SIZE; slot++) {
                    var stack = grid.getStackInSlot(slot);
                    template.setItemDirect(slot, stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1));
                }
                saveChanges();
            } else if (!lockedRecipe.equals(found)) {
                return;
            }
        }
        var recipe = (CraftingRecipe) cachedManager.byKey(found).orElseThrow().value();
        var result = recipe.assemble(input, level.registryAccess());
        if (!result.isEmpty()) {
            cachedRecipe = recipe;
            cachedResult = result;
        }
    }

    private void craft() {
        var positioned = craftingInput();
        var input = positioned.input();
        if (!cachedRecipe.matches(input, level)) {
            dirty = true;
            return;
        }
        var remaining = cachedRecipe.getRemainingItems(input);
        var result = cachedResult.copy();
        for (int slot = 0; slot < GRID_SIZE; slot++) {
            if (!grid.getStackInSlot(slot).isEmpty()) {
                grid.extractItem(slot, 1, false);
            }
        }
        drop(output.insertItem(0, result, false));
        for (int i = 0; i < remaining.size(); i++) {
            var rest = remaining.get(i);
            if (rest.isEmpty()) {
                continue;
            }
            // The crafting input is trimmed to the used part of the grid
            int slot = (positioned.top() + i / input.width()) * 3 + positioned.left() + i % input.width();
            drop(output.insertItem(0, grid.insertItem(slot, rest.copy(), false), false));
        }
        dirty = true;
        saveChanges();
    }

    private void exportOutput() {
        var stack = output.getStackInSlot(0);
        if (stack.isEmpty()) {
            return;
        }
        var left = stack.copy();
        for (var side : Direction.values()) {
            var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(side),
                    side.getOpposite());
            if (handler != null && !left.isEmpty() && side == outputSide()) {
                left = net.neoforged.neoforge.items.ItemHandlerHelper.insertItemStacked(handler, left, false);
            }
        }
        if (left.getCount() != stack.getCount()) {
            output.setItemDirect(0, left);
            saveChanges();
        }
    }

    /** Products leave through the right side, as seen from the front. Inputs come from the other five. */
    private Direction outputSide() {
        var front = getFront();
        return front.getAxis().isHorizontal() ? front.getCounterClockWise() : Direction.EAST;
    }

    /** Fills the locked layout, or tops up what is already in the grid. */
    private void pullInputs() {
        for (int slot = 0; slot < GRID_SIZE; slot++) {
            var current = grid.getStackInSlot(slot);
            var wanted = locked && lockedRecipe != null ? template.getStackInSlot(slot) : current;
            if (wanted.isEmpty() || !current.isEmpty() && !ItemStack.isSameItemSameComponents(current, wanted)) {
                continue;
            }
            int room = Math.min(slotLimit, wanted.getMaxStackSize()) - current.getCount();
            for (var side : Direction.values()) {
                if (room <= 0 || side == outputSide()) {
                    continue;
                }
                var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(side),
                        side.getOpposite());
                if (handler == null) {
                    continue;
                }
                for (int from = 0; from < handler.getSlots() && room > 0; from++) {
                    var offered = handler.extractItem(from, room, true);
                    var present = grid.getStackInSlot(slot);
                    if (offered.isEmpty() || !ItemStack.isSameItem(offered, wanted)
                            || !present.isEmpty() && !ItemStack.isSameItemSameComponents(present, offered)) {
                        continue;
                    }
                    var taken = handler.extractItem(from, room, false);
                    room -= taken.getCount();
                    drop(grid.insertItem(slot, taken, false));
                }
            }
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.putBoolean("locked", locked);
        data.putBoolean("autoInput", autoInput);
        data.putInt("slotLimit", slotLimit);
        template.writeToNBT(data, "template", registries);
        if (lockedRecipe != null) {
            data.putString("lockedRecipe", lockedRecipe.toString());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        locked = data.getBoolean("locked");
        autoInput = !data.contains("autoInput") || data.getBoolean("autoInput");
        setSlotLimit(data.contains("slotLimit") ? data.getInt("slotLimit") : 64);
        template.readFromNBT(data, "template", registries);
        lockedRecipe = data.contains("lockedRecipe") ? ResourceLocation.tryParse(data.getString("lockedRecipe")) : null;
        dirty = true;
    }
}
