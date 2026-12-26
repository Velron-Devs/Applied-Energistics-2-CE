/*
 * Based on the restock counter of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.wireless;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.network.clientbound.RestockCountsPacket;
import appeng.datagen.providers.tags.ConventionTags;

/**
 * Keeps the clients informed about how much of the restocked hotbar items is left in the network.
 */
final class RestockCounter {
    static final int INTERVAL = 10;

    private static final Map<ServerPlayer, List<@Nullable GenericStack>> LAST_SENT = new WeakHashMap<>();

    private RestockCounter() {
    }

    static void update(ServerPlayer player) {
        var counts = count(player);
        if (!counts.equals(LAST_SENT.get(player))) {
            LAST_SENT.put(player, counts);
            PacketDistributor.sendToPlayer(player, new RestockCountsPacket(counts));
        }
    }

    private static List<@Nullable GenericStack> count(ServerPlayer player) {
        if (player.isCreative()) {
            return List.of();
        }
        var terminals = WirelessTerminals.find(player);
        if (terminals.isEmpty()) {
            return List.of();
        }
        var host = WirelessTerminals.findConnected(player, terminals, WirelessFlag.RESTOCK::get);
        if (host == null) {
            return List.of();
        }
        var node = host.getActionableNode();
        if (node == null) {
            return List.of();
        }
        var stored = node.getGrid().getStorageService().getCachedInventory();

        var result = new ArrayList<@Nullable GenericStack>(
                Collections.nCopies(Inventory.getSelectionSize(), (GenericStack) null));
        for (int i = 0; i < result.size(); i++) {
            var stack = player.getInventory().getItem(i);
            // Same conditions as restocking itself
            if (stack.isEmpty() || stack.getMaxStackSize() == 1 || stack.is(ConventionTags.NO_RESTOCK)) {
                continue;
            }
            var what = AEItemKey.of(stack);
            result.set(i, new GenericStack(what, stored.get(what)));
        }
        return result;
    }
}
