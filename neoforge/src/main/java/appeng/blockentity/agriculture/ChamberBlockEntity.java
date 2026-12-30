package appeng.blockentity.agriculture;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.client.render.effects.ParticleTypes;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.me.helpers.MachineSource;
import appeng.util.ConfigManager;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Produces things from a template item that is never consumed. Power comes from the internal buffer (fed with FE) first
 * and from the network for the rest. Products go into the network, or into the containers on the chosen sides.
 */
public abstract class ChamberBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, IUpgradeableObject, IConfigurableObject, IPowerChannelState {

    public static final int STATUS_IDLE = 0;
    public static final int STATUS_WORKING = 1;
    public static final int STATUS_MISSING = 2;

    private static final int BASE_INTERVAL = 200;
    private static final double POWER_COST = 200;
    private static final double MAX_POWER = 2_000_000;

    private final AppEngInternalInventory template = new AppEngInternalInventory(this, 1, 1, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return isValidTemplate(stack);
        }
    });
    private final IUpgradeInventory upgrades;
    private final ConfigManager configManager = new ConfigManager(this::onConfigChanged);
    private final Set<Direction> outputSides = EnumSet.allOf(Direction.class);
    private boolean powered;
    private int tickCounter;

    protected ChamberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode()
                .setFlags(GridFlags.REQUIRE_CHANNEL)
                .addService(IGridTickable.class, this);
        setInternalMaxPower(MAX_POWER);
        setInternalPublicPowerStorage(false);
        this.upgrades = UpgradeInventories.forMachine(state.getBlock(), AgricultureModule.UPGRADE_SLOTS,
                this::onUpgradesChanged);
        this.configManager.registerSetting(Settings.AUTO_EXPORT, YesNo.NO);
    }

    public abstract MenuType<?> menuType();

    public abstract boolean isValidTemplate(ItemStack stack);

    /** The card that triples the output, once per installed card. */
    protected abstract ItemStack amplifierCard();

    /** The products of one cycle before amplification, empty if the template produces nothing. */
    protected abstract List<GenericStack> products(ServerLevel level, ItemStack templateStack);

    /** Whether everything this machine consumes besides power is there. */
    protected boolean hasIngredients(@Nullable MEStorage network, IActionSource source) {
        return true;
    }

    protected void consumeIngredients(@Nullable MEStorage network, IActionSource source) {
    }

    public AppEngInternalInventory template() {
        return template;
    }

    @Override
    public InternalInventory getInternalInventory() {
        return template;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return InternalInventory.empty();
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        saveChanges();
        // The template is shown inside the block
        if (!isClientSide()) {
            markForUpdate();
        }
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Override
    public IConfigManager getConfigManager() {
        return configManager;
    }

    private void onConfigChanged() {
        saveChanges();
    }

    private void onUpgradesChanged() {
        saveChanges();
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    public boolean pushesToSides() {
        return configManager.getSetting(Settings.AUTO_EXPORT) == YesNo.YES;
    }

    public void setPushesToSides(boolean push) {
        configManager.putSetting(Settings.AUTO_EXPORT, push ? YesNo.YES : YesNo.NO);
    }

    public int outputSideMask() {
        int mask = 0;
        for (var side : outputSides) {
            mask |= 1 << side.get3DDataValue();
        }
        return mask;
    }

    public void setOutputSideMask(int mask) {
        readOutputSides(mask);
        saveChanges();
    }

    private void readOutputSides(int mask) {
        outputSides.clear();
        for (var side : Direction.values()) {
            if ((mask & 1 << side.get3DDataValue()) != 0) {
                outputSides.add(side);
            }
        }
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
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        if (reason == IGridNodeListener.State.GRID_BOOT) {
            return;
        }
        var grid = getMainNode().getGrid();
        boolean newState = grid != null && getMainNode().isPowered()
                && grid.getEnergyService().extractAEPower(1, Actionable.SIMULATE, PowerMultiplier.CONFIG) > 0.0001;
        if (newState != powered) {
            powered = newState;
            markForUpdate();
        }
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        tickCounter += ticksSinceLastCall;
        if (getLevel() instanceof ServerLevel level && tickCounter >= interval()) {
            tickCounter = 0;
            runCycle(level);
        }
        return TickRateModulation.IDLE;
    }

    /** 10 seconds, down to 1 second with both acceleration cards. */
    private int interval() {
        int cards = upgrades.getInstalledUpgrades(AEItems.SPEED_CARD);
        return Math.max(1, (int) Math.round(BASE_INTERVAL * Math.pow(0.1, cards / 2.0)));
    }

    private long amplification() {
        long multiplier = 1;
        for (int i = upgrades.getInstalledUpgrades(amplifierCard().getItem()); i > 0; i--) {
            multiplier *= 3;
        }
        return multiplier;
    }

    @Nullable
    private MEStorage network() {
        var grid = getMainNode().getGrid();
        return grid != null && getMainNode().isActive() ? grid.getStorageService().getInventory() : null;
    }

    /** Draws the cost of one cycle, either all of it or nothing. */
    private boolean drawPower(Actionable mode) {
        double buffered = extractAEPower(POWER_COST, Actionable.SIMULATE, PowerMultiplier.CONFIG);
        double missing = POWER_COST - buffered;
        var grid = getMainNode().getGrid();
        boolean useGrid = missing > 0.01 && grid != null && getMainNode().isActive();
        double fromGrid = useGrid
                ? grid.getEnergyService().extractAEPower(missing, Actionable.SIMULATE, PowerMultiplier.CONFIG)
                : 0;
        if (buffered + fromGrid < POWER_COST - 0.01) {
            return false;
        }
        if (mode == Actionable.MODULATE) {
            extractAEPower(buffered, Actionable.MODULATE, PowerMultiplier.CONFIG);
            if (useGrid) {
                grid.getEnergyService().extractAEPower(missing, Actionable.MODULATE, PowerMultiplier.CONFIG);
            }
        }
        return true;
    }

    private void runCycle(ServerLevel level) {
        var stack = template.getStackInSlot(0);
        if (stack.isEmpty()) {
            return;
        }
        var network = network();
        boolean toSides = network == null || pushesToSides();
        if (toSides && outputSides.isEmpty()) {
            return;
        }
        var source = new MachineSource(this);
        if (!hasIngredients(network, source) || !drawPower(Actionable.SIMULATE)) {
            return;
        }
        var products = products(level, stack);
        if (products.isEmpty()) {
            return;
        }
        drawPower(Actionable.MODULATE);
        consumeIngredients(network, source);

        long multiplier = amplification();
        for (var product : products) {
            long amount = product.amount() * multiplier;
            if (!toSides) {
                network.insert(product.what(), amount, Actionable.MODULATE, source);
            } else if (product.what() instanceof AEItemKey item) {
                pushItems(level, item, amount);
            } else if (product.what() instanceof AEFluidKey fluid) {
                pushFluid(level, fluid, amount);
            }
        }

        level.sendParticles(ParticleTypes.CRAFTING, worldPosition.getX() + 0.5, worldPosition.getY() + 0.5,
                worldPosition.getZ() + 0.5, 8, 0.4, 0.4, 0.4, 0.05);
        saveChanges();
    }

    /** Whatever does not fit is lost. */
    private void pushItems(ServerLevel level, AEItemKey key, long amount) {
        for (var side : outputSides) {
            var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, worldPosition.relative(side),
                    side.getOpposite());
            while (handler != null && amount > 0) {
                int batch = (int) Math.min(amount, key.getMaxStackSize());
                int inserted = batch
                        - ItemHandlerHelper.insertItemStacked(handler, key.toStack(batch), false).getCount();
                if (inserted <= 0) {
                    break;
                }
                amount -= inserted;
            }
        }
    }

    private void pushFluid(ServerLevel level, AEFluidKey key, long amount) {
        for (var side : outputSides) {
            var handler = level.getCapability(Capabilities.FluidHandler.BLOCK, worldPosition.relative(side),
                    side.getOpposite());
            if (handler != null && amount > 0) {
                amount -= handler.fill(key.toStack((int) Math.min(amount, Integer.MAX_VALUE)),
                        net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction.EXECUTE);
            }
        }
    }

    public int status() {
        if (!(getLevel() instanceof ServerLevel level)) {
            return STATUS_IDLE;
        }
        var stack = template.getStackInSlot(0);
        if (stack.isEmpty() || products(level, stack).isEmpty()) {
            return STATUS_IDLE;
        }
        var network = network();
        return hasIngredients(network, new MachineSource(this)) && drawPower(Actionable.SIMULATE) ? STATUS_WORKING
                : STATUS_MISSING;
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
        data.putInt("outputSides", outputSideMask());
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        configManager.readFromNBT(data, registries);
        if (data.contains("outputSides")) {
            readOutputSides(data.getInt("outputSides"));
        }
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        boolean changed = super.readFromStream(data);
        boolean oldPowered = powered;
        powered = data.readBoolean();
        template.setItemDirect(0, ItemStack.OPTIONAL_STREAM_CODEC.decode(data));
        return changed || oldPowered != powered;
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeBoolean(powered);
        ItemStack.OPTIONAL_STREAM_CODEC.encode(data, template.getStackInSlot(0));
    }
}
