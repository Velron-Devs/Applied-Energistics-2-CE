package appeng.helpers.tiers;

import net.minecraft.world.entity.player.Player;

import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.util.IConfigManager;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.helpers.InterfaceLogicHost;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.SetStockAmountMenu;
import appeng.menu.locator.MenuHostLocator;
import appeng.menu.tiers.ProviderInterfaceMenu;
import appeng.menu.tiers.ProviderMenu;

public interface ProviderHost extends PatternProviderLogicHost, InterfaceLogicHost {
    CraftingTier tier();

    CombinedConfigManager combinedConfig();

    @Override
    default IConfigManager getConfigManager() {
        return combinedConfig();
    }

    @Override
    default IUpgradeInventory getUpgrades() {
        return getInterfaceLogic().getUpgrades();
    }

    @Override
    default int getPriority() {
        return getLogic().getPriority();
    }

    @Override
    default void setPriority(int newValue) {
        getLogic().setPriority(newValue);
        getInterfaceLogic().setPriority(newValue);
    }

    @Override
    default void openMenu(Player player, MenuHostLocator locator) {
        MenuOpener.open(ProviderMenu.TYPE, player, locator);
    }

    @Override
    default void returnToMainMenu(Player player, ISubMenu subMenu) {
        var type = subMenu instanceof SetStockAmountMenu ? ProviderInterfaceMenu.TYPE : ProviderMenu.TYPE;
        MenuOpener.returnTo(type, player, subMenu.getLocator());
    }
}
