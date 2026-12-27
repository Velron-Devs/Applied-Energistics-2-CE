package appeng.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import appeng.core.network.serverbound.PickBlockFromNetworkPacket;
import appeng.hooks.ICustomPickBlock;
import appeng.integration.modules.accessories.WornItems;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.platform.network.PacketDistributor;

/**
 * Lets pick-block fall back to the ME network when the player does not carry the block.
 */
public final class PickBlockFromNetwork {
    private PickBlockFromNetwork() {
    }

    /**
     * FABRIC: Called by PickBlockMixin instead of an event.
     *
     * @return True if the block was requested from the network, and vanilla should not do anything.
     */
    public static boolean tryPickBlock() {
        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        var level = minecraft.level;
        if (player == null || level == null || player.isCreative() || player.isSpectator()
                || !(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return false;
        }

        var state = level.getBlockState(hit.getBlockPos());
        if (state.isAir()) {
            return false;
        }

        var picked = ICustomPickBlock.pick(state, hit, level, hit.getBlockPos(), player);
        if (picked.isEmpty() || player.getInventory().findSlotMatchingItem(picked) != -1
                || !hasWirelessTerminal(player)) {
            return false;
        }

        PacketDistributor.sendToServer(new PickBlockFromNetworkPacket(hit));
        return true;
    }

    private static boolean hasWirelessTerminal(LocalPlayer player) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).getItem() instanceof WirelessTerminalItem) {
                return true;
            }
        }

        return WornItems.get(player).stream().anyMatch(stack -> stack.getItem() instanceof WirelessTerminalItem);
    }
}
