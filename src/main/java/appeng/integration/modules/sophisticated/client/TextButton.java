package appeng.integration.modules.sophisticated.client;

import java.util.function.IntConsumer;
import java.util.function.Supplier;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;

import net.p3pp3rf1y.sophisticatedcore.client.gui.controls.WidgetBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Dimension;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Position;

/**
 * Plain button with a label, drawn without textures.
 */
class TextButton extends WidgetBase {
    static final int WIDTH = 72;
    private static final int HEIGHT = 14;

    private final Supplier<Component> label;
    private final IntConsumer onPress;
    private final boolean rightClick;

    TextButton(Position position, Supplier<Component> label, Runnable onPress) {
        this(position, label, direction -> onPress.run(), false);
    }

    /** A button that receives 1 for a left click and -1 for a right click. */
    TextButton(Position position, Supplier<Component> label, IntConsumer onStep) {
        this(position, label, onStep, true);
    }

    private TextButton(Position position, Supplier<Component> label, IntConsumer onPress, boolean rightClick) {
        super(position, new Dimension(WIDTH, HEIGHT));
        this.label = label;
        this.onPress = onPress;
        this.rightClick = rightClick;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, Minecraft minecraft, int mouseX, int mouseY) {
        guiGraphics.fill(x, y, x + WIDTH, y + HEIGHT, 0xFF373737);
        guiGraphics.fill(x + 1, y + 1, x + WIDTH - 1, y + HEIGHT - 1,
                isMouseOver(mouseX, mouseY) ? 0xFF8B8BC0 : 0xFF8B8B8B);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        var text = font.substrByWidth(label.get(), WIDTH - 4).getString();
        guiGraphics.drawString(font, text, x + (WIDTH - font.width(text)) / 2, y + 3, 0xFFFFFF);
    }

    @Override
    public void renderTooltip(net.minecraft.client.gui.screens.Screen screen, GuiGraphics guiGraphics, int mouseX,
            int mouseY) {
        if (isMouseOver(mouseX, mouseY) && font.width(label.get()) > WIDTH - 4) {
            guiGraphics.renderTooltip(font, label.get(), mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0 && !(rightClick && button == 1) || !isMouseOver(mouseX, mouseY)) {
            return false;
        }
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1));
        onPress.accept(button == 0 ? 1 : -1);
        return true;
    }
}
