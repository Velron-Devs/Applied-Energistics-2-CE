package appeng.integration.modules.occultism.summoner;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.api.ids.AEComponents;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.util.IConfigManager;
import appeng.api.util.IConfigurableObject;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.helpers.IConfigInvHost;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSoulKeyType;
import appeng.integration.modules.occultism.MobSouls;
import appeng.util.ConfigInventory;
import appeng.util.Platform;
import appeng.util.SettingsFrom;

/**
 * Gives a redstone signal depending on how many souls of a mob the network has.
 */
public class SoulEmitterBlockEntity extends AENetworkedBlockEntity
        implements IConfigurableObject, IConfigInvHost, IGridTickable {
    private static final int CHECK_INTERVAL = 10;

    private final ConfigInventory filter = ConfigInventory.configTypes(1)
            .supportedType(MobSoulKeyType.INSTANCE)
            .slotFilter(key -> key instanceof MobSoulKey soul && MobSouls.hasSoul(soul.getEntityType()))
            .changeListener(this::onChanged)
            .build();
    private final IConfigManager config = IConfigManager.builder(this::onChanged)
            .registerSetting(Settings.REDSTONE_EMITTER, RedstoneMode.HIGH_SIGNAL)
            .build();
    private long threshold = 1;
    private long amount;

    public SoulEmitterBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .setIdlePowerUsage(0.5)
                .addService(IGridTickable.class, this);
    }

    private void onChanged() {
        saveChanges();
        update();
    }

    public long getThreshold() {
        return threshold;
    }

    public void setThreshold(long threshold) {
        this.threshold = Math.max(0, threshold);
        onChanged();
    }

    /** As of the last check. */
    public long getAmount() {
        return amount;
    }

    @Nullable
    private MobSoulKey getSoul() {
        return filter.getKey(0) instanceof MobSoulKey soul ? soul : null;
    }

    private void update() {
        if (!(level instanceof ServerLevel) || isRemoved() || !level.isLoaded(worldPosition)
                || !getBlockState().hasProperty(SoulEmitterBlock.POWERED)) {
            return;
        }
        var soul = getSoul();
        var grid = getMainNode().getGrid();
        var powered = false;
        amount = 0;
        if (soul != null && grid != null && getMainNode().isActive()) {
            amount = grid.getStorageService().getCachedInventory().get(soul);
            // As the level emitter does
            powered = config.getSetting(Settings.REDSTONE_EMITTER) == RedstoneMode.HIGH_SIGNAL
                    ? amount >= threshold
                    : amount < threshold;
        }
        if (getBlockState().getValue(SoulEmitterBlock.POWERED) != powered) {
            level.setBlockAndUpdate(worldPosition, getBlockState().setValue(SoulEmitterBlock.POWERED, powered));
            // It also powers the blocks around it
            Platform.notifyBlocksOfNeighbors(level, worldPosition);
        }
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(CHECK_INTERVAL, CHECK_INTERVAL, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        update();
        return TickRateModulation.SAME;
    }

    @Override
    public ConfigInventory getConfig() {
        return filter;
    }

    @Override
    public IConfigManager getConfigManager() {
        return config;
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.MEMORY_CARD) {
            builder.set(AEComponents.EXPORTED_LEVEL_EMITTER_VALUE, threshold);
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
        super.importSettings(mode, input, player);
        var exported = input.get(AEComponents.EXPORTED_LEVEL_EMITTER_VALUE);
        if (exported != null) {
            setThreshold(exported);
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        filter.writeToChildTag(data, "filter", registries);
        config.writeToNBT(data, registries);
        data.putLong("threshold", threshold);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        filter.readFromChildTag(data, "filter", registries);
        config.readFromNBT(data, registries);
        threshold = data.getLong("threshold");
    }
}
