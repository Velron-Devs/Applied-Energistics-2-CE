package appeng.client.gui.occult;

import appeng.menu.occult.RitualTerminalMenu;
import appeng.helpers.occult.RitualTerminalEntry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class RitualTerminalScreen extends AbstractContainerScreen<RitualTerminalMenu> {
   private static final int ROWS = 6;
   private static final int ROW_TOP = 27;
   private static final int ROW_HEIGHT = 23;
   private static final int PANEL_BG = -14408660;
   private static final int PANEL_BORDER = -12829622;
   private static final int PANEL_HEADER = -13816521;
   private static final int PANEL_ROW_A = -13816521;
   private static final int PANEL_ROW_B = -14145487;
   private static final int TEXT = -1776404;
   private static final int DIM = -7434590;
   private static final int ACTIVE = -8660849;
   private static final int ERROR = -1938067;
   private static final int AE_ACCENT = -6451969;
   private final List<Button> cancelButtons = new ArrayList<>();
   private int scroll;

   public RitualTerminalScreen(RitualTerminalMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 340;
      this.imageHeight = 174;
   }

   protected void init() {
      super.init();
      this.cancelButtons.clear();

      for (int row = 0; row < 6; row++) {
         int visibleRow = row;
         Button button = UiStyle.button(Component.literal("X"), b -> this.cancel(this.scroll + visibleRow))
            .bounds(this.leftPos + this.imageWidth - 29, this.topPos + 27 + row * 23 + 2, 20, 16)
            .tooltip(Tooltip.create(Component.translatable("gui.ae2.terminal.cancel")))
            .build();
         button.visible = false;
         this.cancelButtons.add((Button)this.addRenderableWidget(button));
      }
   }

   private void cancel(int entryIndex) {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((RitualTerminalMenu)this.menu).containerId, 1000 + entryIndex);
      }
   }

   protected void containerTick() {
      super.containerTick();
      List<RitualTerminalEntry> entries = ((RitualTerminalMenu)this.menu).entries();
      this.scroll = Math.clamp(this.scroll, 0, Math.max(0, entries.size() - 6));

      for (int row = 0; row < 6; row++) {
         int index = this.scroll + row;
         boolean canCancel = index < entries.size() && entries.get(index).canCancel();
         this.cancelButtons.get(row).visible = canCancel;
         this.cancelButtons.get(row).active = canCancel;
      }
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      UiStyle.window(graphics, this.leftPos, this.topPos, this.leftPos + this.imageWidth, this.topPos + this.imageHeight);
      graphics.fill(this.leftPos + 5, this.topPos + 5, this.leftPos + this.imageWidth - 5, this.topPos + 21, -13816521);
      graphics.fill(this.leftPos + 6, this.topPos + 23, this.leftPos + this.imageWidth - 6, this.topPos + this.imageHeight - 6, -15329764);

      for (int row = 0; row < 6; row++) {
         int y = this.topPos + 27 + row * 23;
         int rowColor = row % 2 == 0 ? -13816521 : -14145487;
         graphics.fill(this.leftPos + 8, y, this.leftPos + this.imageWidth - 8, y + 23 - 1, rowColor);
         graphics.fill(this.leftPos + 8, y + 23 - 1, this.leftPos + this.imageWidth - 8, y + 23, -12829622);
      }

      int scrollTrackX = this.leftPos + this.imageWidth - 12;
      int trackY = this.topPos + 27 + 2;
      int trackH = 135;
      graphics.fill(scrollTrackX - 1, trackY, scrollTrackX + 1, trackY + trackH, -12829622);
      int max = Math.max(0, ((RitualTerminalMenu)this.menu).entries().size() - 6);
      if (max > 0) {
         int handleH = Math.max(12, trackH * 6 / Math.max(6, ((RitualTerminalMenu)this.menu).entries().size()));
         int handleY = trackY + (trackH - handleH) * this.scroll / max;
         graphics.fill(scrollTrackX - 3, handleY, scrollTrackX + 3, handleY + handleH, -6451969);
      }

      graphics.fill(this.leftPos + 9, this.topPos + 23, this.leftPos + this.imageWidth - 9, this.topPos + 24, -12829622);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderTooltip(graphics, mouseX, mouseY);
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      List<RitualTerminalEntry> entries = ((RitualTerminalMenu)this.menu).entries();
      graphics.drawString(this.font, this.title, 12, 9, -1776404, false);
      Component count = Component.translatable("gui.ae2.terminal.count", new Object[]{entries.size()});
      graphics.drawString(this.font, count, this.imageWidth - 12 - this.font.width(count), 9, -6451969, false);
      if (entries.isEmpty()) {
         graphics.drawString(this.font, Component.translatable("gui.ae2.terminal.empty"), 14, 34, -7434590, false);
      } else {
         for (int row = 0; row < 6; row++) {
            int index = this.scroll + row;
            if (index >= entries.size()) {
               break;
            }

            RitualTerminalEntry entry = entries.get(index);
            int y = 27 + row * 23;
            String machine = entry.machine().getString() + "  " + entry.pos().getX() + ", " + entry.pos().getY() + ", " + entry.pos().getZ();
            graphics.drawString(this.font, this.font.plainSubstrByWidth(machine, this.imageWidth - 58), 14, y + 2, -1776404, false);
            Component detail = entry.problem().orElse(entry.status());
            graphics.drawString(
               this.font,
               this.font.plainSubstrByWidth(detail.getString(), this.imageWidth - 58),
               14,
               y + 12,
               entry.problem().isPresent() ? -1938067 : -7434590,
               false
            );
            if (entry.progress() >= 0) {
               int barY = y + 23 - 3;
               int barWidth = this.imageWidth - 70;
               graphics.fill(14, barY, 14 + barWidth, barY + 1, -12829622);
               graphics.fill(14, barY, 14 + barWidth * Math.clamp(entry.progress(), 0, 100) / 100, barY + 1, entry.problem().isPresent() ? -1938067 : -8660849);
            }
         }

         if (entries.size() > 6) {
            Component page = Component.translatable("gui.ae2.terminal.scroll", new Object[]{this.scroll + 1, Math.max(1, entries.size() - 6 + 1)});
            graphics.drawString(this.font, page, this.imageWidth - 14 - this.font.width(page), this.imageHeight - 14, -7434590, false);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
      if (scrollY == 0.0) {
         return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
      }

      this.scroll = Math.clamp(this.scroll - (int)Math.signum(scrollY), 0, Math.max(0, ((RitualTerminalMenu)this.menu).entries().size() - 6));
      return true;
   }
}
