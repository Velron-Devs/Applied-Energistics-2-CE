package appeng.blockentity.misc;

import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.recipes.handlers.InscriberProcessType;
import appeng.recipes.handlers.InscriberRecipe;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * One job of a {@link MultiInscriberBlockEntity}: its own presses, input and output, like a whole inscriber.
 */
public class InscriberJob {
    public static final int MAX_PROCESSING_STEPS = 50;

    private final MultiInscriberBlockEntity host;
    private final AppEngInternalInventory topItemHandler;
    private final AppEngInternalInventory bottomItemHandler;
    // Slot 0 is the input, slot 1 the output.
    private final AppEngInternalInventory sideItemHandler;
    private final InternalInventory inv;
    // To tell another recipe from another amount
    private final Map<InternalInventory, ItemStack> lastStacks;

    final InternalInventory topItemHandlerExtern;
    final InternalInventory bottomItemHandlerExtern;
    final InternalInventory sideItemHandlerExtern;
    final InternalInventory combinedItemHandlerExtern;

    private int processingTime;
    @Nullable
    private InscriberRecipe cachedTask;
    /**
     * Whether a player put in the input through the screen. Other jobs don't take any of it.
     */
    private boolean manualInput;
    /**
     * Counts the crafts, wrapping around, so that the client brings the press down for each.
     */
    private int crafts;

    // Client-side: whether it was synced before, so that loading the block doesn't bring the press down
    private boolean synced;
    private long smashStart;

    InscriberJob(MultiInscriberBlockEntity host, int capacity) {
        this.host = host;
        var baseFilter = new BaseFilter();
        this.topItemHandler = new AppEngInternalInventory(host, 1, capacity, baseFilter);
        this.bottomItemHandler = new AppEngInternalInventory(host, 1, capacity, baseFilter);
        this.sideItemHandler = new AppEngInternalInventory(host, 2, capacity, baseFilter);
        // The output always holds a full stack
        this.sideItemHandler.setMaxStackSize(1, 64);
        this.inv = new CombinedInternalInventory(topItemHandler, bottomItemHandler, sideItemHandler);
        this.lastStacks = new IdentityHashMap<>(Map.of(topItemHandler, ItemStack.EMPTY, bottomItemHandler,
                ItemStack.EMPTY, sideItemHandler, ItemStack.EMPTY));

        var automationFilter = new AutomationFilter();
        this.topItemHandlerExtern = new FilteredInternalInventory(topItemHandler, automationFilter);
        this.bottomItemHandlerExtern = new FilteredInternalInventory(bottomItemHandler, automationFilter);
        this.sideItemHandlerExtern = new FilteredInternalInventory(sideItemHandler, automationFilter);
        this.combinedItemHandlerExtern = new CombinedInternalInventory(topItemHandlerExtern, bottomItemHandlerExtern,
                sideItemHandlerExtern);
    }

    /**
     * Top press, bottom press, input, output.
     */
    public InternalInventory getInventory() {
        return inv;
    }

    boolean owns(InternalInventory inventory) {
        return inventory == topItemHandler || inventory == bottomItemHandler || inventory == sideItemHandler;
    }

    void setInputCapacity(int capacity) {
        topItemHandler.setMaxStackSize(0, capacity);
        bottomItemHandler.setMaxStackSize(0, capacity);
        sideItemHandler.setMaxStackSize(0, capacity);
    }

    public ItemStack getTop() {
        return topItemHandler.getStackInSlot(0);
    }

    public ItemStack getBottom() {
        return bottomItemHandler.getStackInSlot(0);
    }

    public ItemStack getInput() {
        return sideItemHandler.getStackInSlot(0);
    }

    public ItemStack getOutput() {
        return sideItemHandler.getStackInSlot(1);
    }

    AppEngInternalInventory getInputInventory() {
        return sideItemHandler;
    }

    public int getProcessingTime() {
        return processingTime;
    }

    CompoundTag save() {
        var data = new CompoundTag();
        data.putInt("processingTime", processingTime);
        data.putBoolean("manualInput", manualInput);
        return data;
    }

    void load(CompoundTag data) {
        processingTime = data.getInt("processingTime");
        manualInput = data.getBoolean("manualInput");
        lastStacks.put(topItemHandler, getTop());
        lastStacks.put(bottomItemHandler, getBottom());
        lastStacks.put(sideItemHandler, getInput());
        cachedTask = null;
    }

    void writeToStream(RegistryFriendlyByteBuf data) {
        for (int i = 0; i < inv.size(); i++) {
            ItemStack.OPTIONAL_STREAM_CODEC.encode(data, inv.getStackInSlot(i));
        }
        data.writeByte(crafts);
    }

    void readFromStream(RegistryFriendlyByteBuf data) {
        for (int i = 0; i < inv.size(); i++) {
            inv.setItemDirect(i, ItemStack.OPTIONAL_STREAM_CODEC.decode(data));
        }
        cachedTask = null;

        int newCrafts = data.readUnsignedByte();
        if (synced && newCrafts != crafts) {
            smashStart = System.currentTimeMillis();
        }
        crafts = newCrafts;
        synced = true;
    }

    void onChangeInventory(InternalInventory inventory, int slot) {
        if (slot != 0) {
            return;
        }
        var stack = inventory.getStackInSlot(0);
        if (inventory == sideItemHandler && stack.isEmpty()) {
            manualInput = false;
        }
        if (!ItemStack.isSameItemSameComponents(stack, lastStacks.get(inventory))) {
            // Another recipe, so start over
            processingTime = 0;
            cachedTask = null;
        }
        lastStacks.put(inventory, stack.copy());
    }

    public void markManualInput() {
        manualInput = !getInput().isEmpty();
    }

    boolean sharesInput() {
        return !manualInput;
    }

    /**
     * Client-side: when the last item was made, which is when the press started to come down.
     */
    public long getSmashStart() {
        return smashStart;
    }

    boolean isSleeping() {
        return !hasAutoExportWork() && !hasCraftWork();
    }

    private boolean hasAutoExportWork() {
        return !getOutput().isEmpty() && host.isAutoExport();
    }

    private boolean hasCraftWork() {
        var task = getTask();
        if (task != null) {
            // Only process if the result would fit.
            return sideItemHandler.insertItem(1, task.getResultItem().copy(), true).isEmpty();
        }

        processingTime = 0;
        return false;
    }

    @Nullable
    public InscriberRecipe getTask() {
        var level = host.getLevel();
        if (cachedTask == null && level != null && !getInput().isEmpty()) {
            cachedTask = InscriberRecipes.findRecipe(level, getInput(), getTop(), getBottom(), true);
        }
        return cachedTask;
    }

    TickRateModulation tick(int ticksSinceLastCall) {
        if (hasCraftWork()) {
            int speed = host.getStepsPerTick();
            if (usePower(20 * speed)) {
                processingTime += speed * Math.max(1, ticksSinceLastCall);
            }
            if (processingTime > MAX_PROCESSING_STEPS) {
                craft();
            }
        }

        if (pushOutResult()) {
            return TickRateModulation.URGENT;
        }

        return hasCraftWork() ? TickRateModulation.URGENT
                : hasAutoExportWork() ? TickRateModulation.SLOWER : TickRateModulation.SLEEP;
    }

    private void craft() {
        processingTime = 0;
        var task = getTask();
        if (task != null && sideItemHandler.insertItem(1, task.getResultItem().copy(), false).isEmpty()) {
            crafts = (crafts + 1) & 0xFF;
            if (task.getProcessType() == InscriberProcessType.PRESS) {
                topItemHandler.extractItem(0, 1, false);
                bottomItemHandler.extractItem(0, 1, false);
            }
            sideItemHandler.extractItem(0, 1, false);
        }
        host.saveChanges();
    }

    /**
     * Uses the energy buffer of the block first, then the network's.
     */
    private boolean usePower(int amount) {
        var threshold = amount - 0.01;
        IEnergySource source = host;
        if (source.extractAEPower(amount, Actionable.SIMULATE, PowerMultiplier.CONFIG) <= threshold) {
            var grid = host.getMainNode().getGrid();
            if (grid == null) {
                return false;
            }
            source = grid.getEnergyService();
            if (source.extractAEPower(amount, Actionable.SIMULATE, PowerMultiplier.CONFIG) <= threshold) {
                return false;
            }
        }
        source.extractAEPower(amount, Actionable.MODULATE, PowerMultiplier.CONFIG);
        return true;
    }

    private boolean pushOutResult() {
        if (!hasAutoExportWork()) {
            return false;
        }

        var pushSides = EnumSet.allOf(Direction.class);
        if (host.isSeparateSides()) {
            pushSides.remove(host.getTop());
            pushSides.remove(host.getTop().getOpposite());
        }

        for (var dir : pushSides) {
            var target = InternalInventory.wrapExternal(host.getLevel(), host.getBlockPos().relative(dir),
                    dir.getOpposite());
            if (target != null) {
                int before = getOutput().getCount();
                sideItemHandler.insertItem(1, target.addItems(sideItemHandler.extractItem(1, 64, false)), false);
                if (getOutput().getCount() != before) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Whether an input makes something with the presses of this job.
     */
    boolean accepts(ItemStack input) {
        return host.getLevel() != null
                && InscriberRecipes.findRecipe(host.getLevel(), input, getTop(), getBottom(), true) != null;
    }

    private class BaseFilter implements IAEItemFilter {
        @Override
        public boolean allowInsert(InternalInventory inventory, int slot, ItemStack stack) {
            // Slots and automation don't insert into the output, only the job itself does
            if (slot == 1) {
                return true;
            }
            return host.getLevel() != null && InscriberRecipes.acceptsPart(host.getLevel(), getTop(), getInput(),
                    getBottom(), stack, inventory == topItemHandler ? 0 : inventory == bottomItemHandler ? 1 : 2);
        }
    }

    /**
     * Automation can always take the output. It can take an unlocked press from its own side when the sides are
     * separate, and otherwise once the job has no input left, to swap it for the next recipe.
     */
    private class AutomationFilter implements IAEItemFilter {
        @Override
        public boolean allowExtract(InternalInventory inventory, int slot, int amount) {
            if (inventory == sideItemHandler) {
                return slot == 1;
            }
            var locked = inventory == topItemHandler ? host.isTopLocked() : host.isBottomLocked();
            return !locked && (host.isSeparateSides() || getInput().isEmpty());
        }

        @Override
        public boolean allowInsert(InternalInventory inventory, int slot, ItemStack stack) {
            return inventory != sideItemHandler || slot != 1;
        }
    }
}
