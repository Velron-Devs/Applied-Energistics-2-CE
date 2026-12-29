package appeng.client.gui.spawner;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.api.config.ActionItems;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.ActionButton;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.SpawnerControllerMenu;

public class SpawnerControllerScreen extends SpawnerMachineScreen<SpawnerControllerMenu> {
    public SpawnerControllerScreen(SpawnerControllerMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        addToLeftToolbar(new ActionButton(ActionItems.CLOSE, button -> menu.clear()));
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setTextContent("conflict", menu.hasConflict
                ? SpawnerText.ControllerConflict.text().withStyle(ChatFormatting.RED)
                : Component.empty());
    }
}
