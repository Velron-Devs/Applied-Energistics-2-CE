/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.blockentity.multiplier;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnit;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.MEStorage;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.block.multiplier.MachineBlock;
import appeng.block.multiplier.MachineState;
import appeng.block.multiplier.MultiplierTier;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.core.definitions.AEItems;
import appeng.me.helpers.MachineSource;
import appeng.util.ConfigManager;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Common part of the multiplier and the processing machine. Power comes from the internal buffer (fed with FE) and the
 * network. Products go into the network, or into adjacent containers; what fits nowhere waits in the output slots.
 */
public abstract class PoweredMachineBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, IUpgradeableObject, IConfigurableObject, MachineState {

    public static final int STATUS_IDLE = 0;
    public static final int STATUS_WORKING = 1;
    public static final int STATUS_NO_POWER = 2;
    public static final int STATUS_OUTPUT_FULL = 3;
    public static final int STATUS_NEED_SEEDS = 4;
    public static final int STATUS_REDSTONE = 5;

    public static final int UPGRADE_SLOTS = 8;

    private final IUpgradeInventory upgrades;
    private final ConfigManager configManager = new ConfigManager(this::onSettingsChanged);
    private boolean working;
    protected int status = STATUS_IDLE;
    /** AE used in the last working tick. */
    protected double powerDraw;

    protected PoweredMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode()
                .setFlags(GridFlags.REQUIRE_CHANNEL)
                .addService(IGridTickable.class, this);
        setInternalMaxPower(baseMaxPower());
        setInternalPublicPowerStorage(false);
        this.upgrades = UpgradeInventories.forMachine(state.getBlock(), UPGRADE_SLOTS, this::onSettingsChanged);
        this.configManager.registerSetting(Settings.AUTO_EXPORT, YesNo.NO);
        this.configManager.registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
    }

    public MultiplierTier tier() {
        return getBlockState().getBlock() instanceof MachineBlock<?> block ? block.tier() : MultiplierTier.BASIC;
    }

    private double baseMaxPower() {
        return PowerUnit.FE.convertTo(PowerUnit.AE, tier().energyCapacityFe);
    }

    protected abstract AppEngInternalInventory inputs();

    protected abstract AppEngInternalInventory outputs();

    /** Whether pipes may put items into the input slots. */
    protected abstract boolean acceptsExternalInput();

    /** Advances the machine by one tick and sets {@link #status}. */
    protected abstract void work(ServerLevel level);

    private InternalInventory internal;
    private InternalInventory exposed;

    @Override
    public InternalInventory getInternalInventory() {
        if (internal == null) {
            internal = new CombinedInternalInventory(inputs(), outputs());
        }
        return internal;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        if (exposed == null) {
            var outputsOnly = new FilteredInternalInventory(outputs(), new IAEItemFilter() {
                @Override
                public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
                    return false;
                }
            });
            exposed = !acceptsExternalInput() ? outputsOnly
                    : new CombinedInternalInventory(new FilteredInternalInventory(inputs(), new IAEItemFilter() {
                        @Override
                        public boolean allowExtract(InternalInventory inv, int slot, int amount) {
                            return false;
                        }
                    }), outputsOnly);
        }
        return exposed;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        saveChanges();
        alert();
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Override
    public IConfigManager getConfigManager() {
        return configManager;
    }

    private void onSettingsChanged() {
        saveChanges();
        alert();
    }

    private void alert() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    public boolean pushesToSides() {
        return configManager.getSetting(Settings.AUTO_EXPORT) == YesNo.YES;
    }

    public void togglePushToSides() {
        configManager.putSetting(Settings.AUTO_EXPORT, pushesToSides() ? YesNo.NO : YesNo.YES);
    }

    @Override
    public boolean isWorking() {
        return working;
    }

    public int status() {
        return status;
    }

    public double powerDraw() {
        return powerDraw;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        if (!(getLevel() instanceof ServerLevel level)) {
            return TickRateModulation.IDLE;
        }
        if (allowedByRedstone(level)) {
            work(level);
        } else {
            status = STATUS_REDSTONE;
        }
        exportOutputs(level);
        boolean nowWorking = status == STATUS_WORKING;
        if (nowWorking != working) {
            working = nowWorking;
            markForUpdate();
        }
        return working ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }

    private boolean allowedByRedstone(Level level) {
        if (!upgrades.isInstalled(AEItems.REDSTONE_CARD)) {
            return true;
        }
        var mode = configManager.getSetting(Settings.REDSTONE_CONTROLLED);
        if (mode == RedstoneMode.IGNORE) {
            return true;
        }
        return level.hasNeighborSignal(worldPosition) == (mode != RedstoneMode.LOW_SIGNAL);
    }

    /** 1 without cards of this kind, 10 with all four of them. */
    protected double cardFactor(net.minecraft.world.level.ItemLike card) {
        return Math.pow(10, upgrades.getInstalledUpgrades(card) / 4.0);
    }

    /**
     * Pays up to one tick worth of power.
     *
     * @return the paid fraction, so a lack of power slows the machine down instead of stopping it
     */
    protected double drawPower(double fePerTick) {
        double cost = PowerUnit.FE.convertTo(PowerUnit.AE, fePerTick);
        if (cost <= 0) {
            return 0;
        }
        double paid = extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
        var grid = getMainNode().getGrid();
        if (paid < cost && grid != null && getMainNode().isActive()) {
            paid += grid.getEnergyService().extractAEPower(cost - paid, Actionable.MODULATE, PowerMultiplier.CONFIG);
        }
        powerDraw = paid;
        double fraction = Math.min(1, paid / cost);
        return fraction > 0.0001 ? fraction : 0;
    }

    @Nullable
    private MEStorage network() {
        var grid = getMainNode().getGrid();
        return grid != null && getMainNode().isActive() ? grid.getStorageService().getInventory() : null;
    }

    private IActionSource source() {
        return new MachineSource(this);
    }

    /** Whether the whole stack, which may exceed the maximum stack size, fits into the network and the slot. */
    protected boolean fits(ItemStack stack, InternalInventory slots) {
        var network = network();
        long left = stack.getCount();
        if (network != null && !pushesToSides()) {
            left -= network.insert(AEItemKey.of(stack), left, Actionable.SIMULATE, source());
        }
        return left <= 0 || slots.addItems(stack.copyWithCount((int) left), true).isEmpty();
    }

    /** Only call after {@link #fits}. */
    protected void store(ItemStack stack, InternalInventory slots) {
        var network = network();
        int left = stack.getCount();
        if (network != null && !pushesToSides()) {
            left -= (int) network.insert(AEItemKey.of(stack), left, Actionable.MODULATE, source());
        }
        if (left > 0) {
            slots.addItems(stack.copyWithCount(left));
        }
    }

    private void exportOutputs(ServerLevel level) {
        var network = network();
        var outputs = outputs();
        for (int slot = 0; slot < outputs.size(); slot++) {
            var stack = outputs.getStackInSlot(slot);
            if (stack.isEmpty()) {
                continue;
            }
            var left = stack.copy();
            if (network != null && !pushesToSides()) {
                left.shrink((int) network.insert(AEItemKey.of(left), left.getCount(), Actionable.MODULATE, source()));
            } else {
                for (var side : Direction.values()) {
                    var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(side),
                            side.getOpposite());
                    if (handler != null && !left.isEmpty()) {
                        left = ItemHandlerHelper.insertItemStacked(handler, left, false);
                    }
                }
            }
            if (left.getCount() != stack.getCount()) {
                outputs.setItemDirect(slot, left);
                saveChanges();
            }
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

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        configManager.writeToNBT(data, registries);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        configManager.readFromNBT(data, registries);
    }
}
