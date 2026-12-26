package appeng.core.network.serverbound;

import java.util.ArrayList;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageHelper;
import appeng.core.localization.PlayerMessages;
import appeng.core.network.CustomAppEngPayload;
import appeng.core.network.ServerboundPacket;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.integration.modules.curios.CuriosIntegration;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.me.helpers.PlayerSource;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;
import appeng.menu.me.crafting.CraftAmountMenu;
import appeng.wireless.WirelessFlag;

/**
 * Sent when a player picks a block they do not carry, to pull it from the network of a wireless terminal in their
 * inventory or curios slots. The block is determined server-side, the client only states where it is looking.
 */
public record PickBlockFromNetworkPacket(BlockHitResult hit) implements ServerboundPacket {
    public static final StreamCodec<RegistryFriendlyByteBuf, PickBlockFromNetworkPacket> STREAM_CODEC = StreamCodec
            .ofMember(
                    PickBlockFromNetworkPacket::write,
                    PickBlockFromNetworkPacket::decode);

    public static final Type<PickBlockFromNetworkPacket> TYPE = CustomAppEngPayload
            .createType("pick_block_from_network");

    @Override
    public Type<PickBlockFromNetworkPacket> type() {
        return TYPE;
    }

    public static PickBlockFromNetworkPacket decode(RegistryFriendlyByteBuf data) {
        return new PickBlockFromNetworkPacket(data.readBlockHitResult());
    }

    public void write(RegistryFriendlyByteBuf data) {
        data.writeBlockHitResult(hit);
    }

    @Override
    public void handleOnServer(ServerPlayer player) {
        if (player.isSpectator() || player.isCreative() || player.containerMenu != player.inventoryMenu) {
            return;
        }

        var level = player.level();
        var pos = hit.getBlockPos();
        if (!level.isLoaded(pos) || !player.canInteractWithBlock(pos, 1.0)) {
            return;
        }

        var state = level.getBlockState(pos);
        if (state.isAir()) {
            return;
        }

        var picked = state.getCloneItemStack(hit, level, pos, player);
        if (picked.isEmpty() || player.getInventory().findSlotMatchingItem(picked) != -1) {
            return;
        }

        var what = AEItemKey.of(picked);
        var source = new PlayerSource(player);
        Component disconnectedReason = null;

        for (var locator : findTerminals(player)) {
            var stack = locator.locateItem(player);
            var item = (WirelessTerminalItem) stack.getItem();
            if (!WirelessFlag.PICK_BLOCK.get(stack)) {
                continue;
            }
            var host = item.getMenuHost(player, locator, null);
            if (host == null) {
                continue;
            }

            if (!host.getLinkStatus().connected()) {
                disconnectedReason = host.getLinkStatus().statusDescription();
                continue;
            }

            if (pullIntoHotbar(player, host, what, picked.getMaxStackSize(), source)) {
                return;
            }

            var grid = host.getActionableNode() != null ? host.getActionableNode().getGrid() : null;
            if (WirelessFlag.CRAFT_IF_MISSING.get(stack) && grid != null
                    && grid.getCraftingService().isCraftable(what)) {
                CraftAmountMenu.open(player, locator, what, 1);
                return;
            }
        }

        if (disconnectedReason != null) {
            player.displayClientMessage(disconnectedReason, true);
        }
    }

    private static ArrayList<ItemMenuHostLocator> findTerminals(ServerPlayer player) {
        var result = new ArrayList<ItemMenuHostLocator>();

        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).getItem() instanceof WirelessTerminalItem) {
                result.add(MenuLocators.forInventorySlot(i));
            }
        }

        var curios = player.getCapability(CuriosIntegration.ITEM_HANDLER);
        if (curios != null) {
            for (int i = 0; i < curios.getSlots(); i++) {
                if (curios.getStackInSlot(i).getItem() instanceof WirelessTerminalItem) {
                    result.add(MenuLocators.forCurioSlot(i));
                }
            }
        }

        return result;
    }

    /**
     * @return False if the network of this terminal does not have the item.
     */
    private static boolean pullIntoHotbar(ServerPlayer player, WirelessTerminalMenuHost<?> host, AEItemKey what,
            int amount, IActionSource source) {
        var storage = host.getInventory();
        if (StorageHelper.poweredExtraction(host, storage, what, amount, source, Actionable.SIMULATE) <= 0) {
            return false;
        }

        var inventory = player.getInventory();
        var target = inventory.getSuitableHotbarSlot();
        var current = inventory.getItem(target);
        var freeSlot = -1;

        // Decide where the replaced item goes before taking anything out of the network
        if (!current.isEmpty()) {
            freeSlot = inventory.getFreeSlot();
            if (freeSlot == -1) {
                if (current == host.getItemStack() || StorageHelper.poweredInsert(host, storage,
                        AEItemKey.of(current), current.getCount(), source, Actionable.SIMULATE) < current.getCount()) {
                    player.displayClientMessage(PlayerMessages.PickBlockNoSpace.text(), true);
                    return true;
                }
            }
        }

        var extracted = StorageHelper.poweredExtraction(host, storage, what, amount, source);
        if (extracted <= 0) {
            return false;
        }

        if (!current.isEmpty()) {
            var replaced = current.copy();
            inventory.setItem(target, ItemStack.EMPTY);
            if (freeSlot != -1) {
                inventory.setItem(freeSlot, replaced);
            } else {
                var inserted = StorageHelper.poweredInsert(host, storage, AEItemKey.of(replaced), replaced.getCount(),
                        source);
                if (inserted < replaced.getCount()) {
                    replaced.shrink((int) inserted);
                    inventory.setItem(target, what.toStack((int) extracted));
                    inventory.placeItemBackInInventory(replaced);
                    return true;
                }
            }
        }

        inventory.setItem(target, what.toStack((int) extracted));
        inventory.selected = target;
        player.connection.send(new ClientboundSetCarriedItemPacket(target));
        player.inventoryMenu.broadcastChanges();
        return true;
    }
}
