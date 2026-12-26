package appeng.integration.modules.sophisticated;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.menu.AEBaseMenu;
import appeng.menu.me.common.MEStorageMenu;

public final class RemoteMenus {
    static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, "ae2");

    public static final DeferredHolder<MenuType<?>, MenuType<MEStorageMenu>> TERMINAL = MENUS
            .register("remote_terminal", () -> IMenuTypeExtension.create(RemoteMenus::terminalFromNetwork));
    public static final DeferredHolder<MenuType<?>, MenuType<RemoteCraftingTermMenu>> CRAFTING = MENUS
            .register("remote_crafting", () -> IMenuTypeExtension.create(RemoteMenus::craftingFromNetwork));

    private RemoteMenus() {
    }

    private static RemoteTerminalHost clientHost(Inventory inventory, RegistryFriendlyByteBuf data) {
        var upgrade = ItemStack.STREAM_CODEC.decode(data);
        return new RemoteTerminalHost(inventory.player, new RemoteTerminalLocator(upgrade, null, () -> true));
    }

    private static MEStorageMenu terminalFromNetwork(int id, Inventory inventory, RegistryFriendlyByteBuf data) {
        return new MEStorageMenu(TERMINAL.get(), id, inventory, clientHost(inventory, data));
    }

    private static RemoteCraftingTermMenu craftingFromNetwork(int id, Inventory inventory,
            RegistryFriendlyByteBuf data) {
        return new RemoteCraftingTermMenu(id, inventory, clientHost(inventory, data));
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
        player.openMenu(new MenuProvider() {
            @Override
            public Component getDisplayName() {
                return upgrade.getHoverName();
            }

            @Nullable
            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player p) {
                var host = new RemoteTerminalHost(p, locator);
                AEBaseMenu menu = crafting ? new RemoteCraftingTermMenu(id, inventory, host)
                        : new MEStorageMenu(TERMINAL.get(), id, inventory, host);
                // Needed by the autocrafting menus to come back to this terminal
                menu.setLocator(locator);
                return menu;
            }

            @Override
            public boolean shouldTriggerClientSideContainerClosingOnOpen() {
                // Keeps the mouse position when returning from the crafting menus
                return !(player.containerMenu instanceof AEBaseMenu);
            }
        }, buffer -> ItemStack.STREAM_CODEC.encode(buffer, upgrade));
        return true;
    }
}
