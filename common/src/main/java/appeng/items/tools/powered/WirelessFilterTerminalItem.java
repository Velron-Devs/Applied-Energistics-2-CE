/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */

package appeng.items.tools.powered;

import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

import appeng.api.util.IConfigManager;
import appeng.helpers.WirelessFilterTerminalMenuHost;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.menu.me.wireless.WirelessFilterTermMenu;

public class WirelessFilterTerminalItem extends WirelessTerminalItem {
    public static final String HOTKEY_ID = "wireless_filter_terminal";

    public WirelessFilterTerminalItem(DoubleSupplier powerCapacity, Properties props) {
        super(powerCapacity, props);
    }

    @Override
    public MenuType<?> getMenuType() {
        return WirelessFilterTermMenu.TYPE;
    }

    @Override
    public String getHotkeyId(ItemStack stack) {
        return HOTKEY_ID;
    }

    @Override
    public IConfigManager getConfigManager(Supplier<ItemStack> target) {
        return IConfigManager.builder(target).build();
    }

    @Nullable
    @Override
    public WirelessTerminalMenuHost<?> getMenuHost(Player player, ItemMenuHostLocator locator,
            @Nullable BlockHitResult hitResult) {
        return new WirelessFilterTerminalMenuHost<>(this, player, locator,
                (p, sm) -> openFromInventory(p, locator, true));
    }
}
