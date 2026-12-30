package appeng.integration.modules.occultism.machine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import com.mojang.serialization.Codec;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.storage.StorageHelper;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.blockentity.grid.AENetworkedInvBlockEntity;
import appeng.core.AEConfig;
import appeng.helpers.IConfigInvHost;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.util.ConfigInventory;
import appeng.util.SettingsFrom;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Has a spirit of Occultism do its job inside of the network, much faster.
 * <p>
 * What it makes can go right into the machines that touch it. Each item remembers the kinds of machine that it came
 * through (its chain), as it never goes back to one of those: a mill and a crystallizer would pass it on forever.
 */
public class SpiritMachineBlockEntity extends AENetworkedInvBlockEntity
        implements IUpgradeableObject, IConfigInvHost, IGridTickable {
    public static final int FILTER_SLOTS = 9;
    public static final int SLOTS = 3;
    public static final int UPGRADE_SLOTS = 2;
    public static final int CELERITY_FACTOR = 4;
    public static final int EPIPHANY_FACTOR = 8;
    /** Operations per tick of a machine that needs no more than one tick for each. */
    public static final int INSTANT_OPERATIONS = 16;
    private static final int TRANSFER_INTERVAL = 10;
    private static final int LINGER_TICKS = 10;

    public enum Output implements StringRepresentable {
        MACHINES("machines", OccultismText.MachineOutputMachines),
        NETWORK("network", OccultismText.MachineOutputNetwork),
        /** For pipes. */
        KEEP("keep", OccultismText.MachineOutputKeep);

        public static final Codec<Output> CODEC = StringRepresentable.fromEnum(Output::values);

        private final String id;
        private final OccultismText text;

        Output(String id, OccultismText text) {
            this.id = id;
            this.text = text;
        }

        @Override
        public String getSerializedName() {
            return id;
        }

        public OccultismText getText() {
            return text;
        }
    }

    public enum Status {
        WORKING(OccultismText.MachineWorking),
        IDLE(OccultismText.MachineIdle),
        OFFLINE(OccultismText.AltarOffline),
        NO_SPIRIT(OccultismText.MachineNoSpirit),
        WRONG_SPIRIT(OccultismText.MachineWrongSpirit),
        TURNED_OFF(OccultismText.MachineTurnedOff),
        NO_ENERGY(OccultismText.ChamberNoEnergy),
        OUTPUT_FULL(OccultismText.MachineOutputFull);

        private final OccultismText text;

        Status(OccultismText text) {
            this.text = text;
        }

        public OccultismText getText() {
            return text;
        }

        public boolean isProblem() {
            return this != WORKING && this != IDLE;
        }
    }

    private static final class Result {
        private final AEItemKey what;
        private final int chain;
        private long amount;

        private Result(AEItemKey what, long amount, int chain) {
            this.what = what;
            this.amount = amount;
            this.chain = chain;
        }
    }

    private final AppEngInternalInventory input = new AppEngInternalInventory(this, SLOTS, 64, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return canProcess(stack);
        }
    });
    private final AppEngInternalInventory output = new AppEngInternalInventory(this, SLOTS);
    private final InternalInventory storage = new CombinedInternalInventory(input, output);
    private final InternalInventory exposed = new CombinedInternalInventory(
            new FilteredInternalInventory(input, new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return enabled && getMainNode().isActive() && canProcess(stack);
                }

                @Override
                public boolean allowExtract(InternalInventory inv, int slot, int amount) {
                    return false;
                }
            }), new FilteredInternalInventory(output, AEItemFilters.EXTRACT_ONLY));
    private final ConfigInventory filter = ConfigInventory.configTypes(FILTER_SLOTS)
            .supportedType(AEKeyType.items())
            .changeListener(this::onSettingChanged)
            .build();
    private final IUpgradeInventory upgrades;
    private final IActionSource source = IActionSource.ofMachine(this);

    @Nullable
    private CapturedSpirit spirit;
    private boolean enabled = true;
    private Output outputMode = Output.MACHINES;
    private long processed;

    /** The chain of what is in each input slot. */
    private final int[] inputChains = new int[SLOTS];
    /** What found no place yet. It does nothing else until that is gone. */
    private final List<Result> results = new ArrayList<>();

    // The current operation, which was already paid for. There is none if the slot is -1
    private int workSlot = -1;
    @Nullable
    private AEItemKey workItem;
    private int workAmount;
    private int workTicks;
    private int workTotal;

    private Status status = Status.OFFLINE;
    private int ticksUntilTransfer;
    private int nextFilterSlot;
    private int lingerTicks;
    /** Known to clients, as the spirit moves faster then. */
    private boolean working;

    public SpiritMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .setIdlePowerUsage(2)
                .addService(IGridTickable.class, this);
        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), UPGRADE_SLOTS, this::onSettingChanged);
    }

    public SpiritMachineKind getKind() {
        return getBlockState().getBlock() instanceof SpiritMachineBlock block ? block.getKind()
                : SpiritMachineKind.MILL;
    }

    private void onSettingChanged() {
        saveChanges();
        wake();
    }

    // The spirit

    @Nullable
    public CapturedSpirit getSpirit() {
        return spirit;
    }

    public void setSpirit(@Nullable CapturedSpirit spirit) {
        this.spirit = spirit;
        stopWork();
        saveChanges();
        markForClientUpdate();
        wake();
    }

    public void releaseSpirit(Player player) {
        var above = worldPosition.above();
        if (spirit != null && spirit.release(player, above.getX() + 0.5, above.getY(), above.getZ() + 0.5)) {
            setSpirit(null);
            if (level instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.PORTAL, above.getX() + 0.5, above.getY() + 0.8,
                        above.getZ() + 0.5, 30, 0.3, 0.5, 0.3, 0.4);
            }
        }
    }

    private SpiritMachineKind.@Nullable Job findJob(ItemStack stack) {
        return spirit == null || level == null ? null : getKind().findJob(stack, spirit, level);
    }

    public boolean canProcess(ItemStack stack) {
        return findJob(stack) != null;
    }

    /**
     * How many items it processes at once, which is at most what fits into a slot.
     */
    public int getItemsPerOperation() {
        return spirit == null ? 0
                : (int) Math.clamp((long) getKind().getSettings(spirit).operations()
                        * AEConfig.instance().getSpiritMachineItems(), 1, 64);
    }

    /**
     * How long one operation takes, for what it is doing now or for a usual item.
     */
    public int getTicksPerOperation() {
        if (workSlot >= 0) {
            return workTotal;
        }
        return spirit == null ? 0 : getTicks(getKind().getDefaultTicks(getKind().getSettings(spirit)));
    }

    private int getTicks(double spiritTicks) {
        var speed = AEConfig.instance().getSpiritMachineSpeed();
        if (upgrades.isInstalled(OccultismContent.CELERITY_CARD)) {
            speed *= CELERITY_FACTOR;
        }
        if (upgrades.isInstalled(OccultismContent.EPIPHANY_CARD)) {
            speed *= EPIPHANY_FACTOR;
        }
        return Math.max(1, Mth.ceil(spiritTicks / speed - 0.001));
    }

    // Working

    private void wake() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, TRANSFER_INTERVAL, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // A chunk that is being unloaded would be loaded again
        if (!(level instanceof ServerLevel server) || !server.isLoaded(worldPosition)) {
            return TickRateModulation.IDLE;
        }
        status = findProblem(server);
        var grid = getMainNode().getGrid();
        if (status == Status.WORKING && grid != null) {
            ticksUntilTransfer -= ticksSinceLastCall;
            if (ticksUntilTransfer <= 0) {
                ticksUntilTransfer = TRANSFER_INTERVAL;
                emptyOutput(grid);
                pullFromNetwork(grid);
            }
            status = work(server, grid, ticksSinceLastCall);
        }

        lingerTicks = status == Status.WORKING ? LINGER_TICKS : Math.max(0, lingerTicks - ticksSinceLastCall);
        if (working != lingerTicks > 0) {
            working = lingerTicks > 0;
            markForClientUpdate();
        }
        return status == Status.WORKING ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }

    private Status findProblem(ServerLevel level) {
        if (!getMainNode().isActive()) {
            return Status.OFFLINE;
        } else if (spirit == null) {
            return Status.NO_SPIRIT;
        } else if (!getKind().suits(spirit, level)) {
            return Status.WRONG_SPIRIT;
        }
        return enabled ? Status.WORKING : Status.TURNED_OFF;
    }

    private Status work(ServerLevel level, IGrid grid, int ticks) {
        if (!deliver(grid)) {
            return Status.OUTPUT_FULL;
        }
        // It may have been asleep before it got something to do
        var step = workSlot >= 0 ? ticks : 1;
        for (var i = 0; i < INSTANT_OPERATIONS; i++) {
            if (workSlot < 0) {
                var problem = startWork(grid);
                if (problem != null) {
                    return i > 0 ? Status.WORKING : problem;
                }
            }
            workTicks += step;
            step = 1;
            if (i == 0) {
                playEffects(level);
            }
            saveChanges();
            if (workTicks < workTotal) {
                break;
            }
            var instant = workTotal == 1;
            finishWork();
            if (!deliver(grid) || !instant) {
                break;
            }
        }
        return Status.WORKING;
    }

    /**
     * @return Why it did not start, or null.
     */
    @Nullable
    private Status startWork(IGrid grid) {
        for (var slot = 0; slot < SLOTS; slot++) {
            var stack = input.getStackInSlot(slot);
            var job = findJob(stack);
            if (job == null) {
                continue;
            }
            var amount = Math.min(getItemsPerOperation(), stack.getCount());
            var cost = AEConfig.instance().getSpiritMachineEnergy() * amount;
            var energy = grid.getEnergyService();
            if (energy.extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) < cost - 0.01) {
                return Status.NO_ENERGY;
            }
            energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
            workSlot = slot;
            workItem = AEItemKey.of(stack);
            workAmount = amount;
            workTicks = 0;
            workTotal = getTicks(job.ticks());
            return null;
        }
        return Status.IDLE;
    }

    private void stopWork() {
        workSlot = -1;
        workItem = null;
        workTicks = 0;
        workTotal = 0;
    }

    private void finishWork() {
        var slot = workSlot;
        var stack = input.getStackInSlot(slot);
        var job = findJob(stack);
        var amount = Math.min(workAmount, stack.getCount());
        stopWork();
        if (job == null) {
            return;
        }
        var chain = inputChains[slot] | getKind().getChainBit();
        for (var made : job.results().apply(amount)) {
            addResult(AEItemKey.of(made), made.getCount(), chain);
        }
        input.extractItem(slot, amount, false);
        processed += amount;
    }

    private void addResult(@Nullable AEItemKey what, long amount, int chain) {
        if (what == null || amount <= 0) {
            return;
        }
        for (var result : results) {
            if (result.chain == chain && result.what.equals(what)) {
                result.amount += amount;
                return;
            }
        }
        results.add(new Result(what, amount, chain));
    }

    private void playEffects(ServerLevel level) {
        var time = level.getGameTime();
        if (time % 10 == 0) {
            level.sendParticles(getKind().getParticle(), worldPosition.getX() + 0.5, worldPosition.getY() + 0.6,
                    worldPosition.getZ() + 0.5, 3, 0.25, 0.2, 0.25, 0.01);
        }
        if (time % 40 == 0) {
            level.playSound(null, worldPosition, getKind().getSound(), SoundSource.BLOCKS, 0.5F,
                    0.9F + level.random.nextFloat() * 0.3F);
        }
    }

    // Moving items

    /**
     * @return Whether there is nothing left to deliver.
     */
    private boolean deliver(IGrid grid) {
        if (results.isEmpty()) {
            return true;
        }
        var machines = outputMode == Output.MACHINES ? getMachinesAround() : List.<SpiritMachineBlockEntity>of();
        for (var result : results) {
            for (var machine : machines) {
                result.amount -= machine.accept(result.what, result.amount, result.chain);
            }
            if (outputMode != Output.KEEP && result.amount > 0) {
                result.amount -= insertIntoNetwork(grid, result.what, result.amount);
            }
            while (result.amount > 0) {
                var stack = result.what.toStack((int) Math.min(result.amount, result.what.getMaxStackSize()));
                var left = output.addItems(stack.copy()).getCount();
                result.amount -= stack.getCount() - left;
                if (left > 0) {
                    break;
                }
            }
        }
        results.removeIf(result -> result.amount <= 0);
        saveChanges();
        return results.isEmpty();
    }

    private List<SpiritMachineBlockEntity> getMachinesAround() {
        var machines = new ArrayList<SpiritMachineBlockEntity>();
        for (var side : Direction.values()) {
            var pos = worldPosition.relative(side);
            if (level.isLoaded(pos) && level.getBlockEntity(pos) instanceof SpiritMachineBlockEntity machine) {
                machines.add(machine);
            }
        }
        machines.sort(Comparator.comparingInt(machine -> machine.getKind().getChainOrder()));
        return machines;
    }

    private long accept(AEItemKey what, long amount, int chain) {
        if (amount <= 0 || !enabled || !getMainNode().isActive() || (chain & getKind().getChainBit()) != 0
                || !canProcess(what.getReadOnlyStack())) {
            return 0;
        }
        var left = amount;
        for (var slot = 0; slot < SLOTS && left > 0; slot++) {
            var stack = input.getStackInSlot(slot);
            if (stack.isEmpty() || what.matches(stack) && inputChains[slot] == chain) {
                var added = (int) Math.min(left, what.getMaxStackSize() - stack.getCount());
                if (added > 0) {
                    input.setItemDirect(slot, what.toStack(stack.getCount() + added));
                    inputChains[slot] = chain;
                    left -= added;
                }
            }
        }
        return amount - left;
    }

    private long insertIntoNetwork(IGrid grid, AEItemKey what, long amount) {
        return StorageHelper.poweredInsert(grid.getEnergyService(), grid.getStorageService().getInventory(), what,
                amount, source);
    }

    private void emptyOutput(IGrid grid) {
        if (outputMode == Output.KEEP) {
            return;
        }
        for (var slot = 0; slot < SLOTS; slot++) {
            var what = AEItemKey.of(output.getStackInSlot(slot));
            if (what != null) {
                var inserted = insertIntoNetwork(grid, what, output.getStackInSlot(slot).getCount());
                if (inserted > 0) {
                    output.extractItem(slot, (int) inserted, false);
                }
            }
        }
    }

    /**
     * Up to a stack of each item of the filter, which take turns.
     */
    private void pullFromNetwork(IGrid grid) {
        for (var i = 0; i < FILTER_SLOTS; i++) {
            var slot = (nextFilterSlot + i) % FILTER_SLOTS;
            if (!(filter.getKey(slot) instanceof AEItemKey what) || !canProcess(what.getReadOnlyStack())) {
                continue;
            }
            var stack = what.toStack(what.getMaxStackSize());
            var room = stack.getCount() - input.simulateAdd(stack.copy()).getCount();
            if (room <= 0) {
                continue;
            }
            var taken = StorageHelper.poweredExtraction(grid.getEnergyService(),
                    grid.getStorageService().getInventory(), what, room, source);
            if (taken > 0) {
                input.addItems(what.toStack((int) taken));
                nextFilterSlot = slot + 1;
            }
        }
    }

    // For the screen

    public Status getStatus() {
        return status;
    }

    public int getWorkTicks() {
        return workTicks;
    }

    public int getWorkTotal() {
        return workTotal;
    }

    public long getProcessed() {
        return processed;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        onSettingChanged();
    }

    public Output getOutputMode() {
        return outputMode;
    }

    public void setOutputMode(Output outputMode) {
        this.outputMode = outputMode;
        onSettingChanged();
    }

    /** For the renderer. */
    public boolean isWorking() {
        return working;
    }

    // Inventories and data

    public InternalInventory getInput() {
        return input;
    }

    public InternalInventory getOutput() {
        return output;
    }

    @Override
    public ConfigInventory getConfig() {
        return filter;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return storage;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return exposed;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        if (inv == input) {
            var stack = input.getStackInSlot(slot);
            if (stack.isEmpty()) {
                inputChains[slot] = 0;
            }
            if (slot == workSlot && (workItem == null || !workItem.matches(stack))) {
                stopWork();
            }
        }
        saveChanges();
        wake();
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(ISegmentedInventory.UPGRADES) ? upgrades : super.getSubInventory(id);
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var upgrade : upgrades) {
            drops.add(upgrade);
        }
        for (var result : results) {
            result.what.addDrops(result.amount, drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
        results.clear();
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.DISMANTLE_ITEM) {
            builder.set(OccultismContent.CAPTURED_SPIRIT, spirit);
        } else if (mode == SettingsFrom.MEMORY_CARD) {
            builder.set(OccultismContent.SPIRIT_MACHINE_OUTPUT, outputMode);
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap settings, @Nullable Player player) {
        super.importSettings(mode, settings, player);
        if (mode == SettingsFrom.DISMANTLE_ITEM) {
            setSpirit(settings.get(OccultismContent.CAPTURED_SPIRIT));
        } else if (mode == SettingsFrom.MEMORY_CARD && settings.has(OccultismContent.SPIRIT_MACHINE_OUTPUT)) {
            setOutputMode(Objects.requireNonNull(settings.get(OccultismContent.SPIRIT_MACHINE_OUTPUT)));
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        filter.writeToChildTag(data, "filter", registries);
        if (spirit != null) {
            CapturedSpirit.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), spirit)
                    .ifSuccess(saved -> data.put("spirit", saved));
        }
        data.putBoolean("enabled", enabled);
        data.putString("output", outputMode.getSerializedName());
        data.putLong("processed", processed);
        data.putIntArray("chains", inputChains.clone());
        var made = new ListTag();
        for (var result : results) {
            var tag = new CompoundTag();
            tag.put("what", result.what.toTag(registries));
            tag.putLong("amount", result.amount);
            tag.putInt("chain", result.chain);
            made.add(tag);
        }
        data.put("results", made);
        data.putInt("workSlot", workSlot);
        data.putInt("workAmount", workAmount);
        data.putInt("workTicks", workTicks);
        data.putInt("workTotal", workTotal);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        filter.readFromChildTag(data, "filter", registries);
        spirit = data.contains("spirit") ? CapturedSpirit.CODEC
                .parse(registries.createSerializationContext(NbtOps.INSTANCE), data.get("spirit")).result().orElse(null)
                : null;
        enabled = !data.contains("enabled") || data.getBoolean("enabled");
        outputMode = Arrays.stream(Output.values())
                .filter(mode -> mode.getSerializedName().equals(data.getString("output"))).findFirst()
                .orElse(Output.MACHINES);
        processed = data.getLong("processed");
        var chains = data.getIntArray("chains");
        for (var slot = 0; slot < SLOTS; slot++) {
            inputChains[slot] = slot < chains.length ? chains[slot] : 0;
        }
        results.clear();
        for (var entry : data.getList("results", Tag.TAG_COMPOUND)) {
            var tag = (CompoundTag) entry;
            addResult(AEItemKey.fromTag(registries, tag.getCompound("what")), tag.getLong("amount"),
                    tag.getInt("chain"));
        }
        stopWork();
        var slot = data.contains("workSlot") ? data.getInt("workSlot") : -1;
        if (slot >= 0 && slot < SLOTS && !input.getStackInSlot(slot).isEmpty()) {
            workSlot = slot;
            workItem = AEItemKey.of(input.getStackInSlot(slot));
            workAmount = data.getInt("workAmount");
            workTicks = data.getInt("workTicks");
            workTotal = Math.max(1, data.getInt("workTotal"));
        }
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeBoolean(working);
        data.writeBoolean(spirit != null);
        if (spirit != null) {
            CapturedSpirit.STREAM_CODEC.encode(data, spirit.withoutData());
        }
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        working = data.readBoolean();
        spirit = data.readBoolean() ? CapturedSpirit.STREAM_CODEC.decode(data) : null;
        return changed;
    }
}
