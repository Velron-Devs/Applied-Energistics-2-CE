package appeng.client.gui.tiers;

import appeng.core.localization.TierText;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;

import appeng.api.config.LockCraftingMode;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.ServerSettingToggleButton;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.client.gui.widgets.TabButton;
import appeng.client.gui.widgets.ToggleButton;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.ConfigButtonPacket;
import appeng.menu.tiers.ProviderMenu;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class ProviderScreen extends AEBaseScreen<ProviderMenu> {
    private static final int LOCK_TEXT_Y = 108;

    private final SettingToggleButton<YesNo> blockingButton;
    private final SettingToggleButton<LockCraftingMode> lockButton;
    private final ToggleButton terminalButton;
    private final Scrollbar scrollbar;
    private final AETextField searchField;

    private final IntArrayList matches = new IntArrayList();
    private final Map<ItemStack, String> searchTexts = new IdentityHashMap<>();
    private final int[] window = new int[ProviderMenu.VIEW_SIZE];
    private String query = "";
    private String matchedQuery = "";
    private int matchedVersion = -1;

    public ProviderScreen(ProviderMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        blockingButton = new ServerSettingToggleButton<>(Settings.BLOCKING_MODE, YesNo.NO);
        addToLeftToolbar(blockingButton);
        lockButton = new ServerSettingToggleButton<>(Settings.LOCK_CRAFTING_MODE, LockCraftingMode.NONE);
        addToLeftToolbar(lockButton);
        terminalButton = new ToggleButton(Icon.PATTERN_ACCESS_SHOW, Icon.PATTERN_ACCESS_HIDE,
                GuiText.PatternAccessTerminal.text(), GuiText.PatternAccessTerminalHint.text(),
                state -> PacketDistributor.sendToServer(
                        new ConfigButtonPacket(Settings.PATTERN_ACCESS_TERMINAL, isHandlingRightClick())));
        addToLeftToolbar(terminalButton);

        widgets.addOpenPriorityButton();
        widgets.add("openInterface", new TabButton(AEBlocks.INTERFACE.stack(),
                TierText.OpenInterface.text(),
                button -> menu.openInterface()));

        scrollbar = widgets.addScrollBar("scrollbar");
        searchField = widgets.addTextField("search");
        searchField.setPlaceholder(GuiText.SearchPlaceholder.text());
        searchField.setResponder(text -> {
            query = text.trim().toLowerCase(Locale.ROOT);
            if (!query.isEmpty()) {
                menu.startMirror();
            }
            scrollbar.setCurrentScroll(0);
        });

        setTextContent("dialog_title", !title.getString().isEmpty()
                ? title
                : menu.getHost().getMainMenuIcon().getHoverName());
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        blockingButton.set(menu.blockingMode);
        lockButton.set(menu.lockCraftingMode);
        terminalButton.setState(menu.showInAccessTerminal == YesNo.YES);
        setTextContent("patterns_label", TierText.Patterns.text(menu.usedPatterns, menu.getPatternSlotCount()));
        updateWindow();
    }

    private void updateWindow() {
        boolean searching = !query.isEmpty();
        if (searching && (!query.equals(matchedQuery) || menu.getMirrorVersion() != matchedVersion)) {
            matchedQuery = query;
            matchedVersion = menu.getMirrorVersion();
            matches.clear();
            for (int i = 0; i < menu.getPatternSlotCount(); i++) {
                var stack = menu.getMirroredPattern(i);
                if (!stack.isEmpty() && searchText(stack).contains(query)) {
                    matches.add(i);
                }
            }
        }
        int total = searching ? matches.size() : menu.getPatternSlotCount();
        int rows = (total + ProviderMenu.COLUMNS - 1) / ProviderMenu.COLUMNS;
        scrollbar.setRange(0, Math.max(0, rows - ProviderMenu.ROWS), 1);

        int first = scrollbar.getCurrentScroll() * ProviderMenu.COLUMNS;
        Arrays.fill(window, -1);
        for (int i = 0; i < window.length && first + i < total; i++) {
            window[i] = searching ? matches.getInt(first + i) : first + i;
        }
        menu.setView(window.clone());
    }

    private String searchText(ItemStack pattern) {
        return searchTexts.computeIfAbsent(pattern, stack -> {
            var details = PatternDetailsHelper.decodePattern(stack, getMinecraft().level);
            if (details == null) {
                return stack.getHoverName().getString().toLowerCase(Locale.ROOT);
            }
            var text = new StringBuilder();
            for (var output : details.getOutputs()) {
                text.append(output.what().getDisplayName().getString()).append('\n');
            }
            for (var input : details.getInputs()) {
                for (var candidate : input.getPossibleInputs()) {
                    text.append(candidate.what().getDisplayName().getString()).append('\n');
                }
            }
            return text.toString().toLowerCase(Locale.ROOT);
        });
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);
        for (var slot : menu.slots) {
            if (slot.isActive()) {
                Icon.SLOT_BACKGROUND.getBlitter()
                        .dest(offsetX + slot.x - 1, offsetY + slot.y - 1)
                        .blit(guiGraphics);
            }
        }
        var bounds = scrollbar.getBounds();
        guiGraphics.fill(offsetX + bounds.getX() - 1, offsetY + bounds.getY() - 1,
                offsetX + bounds.getX() + bounds.getWidth() + 1, offsetY + bounds.getY() + bounds.getHeight() + 1,
                0xFF8B8B8B);
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        var reason = menu.craftingLockedReason;
        if (reason != LockCraftingMode.NONE) {
            var text = (switch (reason) {
                case LOCK_WHILE_LOW -> TierText.LockedWhileLow;
                case LOCK_WHILE_HIGH -> TierText.LockedWhileHigh;
                case LOCK_UNTIL_PULSE -> TierText.LockedUntilPulse;
                default -> TierText.LockedUntilResult;
            }).text().withStyle(ChatFormatting.DARK_RED);
            guiGraphics.drawString(font, text, imageWidth - 8 - font.width(text), LOCK_TEXT_Y,
                    style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB(), false);
        }
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (button == 1 && searchField.isMouseOver(x, y)) {
            searchField.setValue("");
        }
        return super.mouseClicked(x, y, button);
    }
}
