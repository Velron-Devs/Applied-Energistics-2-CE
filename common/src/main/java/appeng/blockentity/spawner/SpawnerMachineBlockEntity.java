/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.blockentity.spawner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEKey;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.block.spawner.SpawnerMachineBlock;
import appeng.blockentity.grid.AENetworkedPoweredBlockEntity;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.helpers.patternprovider.PatternProviderTarget;
import appeng.me.helpers.MachineSource;
import appeng.util.inv.AppEngInternalInventory;

/**
 * Shared parts of the spawner machines: a private power buffer fed by FE (or topped up from the grid), upgrade slots
 * and the choice between outputting into the network or into adjacent containers.
 */
public abstract class SpawnerMachineBlockEntity extends AENetworkedPoweredBlockEntity
        implements IGridTickable, IUpgradeableObject {
    private static final double MAX_POWER = 2_000_000;

    private final IUpgradeInventory upgrades;
    private final Set<Direction> outputSides = EnumSet.allOf(Direction.class);
    protected final IActionSource source = new MachineSource(this);
    private boolean exportToNetwork = true;
    @Nullable
    private List<PatternProviderTarget> adjacentTargets;
    private long adjacentTargetsTime;

    protected SpawnerMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, int upgradeSlots) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL).addService(IGridTickable.class, this);
        upgrades = UpgradeInventories.forMachine(state.getBlock(), upgradeSlots, this::onUpgradesChanged);
        setInternalMaxPower(MAX_POWER);
        setInternalPublicPowerStorage(false);
    }

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    private void onUpgradesChanged() {
        saveChanges();
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    @Override
    public InternalInventory getInternalInventory() {
        return InternalInventory.empty();
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        saveChanges();
    }

    // ===== Ticking =====

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 5, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        if (getLevel() instanceof ServerLevel serverLevel && serverLevel.isLoaded(worldPosition)) {
            serverTick(serverLevel, ticksSinceLastCall);
        }
        return TickRateModulation.IDLE;
    }

    protected abstract void serverTick(ServerLevel level, int ticksSinceLastCall);

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        updateOnlineState();
    }

    protected boolean isOnline() {
        return getMainNode().isActive();
    }

    protected void updateOnlineState() {
        if (level == null || level.isClientSide() || isRemoved()
                || !level.isLoaded(worldPosition)) {
            // Reading the block of a chunk that is being unloaded would load it again
            return;
        }
        var state = level.getBlockState(worldPosition);
        if (state.getBlock() == getBlockState().getBlock()) {
            var online = isOnline();
            if (state.getValue(SpawnerMachineBlock.ONLINE) != online) {
                level.setBlockAndUpdate(worldPosition, state.setValue(SpawnerMachineBlock.ONLINE, online));
            }
        }
    }

    // ===== Power =====

    @Nullable
    protected IGrid activeGrid() {
        var grid = getMainNode().getGrid();
        return grid != null && getMainNode().isActive() ? grid : null;
    }

    /** Whether the buffer and the grid together can pay. */
    protected boolean hasPower(double cost) {
        var available = extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG);
        var grid = activeGrid();
        if (cost - available > 1 && grid != null) {
            available += grid.getEnergyService().extractAEPower(cost - available, Actionable.SIMULATE,
                    PowerMultiplier.CONFIG);
        }
        return available >= cost - 1;
    }

    /** Takes power from the buffer first and the grid for the rest. Takes nothing if there is not enough. */
    protected boolean consumePower(double cost) {
        if (!hasPower(cost)) {
            return false;
        }
        var deficit = cost - extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
        var grid = activeGrid();
        if (deficit > 1 && grid != null) {
            grid.getEnergyService().extractAEPower(deficit, Actionable.MODULATE, PowerMultiplier.CONFIG);
        }
        return true;
    }

    // ===== Output =====

    public boolean isExportToNetwork() {
        return exportToNetwork;
    }

    public void toggleExportToNetwork() {
        exportToNetwork = !exportToNetwork;
        onOutputChanged();
    }

    public Set<Direction> getOutputSides() {
        return outputSides;
    }

    public void toggleOutputSide(Direction side) {
        if (!outputSides.remove(side)) {
            outputSides.add(side);
        }
        onOutputChanged();
    }

    public void clearOutputSides() {
        outputSides.clear();
        onOutputChanged();
    }

    private void onOutputChanged() {
        adjacentTargets = null;
        saveChanges();
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    /**
     * Sends a product to the network, or to the adjacent containers if the machine is set to do so or has no network.
     * Whatever does not fit is voided.
     */
    protected void output(AEKey key, long amount) {
        var grid = activeGrid();
        if (grid != null && exportToNetwork) {
            grid.getStorageService().getInventory().insert(key, amount, Actionable.MODULATE, source);
        } else {
            exportToAdjacent(key, amount);
        }
    }

    /**
     * @return How much the adjacent containers on the enabled sides took.
     */
    protected long exportToAdjacent(AEKey key, long amount) {
        long exported = 0;
        for (var target : getAdjacentTargets()) {
            if (exported >= amount) {
                break;
            }
            exported += target.insert(key, amount - exported, Actionable.MODULATE);
        }
        return exported;
    }

    private List<PatternProviderTarget> getAdjacentTargets() {
        // A work cycle may have hundreds of products
        var now = level.getGameTime();
        if (adjacentTargets == null || adjacentTargetsTime != now) {
            adjacentTargets = new ArrayList<>();
            adjacentTargetsTime = now;
            for (var side : outputSides) {
                var pos = worldPosition.relative(side);
                if (level.isLoaded(pos)) {
                    var target = PatternProviderTarget.get(level, pos, level.getBlockEntity(pos), side.getOpposite(),
                            source);
                    if (target != null) {
                        adjacentTargets.add(target);
                    }
                }
            }
        }
        return adjacentTargets;
    }

    /** Looting cards multiply each other. Only the three best ones count. */
    protected long getLootingMultiplier() {
        var multipliers = new ArrayList<Long>();
        addMultipliers(multipliers, SpawnerModule.ULTIMATE_LOOTING_CARD.get(), 9);
        addMultipliers(multipliers, SpawnerModule.COMPRESSED_LOOTING_CARD.get(), 6);
        addMultipliers(multipliers, SpawnerModule.LOOTING_CARD.get(), 2);
        multipliers.sort(Collections.reverseOrder());
        long result = 1;
        for (var i = 0; i < Math.min(3, multipliers.size()); i++) {
            result *= multipliers.get(i);
        }
        return result;
    }

    private void addMultipliers(List<Long> multipliers, Item card, long value) {
        for (var i = 0; i < upgrades.getInstalledUpgrades(card); i++) {
            multipliers.add(value);
        }
    }

    // ===== Persistence =====

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        data.putBoolean("exportToNetwork", exportToNetwork);
        var mask = 0;
        for (var side : outputSides) {
            mask |= 1 << side.ordinal();
        }
        data.putByte("outputSides", (byte) mask);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        if (data.contains("outputSides")) {
            exportToNetwork = data.getBoolean("exportToNetwork");
            var mask = data.getByte("outputSides");
            outputSides.clear();
            for (var side : Direction.values()) {
                if ((mask & 1 << side.ordinal()) != 0) {
                    outputSides.add(side);
                }
            }
        }
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        upgrades.forEach(drops::add);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
    }
}
