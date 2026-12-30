package appeng.client.gui.astral;

import static appeng.client.gui.astral.AstralGuiArt.AQUA_LIGHT;
import static appeng.client.gui.astral.AstralGuiArt.CREAM;
import static appeng.client.gui.astral.AstralGuiArt.GOLD;
import static appeng.client.gui.astral.AstralGuiArt.INK;
import static appeng.client.gui.astral.AstralGuiArt.STARLIGHT;
import static appeng.client.gui.astral.AstralGuiArt.frame;
import static appeng.client.gui.astral.AstralGuiArt.inset;
import static appeng.client.gui.astral.AstralGuiArt.line;
import static appeng.client.gui.astral.AstralGuiArt.skyBand;
import static appeng.client.gui.astral.AstralGuiArt.slot;
import static appeng.client.gui.astral.AstralGuiArt.star;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.menu.astral.UpgradeMenu;

public final class UpgradeScreen extends UpgradableScreen<UpgradeMenu> {
    public UpgradeScreen(UpgradeMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 200;
        imageHeight = 184;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partial, int mx, int my) {
        int x = leftPos, y = topPos;
        frame(g, x, y, imageWidth, imageHeight);
        skyBand(g, x + 10, y + 10, 180, 65, 148, 96);
        var name = font.substrByWidth(title, 168);
        g.drawString(font, Language.getInstance().getVisualOrder(name),
                x + (imageWidth - font.width(name)) / 2, y + 17, CREAM, false);
        g.drawCenteredString(font, upgradeText("title"), x + 100, y + 32, STARLIGHT);
        for (int side : new int[] { -1, 1 }) {
            int origin = x + 100;
            int tint = menu.speed() > 1 ? AQUA_LIGHT : GOLD;
            line(g, origin + 39 * side, y + 57, origin + 52 * side, y + 51, tint);
            line(g, origin + 52 * side, y + 51, origin + 64 * side, y + 60, tint);
            line(g, origin + 64 * side, y + 60, origin + 76 * side, y + 46, tint);
            star(g, origin + 52 * side, y + 51, 2, tint);
            star(g, origin + 64 * side, y + 60, 1, tint);
            star(g, origin + 76 * side, y + 46, 3, tint);
        }
        renderUpgrades(g);
        g.drawString(font, playerInventoryTitle, x + 18, y + 81, INK, false);
        g.fill(x + 24 + font.width(playerInventoryTitle), y + 85, x + 182, y + 86, GOLD);
        inset(g, x + 13, y + 93, 174, 82);
        for (int i = 0; i < menu.upgradeStart(); i++) {
            var slot = menu.getSlot(i);
            slot(g, x + slot.x, y + slot.y, false);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mx, int my) {
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float partial) {
        super.render(g, mx, my, partial);
        renderTooltip(g, mx, my);
    }
}
