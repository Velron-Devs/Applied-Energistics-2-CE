/*
 * The magnet filter is based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.menu.me.wireless;


import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import appeng.api.ids.AEComponents;
import appeng.api.inventories.InternalInventory;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.AEBaseMenu;
import appeng.menu.ISubMenu;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.FakeSlot;
import appeng.wireless.WirelessInventories;

/**
 * The two ghost item filters of the magnet card.
 */
public class WirelessFilterMenu extends AEBaseMenu implements ISubMenu {
    public static final int FILTER_SIZE = 27;

    public static final MenuType<WirelessFilterMenu> MAGNET_TYPE = MenuTypeBuilder
            .<WirelessFilterMenu, WirelessTerminalMenuHost>create(
                    WirelessFilterMenu::new,
                    WirelessTerminalMenuHost.class)
            .build("wireless_magnet_filter");

    private final WirelessTerminalMenuHost<?> host;

    private WirelessFilterMenu(int id, Inventory ip, WirelessTerminalMenuHost<?> host) {
        super(MAGNET_TYPE, id, ip, host);
        this.host = host;

        addFilter(AEComponents.WIRELESS_MAGNET_PICKUP, SlotSemantics.WIRELESS_FILTER_TOP);
        addFilter(AEComponents.WIRELESS_MAGNET_INSERT, SlotSemantics.WIRELESS_FILTER_BOTTOM);
        createPlayerInventorySlots(ip);
    }

    private void addFilter(DataComponentType<ItemContainerContents> component, SlotSemantic semantic) {
        InternalInventory inv = WirelessInventories.create(host::getItemStack, component, FILTER_SIZE, 1,
                isClientSide());
        for (int i = 0; i < FILTER_SIZE; i++) {
            addSlot(new FakeSlot(inv, i), semantic);
        }
    }

    public ItemStack getTerminalStack() {
        return host.getItemStack();
    }

    @Override
    public WirelessTerminalMenuHost<?> getHost() {
        return host;
    }
}
