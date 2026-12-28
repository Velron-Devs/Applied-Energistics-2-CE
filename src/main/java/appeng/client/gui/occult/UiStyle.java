package appeng.client.gui.occult;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.network.chat.Component;

public final class UiStyle {
   public static final int WINDOW_BORDER = -11908518;
   public static final int WINDOW = -14408660;
   public static final int PANEL = -13816521;
   public static final int SLOT_BORDER = -12829622;
   public static final int SLOT = -15329764;
   public static final int ACCENT = -6451969;
   public static final int ACCENT_LIGHT = -4608257;
   public static final int ACCENT_DIM = -9805904;
   public static final int TEXT = -1776404;
   public static final int TEXT_DIM = -7434590;
   public static final int TITLE = -3555585;
   public static final int OK = -8660849;
   public static final int WARN = -2051492;
   public static final int BAD = -1938067;

   private UiStyle() {
   }

   public static void box(GuiGraphics graphics, int x0, int y0, int x1, int y1, int border, int fill) {
      graphics.fill(x0, y0, x1, y1, border);
      graphics.fill(x0 + 1, y0 + 1, x1 - 1, y1 - 1, fill);
   }

   public static void window(GuiGraphics graphics, int x0, int y0, int x1, int y1) {
      box(graphics, x0, y0, x1, y1, -11908518, -14408660);
   }

   public static void slot(GuiGraphics graphics, int x, int y, boolean accent) {
      box(graphics, x - 1, y - 1, x + 17, y + 17, accent ? -9805904 : -12829622, -15329764);
   }

   public static UiStyle.Builder button(Component message, OnPress onPress) {
      return new UiStyle.Builder(message, onPress);
   }

   public static final class Builder {
      private final Component message;
      private final OnPress onPress;
      private int x;
      private int y;
      private int width = 150;
      private int height = 20;
      private Tooltip tooltip;

      private Builder(Component message, OnPress onPress) {
         this.message = message;
         this.onPress = onPress;
      }

      public UiStyle.Builder bounds(int x, int y, int width, int height) {
         this.x = x;
         this.y = y;
         this.width = width;
         this.height = height;
         return this;
      }

      public UiStyle.Builder pos(int x, int y) {
         this.x = x;
         this.y = y;
         return this;
      }

      public UiStyle.Builder size(int width, int height) {
         this.width = width;
         this.height = height;
         return this;
      }

      public UiStyle.Builder tooltip(Tooltip tooltip) {
         this.tooltip = tooltip;
         return this;
      }

      public Button build() {
         UiStyle.FlatButton button = new UiStyle.FlatButton(this.x, this.y, this.width, this.height, this.message, this.onPress);
         if (this.tooltip != null) {
            button.setTooltip(this.tooltip);
         }

         return button;
      }
   }

   public static final class FlatButton extends Button {
      public FlatButton(int x, int y, int width, int height, Component message, OnPress onPress) {
         super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
      }

      protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
         boolean hover = this.isHoveredOrFocused() && this.active;
         int border = hover ? -6451969 : -12829622;
         int fill = !this.active ? -14013901 : (hover ? -12698036 : -13421761);
         UiStyle.box(graphics, this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, border, fill);
         Font font = Minecraft.getInstance().font;
         Component message = this.getMessage();
         String text = font.plainSubstrByWidth(message.getString(), this.width - 6);
         Component shown = (Component)(text.length() == message.getString().length() ? message : Component.literal(text).withStyle(message.getStyle()));
         graphics.drawCenteredString(font, shown, this.getX() + this.width / 2, this.getY() + (this.height - 8) / 2, this.active ? -1776404 : -7434590);
      }
   }
}
