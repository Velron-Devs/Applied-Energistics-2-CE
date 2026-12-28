/*
 * Ported from Wireless Terminal Color! by Fooba, LGPL-3.0-only.
 */
package appeng.init.client.color;

import com.mojang.blaze3d.systems.RenderSystem;

import org.lwjgl.glfw.GLFW;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.client.gui.me.common.TerminalSettingsScreen;
import appeng.client.gui.style.BackgroundGenerator;
import appeng.core.localization.GuiText;
import appeng.core.network.color.RenameTerminalPayload;
import appeng.core.network.color.ToggleRainbowPayload;
import appeng.helpers.color.TerminalColor;

public final class TerminalColorClient {
    private TerminalColorClient() {
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(TerminalColorClient::registerItemColors);
        NeoForge.EVENT_BUS.addListener(TerminalColorClient::addSettings);
        NeoForge.EVENT_BUS.addListener(TerminalColorClient::addTooltip);
    }

    // Layer 1 is the screen and antenna tip, invisible while the terminal has no color
    private static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, layer) -> {
            if (layer != 1) {
                return -1;
            }
            var color = TerminalColor.color(stack);
            return color == -1 ? 0 : FastColor.ARGB32.opaque(color);
        }, TerminalColor.terminals().toArray(ItemLike[]::new));
    }

    private static void addTooltip(ItemTooltipEvent event) {
        if (TerminalColor.hasAllDyes(event.getItemStack())) {
            event.getToolTip().add(GuiText.TerminalRainbowReady.text().withStyle(ChatFormatting.LIGHT_PURPLE));
        }
    }

    /**
     * Tints the background of a terminal screen with a lighter shade of the terminal's color.
     *
     * @return Whether {@link #endTint} has to be called.
     */
    public static boolean startTint(Object menu) {
        var terminal = TerminalColor.openTerminal(menu);
        var color = terminal.isEmpty() ? -1 : TerminalColor.color(terminal);
        if (color == -1) {
            return false;
        }
        RenderSystem.setShaderColor(lighten(color >> 16 & 0xFF), lighten(color >> 8 & 0xFF), lighten(color & 0xFF), 1);
        return true;
    }

    public static void endTint(GuiGraphics guiGraphics) {
        guiGraphics.flush();
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }

    private static float lighten(int channel) {
        return (channel + (255 - channel) * 0.55f) / 255f;
    }

    private static void addSettings(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof TerminalSettingsScreen<?> screen)) {
            return;
        }
        var terminal = TerminalColor.openTerminal(screen.getMenu());
        if (terminal.isEmpty()) {
            return;
        }
        var font = Minecraft.getInstance().font;
        var left = screen.getGuiLeft();
        var top = screen.getGuiTop() + screen.getYSize() - 3;

        event.addListener(new Panel(left, top, screen.getXSize(), 30));
        var nameBox = new RenameBox(font, left + 10, top + 7, screen.getXSize() - 74, GuiText.TerminalRename.text());
        nameBox.setMaxLength(TerminalColor.MAX_NAME_LENGTH);
        nameBox.setHint(GuiText.TerminalRename.text());
        var name = terminal.get(DataComponents.CUSTOM_NAME);
        nameBox.setValue(name == null ? "" : name.getString());
        event.addListener(nameBox);
        event.addListener(Button.builder(GuiText.TerminalRenameConfirm.text(), button -> nameBox.confirm())
                .bounds(left + screen.getXSize() - 60, top + 5, 50, 20)
                .build());

        if (TerminalColor.hasAllDyes(terminal)) {
            event.addListener(new Panel(left, top + 30, screen.getXSize(), 30));
            event.addListener(Button.builder(GuiText.TerminalRainbowToggle.text(),
                    button -> PacketDistributor.sendToServer(new ToggleRainbowPayload()))
                    .bounds(left + 10, top + 35, screen.getXSize() - 20, 20)
                    .build());
        }
    }

    private static final class Panel extends AbstractWidget {
        private Panel(int x, int y, int width, int height) {
            super(x, y, width, height, CommonComponents.EMPTY);
            this.active = false;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            BackgroundGenerator.draw(width, height, guiGraphics, getX(), getY());
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) {
        }
    }

    /**
     * Keeps the key presses, so that typing the inventory key doesn't close the screen.
     */
    private static final class RenameBox extends EditBox {
        private RenameBox(Font font, int x, int y, int width, Component message) {
            super(font, x, y, width, 16, message);
        }

        private void confirm() {
            PacketDistributor.sendToServer(new RenameTerminalPayload(getValue()));
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (isFocused() && (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER)) {
                confirm();
                return true;
            }
            return super.keyPressed(keyCode, scanCode, modifiers)
                    || keyCode != GLFW.GLFW_KEY_ESCAPE && canConsumeInput();
        }
    }
}
