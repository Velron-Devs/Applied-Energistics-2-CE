/*
 * The import and export cards are based on AE2 Import Export Card by Ultramega (MIT License).
 */
package appeng.wireless;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.ids.AEComponents;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageCells;
import appeng.api.storage.StorageHelper;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.UpgradeInventories;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.me.helpers.MachineSource;
import appeng.me.helpers.PlayerSource;
import appeng.util.ConfigInventory;

/**
 * The import and export cards of wireless terminals. Each card stores its own filter, the player inventory slots it
 * works on and its upgrades.
 */
public final class TransferCards {
    public static final int BASE_FILTER_SLOTS = 18;
    public static final int FILTER_SLOTS_PER_CAPACITY_CARD = 9;
    public static final int MAX_CAPACITY_CARDS = 3;
    public static final int FILTER_SLOTS = BASE_FILTER_SLOTS + MAX_CAPACITY_CARDS * FILTER_SLOTS_PER_CAPACITY_CARD;
    /** The main inventory followed by the four armor slots. */
    public static final int INVENTORY_SLOTS = Inventory.INVENTORY_SIZE + 4;

    private static final Map<ServerPlayer, Future<ICraftingPlan>> CRAFTING_JOBS = new WeakHashMap<>();

    private TransferCards() {
    }

    public enum Kind {
        IMPORT(4),
        EXPORT(5);

        private final int upgradeSlots;

        Kind(int upgradeSlots) {
            this.upgradeSlots = upgradeSlots;
        }

        public boolean isCard(ItemStack stack) {
            return stack.is((this == IMPORT ? AEItems.IMPORT_CARD : AEItems.EXPORT_CARD).asItem());
        }
    }

    /**
     * @return A copy of the card installed in the terminal, or an empty stack.
     */
    public static ItemStack getCard(ItemStack terminal, Kind kind) {
        if (terminal.getItem() instanceof WirelessTerminalItem item) {
            for (var upgrade : item.getUpgrades(terminal)) {
                if (kind.isCard(upgrade)) {
                    return upgrade.copy();
                }
            }
        }
        return ItemStack.EMPTY;
    }

    /**
     * Writes a changed card back into the terminal.
     */
    public static void saveCard(ItemStack terminal, Kind kind, ItemStack card) {
        if (terminal.getItem() instanceof WirelessTerminalItem item) {
            var upgrades = item.getUpgrades(terminal);
            for (int i = 0; i < upgrades.size(); i++) {
                if (kind.isCard(upgrades.getStackInSlot(i))) {
                    upgrades.setItemDirect(i, card.copy());
                    return;
                }
            }
        }
    }

    public static IUpgradeInventory getUpgrades(ItemStack card, Kind kind, Runnable changed) {
        return UpgradeInventories.forItem(card, kind.upgradeSlots, (stack, upgrades) -> changed.run());
    }

    public static int getActiveFilterSlots(IUpgradeInventory upgrades) {
        int capacity = Math.min(MAX_CAPACITY_CARDS, upgrades.getInstalledUpgrades(AEItems.CAPACITY_CARD));
        return BASE_FILTER_SLOTS + capacity * FILTER_SLOTS_PER_CAPACITY_CARD;
    }

    public static ConfigInventory getFilter(ItemStack card, Runnable changed) {
        var filter = new ConfigInventory[1];
        filter[0] = ConfigInventory.configTypes(FILTER_SLOTS).changeListener(() -> {
            card.set(AEComponents.STORAGE_CELL_CONFIG_INV, filter[0].toList());
            changed.run();
        }).build();
        filter[0].readFromList(card.getOrDefault(AEComponents.STORAGE_CELL_CONFIG_INV, List.of()));
        return filter[0];
    }

    public static FuzzyMode getFuzzyMode(ItemStack card) {
        return card.getOrDefault(AEComponents.STORAGE_CELL_FUZZY_MODE, FuzzyMode.IGNORE_ALL);
    }

    /**
     * @return For every slot 0 if the card ignores it. Otherwise 1 for the import card, or the number of the filter
     *         entry that the export card puts into it.
     */
    public static int[] getSelectedSlots(ItemStack card) {
        var result = new int[INVENTORY_SLOTS];
        var stored = card.getOrDefault(AEComponents.TRANSFER_CARD_SLOTS, List.<Integer>of());
        for (int i = 0; i < Math.min(stored.size(), result.length); i++) {
            result[i] = stored.get(i);
        }
        return result;
    }

    public static void setSelectedSlots(ItemStack card, int[] slots) {
        var list = new ArrayList<Integer>(slots.length);
        for (int slot : slots) {
            list.add(slot);
        }
        card.set(AEComponents.TRANSFER_CARD_SLOTS, Collections.unmodifiableList(list));
    }

    /**
     * Runs the cards of a terminal that is connected to its network.
     */
    static void tick(ServerPlayer player, WirelessTerminalMenuHost<?> host) {
        var terminal = host.getItemStack();
        if (WirelessFlag.IMPORT.get(terminal)) {
            var card = getCard(terminal, Kind.IMPORT);
            if (!card.isEmpty()) {
                importItems(player, host, card);
            }
        }
        if (WirelessFlag.EXPORT.get(terminal)) {
            var card = getCard(terminal, Kind.EXPORT);
            if (!card.isEmpty()) {
                exportItems(player, host, card);
            }
        }
    }

    private static boolean passesFilter(AEKey what, ConfigInventory filter, IUpgradeInventory upgrades,
            FuzzyMode fuzzyMode) {
        boolean fuzzy = upgrades.isInstalled(AEItems.FUZZY_CARD);
        boolean listed = false;
        for (int i = 0; i < getActiveFilterSlots(upgrades) && !listed; i++) {
            var key = filter.getKey(i);
            listed = key != null && (fuzzy ? what.fuzzyEquals(key, fuzzyMode) : what.equals(key));
        }
        return upgrades.isInstalled(AEItems.INVERTER_CARD) != listed;
    }

    private static void importItems(ServerPlayer player, WirelessTerminalMenuHost<?> host, ItemStack card) {
        var upgrades = getUpgrades(card, Kind.IMPORT, () -> {
        });
        var filter = getFilter(card, () -> {
        });
        var fuzzyMode = getFuzzyMode(card);
        var selected = getSelectedSlots(card);
        // Items that the export card puts into a slot are not taken out of it again
        var exportCard = WirelessFlag.EXPORT.get(host.getItemStack()) ? getCard(host.getItemStack(), Kind.EXPORT)
                : ItemStack.EMPTY;
        var exportFilter = getFilter(exportCard, () -> {
        });
        var exportSlots = getSelectedSlots(exportCard);
        var source = new PlayerSource(player);
        var network = host.getInventory();

        for (int slot = 0; slot < selected.length; slot++) {
            var stack = player.getInventory().getItem(slot);
            if (selected[slot] == 0 || stack.isEmpty() || stack.getItem() instanceof WirelessTerminalItem) {
                continue;
            }
            var exported = exportSlots[slot] >= 1 && exportSlots[slot] <= exportFilter.size()
                    ? exportFilter.getKey(exportSlots[slot] - 1)
                    : null;

            // Fluids, energy, etc. held by the item
            for (var type : ContainerItemStrategies.getSupportedKeyTypes()) {
                stack = player.getInventory().getItem(slot);
                var content = ContainerItemStrategies.getContainedStack(stack, type);
                if (content == null || content.what().equals(exported)
                        || !passesFilter(content.what(), filter, upgrades, fuzzyMode)) {
                    continue;
                }
                var context = ContainerItemStrategies.findOwnedItemContext(type, player, stack);
                if (context == null) {
                    continue;
                }
                long insertable = StorageHelper.poweredInsert(host, network, content.what(), content.amount(), source,
                        Actionable.SIMULATE);
                if (insertable <= 0) {
                    continue;
                }
                long extracted = context.extract(content.what(), insertable, Actionable.MODULATE);
                if (extracted <= 0) {
                    continue;
                }
                long inserted = StorageHelper.poweredInsert(host, network, content.what(), extracted, source);
                if (inserted < extracted) {
                    context.insert(content.what(), extracted - inserted, Actionable.MODULATE);
                }
            }

            stack = player.getInventory().getItem(slot);
            var what = AEItemKey.of(stack);
            if (what == null || what.equals(exported) || !passesFilter(what, filter, upgrades, fuzzyMode)) {
                continue;
            }
            long inserted = StorageHelper.poweredInsert(host, network, what, stack.getCount(), source);
            if (inserted > 0) {
                stack.shrink((int) inserted);
                player.getInventory().setChanged();
            }
        }
    }

    private static void exportItems(ServerPlayer player, WirelessTerminalMenuHost<?> host, ItemStack card) {
        var node = host.getActionableNode();
        if (node == null) {
            return;
        }
        var grid = node.getGrid();
        var upgrades = getUpgrades(card, Kind.EXPORT, () -> {
        });
        var filter = getFilter(card, () -> {
        });
        var selected = getSelectedSlots(card);
        int active = getActiveFilterSlots(upgrades);

        for (int slot = 0; slot < selected.length; slot++) {
            int entry = selected[slot] - 1;
            if (entry < 0 || entry >= active) {
                continue;
            }
            var wanted = filter.getKey(entry);
            if (wanted == null || !AEConfig.instance().allowsCardExport(wanted)) {
                continue;
            }
            var what = resolveKey(grid, wanted, upgrades, getFuzzyMode(card));
            if (what != null) {
                exportToSlot(player, host, grid, upgrades, slot, what, wanted);
            }
        }
    }

    private static AEKey resolveKey(IGrid grid, AEKey wanted, IUpgradeInventory upgrades, FuzzyMode fuzzyMode) {
        if (!upgrades.isInstalled(AEItems.FUZZY_CARD)) {
            return wanted;
        }
        return grid.getStorageService().getCachedInventory().findFuzzy(wanted, fuzzyMode).stream()
                .map(Map.Entry::getKey)
                .filter(AEConfig.instance()::allowsCardExport)
                .findFirst()
                // Nothing stored that matches, so the filtered key can still be crafted
                .orElse(wanted);
    }

    private static void exportToSlot(ServerPlayer player, WirelessTerminalMenuHost<?> host, IGrid grid,
            IUpgradeInventory upgrades, int slot, AEKey what, AEKey craftingKey) {
        int operations = upgrades.isInstalled(AEItems.SPEED_CARD) ? 64 : 1;
        var stack = player.getInventory().getItem(slot);
        var source = new PlayerSource(player);
        var network = host.getInventory();

        // Storage cells and other items configured in the cell workbench are filled like a drive would
        if (stack.getCount() == 1 && !(stack.getItem() instanceof WirelessTerminalItem)) {
            var copy = stack.copy();
            var cell = StorageCells.getCellInventory(copy, null);
            if (cell != null) {
                long requested = cell.insert(what, (long) what.getType().getAmountPerOperation() * operations,
                        Actionable.SIMULATE, source);
                if (requested > 0) {
                    long extracted = StorageHelper.poweredExtraction(host, network, what, requested, source);
                    if (extracted <= 0) {
                        requestCrafting(player, host, grid, upgrades, craftingKey, requested);
                        return;
                    }
                    long inserted = cell.insert(what, extracted, Actionable.MODULATE, source);
                    if (inserted > 0) {
                        cell.persist();
                        player.getInventory().setItem(slot, copy);
                    }
                    if (inserted < extracted) {
                        network.insert(what, extracted - inserted, Actionable.MODULATE, source);
                    }
                    return;
                }
            }
        }

        if (what instanceof AEItemKey itemKey) {
            if (itemKey.getItem() instanceof WirelessTerminalItem) {
                return;
            }
            // Respects which items may be put into armor slots
            if (!canPlace(player, slot, itemKey.toStack()) || !stack.isEmpty() && !itemKey.matches(stack)) {
                return;
            }
            int limit = Math.min(slot < Inventory.INVENTORY_SIZE ? player.getInventory().getMaxStackSize() : 1,
                    itemKey.toStack().getOrDefault(DataComponents.MAX_STACK_SIZE, 1));
            int accepted = Math.min(operations, limit - stack.getCount());
            if (accepted <= 0) {
                return;
            }
            long extracted = StorageHelper.poweredExtraction(host, network, what, accepted, source);
            if (extracted <= 0) {
                requestCrafting(player, host, grid, upgrades, craftingKey, accepted);
                return;
            }
            player.getInventory().setItem(slot, itemKey.toStack(stack.getCount() + (int) extracted));
            return;
        }

        // Fluids, energy, etc. go into the item in the slot
        if (stack.isEmpty() || !ContainerItemStrategies.isKeySupported(what)) {
            return;
        }
        var context = ContainerItemStrategies.findOwnedItemContext(what.getType(), player, stack);
        if (context == null) {
            return;
        }
        long unit = what instanceof AEFluidKey ? AEFluidKey.AMOUNT_BUCKET : what.getType().getAmountPerOperation();
        long accepted = context.insert(what, unit * operations, Actionable.SIMULATE);
        if (accepted <= 0) {
            return;
        }
        long extracted = StorageHelper.poweredExtraction(host, network, what, accepted, source);
        if (extracted <= 0) {
            requestCrafting(player, host, grid, upgrades, craftingKey, accepted);
            return;
        }
        long inserted = context.insert(what, extracted, Actionable.MODULATE);
        if (inserted < extracted) {
            network.insert(what, extracted - inserted, Actionable.MODULATE, source);
        }
    }

    /**
     * FABRIC: What NeoForge's item handler of a player checks: armor slots only take what can be worn there.
     */
    private static boolean canPlace(ServerPlayer player, int slot, ItemStack stack) {
        if (slot < Inventory.INVENTORY_SIZE) {
            return true;
        }
        var equipmentSlot = player.getEquipmentSlotForItem(stack);
        return equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR
                && equipmentSlot.getIndex() == slot - Inventory.INVENTORY_SIZE;
    }

    private static void requestCrafting(ServerPlayer player, WirelessTerminalMenuHost<?> host, IGrid grid,
            IUpgradeInventory upgrades, AEKey what, long amount) {
        var craftingService = grid.getCraftingService();
        if (!upgrades.isInstalled(AEItems.CRAFTING_CARD) || !craftingService.isCraftable(what)
                || craftingService.getRequestedAmount(what) > 0) {
            return;
        }

        var source = new MachineSource(host);
        var job = CRAFTING_JOBS.get(player);
        if (job != null) {
            if (!job.isDone()) {
                return;
            }
            CRAFTING_JOBS.remove(player);
            try {
                var plan = job.get();
                if (plan != null && AEConfig.instance().allowsCardExport(plan.finalOutput().what())) {
                    craftingService.submitJob(plan, null, null, false, source);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (ExecutionException ignored) {
            }
            return;
        }

        CRAFTING_JOBS.put(player, craftingService.beginCraftingCalculation(player.level(), () -> source, what, amount,
                CalculationStrategy.CRAFT_LESS));
    }
}
