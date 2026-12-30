package appeng.integration.modules.sophisticated;

import java.util.function.BooleanSupplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.locator.MenuLocators;

/**
 * Lets the autocrafting menus of AE2 find the remote terminal again. The wrapper only exists on the server, the client
 * just needs the upgrade item.
 */
record RemoteTerminalLocator(ItemStack upgrade, @Nullable RemoteUpgradeWrapper wrapper,
        BooleanSupplier stillOpen) implements ItemMenuHostLocator {

    static void register() {
        MenuLocators.register(RemoteTerminalLocator.class,
                (locator, buffer) -> ItemStack.STREAM_CODEC.encode((RegistryFriendlyByteBuf) buffer, locator.upgrade),
                RemoteTerminalLocator::read);
    }

    private static RemoteTerminalLocator read(FriendlyByteBuf buffer) {
        return new RemoteTerminalLocator(ItemStack.STREAM_CODEC.decode((RegistryFriendlyByteBuf) buffer), null,
                () -> true);
    }

    /** The upgrade does not sit in the inventory of the player, so the host is created directly. */
    @Override
    public <T> T locate(Player player, Class<T> hostInterface) {
        var host = new RemoteTerminalHost(player, this);
        return hostInterface.isInstance(host) ? hostInterface.cast(host) : null;
    }

    @Override
    public ItemStack locateItem(Player player) {
        return upgrade;
    }

    @Nullable
    @Override
    public BlockHitResult hitResult() {
        return null;
    }
}
