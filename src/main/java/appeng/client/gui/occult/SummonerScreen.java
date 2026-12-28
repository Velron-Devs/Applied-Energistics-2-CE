package appeng.client.gui.occult;

import appeng.client.render.occult.MobIconRenderer;
import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.menu.occult.SummonerMenu;
import appeng.core.network.occult.SummonRequestPayload;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import appeng.api.integrations.occultism.summoner.SummonerEntry;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.mojang.blaze3d.systems.RenderSystem;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

public class SummonerScreen extends AbstractContainerScreen<SummonerMenu> {
   private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("ae2", "textures/gui/summoner.png");
   private static final int GRID_X = 8;
   private static final int GRID_Y = 18;
   private static final int COLUMNS = 9;
   private static final int ROWS = 7;
   private static final int SCROLL_X = 171;
   private static final int PANEL_X = 183;
   private static final int PANEL_WIDTH = 128;
   private static final int INGREDIENTS_Y = 58;
   private static final int TEXT = -1776404;
   private static final int TEXT_DIM = -7434590;
   private static final int OK = -8660849;
   private static final int BAD = -1938067;
   private static final int FLUIX = -4608257;
   private static final int SOUL = -3555585;
   private static final int SEARCH_X = 72;
   private static final int SEARCH_WIDTH = 104;
   private static String lastSearch = "";
   @Nullable
   private SummonTarget selected;
   private int scrollRow;
   private int count = 1;
   private Button summon;
   private Button modeButton;
   private Button clearButton;
   private boolean keepMode;
   private Button anchorButton;
   private Button cancelCurrent;
   private EditBox search;
   private int searchX = 72;
   private List<SummonerEntry> filteredFrom;
   private String filteredQuery;
   private List<SummonerEntry> filtered = List.of();
   private static final int CARD_X = 326;

   public SummonerScreen(SummonerMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 346;
      this.imageHeight = 166;
   }

   protected void init() {
      super.init();
      this.searchX = Math.min(132, Math.max(72, this.titleLabelX + this.font.width(this.title) + 8));
      this.search = (EditBox)this.addRenderableWidget(
         new EditBox(
            this.font, this.leftPos + this.searchX + 2, this.topPos + 5, 176 - this.searchX - 4, 10, Component.translatable("gui.ae2.summoner.search")
         )
      );
      this.search.setBordered(false);
      this.search.setMaxLength(50);
      this.search.setTextColor(-1776404);
      this.search.setHint(Component.translatable("gui.ae2.summoner.search").withStyle(ChatFormatting.DARK_GRAY));
      this.search.setValue(lastSearch);
      this.search.setResponder(text -> {
         lastSearch = text;
         this.scrollRow = 0;
      });
      this.addRenderableWidget(
         UiStyle.button(Component.literal("-"), b -> this.changeCount(hasShiftDown() ? -10 : -1)).bounds(this.leftPos + 183, this.topPos + 96, 14, 14).build()
      );
      this.addRenderableWidget(
         UiStyle.button(Component.literal("+"), b -> this.changeCount(hasShiftDown() ? 10 : 1))
            .bounds(this.leftPos + 183 + 36, this.topPos + 96, 14, 14)
            .build()
      );
      this.summon = (Button)this.addRenderableWidget(
         UiStyle.button(Component.translatable("gui.ae2.summoner.summon"), b -> this.summon())
            .bounds(this.leftPos + 183 + 54, this.topPos + 94, 56, 18)
            .build()
      );
      this.anchorButton = (Button)this.addRenderableWidget(
         UiStyle.button(Component.literal("A"), b -> this.cycleAnchor())
            .bounds(this.leftPos + 183 + 128 - 18, this.topPos + 94, 18, 18)
            .tooltip(Tooltip.create(Component.translatable("gui.ae2.summoner.anchor_default")))
            .build()
      );
      this.cancelCurrent = (Button)this.addRenderableWidget(
         UiStyle.button(Component.literal("X"), b -> this.clickCancelCurrent())
            .bounds(this.leftPos + 183 + 128 - 16, this.topPos + 116, 14, 14)
            .tooltip(Tooltip.create(Component.translatable("gui.ae2.summoner.cancel_current")))
            .build()
      );
      this.clearButton = (Button)this.addRenderableWidget(
         UiStyle.button(Component.translatable("gui.ae2.summoner.clear"), b -> this.clearQueue())
            .bounds(this.leftPos + 183 + 128 - 40, this.topPos + 130, 40, 12)
            .build()
      );
      this.keepMode = ((SummonerMenu)this.menu).keepCount() > 0;
      this.modeButton = (Button)this.addRenderableWidget(UiStyle.button(Component.empty(), b -> {
         this.keepMode = !this.keepMode;
         this.changeCount(0);
      }).bounds(this.leftPos + 183, this.topPos + 22, 44, 12).build());
   }

   private void changeCount(int delta) {
      this.count = Math.clamp(this.count + delta, 1, this.keepMode ? ((SummonerMenu)this.menu).summoner().keepLimit() : 64);
   }

   private void summon() {
      if (this.selected != null) {
         PacketDistributor.sendToServer(
            new SummonRequestPayload(((SummonerMenu)this.menu).containerId, this.selected, this.count, this.keepMode), new CustomPacketPayload[0]
         );
      }
   }

   private void clearQueue() {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((SummonerMenu)this.menu).containerId, ((SummonerMenu)this.menu).keepCount() > 0 ? 1 : 0);
      }
   }

   private void clickCancelCurrent() {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((SummonerMenu)this.menu).containerId, 3);
      }
   }

   private void cycleAnchor() {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((SummonerMenu)this.menu).containerId, 2);
      }
   }

   private List<SummonerEntry> entries() {
      List<SummonerEntry> all = ((SummonerMenu)this.menu).entries();
      String query = normalize(this.search == null ? "" : this.search.getValue());
      if (all != this.filteredFrom || !query.equals(this.filteredQuery)) {
         this.filteredFrom = all;
         this.filteredQuery = query;
         this.filtered = query.isEmpty() ? all : all.stream().filter(e -> this.matches(e.target(), query)).toList();
      }

      return this.filtered;
   }

   private boolean matches(SummonTarget target, String query) {
      List<String> haystack = new ArrayList<>();
      haystack.add(this.name(target).getString());
      haystack.add(target.id().getPath());
      if (target.soul()) {
         haystack.add(Component.translatable("key.ae2.soul", new Object[]{this.name(target)}).getString());
      } else {
         RitualRecipe recipe = this.recipe(target);
         if (recipe != null && recipe.getEntityToSummon() != null) {
            haystack.add(recipe.getEntityToSummon().getDescription().getString());
         }
      }

      return haystack.stream().anyMatch(text -> normalize(text).contains(query));
   }

   private static String normalize(String text) {
      return Normalizer.normalize(text, Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT).trim();
   }

   public void select(SummonTarget target) {
      this.selected = target;
   }

   private Optional<SummonerEntry> selectedEntry() {
      return this.entries().stream().filter(e -> e.target().equals(this.selected)).findFirst();
   }

   private int maxScroll() {
      return Math.max(0, (this.entries().size() + 9 - 1) / 9 - 7);
   }

   protected void containerTick() {
      super.containerTick();
      if (this.selected == null && !this.entries().isEmpty()) {
         this.selected = this.entries().getFirst().target();
      }

      this.scrollRow = Math.min(this.scrollRow, this.maxScroll());
      this.summon.active = this.selectedEntry().map(SummonerEntry::ready).orElse(false);
      this.modeButton.setMessage(Component.translatable(this.keepMode ? "gui.ae2.summoner.mode_keep" : "gui.ae2.summoner.mode_request"));
      this.summon.setMessage(Component.translatable(this.keepMode ? "gui.ae2.summoner.keep" : "gui.ae2.summoner.summon"));
      this.clearButton
         .setMessage(Component.translatable(((SummonerMenu)this.menu).keepCount() > 0 ? "gui.ae2.summoner.stop" : "gui.ae2.summoner.clear"));
      Component anchorTip = (Component)((SummonerMenu)this.menu)
         .selectedAnchor()
         .map(pos -> Component.translatable("gui.ae2.summoner.anchor_selected", new Object[]{pos.getX(), pos.getY() + 1, pos.getZ()}))
         .orElseGet(
            () -> Component.translatable(
               ((SummonerMenu)this.menu).anchors().isEmpty() ? "gui.ae2.summoner.anchor_none" : "gui.ae2.summoner.anchor_default"
            )
         );
      this.anchorButton.setTooltip(Tooltip.create(anchorTip));
      this.anchorButton.active = !((SummonerMenu)this.menu).anchors().isEmpty() || ((SummonerMenu)this.menu).selectedAnchor().isPresent();
      this.cancelCurrent.visible = ((SummonerMenu)this.menu).progress() >= 0;
      this.cancelCurrent.active = this.cancelCurrent.visible;
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      graphics.blit(TEXTURE, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 256);
      int sx = this.leftPos + this.searchX;
      int sy = this.topPos + 3;
      int searchWidth = 176 - this.searchX;
      graphics.fill(sx, sy, sx + searchWidth, sy + 12, this.search.isFocused() ? -9805904 : -12829622);
      graphics.fill(sx + 1, sy + 1, sx + searchWidth - 1, sy + 11, -15329764);
      int track = 124;
      int rows = Math.max(7, (this.entries().size() + 9 - 1) / 9);
      int handle = Math.max(8, track * 7 / rows);
      int y = this.maxScroll() == 0 ? 0 : (track - handle) * this.scrollRow / this.maxScroll();
      graphics.fill(this.leftPos + 171, this.topPos + 18 + y, this.leftPos + 171 + 4, this.topPos + 18 + y + handle, -9805904);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderList(graphics, mouseX, mouseY);
      this.renderSelected(graphics, mouseX, mouseY);
      this.renderCards(graphics, mouseX, mouseY);
      this.renderTooltip(graphics, mouseX, mouseY);
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      graphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, -1776404, false);
      List<SummonerEntry> all = ((SummonerMenu)this.menu).entries();
      Component counts;
      if (this.search.getValue().isBlank()) {
         long souls = all.stream().filter(e -> e.target().soul()).count();
         counts = Component.translatable("gui.ae2.summoner.counts", new Object[]{souls, all.size() - souls});
      } else {
         counts = Component.translatable("gui.ae2.summoner.filtered", new Object[]{this.entries().size(), all.size()});
      }

      graphics.drawString(this.font, counts, 8, 150, this.entries().isEmpty() ? -1938067 : -7434590, false);
      Component header = (Component)(this.selected == null ? Component.translatable("gui.ae2.summoner.none") : this.name(this.selected));
      String text = this.font.plainSubstrByWidth(header.getString(), 128);
      graphics.drawString(this.font, text, 247 - this.font.width(text) / 2, 7, -3555585, false);
      String amount = "×" + this.count;
      graphics.drawString(this.font, amount, 208 - this.font.width(amount) / 2, 99, -1776404, false);
      int progress = ((SummonerMenu)this.menu).progress();
      Component status = ((SummonerMenu)this.menu).current().isPresent() && progress >= 0
         ? Component.translatable("gui.ae2.summoner.busy", new Object[]{this.name(((SummonerMenu)this.menu).current().get()), progress})
         : (
            !((SummonerMenu)this.menu).online()
               ? Component.translatable("gui.ae2.summoner.offline")
               : (
                  ((SummonerMenu)this.menu).keepCount() > 0 && ((SummonerMenu)this.menu).keepTarget().isPresent()
                     ? Component.translatable("gui.ae2.summoner.keeping", new Object[]{this.name(((SummonerMenu)this.menu).keepTarget().get())})
                     : Component.translatable("gui.ae2.summoner.idle")
               )
         );
      graphics.drawString(
         this.font, this.font.plainSubstrByWidth(status.getString(), 106), 183, 121, ((SummonerMenu)this.menu).online() ? -4608257 : -1938067, false
      );
      graphics.drawString(
         this.font,
         ((SummonerMenu)this.menu).keepCount() > 0
            ? Component.translatable("gui.ae2.summoner.alive", new Object[]{((SummonerMenu)this.menu).alive(), ((SummonerMenu)this.menu).keepCount()})
            : Component.translatable("gui.ae2.summoner.queued", new Object[]{((SummonerMenu)this.menu).pending()}),
         183,
         132,
         ((SummonerMenu)this.menu).keepCount() > 0 ? -3555585 : -7434590,
         false
      );
      Component footer = ((SummonerMenu)this.menu).problem().orElse(Component.translatable("gui.ae2.summoner.redstone_hint"));
      int y = 144;

      for (FormattedCharSequence line : this.font.split(footer, 128).subList(0, Math.min(2, this.font.split(footer, 128).size()))) {
         graphics.drawString(this.font, line, 183, y, ((SummonerMenu)this.menu).problem().isPresent() ? -1938067 : -7434590, false);
         y += 9;
      }
   }

   private void renderList(GuiGraphics graphics, int mouseX, int mouseY) {
      List<SummonerEntry> entries = this.entries();
      SummonerEntry hovered = null;

      for (int cell = 0; cell < 63; cell++) {
         int index = this.scrollRow * 9 + cell;
         if (index >= entries.size()) {
            break;
         }

         SummonerEntry entry = entries.get(index);
         int x = this.leftPos + 8 + cell % 9 * 18;
         int y = this.topPos + 18 + cell / 9 * 18;
         if (entry.target().equals(this.selected)) {
            graphics.fill(x - 1, y - 1, x + 17, y + 17, 1620937983);
         }

         this.drawIcon(graphics, entry.target(), x, y, 16);
         graphics.pose().pushPose();
         graphics.pose().translate(0.0F, 0.0F, 200.0F);
         if (entry.target().soul()) {
            String amount = shortCount(entry.count());
            graphics.drawString(this.font, amount, x + 17 - this.font.width(amount), y + 9, -1776404, true);
         } else {
            graphics.drawString(this.font, "✦", x, y, -3555585, true);
            if (!entry.ready()) {
               graphics.fill(x, y, x + 16, y + 16, -1726868969);
            }
         }

         graphics.pose().popPose();
         if (mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16) {
            hovered = entry;
            graphics.fillGradient(x, y, x + 16, y + 16, 300, -2130706433, -2130706433);
         }
      }

      if (hovered != null && ((SummonerMenu)this.menu).getCarried().isEmpty()) {
         List<Component> tooltip = new ArrayList<>();
         tooltip.add(this.name(hovered.target()));
         tooltip.add(
            hovered.target().soul()
               ? Component.translatable("gui.ae2.summoner.tooltip_soul", new Object[]{hovered.count()}).withStyle(ChatFormatting.GRAY)
               : Component.translatable(hovered.ready() ? "gui.ae2.summoner.tooltip_ready" : "gui.ae2.summoner.tooltip_missing")
                  .withStyle(hovered.ready() ? ChatFormatting.GREEN : ChatFormatting.RED)
         );
         graphics.renderComponentTooltip(this.font, tooltip, mouseX, mouseY);
      }
   }

   private void renderSelected(GuiGraphics graphics, int mouseX, int mouseY) {
      if (this.selected != null) {
         int px = this.leftPos + 247 - 18;
         int py = this.topPos + 20;
         graphics.fillGradient(px, py, px + 36, py + 35, 1084067071, 278760703);
         this.drawIcon(graphics, this.selected, this.leftPos + 247 - 16, this.topPos + 21, 32);
         int y = this.topPos + 58;
         this.selectedEntry().ifPresent(entry -> {
            String power = Component.translatable("gui.ae2.summoner.power", new Object[]{entry.power() * this.count}).getString();
            graphics.drawString(this.font, power, this.leftPos + 183 + 128 - this.font.width(power), this.topPos + 44, -4608257, false);
         });
         if (this.selected.soul()) {
            long available = this.selectedEntry().map(SummonerEntry::count).orElse(0L);
            graphics.drawString(
               this.font,
               Component.translatable("gui.ae2.summoner.soul_count", new Object[]{available}),
               this.leftPos + 183,
               y,
               available > 0L ? -1776404 : -1938067,
               false
            );
            graphics.drawString(this.font, Component.translatable("gui.ae2.summoner.soul_no_drops"), this.leftPos + 183, y + 11, -7434590, false);
         } else {
            int missing = this.selectedEntry().map(SummonerEntry::missingMask).orElse(-1);
            List<Ingredient> ingredients = new ArrayList<>();
            RitualRecipe recipe = this.recipe(this.selected);
            if (recipe != null) {
               ingredients.add(recipe.getActivationItem());
               ingredients.addAll(recipe.getIngredients());
               Component hoveredTip = null;
               int slot = 0;

               for (int i = 0; i < ingredients.size(); slot++) {
                  int x = this.leftPos + 183 + slot % 7 * 18;
                  int iy = y + slot / 7 * 18;
                  ItemStack[] options = ingredients.get(i).getItems();
                  if (options.length > 0) {
                     ItemStack shown = options[(int)(Util.getMillis() / 1000L % options.length)];
                     graphics.renderItem(shown, x, iy);
                     if (hover(mouseX, mouseY, x, iy)) {
                        hoveredTip = shown.getHoverName();
                     }
                  }

                  this.markMissing(graphics, x, iy, (missing >> i & 1) != 0);
                  i++;
               }

               if (recipe.requiresSacrifice()) {
                  int x = this.leftPos + 183 + slot % 7 * 18;
                  int iy = y + slot / 7 * 18;
                  EntityType<?> victim = BuiltInRegistries.ENTITY_TYPE
                     .getTag(recipe.getEntityToSacrifice())
                     .flatMap(set -> set.stream().findFirst())
                     .map(holder -> (EntityType<?>)holder.value())
                     .orElse(null);
                  if (victim != null) {
                     MobIconRenderer.draw(graphics, victim, x, iy);
                  }

                  this.markMissing(graphics, x, iy, (missing >> slot & 1) != 0);
                  if (hover(mouseX, mouseY, x, iy)) {
                     hoveredTip = Component.translatable(
                        "gui.ae2.summoner.sacrifice", new Object[]{Component.translatable(recipe.getEntityToSacrificeDisplayName())}
                     );
                  }

                  slot++;
               }

               if (recipe.requiresItemUse() && recipe.getItemToUse().getItems().length > 0) {
                  int x = this.leftPos + 183 + slot % 7 * 18;
                  int iy = y + slot / 7 * 18;
                  ItemStack catalyst = recipe.getItemToUse().getItems()[0];
                  graphics.renderItem(catalyst, x, iy);
                  this.markMissing(graphics, x, iy, (missing >> 30 & 1) != 0);
                  if (hover(mouseX, mouseY, x, iy)) {
                     hoveredTip = Component.translatable("gui.ae2.summoner.catalyst", new Object[]{catalyst.getHoverName()});
                  }
               }

               if (hoveredTip != null) {
                  graphics.renderTooltip(this.font, hoveredTip, mouseX, mouseY);
               }
            }
         }
      }
   }

   private int cardSlotAt(double mouseX, double mouseY) {
      for (int i = 0; i < 2; i++) {
         if (hover((int)mouseX, (int)mouseY, this.leftPos + 326, this.topPos + 8 + i * 18)) {
            return i;
         }
      }

      return -1;
   }

   private void renderCards(GuiGraphics graphics, int mouseX, int mouseY) {
      int hovered = this.cardSlotAt(mouseX, mouseY);

      for (int i = 0; i < 2; i++) {
         int x = this.leftPos + 326;
         int y = this.topPos + 8 + i * 18;
         ThaumaturgicCardItem.Effect card = ((SummonerMenu)this.menu).card(i);
         if (card == null) {
            RenderSystem.enableBlend();
            graphics.blit(TEXTURE, x, y, 352.0F, 0.0F, 16, 16, 512, 256);
            RenderSystem.disableBlend();
         } else {
            graphics.renderItem(cardStack(card), x, y);
         }

         if (i == hovered) {
            graphics.fillGradient(x, y, x + 16, y + 16, 300, -2130706433, -2130706433);
         }
      }

      if (hovered >= 0) {
         ThaumaturgicCardItem.Effect card = ((SummonerMenu)this.menu).card(hovered);
         List<Component> lines = new ArrayList<>();
         if (card != null) {
            lines.add(cardStack(card).getHoverName());
            lines.add(Component.translatable("gui.ae2.summoner.card_remove").withStyle(ChatFormatting.GRAY));
         } else {
            lines.add(Component.translatable("gui.ae2.chamber.compatible_upgrades"));

            for (ThaumaturgicCardItem.Effect effect : ThaumaturgicCardItem.Effect.values()) {
               lines.add(
                  Component.translatable("gui.ae2.chamber.compatible_upgrade_entry", new Object[]{cardStack(effect).getHoverName(), 1})
                     .withStyle(ChatFormatting.GRAY)
               );
            }

            lines.add(Component.translatable("gui.ae2.summoner.card_how").withStyle(ChatFormatting.DARK_PURPLE));
         }

         graphics.renderComponentTooltip(this.font, lines, mouseX, mouseY);
      }
   }

   private static ItemStack cardStack(ThaumaturgicCardItem.Effect effect) {
      return new ItemStack(
         effect == ThaumaturgicCardItem.Effect.EPIPHANY ? (ItemLike)ModRegistry.EPIPHANY_CARD.get() : (ItemLike)ModRegistry.CELERITY_CARD.get()
      );
   }

   private void markMissing(GuiGraphics graphics, int x, int y, boolean missing) {
      graphics.pose().pushPose();
      graphics.pose().translate(0.0F, 0.0F, 200.0F);
      graphics.drawString(this.font, missing ? "✖" : "✔", x + 10, y + 9, missing ? -1938067 : -8660849, true);
      graphics.pose().popPose();
   }

   private static boolean hover(int mouseX, int mouseY, int x, int y) {
      return mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16;
   }

   private void drawIcon(GuiGraphics graphics, SummonTarget target, int x, int y, int size) {
      if (target.soul()) {
         MobIconRenderer.draw(graphics, (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id()), x, y, size);
      } else {
         RitualRecipe recipe = this.recipe(target);
         if (recipe != null && recipe.getEntityToSummon() != null) {
            MobIconRenderer.draw(graphics, recipe.getEntityToSummon(), x, y, size);
         } else if (recipe != null && this.minecraft != null && this.minecraft.level != null) {
            graphics.pose().pushPose();
            graphics.pose().translate(x, y, 0.0F);
            graphics.pose().scale(size / 16.0F, size / 16.0F, 1.0F);
            graphics.renderItem(recipe.getResultItem(this.minecraft.level.registryAccess()), 0, 0);
            graphics.pose().popPose();
         }
      }
   }

   @Nullable
   private RitualRecipe recipe(SummonTarget target) {
      return this.minecraft != null && this.minecraft.level != null && !target.soul()
         ? this.minecraft
            .level
            .getRecipeManager()
            .byKey(target.id())
            .<Recipe>map(RecipeHolder::value)
            .filter(RitualRecipe.class::isInstance)
            .map(RitualRecipe.class::cast)
            .orElse(null)
         : null;
   }

   private Component name(SummonTarget target) {
      if (target.soul()) {
         return ((EntityType)BuiltInRegistries.ENTITY_TYPE.get(target.id())).getDescription();
      }

      RitualRecipe recipe = this.recipe(target);
      return (Component)(recipe != null && this.minecraft != null && this.minecraft.level != null
         ? recipe.getResultItem(this.minecraft.level.registryAccess()).getHoverName()
         : Component.literal(target.id().getPath()));
   }

   private static String shortCount(long count) {
      if (count < 1000L) {
         return Long.toString(count);
      } else {
         return count < 1000000L ? count / 1000L + "k" : count / 1000000L + "M";
      }
   }

   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      if (keyCode != 256 && this.search.isFocused()) {
         this.search.keyPressed(keyCode, scanCode, modifiers);
         return true;
      } else {
         return super.keyPressed(keyCode, scanCode, modifiers);
      }
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      int card = this.cardSlotAt(mouseX, mouseY);
      if (card >= 0 && ((SummonerMenu)this.menu).card(card) != null) {
         if (this.minecraft != null && this.minecraft.gameMode != null) {
            this.minecraft.gameMode.handleInventoryButtonClick(((SummonerMenu)this.menu).containerId, 10 + card);
         }

         return true;
      } else {
         if (button == 1 && this.search.isMouseOver(mouseX, mouseY)) {
            this.search.setValue("");
            this.search.setFocused(true);
            this.setFocused(this.search);
            return true;
         }

         int col = (int)Math.floor((mouseX - this.leftPos - 8.0 + 1.0) / 18.0);
         int row = (int)Math.floor((mouseY - this.topPos - 18.0 + 1.0) / 18.0);
         if (col >= 0 && col < 9 && row >= 0 && row < 7) {
            int index = (this.scrollRow + row) * 9 + col;
            if (index < this.entries().size()) {
               this.selected = this.entries().get(index).target();
               return true;
            }
         }

         return super.mouseClicked(mouseX, mouseY, button);
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
      if (mouseX < this.leftPos + 178) {
         this.scrollRow = Math.clamp(this.scrollRow - (int)Math.signum(scrollY), 0, this.maxScroll());
         return true;
      } else if (scrollY != 0.0) {
         this.changeCount((int)Math.signum(scrollY) * (hasShiftDown() ? 10 : 1));
         return true;
      } else {
         return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
      }
   }
}
