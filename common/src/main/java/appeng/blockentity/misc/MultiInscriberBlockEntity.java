package appeng.blockentity.misc;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.InscriberInputCapacity;
import appeng.api.config.Setting;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.implementations.blockentities.ICrankable;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.AECableType;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.core.settings.TickRates;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.MultiInscriberMenu;
import appeng.menu.locator.MenuLocators;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;

/**
 * An inscriber that is faster than the regular one and works on one or more jobs at once, each with its own presses.
 * From AE2 Things. An idle job takes inputs that wait in another job with the same presses, so that a pattern provider
 * that pushes a whole stack into one of them keeps all of them busy.
 */
public class MultiInscriberBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, IUpgradeableObject, IConfigurableObject {
    private static final int SPEED_CARDS = 5;

    private final InscriberJob[] jobs;
    private final IUpgradeInventory upgrades;
    private final IConfigManager configManager;
    private final InternalInventory internalInv;
    private final InternalInventory topExtern;
    private final InternalInventory bottomExtern;
    private final InternalInventory sideExtern;
    private final InternalInventory combinedExtern;
    // Automation can't take locked presses
    private boolean topLocked = true;
    private boolean bottomLocked = true;
    // Set when an inventory changes: inputs are shared out again on the next tick.
    private boolean inputsChanged = true;
    // Synced for the renderer: the ticks an item takes
    private int animationCycle;

    public MultiInscriberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, int jobCount) {
        super(type, pos, state);
        getMainNode().setIdlePowerUsage(0).addService(IGridTickable.class, this);
        setInternalMaxPower(1600);

        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), SPEED_CARDS, this::saveChanges);
        configManager = IConfigManager.builder(this::onConfigChanged)
                .registerSetting(Settings.INSCRIBER_SEPARATE_SIDES, YesNo.NO)
                .registerSetting(Settings.AUTO_EXPORT, YesNo.NO)
                .registerSetting(Settings.INSCRIBER_INPUT_CAPACITY, InscriberInputCapacity.SIXTY_FOUR)
                .build();

        jobs = new InscriberJob[jobCount];
        var inventories = new InternalInventory[jobCount];
        var tops = new InternalInventory[jobCount];
        var bottoms = new InternalInventory[jobCount];
        var sides = new InternalInventory[jobCount];
        var combined = new InternalInventory[jobCount];
        for (var i = 0; i < jobCount; i++) {
            jobs[i] = new InscriberJob(this, InscriberInputCapacity.SIXTY_FOUR.capacity);
            inventories[i] = jobs[i].getInventory();
            tops[i] = jobs[i].topItemHandlerExtern;
            bottoms[i] = jobs[i].bottomItemHandlerExtern;
            sides[i] = jobs[i].sideItemHandlerExtern;
            combined[i] = jobs[i].combinedItemHandlerExtern;
        }
        internalInv = new CombinedInternalInventory(inventories);
        topExtern = new CombinedInternalInventory(tops);
        bottomExtern = new CombinedInternalInventory(bottoms);
        sideExtern = new CombinedInternalInventory(sides);
        combinedExtern = new CombinedInternalInventory(combined);
    }

    public void openMenu(Player player) {
        MenuOpener.open(jobs.length == 1 ? MultiInscriberMenu.TYPE : MultiInscriberMenu.MEGA_TYPE, player,
                MenuLocators.forBlockEntity(this));
    }

    public int getJobCount() {
        return jobs.length;
    }

    public InscriberJob getJob(int index) {
        return jobs[index];
    }

    /**
     * Out of {@link InscriberJob#MAX_PROCESSING_STEPS}.
     */
    int getStepsPerTick() {
        int cards = upgrades.getInstalledUpgrades(AEItems.SPEED_CARD);
        // The last card halves the time again
        return cards < SPEED_CARDS ? 1 + 3 * cards : 26;
    }

    public boolean isTopLocked() {
        return topLocked;
    }

    public boolean isBottomLocked() {
        return bottomLocked;
    }

    public void setTopLocked(boolean locked) {
        topLocked = locked;
        saveChanges();
    }

    public void setBottomLocked(boolean locked) {
        bottomLocked = locked;
        saveChanges();
    }

    boolean isSeparateSides() {
        return configManager.getSetting(Settings.INSCRIBER_SEPARATE_SIDES) == YesNo.YES;
    }

    boolean isAutoExport() {
        return configManager.getSetting(Settings.AUTO_EXPORT) == YesNo.YES;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(TickRates.Inscriber, allJobsSleeping());
    }

    private boolean allJobsSleeping() {
        for (var job : jobs) {
            if (!job.isSleeping()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        shareInputs();

        var rate = TickRateModulation.SLEEP;
        for (var job : jobs) {
            var jobRate = job.tick(ticksSinceLastCall);
            if (jobRate.ordinal() > rate.ordinal()) {
                rate = jobRate;
            }
        }

        var cycle = InscriberJob.MAX_PROCESSING_STEPS / getStepsPerTick() + 1;
        if (cycle != animationCycle) {
            animationCycle = cycle;
            markForUpdate();
        }
        return rate;
    }

    /**
     * Client-side: the ticks an item takes, so that the press is back up before the next one.
     */
    public int getAnimationCycle() {
        return animationCycle;
    }

    // What automation queued is kept even between the jobs that hold the same item and those with no input and
    // presses that take it. Automation fills the first job that takes an item, and a job refuses items while its
    // press comes down, so a provider pushing item by item would load the first jobs most. What a player puts in
    // through the screen stays in its job.
    private void shareInputs() {
        if (jobs.length < 2 || !inputsChanged) {
            return;
        }
        inputsChanged = false;
        var grouped = new boolean[jobs.length];
        for (var i = 0; i < jobs.length; i++) {
            var item = jobs[i].getInput().copy();
            if (grouped[i] || item.isEmpty() || !jobs[i].sharesInput()) {
                continue;
            }
            var group = new ArrayList<InscriberJob>();
            var total = 0;
            for (var j = 0; j < jobs.length; j++) {
                var job = jobs[j];
                var input = job.getInput();
                var same = !input.isEmpty() && job.sharesInput() && ItemStack.isSameItemSameComponents(input, item);
                if (!grouped[j] && (same || (input.isEmpty() && job.accepts(item)))) {
                    grouped[j] = true;
                    group.add(job);
                    total += input.getCount();
                }
            }
            balance(group, total);
        }
    }

    // Fills the jobs below the even share, rounded up, from those above it: with fewer items than jobs too, one each.
    // A job keeps its share, so it never gives away its last item (which would reset its progress); the last jobs may
    // get less once the rest is used up, and a balanced group moves nothing.
    private static void balance(List<InscriberJob> group, int total) {
        if (group.size() < 2) {
            return;
        }
        var share = (total + group.size() - 1) / group.size();
        for (var to : group) {
            for (var from : group) {
                var need = share - to.getInput().getCount();
                if (need <= 0) {
                    break;
                }
                var spare = from.getInput().getCount() - share;
                if (spare <= 0) {
                    continue;
                }
                var moved = from.getInputInventory().extractItem(0, Math.min(need, spare), false);
                var rest = to.getInputInventory().insertItem(0, moved, false);
                if (!rest.isEmpty()) {
                    from.getInputInventory().insertItem(0, rest, false);
                }
            }
        }
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        inputsChanged = true;
        for (var job : jobs) {
            if (job.owns(inv)) {
                job.onChangeInventory(inv, slot);
                break;
            }
        }
        markForUpdate();
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
    }

    private void onConfigChanged(IConfigManager manager, Setting<?> setting) {
        if (setting == Settings.AUTO_EXPORT) {
            getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
        }
        if (setting == Settings.INSCRIBER_SEPARATE_SIDES) {
            // The exposed inventories changed
            invalidateCapabilities();
        }
        if (setting == Settings.INSCRIBER_INPUT_CAPACITY) {
            var capacity = configManager.getSetting(Settings.INSCRIBER_INPUT_CAPACITY).capacity;
            for (var job : jobs) {
                job.setInputCapacity(capacity);
            }
        }
        saveChanges();
    }

    @Override
    public IConfigManager getConfigManager() {
        return configManager;
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return internalInv;
    }

    @Override
    public InternalInventory getExposedInventoryForSide(Direction facing) {
        if (isSeparateSides()) {
            if (facing == getTop()) {
                return topExtern;
            } else if (facing == getTop().getOpposite()) {
                return bottomExtern;
            }
            return sideExtern;
        }
        return combinedExtern;
    }

    @Override
    public @Nullable InternalInventory getSubInventory(ResourceLocation id) {
        if (id.equals(ISegmentedInventory.STORAGE)) {
            return getInternalInventory();
        } else if (id.equals(ISegmentedInventory.UPGRADES)) {
            return upgrades;
        }
        return super.getSubInventory(id);
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.COVERED;
    }

    /** A crank turns it from any side. */
    public ICrankable getCrankable() {
        return new Crankable();
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        configManager.writeToNBT(data, registries);
        data.putBoolean("topLocked", topLocked);
        data.putBoolean("bottomLocked", bottomLocked);
        for (var i = 0; i < jobs.length; i++) {
            data.put("job" + i, jobs[i].save());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        configManager.readFromNBT(data, registries);
        topLocked = !data.contains("topLocked") || data.getBoolean("topLocked");
        bottomLocked = !data.contains("bottomLocked") || data.getBoolean("bottomLocked");
        for (var i = 0; i < jobs.length; i++) {
            jobs[i].load(data.getCompound("job" + i));
        }
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        animationCycle = data.readVarInt();
        for (var job : jobs) {
            job.readFromStream(data);
        }
        return changed;
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeVarInt(animationCycle);
        for (var job : jobs) {
            job.writeToStream(data);
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var upgrade : upgrades) {
            drops.add(upgrade);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
    }
}
