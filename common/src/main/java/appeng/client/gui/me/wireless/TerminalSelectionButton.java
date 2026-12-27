/*
 * Based on the terminal selector of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Icon;
import appeng.client.gui.style.BackgroundGenerator;
import appeng.client.gui.widgets.IconButton;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.wireless.WirelessTerminalKind;

/**
 * The single toolbar button of the universal terminal. It opens a panel to the left, from which one of the installed
 * terminals is picked.
 */
class TerminalSelectionButton extends IconButton {
    private static final int BUTTON_WIDTH = 18;
    private static final int BUTTON_HEIGHT = 20;
    private static final int MAX_ROWS = 3;
    private static final int GAP = 2;
    private static final int PANEL_GAP = 5;
    private static final int PADDING = 3;

    private final AEBaseScreen<?> screen;
    private final ItemStack stack;
    private final List<WirelessTerminalKind> terminals;
    private boolean menuOpen;
    private List<Component> tooltip = List.of();

    TerminalSelectionButton(AEBaseScreen<?> screen, ItemStack stack) {
        super(btn -> {
        });
        this.screen = screen;
        this.stack = stack;
        this.terminals = UniversalTerminalItem.getTerminals(stack);
        setMessage(currentTooltip());
    }

    private Component currentTooltip() {
        return GuiText.WirelessCurrentTerminal
                .text(UniversalTerminalItem.getTerminalName(UniversalTerminalItem.getCurrentTerminal(stack)));
    }

    @Override
    protected Icon getIcon() {
        return Icon.COG;
    }

    @Override
    protected net.minecraft.world.item.Item getItemOverlay() {
        return UniversalTerminalItem.getSingleTerminal(UniversalTerminalItem.getCurrentTerminal(stack));
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partial) {
        if (!visible) {
            return;
        }
        super.renderWidget(guiGraphics, mouseX, mouseY, partial);
        tooltip = isHovered() ? List.of(currentTooltip()) : List.of();
        if (!menuOpen) {
            return;
        }

        BackgroundGenerator.draw(panelWidth(), panelHeight(), guiGraphics, panelX(), panelY());
        var current = UniversalTerminalItem.getCurrentTerminal(stack);
        for (int i = 0; i < terminals.size(); i++) {
            var kind = terminals.get(i);
            int x = buttonX(i);
            int y = buttonY(i);
            boolean hovered = isOver(i, mouseX, mouseY);
            int yOffset = hovered ? 1 : 0;
            var background = hovered ? Icon.TOOLBAR_BUTTON_BACKGROUND_HOVER
                    : kind == current ? Icon.TOOLBAR_BUTTON_BACKGROUND_FOCUS : Icon.TOOLBAR_BUTTON_BACKGROUND;
            background.getBlitter().dest(x, y + yOffset, BUTTON_WIDTH, BUTTON_HEIGHT).zOffset(2).blit(guiGraphics);
            guiGraphics.renderItem(new ItemStack(UniversalTerminalItem.getSingleTerminal(kind)), x + 1,
                    y + 2 + yOffset, 0, 3);
            if (hovered) {
                tooltip = List.of(UniversalTerminalItem.getTerminalName(kind));
            }
        }
    }

    @Override
    public void onPress() {
        menuOpen = !menuOpen;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (menuOpen && button == 0) {
            var kind = terminalAt(mouseX, mouseY);
            if (kind != null) {
                menuOpen = false;
                WirelessTerminalControls.send(WirelessTerminalActionPacket.Action.SWITCH_TERMINAL, kind.ordinal(), 0);
                return true;
            }
        }
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        menuOpen = false;
        return false;
    }

    @Override
    public List<Component> getTooltipMessage() {
        return tooltip;
    }

    @Override
    public Rect2i getTooltipArea() {
        if (!menuOpen) {
            return super.getTooltipArea();
        }
        int x = panelX() - 1;
        int y = panelY() - 1;
        int right = getX() + getWidth();
        int bottom = Math.max(getY() + getHeight(), panelY() + panelHeight() + 1);
        return new Rect2i(x, y, right - x, bottom - y);
    }

    /**
     * The area of the open panel, which recipe viewers have to stay out of.
     */
    ICompositeWidget panelArea() {
        return new ICompositeWidget() {
            @Override
            public void setPosition(Point position) {
                // The panel follows the button, which is positioned by the toolbar
            }

            @Override
            public void setSize(int width, int height) {
            }

            @Override
            public Rect2i getBounds() {
                if (!menuOpen) {
                    return new Rect2i(0, 0, 0, 0);
                }
                return new Rect2i(panelX() - screen.getGuiLeft(), panelY() - screen.getGuiTop(), panelWidth(),
                        panelHeight());
            }
        };
    }

    @Nullable
    private WirelessTerminalKind terminalAt(double mouseX, double mouseY) {
        for (int i = 0; i < terminals.size(); i++) {
            if (isOver(i, mouseX, mouseY)) {
                return terminals.get(i);
            }
        }
        return null;
    }

    private boolean isOver(int index, double mouseX, double mouseY) {
        int x = buttonX(index);
        int y = buttonY(index);
        return mouseX >= x && mouseY >= y && mouseX < x + BUTTON_WIDTH && mouseY < y + BUTTON_HEIGHT;
    }

    private int rows() {
        return Math.clamp(terminals.size(), 1, MAX_ROWS);
    }

    private int columns() {
        return Math.max(1, (terminals.size() + rows() - 1) / rows());
    }

    private int panelWidth() {
        return PADDING * 2 + columns() * BUTTON_WIDTH + (columns() - 1) * GAP;
    }

    private int panelHeight() {
        return PADDING * 2 + 2 + rows() * BUTTON_HEIGHT + (rows() - 1) * GAP;
    }

    private int panelX() {
        return getX() - PANEL_GAP - panelWidth();
    }

    private int panelY() {
        return getY();
    }

    private int buttonX(int index) {
        return panelX() + PADDING + (index / rows()) * (BUTTON_WIDTH + GAP);
    }

    private int buttonY(int index) {
        return panelY() + PADDING + (index % rows()) * (BUTTON_HEIGHT + GAP);
    }
}
