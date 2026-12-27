package appeng.client.gui.me.items;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEKey;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.crafting.pattern.PatternInputTags;
import appeng.menu.me.items.PatternEncodingTermMenu;

/**
 * Lets the player pick the tag that an input of a pattern accepts.
 */
public class SelectInputTagScreen<C extends PatternEncodingTermMenu>
        extends AESubScreen<C, PatternEncodingTermScreen<C>> {
    private static final int VISIBLE_ROWS = 9;
    private static final int ROW_HEIGHT = 18;
    private static final int LIST_X = 8;
    private static final int LIST_Y = 40;
    private static final int LIST_WIDTH = 170;
    private static final int TOOLTIP_MEMBERS = 12;

    private final int inputIndex;
    private final AEKey what;
    /**
     * The first entry is null and stands for "only the exact item".
     */
    private final List<ResourceLocation> entries = new ArrayList<>();
    private final Scrollbar scrollbar;

    public SelectInputTagScreen(PatternEncodingTermScreen<C> parent, int inputIndex, AEKey what) {
        super(parent, "/screens/terminals/input_tag.json");

        this.inputIndex = inputIndex;
        this.what = what;
        this.entries.add(null);
        this.entries.addAll(PatternInputTags.tagsOf(what));

        var label = menu.getHost().getMainMenuIcon().getHoverName();
        widgets.add("back", new TabButton(Icon.BACK, label, btn -> returnToParent()));

        this.scrollbar = widgets.addScrollBar("scrollbar");
        this.scrollbar.setHeight(VISIBLE_ROWS * ROW_HEIGHT);
        this.scrollbar.setRange(0, Math.max(0, entries.size() - VISIBLE_ROWS), 2);
    }

    private int getHoveredEntry(double mouseX, double mouseY) {
        var x = mouseX - leftPos - LIST_X;
        var y = mouseY - topPos - LIST_Y;
        if (x < 0 || x >= LIST_WIDTH || y < 0 || y >= VISIBLE_ROWS * ROW_HEIGHT) {
            return -1;
        }
        var index = scrollbar.getCurrentScroll() + (int) y / ROW_HEIGHT;
        return index < entries.size() ? index : -1;
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        var textColor = style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB();
        var selected = menu.getInputTags().get(inputIndex);
        var hovered = getHoveredEntry(mouseX, mouseY);

        for (int row = 0; row < VISIBLE_ROWS; row++) {
            var index = scrollbar.getCurrentScroll() + row;
            if (index >= entries.size()) {
                break;
            }

            var tag = entries.get(index);
            var y = LIST_Y + row * ROW_HEIGHT;
            if (java.util.Objects.equals(tag, selected)) {
                guiGraphics.fill(LIST_X, y, LIST_X + LIST_WIDTH, y + ROW_HEIGHT, 0x6040A040);
            } else if (index == hovered) {
                guiGraphics.fill(LIST_X, y, LIST_X + LIST_WIDTH, y + ROW_HEIGHT, 0x40FFFFFF);
            }

            var icon = getIcon(tag);
            if (icon != null) {
                AEKeyRendering.drawInGui(minecraft, guiGraphics, LIST_X + 1, y + 1, icon);
            }

            var name = tag == null ? GuiText.InputTagExact.text().getString() : "#" + tag;
            // Keep the end of long tag ids visible, since that's the distinctive part
            if (font.width(name) > LIST_WIDTH - 24) {
                name = "..." + font.plainSubstrByWidth(name, LIST_WIDTH - 24 - font.width("..."), true);
            }
            guiGraphics.drawString(font, name, LIST_X + 22, y + 5, textColor, false);
        }
    }

    @Nullable
    private AEKey getIcon(@Nullable ResourceLocation tag) {
        if (tag == null) {
            return what;
        }
        var members = PatternInputTags.members(what, tag);
        if (members.isEmpty()) {
            return null;
        }
        return members.get((int) (Util.getMillis() / 1000 % members.size()));
    }

    @Override
    public boolean mouseClicked(double xCoord, double yCoord, int btn) {
        var index = getHoveredEntry(xCoord, yCoord);
        if (btn == 0 && index != -1) {
            menu.setInputTag(inputIndex, entries.get(index));
            returnToParent();
            return true;
        }
        return super.mouseClicked(xCoord, yCoord, btn);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
        var index = getHoveredEntry(x, y);
        if (index == -1 || entries.get(index) == null) {
            super.renderTooltip(guiGraphics, x, y);
            return;
        }

        var tag = entries.get(index);
        var members = PatternInputTags.members(what, tag);
        var lines = new ArrayList<Component>();
        lines.add(Component.literal("#" + tag));
        for (int i = 0; i < Math.min(TOOLTIP_MEMBERS, members.size()); i++) {
            lines.add(members.get(i).getDisplayName().copy().withStyle(ChatFormatting.GRAY));
        }
        if (members.size() > TOOLTIP_MEMBERS) {
            lines.add(Component.literal("+" + (members.size() - TOOLTIP_MEMBERS)).withStyle(ChatFormatting.DARK_GRAY));
        }
        drawTooltip(guiGraphics, x, y, lines);
    }
}
