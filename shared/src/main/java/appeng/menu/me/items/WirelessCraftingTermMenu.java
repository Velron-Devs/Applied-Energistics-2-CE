package appeng.menu.me.items;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.inventories.ISegmentedInventory;
import appeng.api.networking.IGridNode;
import appeng.helpers.WirelessCraftingTerminalMenuHost;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.me.wireless.ArmorSlot;

/**
 * Can only be used with a host that implements {@link ISegmentedInventory} and exposes an inventory named "crafting" to
 * store the crafting grid and output.
 *
 * @see appeng.client.gui.me.items.CraftingTermScreen
 */
public class WirelessCraftingTermMenu extends CraftingTermMenu {

    public static final MenuType<WirelessCraftingTermMenu> TYPE = MenuTypeBuilder
            .create(WirelessCraftingTermMenu::new, WirelessCraftingTerminalMenuHost.class)
            .build("wirelesscraftingterm");

    private final WirelessCraftingTerminalMenuHost<?> menuHost;

    public WirelessCraftingTermMenu(int id, Inventory ip, WirelessCraftingTerminalMenuHost monitorable) {
        super(TYPE, id, ip, monitorable, false);
        this.createPlayerInventorySlots(ip);
        this.menuHost = monitorable;

        // Armor and offhand, so they can be changed without closing the terminal
        addArmorSlot(ip, EquipmentSlot.HEAD, SlotSemantics.WIRELESS_HELMET);
        addArmorSlot(ip, EquipmentSlot.CHEST, SlotSemantics.WIRELESS_CHESTPLATE);
        addArmorSlot(ip, EquipmentSlot.LEGS, SlotSemantics.WIRELESS_LEGGINGS);
        addArmorSlot(ip, EquipmentSlot.FEET, SlotSemantics.WIRELESS_BOOTS);
        addArmorSlot(ip, EquipmentSlot.OFFHAND, SlotSemantics.WIRELESS_OFFHAND);
    }

    private void addArmorSlot(Inventory inventory, EquipmentSlot equipmentSlot, SlotSemantic semantic) {
        // The terminal itself must not be moved out of the slot it was opened from
        var index = equipmentSlot == EquipmentSlot.OFFHAND ? Inventory.SLOT_OFFHAND
                : Inventory.INVENTORY_SIZE + equipmentSlot.getIndex();
        var locked = menuHost.getPlayerInventorySlot() != null && menuHost.getPlayerInventorySlot() == index;
        addSlot(new ArmorSlot(inventory, equipmentSlot, locked), semantic);
    }

    @Override
    public IGridNode getGridNode() {
        return menuHost.getActionableNode();
    }
}
