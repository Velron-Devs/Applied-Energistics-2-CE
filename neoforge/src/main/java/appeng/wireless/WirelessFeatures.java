/*
 * Magnet, restock and stow features are based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.wireless;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.StorageHelper;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.datagen.providers.tags.ConventionTags;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.me.helpers.PlayerSource;

/**
 * The features of the wireless terminals that work while the terminal is closed: magnet, import, export and feeding
 * cards, restock and picking items up directly into the network.
 */
public final class WirelessFeatures {
    private static final int MAGNET_INTERVAL = 5;

    private WirelessFeatures() {
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (player.isSpectator() || !player.isAlive()) {
            return;
        }

        boolean magnet = player.tickCount % MAGNET_INTERVAL == 0 && !player.isShiftKeyDown();
        boolean transfer = player.tickCount % AEConfig.instance().getWirelessTransferInterval() == 0;
        if (player.tickCount % RestockCounter.INTERVAL == 0) {
            RestockCounter.update(player);
        }
        boolean feeding = FeedingCard.isDue(player);
        if (!magnet && !transfer && !feeding) {
            return;
        }

        var terminals = WirelessTerminals.find(player);
        if (terminals.isEmpty()) {
            return;
        }

        if (magnet) {
            var host = WirelessTerminals.findConnected(player, terminals,
                    stack -> WirelessFlag.MAGNET.get(stack)
                            && WirelessTerminals.hasCard(stack, AEItems.MAGNET_CARD));
            if (host != null) {
                pullItems(player, host.getItemStack());
            }
        }

        if (feeding) {
            FeedingCard.feed(player, terminals, stack -> stack.getFoodProperties(player));
        }

        if (transfer) {
            for (var locator : terminals) {
                var stack = locator.locateItem(player);
                if (!WirelessTerminals.hasCard(stack, AEItems.IMPORT_CARD)
                        && !WirelessTerminals.hasCard(stack, AEItems.EXPORT_CARD)) {
                    continue;
                }
                var host = WirelessTerminals.findConnected(player, List.of(locator), ignored -> true);
                if (host != null) {
                    TransferCards.tick(player, host);
                }
            }
        }
    }

    private static List<ItemStack> filterItems(ItemStack terminal,
            net.minecraft.core.component.DataComponentType<ItemContainerContents> component) {
        var result = new ArrayList<ItemStack>();
        terminal.getOrDefault(component, ItemContainerContents.EMPTY).nonEmptyItems().forEach(result::add);
        return result;
    }

    private static boolean matches(List<ItemStack> filter, ItemStack stack, boolean allow) {
        for (var entry : filter) {
            if (stack.is(entry.getItem())) {
                return allow;
            }
        }
        return !allow;
    }

    private static void pullItems(ServerPlayer player, ItemStack terminal) {
        var filter = filterItems(terminal, AEComponents.WIRELESS_MAGNET_PICKUP);
        boolean allow = WirelessFlag.MAGNET_PICKUP_ALLOW.get(terminal);
        if (filter.isEmpty() && allow) {
            return;
        }

        var range = AEConfig.instance().getMagnetCardRange();
        var entities = player.level().getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(range),
                EntitySelector.ENTITY_STILL_ALIVE);
        for (var entity : entities) {
            if (matches(filter, entity.getItem(), allow)
                    && !entity.getPersistentData().contains("PreventRemoteMovement")) {
                entity.playerTouch(player);
            }
        }
    }

    /**
     * Items picked up from the world go directly into the network if the magnet card is set up for it, or if restock is
     * enabled and the item is on the hotbar.
     */
    public static void onItemPickup(ItemEntityPickupEvent.Pre event) {
        if (!(event.getPlayer() instanceof ServerPlayer player) || event.canPickup().isFalse()) {
            return;
        }
        var entity = event.getItemEntity();
        if (event.canPickup().isDefault()
                && (entity.hasPickUpDelay() || entity.getTarget() != null
                        && !entity.getTarget().equals(player.getUUID()))) {
            return;
        }
        var stack = entity.getItem();
        if (stack.isEmpty() || stack.getItem() instanceof WirelessTerminalItem) {
            return;
        }

        var terminals = WirelessTerminals.find(player);
        if (terminals.isEmpty()) {
            return;
        }

        var host = WirelessTerminals.findConnected(player, terminals,
                terminal -> shouldPickupIntoNetwork(player, terminal, stack));
        if (host == null) {
            return;
        }

        int inserted = (int) StorageHelper.poweredInsert(host, host.getInventory(), AEItemKey.of(stack),
                stack.getCount(), new PlayerSource(player));
        if (inserted <= 0) {
            return;
        }

        player.take(entity, inserted);
        var remaining = stack.copyWithCount(stack.getCount() - inserted);
        if (remaining.isEmpty()) {
            entity.discard();
            event.setCanPickup(TriState.FALSE);
        } else {
            entity.setItem(remaining);
        }
    }

    private static boolean shouldPickupIntoNetwork(ServerPlayer player, ItemStack terminal, ItemStack stack) {
        if (WirelessFlag.RESTOCK.get(terminal) && stack.getMaxStackSize() > 1
                && !stack.is(ConventionTags.NO_RESTOCK)) {
            for (int i = 0; i < Inventory.getSelectionSize(); i++) {
                if (ItemStack.isSameItemSameComponents(stack, player.getInventory().getItem(i))) {
                    return true;
                }
            }
        }

        if (player.isShiftKeyDown() || !WirelessFlag.PICKUP_TO_ME.get(terminal)
                || !WirelessTerminals.hasCard(terminal, AEItems.MAGNET_CARD)) {
            return false;
        }
        var filter = filterItems(terminal, AEComponents.WIRELESS_MAGNET_INSERT);
        boolean allow = WirelessFlag.MAGNET_INSERT_ALLOW.get(terminal);
        return !(filter.isEmpty() && allow) && matches(filter, stack, allow);
    }

    /**
     * Refills a stack the player is using from the network.
     *
     * @param before The stack before it was used.
     * @param now    What is left of it.
     * @param setter Receives the refilled stack.
     */
    public static void restock(ServerPlayer player, ItemStack before, ItemStack now, Consumer<ItemStack> setter) {
        if (player.isCreative() || before.isEmpty() || before.getMaxStackSize() == 1
                || before.is(ConventionTags.NO_RESTOCK)
                || !now.isEmpty() && !ItemStack.isSameItemSameComponents(before, now)) {
            return;
        }
        int missing = before.getMaxStackSize() - now.getCount();
        if (missing <= 0) {
            return;
        }

        var terminals = WirelessTerminals.find(player);
        if (terminals.isEmpty()) {
            return;
        }
        var host = WirelessTerminals.findConnected(player, terminals, WirelessFlag.RESTOCK::get);
        if (host == null) {
            return;
        }

        long extracted = StorageHelper.poweredExtraction(host, host.getInventory(), AEItemKey.of(before), missing,
                new PlayerSource(player));
        if (extracted > 0) {
            setter.accept(before.copyWithCount(now.getCount() + (int) extracted));
        }
    }

    public static void restockHand(ServerPlayer player, InteractionHand hand, ItemStack before) {
        restock(player, before, player.getItemInHand(hand), stack -> {
            player.setItemInHand(hand, stack);
            syncSlot(player, hand == InteractionHand.MAIN_HAND ? player.getInventory().selected
                    : Inventory.SLOT_OFFHAND, stack);
        });
    }

    /**
     * The client predicts the use of the item, and the regular inventory sync would not notice a stack that was
     * refilled to its old size, so the slot is sent explicitly.
     */
    public static void syncSlot(ServerPlayer player, int slot, ItemStack stack) {
        player.connection.send(new ClientboundContainerSetSlotPacket(
                ClientboundContainerSetSlotPacket.PLAYER_INVENTORY, 0, slot, stack.copy()));
    }

    public static void onUseItemFinished(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            var slot = player.getUsedItemHand() == InteractionHand.MAIN_HAND ? player.getInventory().selected
                    : Inventory.SLOT_OFFHAND;
            restock(player, event.getItem(), event.getResultStack(), stack -> {
                event.setResultStack(stack);
                syncSlot(player, slot, stack);
            });
        }
    }

    public static void onEntityInteract(PlayerInteractEvent.EntityInteractSpecific event) {
        if (event.getEntity() instanceof ServerPlayer player && !event.isCanceled()) {
            var stack = event.getItemStack();
            restock(player, stack, stack, refilled -> player.setItemInHand(event.getHand(), refilled));
        }
    }

    public static void onArrowLoose(ArrowLooseEvent event) {
        if (event.hasAmmo() && event.getEntity() instanceof ServerPlayer player) {
            var projectile = player.getProjectile(event.getBow());
            if (!player.getInventory().contains(stack -> stack == projectile)) {
                return;
            }
            restock(player, projectile, projectile, refilled -> projectile.setCount(refilled.getCount()));
        }
    }

}
