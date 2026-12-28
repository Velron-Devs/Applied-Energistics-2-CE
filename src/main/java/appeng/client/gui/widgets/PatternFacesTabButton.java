package appeng.client.gui.widgets;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import appeng.api.integrations.mekanism.ChemicalText;
import appeng.client.gui.Icon;

/**
 * Tab of the pattern encoding terminal which turns on the insertion faces of a processing pattern. Its radiation symbol
 * is drawn by code.
 */
public class PatternFacesTabButton extends TabButton {

    private static final int SIZE = 14;
    private static final int GREEN = 0xFF7CE30B;
    private static final int GREEN_DARK = 0xFF3F7A04;
    private static final int BLACK = 0xFF1B2A06;

    /** Pixel colors of the symbol, 0 is transparent. */
    private static final int[] PIXELS = createSymbol();

    public PatternFacesTabButton(OnPress onPress) {
        super((Icon) null, ChemicalText.PatternFacesTab.text(), onPress);
        setStyle(Style.HORIZONTAL);
    }

    @Override
    public List<Component> getTooltipMessage() {
        return List.of(getMessage(), ChemicalText.PatternFacesTabHint.text().withStyle(ChatFormatting.GRAY));
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partial) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partial);
        if (!this.visible) {
            return;
        }

        int originX = getX() + 4;
        int originY = getY() + 3;
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                var color = PIXELS[y * SIZE + x];
                if (color != 0) {
                    guiGraphics.fill(originX + x, originY + y, originX + x + 1, originY + y + 1, color);
                }
            }
        }
    }

    // A disc with three blades around a central dot
    private static int[] createSymbol() {
        var pixels = new int[SIZE * SIZE];
        double center = (SIZE - 1) / 2.0;
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                double dx = x - center;
                double dy = y - center;
                double radius = Math.sqrt(dx * dx + dy * dy);
                int color = 0;
                if (radius <= 6.6) {
                    if (radius > 5.6 || radius <= 1.5) {
                        color = BLACK;
                    } else if (radius <= 2.4) {
                        color = GREEN;
                    } else {
                        // Angle from the top; the blades are the 60 degree wedges centered at 0, 120 and 240
                        double angle = Math.toDegrees(Math.atan2(dx, -dy));
                        double wedge = ((angle % 120) + 120) % 120;
                        boolean blade = wedge < 30 || wedge > 90;
                        color = blade ? BLACK : radius > 4.6 ? GREEN_DARK : GREEN;
                    }
                }
                pixels[y * SIZE + x] = color;
            }
        }
        return pixels;
    }
}
