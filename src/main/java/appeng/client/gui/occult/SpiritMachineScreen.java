package appeng.client.gui.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.menu.occult.SpiritMachineMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.registries.DeferredItem;

public class SpiritMachineScreen extends AbstractContainerScreen<SpiritMachineMenu> {
   private static final int PANEL = -13816521;
   private static final int SLOT_BORDER = -12829622;
   private static final int SLOT = -15329764;
   private static final int ACCENT = -6451969;
   private static final int TEXT_DIM = -7434590;
   private static final int TITLE = -3555585;
   private static final int OK = -8660849;
   private static final int WARN = -2051492;
   private static final int BAD = -1938067;
   private static final ResourceLocation CARDS_TEXTURE = ResourceLocation.fromNamespaceAndPath("ae2", "textures/gui/ritual_chamber.png");
   private static final int CARDS_PANEL_U = 322;
   private static final int CARDS_PANEL_V = 3;
   private static final int CARDS_PANEL_W = 24;
   private static final int CARDS_PANEL_H = 46;
   private static final int CARD_SILHOUETTE_U = 352;
   private static final int BAR_X = 68;
   private static final int BAR_W = 44;
   private Button toggle;
   private Button output;

   public SpiritMachineScreen(SpiritMachineMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 176;
      this.imageHeight = 210;
      this.titleLabelY = 5;
      this.inventoryLabelY = 119;
   }

   protected void init() {
      super.init();
      this.toggle = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> this.click(0)).bounds(this.leftPos + 8, this.topPos + 88, 52, 16).build()
      );
      this.output = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> this.click(1)).bounds(this.leftPos + 64, this.topPos + 88, 104, 16).build()
      );
      this.output.setTooltip(Tooltip.create(Component.translatable("gui.ae2.mill.output_tip")));
   }

   public Rect2i filterSlotArea(int index) {
      Slot slot = (Slot)((SpiritMachineMenu)this.menu).slots.get(index);
      return new Rect2i(this.leftPos + slot.x, this.topPos + slot.y, 16, 16);
   }

   private void click(int id) {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((SpiritMachineMenu)this.menu).containerId, id);
      }
   }

   protected void containerTick() {
      super.containerTick();
      this.toggle
         .setMessage(
            Component.translatable(((SpiritMachineMenu)this.menu).enabled() ? "gui.ae2.mill.on" : "gui.ae2.mill.off")
               .withStyle(style -> style.withColor((((SpiritMachineMenu)this.menu).enabled() ? -8660849 : -2051492) & 16777215))
         );

      this.output.setMessage(Component.translatable(switch (((SpiritMachineMenu)this.menu).outputMode()) {
         case CHAIN -> "gui.ae2.mill.output_chain";
         case NETWORK -> "gui.ae2.mill.output_network";
         case EXTERNAL -> "gui.ae2.mill.output_external";
      }));
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      int x0 = this.leftPos;
      int y0 = this.topPos;
      UiStyle.window(graphics, x0, y0, x0 + this.imageWidth, y0 + this.imageHeight);
      graphics.fill(x0 + 6, y0 + 17, x0 + this.imageWidth - 6, y0 + 50, -13816521);
      graphics.fill(x0 + 6, y0 + 52, x0 + this.imageWidth - 6, y0 + 84, -13816521);
      graphics.fill(x0 + 6, y0 + 117, x0 + this.imageWidth - 6, y0 + 206, -13816521);
      graphics.blit(CARDS_TEXTURE, x0 + this.imageWidth, y0 + 17, 322.0F, 3.0F, 24, 46, 512, 256);
      RenderSystem.enableBlend();

      for (Slot slot : ((SpiritMachineMenu)this.menu).slots) {
         if (slot.index < 15 || slot.index >= 17) {
            UiStyle.slot(graphics, x0 + slot.x, y0 + slot.y, slot.index < 9);
         } else if (!slot.hasItem()) {
            graphics.blit(CARDS_TEXTURE, x0 + slot.x, y0 + slot.y, 352.0F, 0.0F, 16, 16, 512, 256);
         }
      }

      RenderSystem.disableBlend();
      int barY = y0 + 64 + 5;
      UiStyle.box(graphics, x0 + 68 - 1, barY - 1, x0 + 68 + 44 + 1, barY + 7, -12829622, -15329764);
      if (((SpiritMachineMenu)this.menu).total() > 0) {
         int filled = 44 * Math.min(((SpiritMachineMenu)this.menu).progress(), ((SpiritMachineMenu)this.menu).total()) / ((SpiritMachineMenu)this.menu).total();
         graphics.fill(x0 + 68, barY, x0 + 68 + filled, barY + 6, -6451969);
      }
   }

   private static List<Component> compatibleUpgrades() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("gui.ae2.chamber.compatible_upgrades"));

      for (DeferredItem<ThaumaturgicCardItem> card : List.of(ModRegistry.CELERITY_CARD, ModRegistry.EPIPHANY_CARD)) {
         lines.add(
            Component.translatable("gui.ae2.chamber.compatible_upgrade_entry", new Object[]{((ThaumaturgicCardItem)card.get()).getDescription(), 1})
               .withStyle(ChatFormatting.GRAY)
         );
      }

      return lines;
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      graphics.drawString(this.font, this.title, (this.imageWidth - this.font.width(this.title)) / 2, this.titleLabelY, -3555585, false);
      graphics.drawString(this.font, Component.translatable("gui.ae2.mill.filter"), 10, 20, -7434590, false);
      graphics.drawString(this.font, Component.translatable("gui.ae2.mill.input"), 10, 55, -7434590, false);
      Component out = Component.translatable("gui.ae2.mill.output");
      graphics.drawString(this.font, out, 116, 55, -7434590, false);
      graphics.drawString(this.font, this.playerInventoryTitle, 10, this.inventoryLabelY, -7434590, false);
      Component status;
      int color;
      if (!((SpiritMachineMenu)this.menu).online()) {
         status = Component.translatable("gui.ae2.mill.status_offline");
         color = -1938067;
      } else {
         switch (((SpiritMachineMenu)this.menu).problem()) {
            case 1:
               status = Component.translatable("gui.ae2.mill.status_idle");
               color = -7434590;
               break;
            case 2:
               status = Component.translatable("gui.ae2.mill.status_no_power");
               color = -1938067;
               break;
            case 3:
               status = Component.translatable("gui.ae2.mill.status_output_full");
               color = -2051492;
               break;
            case 4:
               status = Component.translatable("gui.ae2.mill.status_disabled");
               color = -2051492;
               break;
            case 5:
            default:
               status = Component.translatable("gui.ae2.mill.status_working");
               color = -8660849;
               break;
            case 6:
               status = Component.translatable("gui.ae2.mill.status_no_spirit");
               color = -2051492;
               break;
            case 7:
               status = Component.translatable("gui.ae2.mill.status_wrong_spirit");
               color = -2051492;
         }
      }

      graphics.drawString(this.font, this.font.plainSubstrByWidth(status.getString(), this.imageWidth - 16), 8, 107, color, false);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderTooltip(graphics, mouseX, mouseY);
      if (this.hoveredSlot != null && !this.hoveredSlot.hasItem()) {
         if (this.hoveredSlot.index < 9) {
            graphics.renderTooltip(this.font, Component.translatable("gui.ae2.mill.filter_tip"), mouseX, mouseY);
         } else if (this.hoveredSlot.index >= 15 && this.hoveredSlot.index < 17) {
            graphics.renderComponentTooltip(this.font, compatibleUpgrades(), mouseX, mouseY);
         }
      }
   }
}
