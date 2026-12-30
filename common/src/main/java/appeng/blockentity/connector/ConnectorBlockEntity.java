package appeng.blockentity.connector;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNodeListener;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.block.connector.ConnectorBlock;
import appeng.block.connector.ConnectorType;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.core.localization.ConnectorText;
import appeng.me.storage.connector.ConnectorStorage;
import appeng.me.storage.connector.InventorySet;

/**
 * Connects to ME cables like any other device (needs a channel) and mounts the inventories around it directly as ME
 * storage. It does not tick.
 */
public class ConnectorBlockEntity extends AENetworkedBlockEntity implements IStorageProvider {
    private final InventorySet inventories = new InventorySet(this);
    private final ConnectorStorage storage = new ConnectorStorage(inventories,
            () -> getBlockState().getBlock().getName());
    private boolean wasActive;

    public ConnectorBlockEntity(BlockEntityType<ConnectorBlockEntity> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode()
                .setFlags(GridFlags.REQUIRE_CHANNEL)
                .addService(IStorageProvider.class, this);
    }

    public ConnectorType connectorType() {
        return ((ConnectorBlock) getBlockState().getBlock()).type();
    }

    /** Only an online connector reserves and reads inventories. */
    public boolean isOnline() {
        return !isRemoved() && getMainNode().isActive();
    }

    @Override
    public void onReady() {
        if (level != null && !level.isClientSide) {
            getMainNode().setIdlePowerUsage(AEConfig.instance().getConnectorIdlePower());
        }
        super.onReady();
    }

    @Override
    public void clearRemoved() {
        super.clearRemoved();
        inventories.revive();
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        inventories.dispose();
        wasActive = false;
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        inventories.dispose();
        wasActive = false;
    }

    @Override
    public void mountInventories(IStorageMounts mounts) {
        if (getMainNode().isActive()) {
            mounts.mount(storage, 0);
        }
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        if (level == null || level.isClientSide) {
            return;
        }
        boolean active = getMainNode().isActive();
        if (active != wasActive) {
            wasActive = active;
            if (active) {
                inventories.markTopologyDirty();
            } else {
                inventories.release();
            }
            IStorageProvider.requestUpdate(getMainNode());
        }
    }

    /** What this connector has mounted. */
    public InventorySet.Usage usage() {
        return inventories.usage();
    }

    /** Right-clicking also rescans, which fixes blocks changed without block updates (e.g. WorldEdit). */
    public Component describeUsage() {
        if (!isOnline()) {
            return ConnectorText.UsageOffline.text();
        }
        inventories.markTopologyDirty();
        var usage = inventories.usage();
        var message = ConnectorText.Usage.text(usage.usedSlots(), usage.slots(), usage.inventories(),
                usage.itemTypes());
        if (usage.duplicates() > 0) {
            message.append(". ").append(ConnectorText.Duplicates.text(usage.duplicates()));
        }
        return message;
    }
}
