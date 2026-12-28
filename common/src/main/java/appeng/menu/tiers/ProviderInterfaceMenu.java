package appeng.menu.tiers;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.helpers.InterfaceLogicHost;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.InterfaceMenu;
import appeng.menu.implementations.MenuTypeBuilder;

public class ProviderInterfaceMenu extends InterfaceMenu {
    private static final String ACTION_OPEN_PATTERNS = "openPatterns";

    public static final MenuType<ProviderInterfaceMenu> TYPE = MenuTypeBuilder
            .create(ProviderInterfaceMenu::new, InterfaceLogicHost.class)
            .build("tiered_provider_interface");

    public ProviderInterfaceMenu(MenuType<ProviderInterfaceMenu> type, int id, Inventory playerInventory,
            InterfaceLogicHost host) {
        super(type, id, playerInventory, host);
        registerClientAction(ACTION_OPEN_PATTERNS, this::openPatterns);
    }

    public void openPatterns() {
        if (isClientSide()) {
            sendClientAction(ACTION_OPEN_PATTERNS);
        } else {
            MenuOpener.open(ProviderMenu.TYPE, getPlayer(), getLocator());
        }
    }
}
