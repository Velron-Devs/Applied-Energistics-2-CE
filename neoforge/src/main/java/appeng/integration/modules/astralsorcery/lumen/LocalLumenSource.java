package appeng.integration.modules.astralsorcery.lumen;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

import hellfirepvp.astralsorcery.common.lumen.ILumenHandler;
import hellfirepvp.astralsorcery.common.lumen.transfer.LumenNetworkHelper;
import hellfirepvp.astralsorcery.common.lumen.transfer.LumenRequestHelper;
import hellfirepvp.astralsorcery.common.util.LumenUtil;

import appeng.api.config.Actionable;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;

/**
 * A per-operation input for machines that can consume lumen from nearby AS sources. Never mounted on an ME grid. Items
 * and refunds stay in the machine while disconnected.
 */
public record LocalLumenSource(ServerLevel level, BlockPos pos) implements MEStorage {
    public static MEStorage forMachine(IManagedGridNode node, ServerLevel level, BlockPos pos) {
        var grid = node.isOnline() ? node.getGrid() : null;
        return grid == null ? new LocalLumenSource(level, pos) : grid.getStorageService().getInventory();
    }

    @Override
    public long extract(AEKey key, long amount, Actionable mode, IActionSource source) {
        if (!(key instanceof LumenKey type) || amount <= 0)
            return 0;
        var request = type.lumen().stack((int) Math.min(amount, Integer.MAX_VALUE));
        // Arrays are AS nodes themselves. Starting the position search there would try to link a node to itself.
        var origin = LumenNetworkHelper.getNode(level, pos).orElse(null);
        var chain = (origin == null ? LumenRequestHelper.requestRelayed(level, pos, request)
                : LumenRequestHelper.requestRelayed(level, origin, request, node -> !pos.equals(node.getPos())))
                .orElse(null);
        if (chain == null)
            return 0;
        var action = mode == Actionable.SIMULATE ? ILumenHandler.Action.SIMULATE : ILumenHandler.Action.EXECUTE;
        var received = LumenUtil.tryChainTransfer(ILumenHandler.voiding(), level, chain, request, action);
        if (received.isEmpty())
            return 0;
        if (mode == Actionable.MODULATE)
            chain.playTransferEffect(level, type.lumen());
        return received.getAmount();
    }

    @Override
    public Component getDescription() {
        return level.getBlockState(pos).getBlock().getName();
    }
}
