package appeng.blockentity.tiers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.implementations.blockentities.ICraftingMachine;
import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.api.inventories.InternalInventory;
import appeng.api.inventories.ItemTransfer;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.AECableType;
import appeng.block.tiers.TieredAssemblerBlock;
import appeng.blockentity.crafting.IMolecularAssemblerSupportedPattern;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.crafting.CraftingEvent;
import appeng.helpers.tiers.AssemblerJob;
import appeng.menu.AutoCraftingMenu;

public class TieredAssemblerBlockEntity extends AENetworkedBlockEntity
        implements IUpgradeableObject, IGridTickable, ICraftingMachine, IPowerChannelState {
    private static final int MAX_PROGRESS = 100;

    private final CraftingTier tier;
    private final AssemblerJob[] jobs;
    private int busyJobs;
    private final IUpgradeInventory upgrades;
    private final CraftingContainer craftingInv = new TransientCraftingContainer(new AutoCraftingMenu(), 3, 3);
    private boolean powered;
    private boolean reboot = true;

    private IMolecularAssemblerSupportedPattern cachedPlan;
    private final ItemStack[] cachedInputs = new ItemStack[9];
    private List<ItemStack> cachedOutputs = List.of();

    public TieredAssemblerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.tier = ((TieredAssemblerBlock) state.getBlock()).tier();
        this.jobs = new AssemblerJob[tier.jobs()];
        Arrays.fill(cachedInputs, ItemStack.EMPTY);
        getMainNode().setIdlePowerUsage(0.0).addService(IGridTickable.class, this);
        this.upgrades = UpgradeInventories.forMachine(state.getBlock(), 5, this::saveChanges);
    }

    public CraftingTier tier() {
        return tier;
    }

    public int busyJobs() {
        return busyJobs;
    }

    @Nullable
    public AssemblerJob job(int index) {
        return jobs[index];
    }

    @Override
    public PatternContainerGroup getCraftingMachineInfo() {
        var item = getBlockState().getBlock().asItem();
        Component name = hasCustomName() ? getCustomName() : item.getDescription();
        int cards = upgrades.getInstalledUpgrades(AEItems.SPEED_CARD);
        List<Component> tooltip = cards == 0 ? List.of()
                : List.of(GuiText.CompatibleUpgrade.text(
                        Tooltips.of(AEItems.SPEED_CARD.asItem().getDescription()),
                        Tooltips.ofUnformattedNumber(cards)));
        return new PatternContainerGroup(AEItemKey.of(item), name, tooltip);
    }

    @Override
    public boolean acceptsPlans() {
        return busyJobs < jobs.length;
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] table, Direction where) {
        if (busyJobs >= jobs.length || !(details instanceof IMolecularAssemblerSupportedPattern pattern)) {
            return false;
        }
        int slot = 0;
        while (jobs[slot] != null) {
            slot++;
        }

        AssemblerJob job = new AssemblerJob(where);
        job.plan = pattern;
        pattern.fillCraftingGrid(table, job.grid::set);
        for (KeyCounter list : table) {
            list.removeZeros();
            if (!list.isEmpty()) {
                throw new IllegalStateException("Could not fill grid with some items, including "
                        + list.iterator().next());
            }
        }

        jobs[slot] = job;
        if (busyJobs++ == 0) {
            reboot = true;
            getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
        }
        saveChanges();
        return true;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 1, busyJobs == 0);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        if (busyJobs == 0) {
            return TickRateModulation.SLEEP;
        }
        int ticks = reboot ? 1 : ticksSinceLastCall;
        reboot = false;

        boolean changed = craft(ticks);
        changed |= eject();
        if (changed) {
            saveChanges();
        }
        return busyJobs == 0 ? TickRateModulation.SLEEP : TickRateModulation.FASTER;
    }

    private boolean craft(int ticks) {
        boolean changed = false;
        int crafting = 0;
        for (AssemblerJob job : jobs) {
            if (job == null) {
                continue;
            }
            if (!job.savedPattern.isEmpty()) {
                restorePlan(job);
                changed = true;
            }
            if (job.isCrafting()) {
                crafting++;
            }
        }
        IGrid grid = getMainNode().getGrid();
        if (crafting == 0 || grid == null) {
            return changed;
        }

        int speed;
        double tax;
        switch (upgrades.getInstalledUpgrades(AEItems.SPEED_CARD)) {
            case 0 -> {
                speed = 10;
                tax = 1.0;
            }
            case 1 -> {
                speed = 13;
                tax = 1.3;
            }
            case 2 -> {
                speed = 17;
                tax = 1.7;
            }
            case 3 -> {
                speed = 20;
                tax = 2.0;
            }
            case 4 -> {
                speed = 25;
                tax = 2.5;
            }
            default -> {
                speed = 50;
                tax = 5.0;
            }
        }
        double used = grid.getEnergyService().extractAEPower((double) ticks * speed * tax * crafting,
                Actionable.MODULATE, PowerMultiplier.CONFIG);
        double gain = used / tax / crafting;

        for (AssemblerJob job : jobs) {
            if (job != null && job.isCrafting()) {
                job.progress += gain;
                if (job.progress >= MAX_PROGRESS - 0.001) {
                    finish(job);
                    changed = true;
                }
            }
        }
        return changed;
    }

    private void restorePlan(AssemblerJob job) {
        if (PatternDetailsHelper.decodePattern(job.savedPattern,
                getLevel()) instanceof IMolecularAssemblerSupportedPattern pattern) {
            job.plan = pattern;
        } else {
            abort(job);
        }
        job.savedPattern = ItemStack.EMPTY;
    }

    private void abort(AssemblerJob job) {
        job.addIngredients(job.pending);
        job.grid.clear();
        job.plan = null;
    }

    private void finish(AssemblerJob job) {
        for (int i = 0; i < 9; i++) {
            craftingInv.setItem(i, job.grid.get(i));
        }
        if (job.plan != cachedPlan || !matchesCache(job)) {
            CraftingInput input = craftingInv.asCraftInput();
            ItemStack output = job.plan.assemble(input, getLevel());
            if (output.isEmpty()) {
                abort(job);
                return;
            }
            List<ItemStack> outputs = new ArrayList<>();
            outputs.add(output);
            for (ItemStack remainder : job.plan.getRemainingItems(input)) {
                if (!remainder.isEmpty()) {
                    outputs.add(remainder);
                }
            }
            cachedPlan = job.plan;
            for (int i = 0; i < 9; i++) {
                cachedInputs[i] = job.grid.get(i).copy();
            }
            cachedOutputs = outputs;
        }

        ItemStack result = cachedOutputs.get(0).copy();
        result.onCraftedBySystem(getLevel());
        CraftingEvent.fireAutoCraftingEvent(getLevel(), job.plan, result, craftingInv);
        job.pending.add(result);
        for (int i = 1; i < cachedOutputs.size(); i++) {
            job.pending.add(cachedOutputs.get(i).copy());
        }
        job.grid.clear();
        job.plan = null;
        job.progress = 0;
    }

    private boolean matchesCache(AssemblerJob job) {
        for (int i = 0; i < 9; i++) {
            if (!ItemStack.matches(job.grid.get(i), cachedInputs[i])) {
                return false;
            }
        }
        return true;
    }

    private boolean eject() {
        boolean changed = false;
        Map<Direction, ItemTransfer> targets = new EnumMap<>(Direction.class);
        Map<Direction, Set<AEItemKey>> rejected = new EnumMap<>(Direction.class);
        for (int i = 0; i < jobs.length; i++) {
            AssemblerJob job = jobs[i];
            if (job == null || job.isCrafting() || !job.savedPattern.isEmpty()) {
                continue;
            }
            if (!job.pending.isEmpty()) {
                changed |= push(job, targets, rejected);
            }
            if (job.pending.isEmpty()) {
                jobs[i] = null;
                busyJobs--;
                changed = true;
            }
        }
        return changed;
    }

    private boolean push(AssemblerJob job, Map<Direction, ItemTransfer> targets,
            Map<Direction, Set<AEItemKey>> rejected) {
        Direction side = job.pushDirection;
        ItemTransfer target = targets.computeIfAbsent(side, key -> InternalInventory.wrapExternal(getLevel(),
                worldPosition.relative(key), key.getOpposite()));
        if (target == null) {
            return false;
        }

        boolean changed = false;
        for (Iterator<ItemStack> it = job.pending.iterator(); it.hasNext();) {
            ItemStack stack = it.next();
            Set<AEItemKey> full = rejected.get(side);
            if (full != null && full.contains(AEItemKey.of(stack))) {
                continue;
            }
            ItemStack rest = target.addItems(stack.copy());
            if (rest.isEmpty()) {
                it.remove();
                changed = true;
                continue;
            }
            if (rest.getCount() != stack.getCount()) {
                stack.setCount(rest.getCount());
                changed = true;
            }
            rejected.computeIfAbsent(side, key -> new HashSet<>()).add(AEItemKey.of(stack));
        }
        return changed;
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        ListTag list = new ListTag();
        for (int i = 0; i < jobs.length; i++) {
            if (jobs[i] != null) {
                CompoundTag tag = jobs[i].save(registries);
                tag.putInt("slot", i);
                list.add(tag);
            }
        }
        data.put("jobs", list);
        upgrades.writeToNBT(data, "upgrades", registries);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        Arrays.fill(jobs, null);
        busyJobs = 0;
        for (Tag entry : data.getList("jobs", Tag.TAG_COMPOUND)) {
            CompoundTag tag = (CompoundTag) entry;
            int slot = tag.getInt("slot");
            if (slot >= 0 && slot < jobs.length && jobs[slot] == null) {
                jobs[slot] = AssemblerJob.load(tag, registries);
                busyJobs++;
            }
        }
        if (data.contains("thread0")) {
            loadMegaJobs(data, registries);
        }
        upgrades.readFromNBT(data, "upgrades", registries);
    }

    /**
     * What a MEGA Molecular Assembler of 20.2.0 was doing: four jobs with the grid and the output of each in the
     * inventory.
     */
    // TODO 1.22: Remove compat with the MEGA Molecular Assembler.
    private void loadMegaJobs(CompoundTag data, HolderLookup.Provider registries) {
        var inv = data.getCompound("inv");
        for (int i = 0; i < 4; i++) {
            var thread = data.getCompound("thread" + i);
            var job = new AssemblerJob(thread.contains("pushDirection")
                    ? Direction.from3DDataValue(thread.getInt("pushDirection"))
                    : Direction.UP);
            for (int slot = 0; slot < 9; slot++) {
                job.grid.set(slot, ItemStack.parseOptional(registries, inv.getCompound("item" + (i * 10 + slot))));
            }
            var output = ItemStack.parseOptional(registries, inv.getCompound("item" + (i * 10 + 9)));
            if (!output.isEmpty()) {
                job.pending.add(output);
            }
            job.savedPattern = ItemStack.parseOptional(registries, thread.getCompound("plan"));
            if (job.savedPattern.isEmpty() || !job.pending.isEmpty()) {
                job.savedPattern = ItemStack.EMPTY;
                job.addIngredients(job.pending);
                job.grid.clear();
            }
            if (!job.pending.isEmpty() || !job.savedPattern.isEmpty()) {
                jobs[i] = job;
                busyJobs++;
            }
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (AssemblerJob job : jobs) {
            if (job != null) {
                job.addDrops(drops);
            }
        }
        for (ItemStack upgrade : upgrades) {
            drops.add(upgrade);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        Arrays.fill(jobs, null);
        busyJobs = 0;
        upgrades.clear();
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        boolean changed = super.readFromStream(data);
        boolean wasPowered = powered;
        powered = data.readBoolean();
        return powered != wasPowered || changed;
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeBoolean(powered);
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        if (reason != IGridNodeListener.State.GRID_BOOT) {
            boolean now = false;
            IGrid grid = getMainNode().getGrid();
            if (grid != null) {
                now = getMainNode().isPowered() && grid.getEnergyService().extractAEPower(1,
                        Actionable.SIMULATE, PowerMultiplier.CONFIG) > 0.0001;
            }
            if (now != powered) {
                powered = now;
                markForUpdate();
            }
        }
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.COVERED;
    }

    @Override
    public boolean isPowered() {
        return powered;
    }

    @Override
    public boolean isActive() {
        return powered;
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }
}
