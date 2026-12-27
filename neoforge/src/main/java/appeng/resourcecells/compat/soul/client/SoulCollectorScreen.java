package appeng.resourcecells.compat.soul.client;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.implementations.UpgradeableScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.resourcecells.compat.soul.SoulCollectorMenu;
import appeng.resourcecells.compat.soul.SoulText;

/** The Soul Collector's screen: its Range Card slots, with the Laser Bases it reaches, its range and its yield. */
public class SoulCollectorScreen extends UpgradeableScreen<SoulCollectorMenu> {
    public SoulCollectorScreen(
            SoulCollectorMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        var side = 2 * menu.chunkRadius + 1;
        setTextContent("lasers", SoulText.CollectorLasers.text(menu.lasers));
        setTextContent("range", SoulText.CollectorRange.text(side, side));
        setTextContent("collected", SoulText.CollectorCollected.text(menu.lastMinuteSouls));
    }
}
