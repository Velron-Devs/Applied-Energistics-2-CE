package appeng.helpers;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import appeng.api.features.IPlayerRegistry;
import appeng.api.networking.IGridNode;
import appeng.api.storage.cells.CellState;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.networking.ControllerBlockEntity;
import appeng.core.AEConfig;
import appeng.core.localization.PlayerMessages;
import appeng.me.helpers.IGridConnectedBlockEntity;

/**
 * Tells the owner of a drive or chest when one of its storage cells becomes full. Each machine has its own instance.
 */
public final class CellFullNotifier {

    private static final long COOLDOWN_TICKS = 20 * 60 * 5;

    private final boolean[] full;
    private final long[] lastSent;

    public CellFullNotifier(int slots) {
        this.full = new boolean[slots];
        this.lastSent = new long[slots];
    }

    /**
     * Remembers the state of a cell that has just been (re-)loaded, without sending a message.
     */
    public void reset(int slot, CellState state) {
        full[slot] = isFull(state);
    }

    /**
     * Called after the content of a cell has changed.
     */
    public <T extends AEBaseBlockEntity & IGridConnectedBlockEntity> void update(T host, int slot, CellState state,
            ItemStack cell) {
        var wasFull = full[slot];
        full[slot] = isFull(state);
        if (wasFull || !full[slot] || !(host.getLevel() instanceof ServerLevel level)
                || !AEConfig.instance().isNotifyFullStorageCells()) {
            return;
        }

        var now = level.getServer().getTickCount();
        if (lastSent[slot] != 0 && now - lastSent[slot] < COOLDOWN_TICKS) {
            return;
        }

        var player = findPlayer(level, host.getMainNode().getNode());
        if (player == null) {
            return;
        }
        lastSent[slot] = now;

        var message = state == CellState.TYPES_FULL ? PlayerMessages.StorageCellTypesFull
                : PlayerMessages.StorageCellFull;
        var machine = host.getCustomName() != null ? host.getCustomName()
                : Component.translatable(host.getBlockState().getBlock().getDescriptionId());
        player.sendSystemMessage(message.text(cell.getHoverName(), slot + 1, machine,
                host.getBlockPos().toShortString(), level.dimension().location().toString()));
    }

    private static boolean isFull(CellState state) {
        return state == CellState.FULL || state == CellState.TYPES_FULL;
    }

    /**
     * The owner of the machine, or otherwise the owner of one of the network's controllers, if online.
     */
    private static ServerPlayer findPlayer(ServerLevel level, IGridNode node) {
        if (node == null) {
            return null;
        }

        var player = IPlayerRegistry.getConnected(level.getServer(), node.getOwningPlayerId());
        if (player == null && node.getGrid() != null) {
            for (var controller : node.getGrid().getMachineNodes(ControllerBlockEntity.class)) {
                player = IPlayerRegistry.getConnected(level.getServer(), controller.getOwningPlayerId());
                if (player != null) {
                    break;
                }
            }
        }
        return player;
    }
}
