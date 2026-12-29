package appeng.client.gui.spawner;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.SpawnerText;
import appeng.menu.spawner.MESpawnerMenu;

public class MESpawnerScreen extends SpawnerMachineScreen<MESpawnerMenu> {
    public MESpawnerScreen(MESpawnerMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        setStatus();
        setTextContent("power_usage", SpawnerText.PowerUsage.text(menu.powerUsage));
    }
}
