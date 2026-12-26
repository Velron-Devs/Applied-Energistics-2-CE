/*
 * The import and export card menu is based on AE2 Import Export Card by Ultramega (MIT License).
 */
package appeng.menu.me.wireless;

import java.util.Arrays;
import java.util.stream.Collectors;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.FuzzyMode;
import appeng.api.ids.AEComponents;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.AEBaseMenu;
import appeng.menu.ISubMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.FakeSlot;
import appeng.menu.slot.IOptionalSlotHost;
import appeng.menu.slot.OptionalFakeSlot;
import appeng.wireless.TransferCards;
import appeng.wireless.TransferCards.Kind;

/**
 * Configures the import or export card of a wireless terminal.
 */
public class TransferCardMenu extends AEBaseMenu implements ISubMenu, IOptionalSlotHost {
    private static final String CYCLE_SLOT = "cycleSlot";
    private static final String CLEAR_SLOT = "clearSlot";
    private static final String CYCLE_FUZZY = "cycleFuzzy";

    public static final MenuType<TransferCardMenu> IMPORT_TYPE = MenuTypeBuilder
            .<TransferCardMenu, WirelessTerminalMenuHost>create(
                    (id, ip, host) -> new TransferCardMenu(TransferCardMenu.IMPORT_TYPE, id, ip, host, Kind.IMPORT),
                    WirelessTerminalMenuHost.class)
            .build("wireless_import_card");
    public static final MenuType<TransferCardMenu> EXPORT_TYPE = MenuTypeBuilder
            .<TransferCardMenu, WirelessTerminalMenuHost>create(
                    (id, ip, host) -> new TransferCardMenu(TransferCardMenu.EXPORT_TYPE, id, ip, host, Kind.EXPORT),
                    WirelessTerminalMenuHost.class)
            .build("wireless_export_card");

    private final WirelessTerminalMenuHost<?> host;
    private final Kind kind;
    private final ItemStack card;
    private final IUpgradeInventory upgrades;

    @GuiSync(1)
    public FuzzyMode fuzzyMode = FuzzyMode.IGNORE_ALL;
    @GuiSync(2)
    public String selectedSlots = "";

    private TransferCardMenu(MenuType<?> type, int id, Inventory ip, WirelessTerminalMenuHost<?> host, Kind kind) {
        super(type, id, ip, host);
        this.host = host;
        this.kind = kind;
        this.card = TransferCards.getCard(host.getItemStack(), kind);
        this.upgrades = TransferCards.getUpgrades(card, kind, this::saveCard);
        setupUpgrades(upgrades);

        var filter = TransferCards.getFilter(card, this::saveCard).createMenuWrapper();
        for (int i = 0; i < TransferCards.FILTER_SLOTS; i++) {
            if (i < TransferCards.BASE_FILTER_SLOTS) {
                addSlot(new FakeSlot(filter, i), SlotSemantics.CONFIG);
            } else {
                int row = (i - TransferCards.BASE_FILTER_SLOTS) / TransferCards.FILTER_SLOTS_PER_CAPACITY_CARD;
                addSlot(new OptionalFakeSlot(filter, this, i, row), SlotSemantics.CONFIG);
            }
        }

        createPlayerInventorySlots(ip);
        addSlot(new ArmorSlot(ip, EquipmentSlot.HEAD, false), SlotSemantics.WIRELESS_HELMET);
        addSlot(new ArmorSlot(ip, EquipmentSlot.CHEST, false), SlotSemantics.WIRELESS_CHESTPLATE);
        addSlot(new ArmorSlot(ip, EquipmentSlot.LEGS, false), SlotSemantics.WIRELESS_LEGGINGS);
        addSlot(new ArmorSlot(ip, EquipmentSlot.FEET, false), SlotSemantics.WIRELESS_BOOTS);

        registerClientAction(CYCLE_SLOT, Integer.class, slot -> changeSlot(slot, true));
        registerClientAction(CLEAR_SLOT, Integer.class, slot -> changeSlot(slot, false));
        registerClientAction(CYCLE_FUZZY, Boolean.class, this::cycleFuzzyMode);
    }

    private void saveCard() {
        if (isServerSide()) {
            TransferCards.saveCard(host.getItemStack(), kind, card);
        }
    }

    public Kind getKind() {
        return kind;
    }

    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    /**
     * @return The number of the player inventory slot shown by the menu slot, as used by the cards, or -1.
     */
    public int getInventoryIndex(Slot slot) {
        if (slot instanceof ArmorSlot armor) {
            return Inventory.INVENTORY_SIZE + armor.getEquipmentSlot().getIndex();
        }
        var semantic = getSlotSemantic(slot);
        return semantic == SlotSemantics.PLAYER_HOTBAR || semantic == SlotSemantics.PLAYER_INVENTORY
                ? slot.getContainerSlot()
                : -1;
    }

    /**
     * @return 0 if the card ignores the slot, otherwise the value described by
     *         {@link TransferCards#getSelectedSlots}.
     */
    public int getSelection(int inventoryIndex) {
        var values = selectedSlots.split(",");
        return inventoryIndex >= 0 && inventoryIndex < values.length && !values[inventoryIndex].isEmpty()
                ? Integer.parseInt(values[inventoryIndex])
                : 0;
    }

    /**
     * Toggles a slot of the import card, or moves a slot of the export card to the next filter entry.
     */
    public void cycleSlot(int inventoryIndex) {
        if (isClientSide()) {
            sendClientAction(CYCLE_SLOT, inventoryIndex);
        }
    }

    public void clearSlot(int inventoryIndex) {
        if (isClientSide()) {
            sendClientAction(CLEAR_SLOT, inventoryIndex);
        }
    }

    public void cycleFuzzyMode(boolean backwards) {
        if (isClientSide()) {
            sendClientAction(CYCLE_FUZZY, backwards);
            return;
        }
        var modes = FuzzyMode.values();
        var mode = TransferCards.getFuzzyMode(card);
        card.set(AEComponents.STORAGE_CELL_FUZZY_MODE,
                modes[Math.floorMod(mode.ordinal() + (backwards ? -1 : 1), modes.length)]);
        saveCard();
    }

    private void changeSlot(int inventoryIndex, boolean next) {
        if (inventoryIndex < 0 || inventoryIndex >= TransferCards.INVENTORY_SLOTS) {
            return;
        }
        var slots = TransferCards.getSelectedSlots(card);
        int max = kind == Kind.IMPORT ? 1 : TransferCards.getActiveFilterSlots(upgrades);
        slots[inventoryIndex] = next && slots[inventoryIndex] < max ? slots[inventoryIndex] + 1 : 0;
        TransferCards.setSelectedSlots(card, slots);
        saveCard();
    }

    @Override
    public boolean isSlotEnabled(int row) {
        return TransferCards.getActiveFilterSlots(upgrades) > TransferCards.BASE_FILTER_SLOTS
                + row * TransferCards.FILTER_SLOTS_PER_CAPACITY_CARD;
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            // The card was taken out of the terminal
            if (TransferCards.getCard(host.getItemStack(), kind).isEmpty()) {
                setValidMenu(false);
            }
            fuzzyMode = TransferCards.getFuzzyMode(card);
            selectedSlots = Arrays.stream(TransferCards.getSelectedSlots(card))
                    .mapToObj(Integer::toString)
                    .collect(Collectors.joining(","));
        }
        super.broadcastChanges();
    }

    @Override
    public WirelessTerminalMenuHost<?> getHost() {
        return host;
    }
}
