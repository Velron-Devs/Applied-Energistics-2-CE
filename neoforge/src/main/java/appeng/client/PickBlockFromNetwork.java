package appeng.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.core.network.serverbound.PickBlockFromNetworkPacket;
import appeng.integration.modules.curios.CuriosIntegration;
import appeng.items.tools.powered.WirelessTerminalItem;

/**
 * Lets pick-block fall back to the ME network when the player does not carry the block.
 */
public final class PickBlockFromNetwork {
    private PickBlockFromNetwork() {
    }

    public static void onInteraction(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isPickBlock() || event.isCanceled()) {
            return;
        }

        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        var level = minecraft.level;
        if (player == null || level == null || player.isCreative() || player.isSpectator()
                || !(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }

        var state = level.getBlockState(hit.getBlockPos());
        if (state.isAir()) {
            return;
        }

        var picked = state.getCloneItemStack(hit, level, hit.getBlockPos(), player);
        if (picked.isEmpty() || player.getInventory().findSlotMatchingItem(picked) != -1
                || !hasWirelessTerminal(player)) {
            return;
        }

        PacketDistributor.sendToServer(new PickBlockFromNetworkPacket(hit));
        event.setCanceled(true);
        event.setSwingHand(false);
    }

    private static boolean hasWirelessTerminal(LocalPlayer player) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).getItem() instanceof WirelessTerminalItem) {
                return true;
            }
        }

        var curios = player.getCapability(CuriosIntegration.ITEM_HANDLER);
        if (curios != null) {
            for (int i = 0; i < curios.getSlots(); i++) {
                if (curios.getStackInSlot(i).getItem() instanceof WirelessTerminalItem) {
                    return true;
                }
            }
        }

        return false;
    }
}
