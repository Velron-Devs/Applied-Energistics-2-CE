package appeng.integration.modules.sophisticated;

import java.util.function.BooleanSupplier;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.menu.AEBaseMenu;
import appeng.menu.me.common.MEStorageMenu;

public final class RemoteMenus {
    public static final MenuType<MEStorageMenu> TERMINAL = SophisticatedPlatform
            .createMenuType(RemoteMenus::terminalFromNetwork);
    public static final MenuType<RemoteCraftingTermMenu> CRAFTING = SophisticatedPlatform
            .createMenuType(RemoteMenus::craftingFromNetwork);

    /** Reads what the server sends when it opens the menu. */
    @FunctionalInterface
    interface FromNetwork<M extends AbstractContainerMenu> {
        M create(int id, Inventory inventory, ItemStack upgrade);
    }

    private RemoteMenus() {
    }

    private static RemoteTerminalHost clientHost(Inventory inventory, ItemStack upgrade) {
        return new RemoteTerminalHost(inventory.player, new RemoteTerminalLocator(upgrade, null, () -> true));
    }

    private static MEStorageMenu terminalFromNetwork(int id, Inventory inventory, ItemStack upgrade) {
        return new MEStorageMenu(TERMINAL, id, inventory, clientHost(inventory, upgrade));
    }

    private static RemoteCraftingTermMenu craftingFromNetwork(int id, Inventory inventory,
            ItemStack upgrade) {
        return new RemoteCraftingTermMenu(id, inventory, clientHost(inventory, upgrade));
    }

    /**
     * @return False if the network cannot be reached.
     */
    static boolean open(ServerPlayer player, RemoteUpgradeWrapper wrapper, BooleanSupplier stillOpen) {
        var upgrade = wrapper.getUpgradeStack();
        if (wrapper.network(player.level(), player.position(), player) == null) {
            player.displayClientMessage(Component.translatable("ae2remote.not_connected"), true);
            return false;
        }
        boolean crafting = wrapper.kind() == RemoteKind.CRAFTING;
        var locator = new RemoteTerminalLocator(upgrade, wrapper, stillOpen);
        // Keeps the mouse position when returning from the crafting menus
        boolean closeCurrent = !(player.containerMenu instanceof AEBaseMenu);
        SophisticatedPlatform.openMenu(player, upgrade, closeCurrent, (id, inventory, p) -> {
            var host = new RemoteTerminalHost(p, locator);
            AEBaseMenu menu = crafting ? new RemoteCraftingTermMenu(id, inventory, host)
                    : new MEStorageMenu(TERMINAL, id, inventory, host);
            // Needed by the autocrafting menus to come back to this terminal
            menu.setLocator(locator);
            return menu;
        });
        return true;
    }
}
