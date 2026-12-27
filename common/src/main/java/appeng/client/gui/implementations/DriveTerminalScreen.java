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

import appeng.api.storage.cells.CellState;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.me.wireless.WirelessTerminalControls;
import appeng.client.gui.style.PaletteColor;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.UpgradesPanel;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.core.network.clientbound.DriveTerminalPacket;
import appeng.core.network.serverbound.InventoryActionPacket;
import appeng.helpers.InventoryAction;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.DriveTerminalMenu;
import appeng.platform.network.PacketDistributor;

public class DriveTerminalScreen<C extends DriveTerminalMenu> extends AEBaseScreen<C> {

    private static final int LIST_X = 8;
    private static final int LIST_Y = 18;
    private static final int ROW_HEIGHT = 18;
    private static final int VISIBLE_ROWS = 6;
    private static final int COLUMNS = 10;

    private final Map<Long, DriveTerminalPacket.Drive> drives = new LinkedHashMap<>();
    private final List<Row> rows = new ArrayList<>();
    private final Scrollbar scrollbar;
    private final AETextField searchField;

    public DriveTerminalScreen(C menu, Inventory playerInventory, Component title,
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

    public void update(boolean clear, List<DriveTerminalPacket.Drive> changed) {
        if (clear) {
            drives.clear();
        }
        for (var drive : changed) {
            drives.put(drive.id(), drive);
        }
        refreshRows();
    }

    private void refreshRows() {
        var search = searchField.getValue().toLowerCase(Locale.ROOT);

        rows.clear();
        drives.values().stream()
                .filter(drive -> matches(drive, search))
                .sorted(Comparator.<DriveTerminalPacket.Drive, String>comparing(d -> d.name().getString(),
                        String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(DriveTerminalPacket.Drive::position))
                .forEach(drive -> {
                    rows.add(new Row(drive, -1));
                    for (int i = 0; i < drive.cells().size(); i += COLUMNS) {
                        rows.add(new Row(drive, i));
                    }
                });

        scrollbar.setRange(0, Math.max(0, rows.size() - VISIBLE_ROWS), 1);
    }

    private static boolean matches(DriveTerminalPacket.Drive drive, String search) {
        if (search.isEmpty() || contains(drive.name().getString(), search) || contains(drive.position(), search)) {
            return true;
        }
        for (var cell : drive.cells()) {
            if (cell != null && contains(cell.name().getString(), search)) {
                return true;
            }
        }
        return false;
    }

    private static boolean contains(String text, String search) {
        return text.toLowerCase(Locale.ROOT).contains(search);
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
        if (row.firstSlot() < 0) {
            return new Hit(row.drive(), -1);
        }

        var slot = row.firstSlot() + (int) (x - LIST_X) / ROW_HEIGHT;
        return slot < row.drive().cells().size() ? new Hit(row.drive(), slot) : null;
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        // Dark box behind the search field, the generated background does not have one
        guiGraphics.fill(offsetX + 110, offsetY + 3, offsetX + 200, offsetY + 16, 0xFF3F3F3F);

        forEachVisibleRow((row, y) -> {
            if (row.firstSlot() >= 0) {
                var count = Math.min(COLUMNS, row.drive().cells().size() - row.firstSlot());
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
            var drive = row.drive();
            if (row.firstSlot() < 0) {
                var text = drive.name().getString() + " - " + drive.position();
                guiGraphics.drawString(font, font.plainSubstrByWidth(text, COLUMNS * ROW_HEIGHT), LIST_X, y + 5,
                        drive.online() ? textColor : 0xFFAA0000, false);
                return;
            }

            var count = Math.min(COLUMNS, drive.cells().size() - row.firstSlot());
            for (int col = 0; col < count; col++) {
                var cell = drive.cells().get(row.firstSlot() + col);
                if (cell == null) {
                    continue;
                }

                var x = LIST_X + col * ROW_HEIGHT;
                if (cell.state() == CellState.FULL || cell.state() == CellState.TYPES_FULL) {
                    guiGraphics.fill(x, y + 1, x + 16, y + 17, 0x80000000 | cell.state().getStateColor());
                }
                guiGraphics.renderItem(new ItemStack(cell.item()), x, y + 1);

                if (cell.totalBytes() > 0) {
                    // Draw the fill bars above the item
                    guiGraphics.pose().pushPose();
                    guiGraphics.pose().translate(0, 0, 200);
                    // Without a type limit there is only the bar of the bytes
                    var hasTypes = cell.totalTypes() > 0;
                    drawBar(guiGraphics, x, hasTypes ? y + 13 : y + 15, cell.usedBytes(), cell.totalBytes(),
                            cell.state());
                    if (hasTypes) {
                        drawBar(guiGraphics, x, y + 15, cell.usedTypes(), cell.totalTypes(), cell.state());
                    }
                    guiGraphics.pose().popPose();
                }
            }
        });
    }

    private static void drawBar(GuiGraphics guiGraphics, int x, int y, long used, long total, CellState state) {
        guiGraphics.fill(x, y, x + 16, y + 2, 0xFF202020);
        if (total > 0 && used > 0) {
            var width = (int) Math.max(1, Math.min(16, 16 * ((double) used / total)));
            guiGraphics.fill(x, y, x + width, y + 2, 0xFF000000 | state.getStateColor());
        }
    }

    private static String formatBytes(long bytes) {
        return bytes < 1024 * 1024 ? Long.toString(bytes) : Tooltips.getByteAmount(bytes).toString();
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
            lines.add(hit.drive().name());
            lines.add(Component.literal(hit.drive().position()).withStyle(ChatFormatting.GRAY));
            lines.add(Component.empty().append(GuiText.Priority.text()).append(": " + hit.drive().priority())
                    .withStyle(ChatFormatting.GRAY));
        } else {
            var cell = hit.drive().cells().get(hit.slot());
            if (cell == null) {
                return;
            }
            lines.add(cell.name());
            if (cell.totalBytes() > 0) {
                lines.add(GuiText.DriveTerminalBytes
                        .text(formatBytes(cell.usedBytes()), formatBytes(cell.totalBytes()))
                        .copy().withStyle(ChatFormatting.GRAY));
                if (cell.totalTypes() > 0) {
                    lines.add(GuiText.DriveTerminalTypes.text(cell.usedTypes(), cell.totalTypes())
                            .copy().withStyle(ChatFormatting.GRAY));
                }
            }
            if (cell.state() == CellState.FULL || cell.state() == CellState.TYPES_FULL) {
                lines.add(GuiText.DriveTerminalFull.text().copy().withStyle(ChatFormatting.RED));
            }
        }
        drawTooltip(guiGraphics, mouseX, mouseY, lines);
    }

    @Override
    public boolean mouseClicked(double xCoord, double yCoord, int btn) {
        var hit = hitTest(xCoord - leftPos, yCoord - topPos);
        if (hit != null) {
            if (hit.slot() >= 0 && (btn == 0 || btn == 1)) {
                var action = hasShiftDown() ? InventoryAction.SHIFT_CLICK : InventoryAction.PICKUP_OR_SET_DOWN;
                PacketDistributor.sendToServer(new InventoryActionPacket(action, hit.slot(), hit.drive().id()));
            }
            return true;
        }

        return super.mouseClicked(xCoord, yCoord, btn);
    }

    private record Row(DriveTerminalPacket.Drive drive, int firstSlot) {
    }

    private record Hit(DriveTerminalPacket.Drive drive, int slot) {
    }

    private interface RowConsumer {
        void accept(Row row, int y);
    }
}
