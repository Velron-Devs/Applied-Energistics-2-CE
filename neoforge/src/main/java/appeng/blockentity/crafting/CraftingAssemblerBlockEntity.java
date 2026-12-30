package appeng.blockentity.crafting;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.crafting.IPatternDetails;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.implementations.blockentities.ICraftingMachine;
import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.api.inventories.InternalInventory;
import appeng.api.inventories.ItemTransfer;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.AECableType;
import appeng.block.crafting.CraftingAssemblerBlock;
import appeng.block.crafting.CraftingAssemblerType;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.helpers.crafting.CraftResult;
import appeng.integration.modules.avaritia.AvaritiaRecipes;
import appeng.integration.modules.extendedcrafting.ExtendedRecipes;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;

/**
 * A crafting machine of another mod as a single block: an adjacent pattern provider sends it a processing pattern, it
 * checks that such a recipe exists, spends the ingredients and returns the result through the same side. The result is
 * computed when the job is accepted, so only ingredients and outputs are stored.
 */
public class CraftingAssemblerBlockEntity extends AENetworkedBlockEntity
        implements IUpgradeableObject, IGridTickable, ICraftingMachine, IPowerChannelState, InternalInventoryHost {
    private final CraftingAssemblerType machine;
    private final IUpgradeInventory upgrades;
    private final AppEngInternalInventory catalyst = new AppEngInternalInventory(this, 1, 1);

    /** Ingredients of the running job; empty once crafted. */
    private final List<GenericStack> inputs = new ArrayList<>();
    /** Results still to be crafted or ejected. */
    private final List<GenericStack> outputs = new ArrayList<>();
    private Direction pushDirection = Direction.UP;
    private double progress;
    private double energy;
    private int duration = 100;
    private boolean powered;

    public CraftingAssemblerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.machine = ((CraftingAssemblerBlock) state.getBlock()).machine();
        getMainNode().setIdlePowerUsage(0.0).addService(IGridTickable.class, this);
        this.upgrades = UpgradeInventories.forMachine(state.getBlock(), 5, this::saveChanges);
    }

    public CraftingAssemblerType machine() {
        return machine;
    }

    public AppEngInternalInventory catalyst() {
        return catalyst;
    }

    public boolean busy() {
        return !outputs.isEmpty();
    }

    /** Shown on the screen. */
    public List<GenericStack> inputs() {
        return inputs;
    }

    public List<GenericStack> outputs() {
        return outputs;
    }

    public int progressPercent() {
        return inputs.isEmpty() ? 0 : (int) (progress * 100 / duration);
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
        return !busy();
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] table, Direction where) {
        if (busy() || getLevel() == null) {
            return false;
        }
        Map<AEItemKey, Long> given = new LinkedHashMap<>();
        for (KeyCounter counter : table) {
            for (var entry : counter) {
                if (entry.getLongValue() <= 0) {
                    continue;
                }
                if (!(entry.getKey() instanceof AEItemKey key)) {
                    return false;
                }
                given.merge(key, entry.getLongValue(), Long::sum);
            }
        }
        List<GenericStack> declared = details.getOutputs();
        if (given.isEmpty() || declared.isEmpty() || !(declared.get(0).what() instanceof AEItemKey primary)) {
            return false;
        }

        Optional<CraftResult> found = solve(given, primary, declared.get(0).amount());
        // What the pattern promises has to come out of the recipe, or the network would wait forever.
        if (found.isEmpty() || !covers(found.get().outputs(), declared)) {
            return false;
        }

        CraftResult result = found.get();
        inputs.clear();
        given.forEach((key, amount) -> inputs.add(new GenericStack(key, amount)));
        outputs.addAll(result.outputs());
        energy = result.energy();
        duration = result.duration();
        progress = 0;
        pushDirection = where;
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().wakeDevice(node));
        saveChanges();
        return true;
    }

    private Optional<CraftResult> solve(Map<AEItemKey, Long> given, AEItemKey output, long count) {
        return machine.modId().equals("avaritia")
                ? AvaritiaRecipes.solve(getLevel(), machine, given, output, count)
                : ExtendedRecipes.solve(getLevel(), machine, given, catalyst.getStackInSlot(0), output, count);
    }

    private static boolean covers(List<GenericStack> produced, List<GenericStack> declared) {
        Map<AEKey, Long> left = new LinkedHashMap<>();
        produced.forEach(stack -> left.merge(stack.what(), stack.amount(), Long::sum));
        for (GenericStack stack : declared) {
            if (left.merge(stack.what(), -stack.amount(), Long::sum) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, !busy());
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        if (!busy()) {
            return TickRateModulation.SLEEP;
        }
        if (!inputs.isEmpty()) {
            craft();
        } else if (!eject()) {
            return TickRateModulation.SLOWER;
        }
        saveChanges();
        return busy() ? TickRateModulation.URGENT : TickRateModulation.SLEEP;
    }

    private void craft() {
        IGrid grid = getMainNode().getGrid();
        if (grid == null) {
            return;
        }
        // Same speeds and power surcharge as the AE2 molecular assembler.
        int cards = Math.min(upgrades.getInstalledUpgrades(AEItems.SPEED_CARD), 5);
        int speed = new int[] { 10, 13, 17, 20, 25, 50 }[cards];
        double tax = new double[] { 1.0, 1.3, 1.7, 2.0, 2.5, 5.0 }[cards];
        double costPerProgress = tax + energy / duration;
        double step = Math.min(speed, duration - progress);
        double used = grid.getEnergyService().extractAEPower(step * costPerProgress, Actionable.MODULATE,
                PowerMultiplier.CONFIG);
        progress += used / costPerProgress;
        // Margin for rounding.
        if (progress >= duration - 0.001) {
            inputs.clear();
            progress = 0;
        }
    }

    private ItemStack insertIntoNetwork(ItemStack stack) {
        IGrid grid = getMainNode().getGrid();
        AEItemKey key = AEItemKey.of(stack);
        if (grid == null || key == null) {
            return stack;
        }
        long inserted = grid.getStorageService().getInventory().insert(key, stack.getCount(), Actionable.MODULATE,
                IActionSource.ofMachine(this));
        return inserted >= stack.getCount()
                ? ItemStack.EMPTY
                : stack.copyWithCount(stack.getCount() - (int) inserted);
    }

    /** @return true if anything left the machine */
    private boolean eject() {
        ItemTransfer target = InternalInventory.wrapExternal(getLevel(), worldPosition.relative(pushDirection),
                pushDirection.getOpposite());
        boolean changed = false;
        for (var it = outputs.listIterator(); it.hasNext();) {
            GenericStack stack = it.next();
            AEItemKey key = (AEItemKey) stack.what();
            long left = stack.amount();
            while (left > 0) {
                ItemStack part = key.toStack((int) Math.min(left, key.getMaxStackSize()));
                ItemStack rest = target != null
                        ? target.addItems(part.copy())
                        : insertIntoNetwork(part.copy());
                int moved = part.getCount() - rest.getCount();
                left -= moved;
                changed |= moved > 0;
                if (!rest.isEmpty()) {
                    break;
                }
            }
            if (left <= 0) {
                it.remove();
            } else if (left != stack.amount()) {
                it.set(new GenericStack(key, left));
            }
        }
        return changed;
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.put("inputs", write(inputs, registries));
        data.put("outputs", write(outputs, registries));
        data.putByte("dir", (byte) pushDirection.get3DDataValue());
        data.putDouble("progress", progress);
        data.putDouble("energy", energy);
        data.putInt("duration", duration);
        catalyst.writeToNBT(data, "catalyst", registries);
        upgrades.writeToNBT(data, "upgrades", registries);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        read(inputs, data.getList("inputs", Tag.TAG_COMPOUND), registries);
        read(outputs, data.getList("outputs", Tag.TAG_COMPOUND), registries);
        pushDirection = Direction.from3DDataValue(data.getByte("dir"));
        progress = data.getDouble("progress");
        energy = data.getDouble("energy");
        duration = Math.max(1, data.getInt("duration"));
        catalyst.readFromNBT(data, "catalyst", registries);
        upgrades.readFromNBT(data, "upgrades", registries);
    }

    private static ListTag write(List<GenericStack> stacks, HolderLookup.Provider registries) {
        ListTag list = new ListTag();
        stacks.forEach(stack -> list.add(GenericStack.writeTag(registries, stack)));
        return list;
    }

    private static void read(List<GenericStack> stacks, ListTag list, HolderLookup.Provider registries) {
        stacks.clear();
        for (int i = 0; i < list.size(); i++) {
            GenericStack stack = GenericStack.readTag(registries, list.getCompound(i));
            if (stack != null && stack.what() instanceof AEItemKey) {
                stacks.add(stack);
            }
        }
    }

    @Override
    public void saveChangedInventory(AppEngInternalInventory inventory) {
        saveChanges();
    }

    @Override
    public boolean isClientSide() {
        return getLevel() != null && getLevel().isClientSide();
    }

    /** An unfinished job drops its ingredients, a finished one its results. */
    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (GenericStack stack : inputs.isEmpty() ? outputs : inputs) {
            stack.what().addDrops(stack.amount(), drops, level, pos);
        }
        drops.add(catalyst.getStackInSlot(0));
        for (ItemStack upgrade : upgrades) {
            drops.add(upgrade);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        inputs.clear();
        outputs.clear();
        catalyst.clear();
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
