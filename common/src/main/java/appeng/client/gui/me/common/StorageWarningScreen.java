/*
 * Based on AE2 Storage Warnings by Unfamily (MIT License).
 */

package appeng.client.gui.me.common;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.FormattedCharSequence;

import guideme.PageAnchor;

import appeng.client.gui.AESubScreen;
import appeng.client.gui.style.PaletteColor;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.localization.GuiText;
import appeng.helpers.StorageCapacityScanner;
import appeng.menu.me.common.MEStorageMenu;

/**
 * Shown in place of a just opened terminal while the storage of its network is running out of space.
 */
public class StorageWarningScreen<C extends MEStorageMenu> extends AESubScreen<C, MEStorageScreen<C>> {

    static final PageAnchor HELP_PAGE = PageAnchor
            .page(AppEng.makeId("items-blocks-machines/storage_warnings.md"));

    private static final int WIDTH = 220;
    private static final int TEXT_LEFT = 10;
    private static final int TEXT_TOP = 22;
    private static final int LINE_HEIGHT = 12;
    private static final int BUTTON_AREA = 36;

    private final List<FormattedCharSequence> lines = new ArrayList<>();

    private StorageWarningScreen(MEStorageScreen<C> parent, List<StorageCapacityScanner.Warning> warnings) {
        super(parent, "/screens/terminals/storage_warning.json");

        var font = Minecraft.getInstance().font;
        for (var warning : warnings) {
            var text = warning.types() ? GuiText.StorageWarningTypes : GuiText.StorageWarningBytes;
            lines.addAll(font.split(
                    text.text(warning.keyType().getDescription(), warning.remainingPercent()),
                    WIDTH - 2 * TEXT_LEFT));
        }

        widgets.addButton("ignore", GuiText.StorageWarningIgnore.text(), this::returnToParent);
        widgets.addButton("choose", GuiText.StorageWarningChoose.text(), () -> {
            returnToParent();
            StorageWarningTypesScreen.open(getParent());
        });
        setTextContent("dialog_title", GuiText.StorageWarningTitle.text().withStyle(ChatFormatting.DARK_RED));

        var height = TEXT_TOP + lines.size() * LINE_HEIGHT + BUTTON_AREA;
        this.style.getGeneratedBackground().setHeight(height);
        this.imageHeight = height;
    }

    /**
     * Replaces the current terminal screen with the warnings the player wants to see, if there are any. Terminals the
     * player returns to from one of their sub menus do not warn again.
     */
    public static void show(List<StorageCapacityScanner.Warning> warnings) {
        var config = AEConfig.instance();
        if (!config.isStorageWarnings()
                || !(Minecraft.getInstance().screen instanceof MEStorageScreen<?> terminal)
                || terminal.getMenu().isReturnedFromSubScreen()) {
            return;
        }

        var wanted = warnings.stream()
                .filter(warning -> config.isStorageWarningFor(warning.keyType().getId()))
                .toList();
        if (!wanted.isEmpty()) {
            open(terminal, wanted);
        }
    }

    private static <C extends MEStorageMenu> void open(MEStorageScreen<C> terminal,
            List<StorageCapacityScanner.Warning> warnings) {
        terminal.switchToScreen(new StorageWarningScreen<>(terminal, warnings));
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        var color = style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB();
        var y = TEXT_TOP;
        for (var line : lines) {
            guiGraphics.drawString(font, line, TEXT_LEFT, y, color, false);
            y += LINE_HEIGHT;
        }
    }

    @Nullable
    @Override
    protected PageAnchor getHelpTopic() {
        return HELP_PAGE;
    }
}
