package appeng.client.gui.astral;

import static appeng.client.gui.astral.AstralGuiArt.AQUA_LIGHT;
import static appeng.client.gui.astral.AstralGuiArt.GOLD_SHADE;
import static appeng.client.gui.astral.AstralGuiArt.PARCHMENT;
import static appeng.client.gui.astral.AstralGuiArt.STARLIGHT;
import static appeng.client.gui.astral.AstralGuiArt.slot;
import static appeng.client.gui.astral.AstralGuiArt.socket;
import static appeng.client.gui.astral.AstralGuiArt.star;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.helpers.astral.MachineUpgrades;
import appeng.menu.astral.UpgradableMenu;

abstract class UpgradableScreen<T extends UpgradableMenu> extends AbstractContainerScreen<T> {
    protected UpgradableScreen(T menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    protected static Component upgradeText(String key, Object... args) {
        return Component.translatable("gui.ae2.astral.upgrade." + key, args);
    }

    protected void renderUpgrades(GuiGraphics g) {
        var first = menu.getSlot(menu.upgradeStart());
        if (!first.isActive())
            return;
        int x = leftPos + first.x, y = topPos + first.y;
        int speed = menu.speed();
        int accent = speed == 1 ? PARCHMENT : STARLIGHT;
        g.fillGradient(x - 26, y - 2, x + 38, y + 18, 0xFF10172D, 0xFF263955);
        g.renderOutline(x - 26, y - 2, 64, 20, GOLD_SHADE);
        String label = "×" + speed;
        g.drawString(font, label, x - 14 - font.width(label) / 2, y + 4, accent, false);
        for (int i = 0; i < MachineUpgrades.SLOTS; i++) {
            var slot = menu.getSlot(menu.upgradeStart() + i);
            int sx = leftPos + slot.x;
            boolean filled = slot.hasItem();
            socket(g, sx, y, filled ? 0xFF254F68 : 0xFF142037);
            if (filled) {
                g.renderOutline(sx - 1, y - 1, 18, 18, AQUA_LIGHT);
            } else {
                // Recessed card outline with a four-point star, visible even with an item on the cursor.
                g.renderOutline(sx + 3, y + 2, 9, 12, 0xFF445876);
                g.fill(sx + 12, y + 5, sx + 13, y + 10, 0xFF547690);
                star(g, sx + 7, y + 7, 2, 0xFF567595, 0xFF91B3C7);
            }
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics g, int mx, int my) {
        var first = menu.getSlot(menu.upgradeStart());
        if (first.isActive() && isHovering(first.x - 26, first.y - 2, 64, 20, mx, my)
                && (hoveredSlot == null || !hoveredSlot.hasItem())) {
            g.renderComponentTooltip(font, List.of(upgradeText("slot").copy().withStyle(ChatFormatting.GOLD),
                    upgradeText("insert"), upgradeText("speed", menu.speed()).copy().withStyle(ChatFormatting.AQUA)),
                    mx, my);
            return;
        }
        super.renderTooltip(g, mx, my);
    }
}
