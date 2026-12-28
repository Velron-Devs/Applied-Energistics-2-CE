package appeng.client.gui.occult;

import appeng.blockentity.occult.LampWardenBlockEntity;
import appeng.blockentity.occult.SoulEmitterBlockEntity;
import appeng.menu.occult.MachineStatusMenu;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.entity.BlockEntity;

public class MachineStatusScreen extends AbstractContainerScreen<MachineStatusMenu> {
   private static final int WIDTH = 210;
   private static final int HEIGHT = 132;
   private static final int TEXT = -1776404;
   private static final int DIM = -7434590;
   private static final int RED = -1938067;
   private static final int[] TIER_COLORS = new int[]{-7408414, -8408321, -30132, -3628816};
   private static final int BUTTON_X = 12;
   private static final int BUTTON_Y = 108;
   private static final int BUTTON_W = 186;
   private static final int BUTTON_H = 14;
   private static final int STEP_W = 31;
   private static final int STEP_H = 14;
   private static final int STEP_GAP = 2;
   private static final int EMITTER_HEIGHT = 164;
   private static final int STEP_Y = 108;
   private static final int MODE_Y = 124;
   private static final int CLEAR_Y = 140;

   public MachineStatusScreen(MachineStatusMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 210;
      this.imageHeight = 132;
   }

   private int tierColor() {
      return TIER_COLORS[Mth.clamp(((MachineStatusMenu)this.menu).data(0), 0, TIER_COLORS.length - 1)];
   }

   private BlockEntity machine() {
      return this.minecraft != null && this.minecraft.level != null ? this.minecraft.level.getBlockEntity(((MachineStatusMenu)this.menu).pos()) : null;
   }

   private boolean warden() {
      return this.machine() instanceof LampWardenBlockEntity;
   }

   private boolean emitter() {
      return this.machine() instanceof SoulEmitterBlockEntity;
   }

   private int threshold() {
      return ((MachineStatusMenu)this.menu).extra(1) & 65535 | (((MachineStatusMenu)this.menu).extra(2) & 65535) << 16;
   }

   private void drawButton(GuiGraphics g, int mouseX, int mouseY, int x, int y, int w, int h, Component label) {
      boolean hover = this.inside(mouseX, mouseY, x, y, w, h);
      UiStyle.box(g, this.leftPos + x, this.topPos + y, this.leftPos + x + w, this.topPos + y + h, hover ? -6451969 : -12829622, hover ? -12698036 : -13421761);
      g.drawCenteredString(this.font, label, this.leftPos + x + w / 2, this.topPos + y + 3, -1776404);
   }

   private void drawEmitterButtons(GuiGraphics g, int mouseX, int mouseY) {
      for (int i = 0; i < SoulEmitterBlockEntity.STEPS.length; i++) {
         int step = SoulEmitterBlockEntity.STEPS[i];
         this.drawButton(g, mouseX, mouseY, 12 + i * 33, 108, 31, 14, Component.literal((step > 0 ? "+" : "") + step));
      }

      SoulEmitterBlockEntity.Mode mode = SoulEmitterBlockEntity.Mode.values()[Mth.clamp(
         ((MachineStatusMenu)this.menu).extra(0), 0, SoulEmitterBlockEntity.Mode.values().length - 1
      )];
      this.drawButton(
         g,
         mouseX,
         mouseY,
         12,
         124,
         186,
         14,
         Component.translatable("gui.ae2.emitter.mode", new Object[]{mode.displayName()}).append(Component.literal("  ·  " + this.threshold()))
      );
      this.drawButton(g, mouseX, mouseY, 12, 140, 186, 14, Component.translatable("gui.ae2.emitter.clear"));
   }

   private int emitterButtonAt(double mouseX, double mouseY) {
      for (int i = 0; i < SoulEmitterBlockEntity.STEPS.length; i++) {
         if (this.inside(mouseX, mouseY, 12 + i * 33, 108, 31, 14)) {
            return i + 1;
         }
      }

      if (this.inside(mouseX, mouseY, 12, 124, 186, 14)) {
         return 0;
      } else {
         return this.inside(mouseX, mouseY, 12, 140, 186, 14) ? SoulEmitterBlockEntity.STEPS.length + 1 : -1;
      }
   }

   protected void init() {
      this.imageHeight = this.emitter() ? 164 : 132;
      super.init();
   }

   protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
      int x0 = this.leftPos;
      int y0 = this.topPos;
      int x1 = this.leftPos + 210;
      int y1 = this.topPos + this.imageHeight;
      UiStyle.window(g, x0, y0, x1, y1);
      g.fill(x0 + 6, y0 + 19, x1 - 6, y1 - 6, -13816521);
      g.fill(x0 + 6, y0 + 18, x1 - 6, y0 + 19, this.tierColor());
   }

   protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
   }

   public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
      super.render(g, mouseX, mouseY, partialTick);
      g.drawCenteredString(this.font, this.title, this.leftPos + 105, this.topPos + 7, this.tierColor());
      int tx = this.leftPos + 12;
      int width = 186;
      int ty = this.topPos + 25;
      int bottom = this.topPos + (this.warden() ? 104 : (this.emitter() ? 104 : 124));
      List<FormattedCharSequence> wrapped = new ArrayList<>();

      for (Component line : ((MachineStatusMenu)this.menu).lines()) {
         wrapped.addAll(this.font.split(line, width));
      }

      for (FormattedCharSequence line : wrapped) {
         if (ty + 9 > bottom) {
            break;
         }

         g.drawString(this.font, line, tx, ty, -1776404, false);
         ty += 10;
      }

      if (this.warden()) {
         this.drawModeButton(g, mouseX, mouseY);
      } else if (this.emitter()) {
         this.drawEmitterButtons(g, mouseX, mouseY);
      }
   }

   private void drawModeButton(GuiGraphics g, int mouseX, int mouseY) {
      int x = this.leftPos + 12;
      int y = this.topPos + 108;
      boolean enabled = ((MachineStatusMenu)this.menu).extra(1) == 1;
      boolean hover = enabled && this.inside(mouseX, mouseY, 12, 108, 186, 14);
      UiStyle.box(g, x, y, x + 186, y + 14, hover ? -6451969 : -12829622, hover ? -12698036 : -13421761);
      LampWardenBlockEntity.Mode mode = LampWardenBlockEntity.Mode.values()[Mth.clamp(
         ((MachineStatusMenu)this.menu).extra(0), 0, LampWardenBlockEntity.Mode.values().length - 1
      )];
      g.drawCenteredString(
         this.font, Component.translatable("gui.ae2.warden.mode", new Object[]{mode.displayName()}), x + 93, y + 3, enabled ? -1776404 : -7434590
      );
      if (!enabled && this.inside(mouseX, mouseY, 12, 108, 186, 14)) {
         g.renderComponentTooltip(this.font, List.of(Component.translatable("message.ae2.warden.best_needs_djinni").withColor(-1938067)), mouseX, mouseY);
      }
   }

   private boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
      return mouseX >= this.leftPos + x && mouseX < this.leftPos + x + w && mouseY >= this.topPos + y && mouseY < this.topPos + y + h;
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (this.warden()
         && ((MachineStatusMenu)this.menu).extra(1) == 1
         && this.inside(mouseX, mouseY, 12, 108, 186, 14)
         && this.minecraft != null
         && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((MachineStatusMenu)this.menu).containerId, 0);
         return true;
      }

      if (this.emitter() && this.minecraft != null && this.minecraft.gameMode != null) {
         int id = this.emitterButtonAt(mouseX, mouseY);
         if (id >= 0) {
            this.minecraft.gameMode.handleInventoryButtonClick(((MachineStatusMenu)this.menu).containerId, id);
            return true;
         }
      }

      return super.mouseClicked(mouseX, mouseY, button);
   }
}
