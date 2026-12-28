package appeng.blockentity.networking;

import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.components.TransceiverLink;
import appeng.api.ids.AEComponents;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridConnection;
import appeng.api.networking.IGridNode;
import appeng.api.util.AECableType;
import appeng.block.IOwnerAwareBlockEntity;
import appeng.block.networking.WirelessTransceiverBlock;
import appeng.blockentity.ServerTickingBlockEntity;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.me.transceiver.TransceiverRegistry;
import appeng.util.SettingsFrom;

/**
 * Joins parts of an ME network without cables. A receiver creates a grid connection to the sender that has the same
 * owner and frequency name. The connection has the capacity of a dense cable and only exists while both ends are
 * loaded.
 */
public class WirelessTransceiverBlockEntity extends AENetworkedBlockEntity
        implements ServerTickingBlockEntity, IOwnerAwareBlockEntity {

    public static final int MAX_FREQUENCY_LENGTH = 24;

    private static final int UPDATE_INTERVAL = 10;

    public enum Status {
        NO_FREQUENCY,
        NO_SENDER,
        DUPLICATE_SENDER,
        OTHER_DIMENSION,
        NO_RECEIVERS,
        LINKED
    }

    @Nullable
    private UUID owner;
    private String frequency = "";
    private boolean sender;

    /**
     * Only receivers own a connection.
     */
    @Nullable
    private IGridConnection connection;
    private Status status = Status.NO_FREQUENCY;
    private int linkedReceivers;
    private double idleDrain = -1;

    public WirelessTransceiverBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
        this.getMainNode().setFlags(GridFlags.DENSE_CAPACITY);
        updatePowerUsage(false);
    }

    @Override
    public void onReady() {
        super.onReady();
        if (!isClientSide()) {
            updatePowerUsage(false);
            TransceiverRegistry.add(this);
        }
    }

    @Override
    public void onChunkUnloaded() {
        if (!isClientSide()) {
            shutdownLinks();
        }
        super.onChunkUnloaded();
    }

    @Override
    public void setRemoved() {
        if (!isClientSide()) {
            shutdownLinks();
        }
        super.setRemoved();
    }

    /**
     * Drops the wireless link and stops being reachable until this block entity is readied again.
     */
    public void shutdownLinks() {
        TransceiverRegistry.remove(this);
        disconnect();
    }

    @Override
    public void serverTick() {
        if (level != null && (level.getGameTime() + worldPosition.hashCode()) % UPDATE_INTERVAL == 0) {
            updateLink();
        }
    }

    private void updateLink() {
        var node = getMainNode().getNode();
        if (node == null) {
            return;
        }

        if (sender) {
            updateSenderStatus(node);
        } else {
            updateReceiverLink(node);
        }

        var state = getBlockState();
        if (state.getBlock() instanceof WirelessTransceiverBlock block
                && block.getBlockEntityBlockState(state, this) != state) {
            markForUpdate();
        }
    }

    private void updateSenderStatus(IGridNode node) {
        linkedReceivers = 0;
        if (frequency.isEmpty()) {
            status = Status.NO_FREQUENCY;
        } else if (TransceiverRegistry.findSender(owner, frequency) != this) {
            status = Status.DUPLICATE_SENDER;
        } else {
            for (var receiver : TransceiverRegistry.getReceivers(owner, frequency)) {
                if (receiver.isLinkedTo(node)) {
                    linkedReceivers++;
                }
            }
            status = linkedReceivers > 0 ? Status.LINKED : Status.NO_RECEIVERS;
        }
        updatePowerUsage(false);
    }

    private void updateReceiverLink(IGridNode node) {
        IGridNode target = null;
        boolean crossDimension = false;
        var failure = Status.NO_SENDER;

        var other = TransceiverRegistry.findSender(owner, frequency);
        if (frequency.isEmpty()) {
            failure = Status.NO_FREQUENCY;
        } else if (other != null) {
            crossDimension = other.getLevel() != level;
            if (crossDimension && !AEConfig.instance().isWirelessTransceiverCrossDimension()) {
                failure = Status.OTHER_DIMENSION;
            } else {
                target = other.getMainNode().getNode();
            }
        }

        if (connection != null && (!node.getConnections().contains(connection)
                || target == null || connection.getOtherSide(node) != target)) {
            disconnect();
        }

        // Adjacent blocks (or an existing link) are already connected, a second connection is not allowed
        if (connection == null && target != null && !areConnected(node, target)) {
            connection = GridHelper.createConnection(target, node);
        }

        boolean linked = target != null && areConnected(node, target);
        status = linked ? Status.LINKED : failure;
        updatePowerUsage(linked && crossDimension);
    }

    private static boolean areConnected(IGridNode a, IGridNode b) {
        for (var c : a.getConnections()) {
            if (c.getOtherSide(a) == b) {
                return true;
            }
        }
        return false;
    }

    private boolean isLinkedTo(IGridNode node) {
        var ownNode = getMainNode().getNode();
        return ownNode != null && areConnected(ownNode, node);
    }

    private void disconnect() {
        if (connection == null) {
            return;
        }
        var node = getMainNode().getNode();
        // A connection is already gone if the node at either end was destroyed
        if (node != null && node.getConnections().contains(connection)) {
            connection.destroy();
        }
        connection = null;
    }

    private void updatePowerUsage(boolean crossDimensionLink) {
        double drain = AEConfig.instance().getWirelessTransceiverPowerDrain();
        if (crossDimensionLink) {
            drain += AEConfig.instance().getWirelessTransceiverCrossDimensionDrain();
        }
        if (drain != idleDrain) {
            idleDrain = drain;
            getMainNode().setIdlePowerUsage(drain);
        }
    }

    /**
     * Changes the mode and frequency, dropping all links that depended on the old values right away.
     */
    public void configure(boolean sender, String frequency) {
        frequency = frequency.strip();
        if (frequency.length() > MAX_FREQUENCY_LENGTH) {
            frequency = frequency.substring(0, MAX_FREQUENCY_LENGTH);
        }
        if (this.sender == sender && this.frequency.equals(frequency)) {
            return;
        }

        if (!isClientSide()) {
            if (this.sender) {
                for (var receiver : TransceiverRegistry.getReceivers(owner, this.frequency)) {
                    receiver.disconnect();
                }
            } else {
                disconnect();
            }
        }

        this.sender = sender;
        this.frequency = frequency;
        saveChanges();
    }

    @Override
    public void setOwner(Player player) {
        claim(player.getUUID());
    }

    private void claim(UUID newOwner) {
        TransceiverRegistry.remove(this);
        this.owner = newOwner;
        // Placement happens before onReady, which registers this block entity
        if (getMainNode().isReady()) {
            TransceiverRegistry.add(this);
        }
        saveChanges();
    }

    /**
     * @return True if the player may configure this transceiver. A transceiver that was not placed by a player is
     *         claimed by the first player that uses it.
     */
    public boolean canConfigure(Player player) {
        if (owner == null && !isClientSide()) {
            claim(player.getUUID());
        }
        return player.getUUID().equals(owner);
    }

    @Nullable
    public UUID getOwner() {
        return owner;
    }

    public String getFrequency() {
        return frequency;
    }

    public boolean isSender() {
        return sender;
    }

    public Status getStatus() {
        return status;
    }

    public int getLinkedReceivers() {
        return linkedReceivers;
    }

    public int getUsedChannels() {
        var node = getMainNode().getNode();
        return node != null ? node.getUsedChannels() : 0;
    }

    @Override
    public AECableType getCableConnectionType(Direction dir) {
        return AECableType.DENSE_SMART;
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        if (owner != null) {
            data.putUUID("owner", owner);
        }
        data.putString("frequency", frequency);
        data.putBoolean("sender", sender);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        owner = data.hasUUID("owner") ? data.getUUID("owner") : null;
        frequency = data.getString("frequency");
        sender = data.getBoolean("sender");
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.MEMORY_CARD && player != null && player.getUUID().equals(owner)
                && !frequency.isEmpty()) {
            builder.set(AEComponents.EXPORTED_TRANSCEIVER_LINK, new TransceiverLink(owner, frequency));
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
        super.importSettings(mode, input, player);
        var link = input.get(AEComponents.EXPORTED_TRANSCEIVER_LINK);
        // Cards only link transceivers of the player who saved them
        if (mode == SettingsFrom.MEMORY_CARD && link != null && player != null && link.owner().equals(owner)
                && player.getUUID().equals(owner)) {
            configure(false, link.frequency());
        }
    }
}
