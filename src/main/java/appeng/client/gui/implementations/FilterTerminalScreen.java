package appeng.client.gui.implementations;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.api.client.AEKeyRendering;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.me.wireless.WirelessTerminalControls;
import appeng.client.gui.widgets.UpgradesPanel;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.client.gui.Icon;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.GuiText;
import appeng.core.network.clientbound.FilterTerminalPacket;
import appeng.core.network.serverbound.InventoryActionPacket;
import appeng.helpers.InventoryAction;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.FilterTerminalMenu;

public class FilterTerminalScreen<C extends FilterTerminalMenu> extends AEBaseScreen<C> {

    private static final int LIST_X = 8;
    private static final int LIST_Y = 18;
    private static final int ROW_HEIGHT = 18;
    private static final int VISIBLE_ROWS = 6;
    private static final int COLUMNS = 9;
    private static final int STAR_X = LIST_X + 8 * ROW_HEIGHT;

    private final Map<Long, FilterTerminalPacket.Device> devices = new LinkedHashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private final Scrollbar scrollbar;
    private final AETextField searchField;

    public FilterTerminalScreen(C menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        this.scrollbar = widgets.addScrollBar("scrollbar");
        this.searchField = widgets.addTextField("search");
        this.searchField.setResponder(str -> refreshRows());
        this.searchField.setPlaceholder(GuiText.SearchPlaceholder.text());
        if (menu.getTarget() instanceof WirelessTerminalMenuHost<?> wirelessHost) {
            widgets.add("upgrades", new UpgradesPanel(menu.getSlots(SlotSemantics.UPGRADE), wirelessHost));
            WirelessTerminalControls.createButtons(this, wirelessHost).forEach(this::addToLeftToolbar);
        }
    }

    @Override
    public void init() {
        super.init();
        refreshRows();
    }

    public void update(boolean clear, List<FilterTerminalPacket.Device> changed) {
        if (clear) {
            devices.clear();
        }
        for (var device : changed) {
            devices.put(device.id(), device);
        }
        refreshRows();
    }

    private void refreshRows() {
        var search = searchField.getValue().toLowerCase(Locale.ROOT);

        rows.clear();
        devices.values().stream()
                .filter(device -> matches(device, search))
                .sorted(Comparator
                        .<FilterTerminalPacket.Device, Boolean>comparing(
                                d -> !FilterTerminalFavorites.isFavorite(d.location()))
                        .thenComparing(d -> d.name().getString(), String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(FilterTerminalPacket.Device::location))
                .forEach(device -> {
                    rows.add(new Row(device, -1));
                    for (int i = 0; i < device.filters().size(); i += COLUMNS) {
                        rows.add(new Row(device, i));
                    }
                });

        scrollbar.setRange(0, Math.max(0, rows.size() - VISIBLE_ROWS), 1);
    }

    private static boolean matches(FilterTerminalPacket.Device device, String search) {
        if (search.isEmpty() || contains(device.name(), search)
                || contains(new ItemStack(device.target()).getHoverName(), search)) {
            return true;
        }
        for (var filter : device.filters()) {
            if (filter != null && contains(filter.what().getDisplayName(), search)) {
                return true;
            }
        }
        return false;
    }

    private static boolean contains(Component text, String search) {
        return text.getString().toLowerCase(Locale.ROOT).contains(search);
    }

    /**
     * @param x Relative to the left edge of the dialog.
     * @param y Relative to the top edge of the dialog.
     */
    @Nullable
    private Hit hitTest(double x, double y) {
        if (x < LIST_X || x >= LIST_X + COLUMNS * ROW_HEIGHT || y < LIST_Y
                || y >= LIST_Y + VISIBLE_ROWS * ROW_HEIGHT) {
            return null;
        }

        var index = scrollbar.getCurrentScroll() + (int) (y - LIST_Y) / ROW_HEIGHT;
        if (index >= rows.size()) {
            return null;
        }

        var row = rows.get(index);
        var column = (int) (x - LIST_X) / ROW_HEIGHT;
        if (row.firstSlot() < 0) {
            return new Hit(row.device(), -1, x >= STAR_X);
        }

        var slot = row.firstSlot() + column;
        return slot < row.device().filters().size() ? new Hit(row.device(), slot, false) : null;
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // Dark box behind the search field, the generated background does not have one
        guiGraphics.fill(offsetX + 98, offsetY + 3, offsetX + 188, offsetY + 16, 0xFF3F3F3F);

        forEachVisibleRow((row, y) -> {
            if (row.firstSlot() >= 0) {
                var count = Math.min(COLUMNS, row.device().filters().size() - row.firstSlot());
                for (int col = 0; col < count; col++) {
                    Icon.SLOT_BACKGROUND.getBlitter()
                            .dest(offsetX + LIST_X + col * ROW_HEIGHT - 1, offsetY + y)
                            .blit(guiGraphics);
                }
            }
        });

        for (var semantic : List.of(SlotSemantics.PLAYER_INVENTORY, SlotSemantics.PLAYER_HOTBAR)) {
            for (var slot : menu.getSlots(semantic)) {
                Icon.SLOT_BACKGROUND.getBlitter()
                        .dest(offsetX + slot.x - 1, offsetY + slot.y - 1)
                        .blit(guiGraphics);
            }
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!searchField.isFocused() && menu.getTarget() instanceof WirelessTerminalMenuHost<?> wirelessHost
                && WirelessTerminalControls.handleHotkey(this, wirelessHost, keyCode, scanCode)) {
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void drawLinkStatus(GuiGraphics guiGraphics) {
        var status = menu.getLinkStatus();
        if (!status.connected() && status.statusDescription() != null) {
            guiGraphics.drawString(font, status.statusDescription(), LIST_X, LIST_Y + 5, 0xFFAA0000, false);
        }
    }

    @Override
    public void drawFG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY) {
        drawLinkStatus(guiGraphics);
        var textColor = style.getColor(PaletteColor.DEFAULT_TEXT_COLOR).toARGB();

        forEachVisibleRow((row, y) -> {
            var device = row.device();
            if (row.firstSlot() < 0) {
                guiGraphics.renderItem(new ItemStack(device.icon()), LIST_X, y + 1);
                if (device.target() != Items.AIR) {
                    guiGraphics.renderItem(new ItemStack(device.target()), LIST_X + 18, y + 1);
                }
                var name = font.plainSubstrByWidth(device.name().getString(), STAR_X - LIST_X - 40);
                guiGraphics.drawString(font, name, LIST_X + 38, y + 5, textColor, false);
                var star = FilterTerminalFavorites.isFavorite(device.location()) ? "\u2605" : "\u2606";
                guiGraphics.drawString(font, star, STAR_X + 5, y + 5, textColor, false);
            } else {
                var count = Math.min(COLUMNS, device.filters().size() - row.firstSlot());
                for (int col = 0; col < count; col++) {
                    var filter = device.filters().get(row.firstSlot() + col);
                    if (filter != null) {
                        AEKeyRendering.drawInGui(minecraft, guiGraphics, LIST_X + col * ROW_HEIGHT, y + 1,
                                filter.what());
                    }
                }
            }
        });
    }

    private void forEachVisibleRow(RowConsumer consumer) {
        var scroll = scrollbar.getCurrentScroll();
        for (int i = 0; i < VISIBLE_ROWS && scroll + i < rows.size(); i++) {
            consumer.accept(rows.get(scroll + i), LIST_Y + i * ROW_HEIGHT);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        super.render(guiGraphics, mouseX, mouseY, partialTicks);

        var hit = hitTest(mouseX - leftPos, mouseY - topPos);
        if (hit == null) {
            return;
        }

        var lines = new ArrayList<Component>();
        if (hit.slot() < 0) {
            lines.add(hit.device().name());
            if (hit.device().target() != Items.AIR) {
                lines.add(new ItemStack(hit.device().target()).getHoverName().copy()
                        .withStyle(ChatFormatting.GRAY));
            }
            if (hit.favoriteButton()) {
                lines.add(GuiText.FilterTerminalFavorite.text().copy().withStyle(ChatFormatting.DARK_GRAY));
            }
        } else {
            var filter = hit.device().filters().get(hit.slot());
            if (filter == null) {
                return;
            }
            lines.addAll(AEKeyRendering.getTooltip(filter.what()));
        }
        drawTooltip(guiGraphics, mouseX, mouseY, lines);
    }

    @Override
    public boolean mouseClicked(double xCoord, double yCoord, int btn) {
        var hit = hitTest(xCoord - leftPos, yCoord - topPos);
        if (hit != null) {
            if (hit.slot() >= 0) {
                if (btn == 0 || btn == 1) {
                    var action = hasShiftDown() ? InventoryAction.SHIFT_CLICK
                            : btn == 1 ? InventoryAction.SPLIT_OR_PLACE_SINGLE : InventoryAction.PICKUP_OR_SET_DOWN;
                    PacketDistributor.sendToServer(new InventoryActionPacket(action, hit.slot(), hit.device().id()));
                }
            } else if (hit.favoriteButton()) {
                FilterTerminalFavorites.toggle(hit.device().location());
                refreshRows();
            }
            return true;
        }

        return super.mouseClicked(xCoord, yCoord, btn);
    }

    private record Row(FilterTerminalPacket.Device device, int firstSlot) {
    }

    private record Hit(FilterTerminalPacket.Device device, int slot, boolean favoriteButton) {
    }

    private interface RowConsumer {
        void accept(Row row, int y);
    }
}
