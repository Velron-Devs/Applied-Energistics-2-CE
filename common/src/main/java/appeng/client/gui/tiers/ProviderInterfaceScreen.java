package appeng.client.gui.tiers;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.implementations.InterfaceScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.TabButton;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.TierText;
import appeng.helpers.tiers.ProviderHost;
import appeng.menu.tiers.ProviderInterfaceMenu;

public class ProviderInterfaceScreen extends InterfaceScreen<ProviderInterfaceMenu> {
    public ProviderInterfaceScreen(ProviderInterfaceMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        widgets.add("openPatterns", new TabButton(AEBlocks.PATTERN_PROVIDER.stack(),
                TierText.OpenPatterns.text(),
                button -> menu.openPatterns()));
        if (!title.getString().isEmpty()) {
            setTextContent("dialog_title", title);
        } else if (menu.getTarget() instanceof ProviderHost host) {
            setTextContent("dialog_title", host.getMainMenuIcon().getHoverName());
        }
    }
}
