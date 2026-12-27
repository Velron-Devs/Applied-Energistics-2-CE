package appeng.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

import appeng.api.features.IPlayerRegistry;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AmountFormat;
import appeng.core.AEConfig;
import appeng.core.localization.PlayerMessages;
import appeng.parts.AEBasePart;

/**
 * Tells the owner of a machine (interface, export bus, ...) that an automatic crafting request could not be started
 * because ingredients are missing.
 */
final class CraftingFailureNotifier {
    private static final int COOLDOWN_TICKS = 20 * 60 * 2;
    private static final int MAX_LISTED = 5;

    /**
     * Server tick of the last message, per player and requested output. Shared by all machines to avoid spam.
     */
    private static final Map<MinecraftServer, Map<Key, Integer>> LAST_SENT = new WeakHashMap<>();

    private CraftingFailureNotifier() {
    }

    private record Key(UUID player, AEKey what) {
    }

    static void missingIngredients(ServerLevel level, ICraftingRequester requester, AEKey what, ICraftingPlan plan) {
        if (!AEConfig.instance().isNotifyMissingCraftingIngredients()) {
            return;
        }

        var node = requester.getActionableNode();
        if (node == null) {
            return;
        }

        var server = level.getServer();
        var player = IPlayerRegistry.getConnected(server, node.getOwningPlayerId());
        if (player == null) {
            return;
        }

        var now = server.getTickCount();
        var last = LAST_SENT.computeIfAbsent(server, s -> new HashMap<>());
        var key = new Key(player.getUUID(), what);
        var previous = last.get(key);
        if (previous != null && now - previous < COOLDOWN_TICKS) {
            return;
        }
        last.put(key, now);

        var missing = new ArrayList<Component>();
        var more = 0;
        for (var entry : plan.missingItems()) {
            if (missing.size() < MAX_LISTED) {
                missing.add(
                        Component.literal(entry.getKey().formatAmount(entry.getLongValue(), AmountFormat.FULL) + " x ")
                                .append(entry.getKey().getDisplayName()));
            } else {
                more++;
            }
        }
        if (more > 0) {
            missing.add(Component.literal("+" + more));
        }

        var pos = "?";
        if (requester instanceof AEBasePart part) {
            pos = part.getBlockEntity().getBlockPos().toShortString();
        } else if (requester instanceof InterfaceLogic logic) {
            pos = logic.getLocation().getPos().toShortString();
        }
        player.sendSystemMessage(PlayerMessages.CraftingMissingIngredients.text(what.getDisplayName(), pos,
                ComponentUtils.formatList(missing, Component.literal(", "))));
    }
}
