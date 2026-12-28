package appeng.client.gui.occult;

import appeng.api.stacks.AEItemKey;
import appeng.client.render.occult.MobIconRenderer;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.helpers.occult.Demon;
import appeng.menu.occult.ConclaveMenu;
import appeng.api.integrations.occultism.soul.SoulKey;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;

public class ConclaveScreen extends AbstractContainerScreen<ConclaveMenu> {
   private static final int TEXT = -1776404;
   private static final int TEXT_DIM = -7434590;
   private static final int TITLE = -3555585;
   private static final int OK = -8660849;
   private static final int BAD = -1938067;
   private static final int LIST_Y = 58;
   private static final int ROW_HEIGHT = 18;
   private Button summon;
   private Button takeSigil;

   public ConclaveScreen(ConclaveMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 212;
      this.imageHeight = 200;
   }

   protected void init() {
      super.init();
      this.summon = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> this.click(((ConclaveMenu)this.menu).throne().pact() != null ? 1 : 0))
            .bounds(this.leftPos + 8, this.topPos + this.imageHeight - 24, 96, 16)
            .build()
      );
      this.takeSigil = (Button)this.addRenderableWidget(
         UiStyle.button(Component.translatable("gui.ae2.conclave.take_sigil"), b -> this.click(2))
            .bounds(this.leftPos + this.imageWidth - 104, this.topPos + this.imageHeight - 24, 96, 16)
            .build()
      );
   }

   private void click(int id) {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((ConclaveMenu)this.menu).containerId, id);
      }
   }

   protected void containerTick() {
      super.containerTick();
      boolean pact = ((ConclaveMenu)this.menu).throne().pact() != null;
      this.summon.setMessage(Component.translatable(pact ? "gui.ae2.conclave.dismiss" : "gui.ae2.conclave.summon"));
      this.summon.active = pact || ((ConclaveMenu)this.menu).throne().sigilDemon() != null && ((ConclaveMenu)this.menu).state().problem().isEmpty();
      this.takeSigil.active = !((ConclaveMenu)this.menu).throne().sigil().isEmpty();
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      int x0 = this.leftPos;
      int y0 = this.topPos;
      int x1 = this.leftPos + this.imageWidth;
      int y1 = this.topPos + this.imageHeight;
      UiStyle.window(graphics, x0, y0, x1, y1);
      graphics.fill(x0 + 6, y0 + 17, x1 - 6, y0 + 58 - 5, -13816521);
      UiStyle.box(graphics, x0 + 8, y0 + 21, x0 + 28, y0 + 41, -12829622, -15329764);
      graphics.fill(x0 + 6, y0 + 58 - 3, x1 - 6, y1 - 43, -13816521);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      graphics.renderItem(((ConclaveMenu)this.menu).throne().sigil(), this.leftPos + 10, this.topPos + 23);
      Demon pact = ((ConclaveMenu)this.menu).throne().pact();
      if (pact == null) {
         List<ConclaveThroneBlockEntity.Requirement> requirements = ((ConclaveMenu)this.menu).state().requirements();

         for (int i = 0; i < requirements.size(); i++) {
            int x = this.leftPos + 10 + i % 2 * 98;
            int y = this.topPos + 58 + i / 2 * 18;
            ConclaveThroneBlockEntity.Requirement requirement = requirements.get(i);
            if (requirement.need().what() instanceof SoulKey soul) {
               MobIconRenderer.draw(graphics, soul.entityType(), x, y);
            } else if (requirement.need().what() instanceof AEItemKey item) {
               graphics.renderItem(item.toStack(), x, y);
            }

            if (mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16) {
               graphics.renderTooltip(this.font, requirement.need().what().getDisplayName(), mouseX, mouseY);
            }
         }
      }

      this.renderTooltip(graphics, mouseX, mouseY);
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      graphics.drawString(this.font, this.title, (this.imageWidth - this.font.width(this.title)) / 2, 5, -3555585, false);
      Demon demon = ((ConclaveMenu)this.menu).throne().sigilDemon();
      Demon pact = ((ConclaveMenu)this.menu).throne().pact();
      if (demon == null) {
         graphics.drawString(this.font, Component.translatable("conclave.ae2.problem.no_sigil"), 34, 27, -7434590, false);
      } else {
         graphics.drawString(this.font, demon.displayName(), 34, 22, -1776404, false);
         graphics.drawString(this.font, demon.rank().displayName(), 34, 32, -7434590, false);
         List<FormattedCharSequence> boon = this.font.split(demon.boon(), this.imageWidth - 16);

         for (int i = 0; i < Math.min(2, boon.size()); i++) {
            graphics.drawString(this.font, boon.get(i), 8, 43 + i * 9 - (boon.size() > 1 ? 4 : 0), 13667583, false);
         }
      }

      if (pact == null) {
         List<ConclaveThroneBlockEntity.Requirement> requirements = ((ConclaveMenu)this.menu).state().requirements();

         for (int i = 0; i < requirements.size(); i++) {
            int x = 28 + i % 2 * 98;
            int y = 58 + i / 2 * 18 + 4;
            ConclaveThroneBlockEntity.Requirement requirement = requirements.get(i);
            String amount = shortAmount(requirement.have()) + "/" + requirement.need().amount();
            graphics.drawString(this.font, amount, x, y, requirement.met() ? -8660849 : -1938067, false);
         }
      } else {
         List<Component> status = ((ConclaveMenu)this.menu).state().status();
         int y = 58;

         for (Component line : status) {
            for (FormattedCharSequence part : this.font.split(line, this.imageWidth - 16)) {
               if (y > this.imageHeight - 56) {
                  break;
               }

               graphics.drawString(this.font, part, 8, y, -1776404, false);
               y += 10;
            }
         }
      }

      ((ConclaveMenu)this.menu).state().problem().ifPresent(problem -> {
         List<FormattedCharSequence> lines = this.font.split(problem, this.imageWidth - 16);

         for (int i = 0; i < Math.min(2, lines.size()); i++) {
            graphics.drawString(this.font, lines.get(i), 8, this.imageHeight - 38 + i * 9, -1938067, false);
         }
      });
   }

   private static String shortAmount(long amount) {
      return amount >= 10000L ? amount / 1000L + "k" : String.valueOf(amount);
   }
}
