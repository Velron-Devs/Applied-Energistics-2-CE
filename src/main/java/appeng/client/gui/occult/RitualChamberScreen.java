package appeng.client.gui.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.RitualChamberBlockEntity;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.ChamberTrack;
import appeng.api.integrations.occultism.chamber.ChamberUnlocks;
import appeng.helpers.occult.MaterialAllocation;
import appeng.menu.occult.RitualChamberMenu;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.registries.DeferredItem;

public class RitualChamberScreen extends AbstractContainerScreen<RitualChamberMenu> {
   private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("ae2", "textures/gui/ritual_chamber.png");
   private static final int GRID_X = 184;
   private static final int GRID_Y = 21;
   private static final int GRID_COLUMNS = 7;
   private static final int GRID_CELLS = 28;
   private static final int TEXT = -1776404;
   private static final int TEXT_DIM = -7434590;
   private static final int OK = -8660849;
   private static final int BAD = -1938067;
   private static final int FLUIX = -4608257;
   private static final int SOUL = -3555585;
   private int page;
   private Button action;
   private final Button[] preButtons = new Button[2];
   private static final int BAR_X = 183;
   private static final int BAR_Y = 116;
   private static final int BAR_WIDTH = 126;
   private static final int BAR_HEIGHT = 5;
   private ChamberTrack unlocksTrack;
   private List<ChamberUnlocks.Unlock> unlocksCache = List.of();

   public RitualChamberScreen(RitualChamberMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 346;
      this.imageHeight = 166;
      this.inventoryLabelY = 72;
   }

   protected void init() {
      super.init();
      this.addRenderableWidget(UiStyle.button(Component.literal("<"), b -> this.cycle(-1)).bounds(this.leftPos + 181, this.topPos + 5, 11, 11).build());
      this.addRenderableWidget(UiStyle.button(Component.literal(">"), b -> this.cycle(1)).bounds(this.leftPos + 305, this.topPos + 5, 11, 11).build());
      this.action = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> this.pressAction()).bounds(this.leftPos + 183, this.topPos + 96, 126, 18).build()
      );

      for (int i = 0; i < this.preButtons.length; i++) {
         int index = i;
         this.preButtons[i] = (Button)this.addRenderableWidget(
            UiStyle.button(Component.empty(), b -> this.click(900 + index)).bounds(this.leftPos + 184 - 1 + i * 64, this.topPos + 21 + 54, 62, 17).build()
         );
      }
   }

   private RitualChamberBlockEntity chamber() {
      return ((RitualChamberMenu)this.menu).chamber();
   }

   private ChamberTrack track() {
      return this.page == 0 ? null : ChamberTrack.values()[this.page - 1];
   }

   private void cycle(int delta) {
      this.page = Math.floorMod(this.page + delta, 1 + ChamberTrack.values().length);
   }

   private List<MaterialAllocation.Line> lines() {
      return this.track() == null ? this.chamber().nextTierLines() : this.chamber().trackLines(this.track());
   }

   private void pressAction() {
      this.click(this.track() == null ? 0 : 1 + this.track().ordinal());
   }

   private void click(int button) {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((RitualChamberMenu)this.menu).containerId, button);
      }
   }

   private List<RecipeHolder<RitualRecipe>> preRituals() {
      return this.track() == ChamberTrack.SUMMON ? this.chamber().preRituals() : List.of();
   }

   private static Component preRitualName(RecipeHolder<RitualRecipe> pre, boolean shortLabel) {
      return Component.translatable("gui.ae2.chamber.pre_button" + (shortLabel ? "_short_" : "_") + pentacleSpirit((RitualRecipe)pre.value()));
   }

   private static ItemStack preRitualIcon(RecipeHolder<RitualRecipe> pre) {
      return new ItemStack(
         (ItemLike)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("occultism", pentacleSpirit((RitualRecipe)pre.value()) + "_essence"))
      );
   }

   protected void containerTick() {
      super.containerTick();
      List<RecipeHolder<RitualRecipe>> pre = this.preRituals();

      for (int i = 0; i < this.preButtons.length; i++) {
         this.preButtons[i].visible = i < pre.size();
         if (i < pre.size()) {
            boolean ready = ((RitualChamberMenu)this.menu).preRitualMissing(i) == 0 && ((RitualChamberMenu)this.menu).hasSummoner();
            this.preButtons[i].setMessage(preRitualName(pre.get(i), pre.size() > 1));
            this.preButtons[i].active = ready;
            this.preButtons[i].setWidth(pre.size() == 1 ? 126 : 62);
         }
      }

      List<MaterialAllocation.Line> lines = this.lines();
      boolean complete = !lines.isEmpty() && MaterialAllocation.complete(lines);
      if (this.track() == null) {
         ChamberTier next = this.chamber().tier().next();
         this.action
            .setMessage(
               next == null
                  ? Component.translatable("gui.ae2.chamber.max_tier")
                  : Component.translatable("gui.ae2.chamber.evolve", new Object[]{next.displayName()})
            );
         this.action.active = next != null && complete && ((RitualChamberMenu)this.menu).running() == 0 && !this.chamber().isEvolving();
      } else {
         Optional<ChamberTrack.Level> next = this.chamber().nextLevel(this.track());
         this.action.setMessage(Component.translatable(next.isEmpty() ? "gui.ae2.chamber.track_max" : "gui.ae2.chamber.track_upgrade"));
         this.action.active = this.chamber().canUpgrade(this.track());
      }
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      graphics.blit(TEXTURE, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 256);
      RenderSystem.enableBlend();

      for (int i = 0; i < 2; i++) {
         if (this.chamber().upgrades().getStackInSlot(i).isEmpty()) {
            graphics.blit(TEXTURE, this.leftPos + 326, this.topPos + 8 + i * 18, 352.0F, 0.0F, 16, 16, 512, 256);
         }
      }

      RenderSystem.disableBlend();
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderGrid(graphics, mouseX, mouseY);
      this.renderProgressBar(graphics, mouseX, mouseY);
      List<RecipeHolder<RitualRecipe>> pre = this.preRituals();

      for (int i = 0; i < pre.size() && i < this.preButtons.length; i++) {
         if (this.preButtons[i].visible) {
            graphics.renderItem(preRitualIcon(pre.get(i)), this.preButtons[i].getX() + 2, this.preButtons[i].getY() + 1);
         }
      }

      this.renderTooltip(graphics, mouseX, mouseY);
      this.renderPreRitualTooltip(graphics, mouseX, mouseY);
      this.renderUnlocksTooltip(graphics, mouseX, mouseY);
      this.renderCompleteLineTooltip(graphics, mouseX, mouseY);
      if (this.hoveredSlot instanceof SlotItemHandler slot
         && slot.getItemHandler() == this.chamber().upgrades()
         && !slot.hasItem()
         && ((RitualChamberMenu)this.menu).getCarried().isEmpty()) {
         graphics.renderComponentTooltip(this.font, compatibleUpgrades(), mouseX, mouseY);
      }
   }

   protected List<Component> getTooltipFromContainerItem(ItemStack stack) {
      List<Component> tooltip = super.getTooltipFromContainerItem(stack);
      if (this.hoveredSlot instanceof SlotItemHandler slot && slot.getItemHandler() == this.chamber().storage()) {
         List<Component> uses = this.materialUses(stack);
         if (!uses.isEmpty()) {
            tooltip = new ArrayList<>(tooltip);
            tooltip.addAll(uses);
         }
      }

      return tooltip;
   }

   private List<Component> materialUses(ItemStack stack) {
      List<Component> names = new ArrayList<>();
      int embedded = 0;

      for (int p = 0; p <= ChamberTrack.values().length; p++) {
         ChamberTrack track = p == 0 ? null : ChamberTrack.values()[p - 1];

         for (MaterialAllocation.Line line : track == null ? this.chamber().nextTierLines() : this.chamber().trackLines(track)) {
            if (line.material().accepts().test(stack)) {
               names.add((Component)(track == null ? Component.translatable("gui.ae2.chamber.evolution_name") : track.displayName()));
               embedded = Math.max(embedded, line.embedded());
               break;
            }
         }
      }

      if (names.isEmpty()) {
         return List.of();
      }

      List<Component> out = new ArrayList<>();
      MutableComponent used = Component.translatable("gui.ae2.chamber.material_of").withStyle(ChatFormatting.GRAY);

      for (int i = 0; i < names.size(); i++) {
         used.append((Component)(i == 0 ? names.get(i) : Component.literal(", ").append(names.get(i))));
      }

      out.add(used);
      if (embedded > 0) {
         out.add(Component.translatable("gui.ae2.chamber.material_embedded", new Object[]{embedded}).withStyle(ChatFormatting.DARK_GRAY));
      }

      return out;
   }

   private static List<Component> compatibleUpgrades() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("gui.ae2.chamber.upgrades").withStyle(ChatFormatting.WHITE));
      lines.add(Component.translatable("gui.ae2.chamber.compatible_upgrades").withStyle(ChatFormatting.GRAY));

      for (DeferredItem<ThaumaturgicCardItem> card : List.of(ModRegistry.CELERITY_CARD, ModRegistry.EPIPHANY_CARD)) {
         lines.add(
            Component.translatable("gui.ae2.chamber.compatible_upgrade_entry", new Object[]{((ThaumaturgicCardItem)card.get()).getDescription(), 1})
               .withStyle(ChatFormatting.GRAY)
         );
      }

      return lines;
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      graphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, -1776404, false);
      graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, -7434590, false);
      ChamberTrack track = this.track();
      Component header;
      if (track == null) {
         ChamberTier next = this.chamber().tier().next();
         header = next == null
            ? Component.translatable("gui.ae2.chamber.header_max", new Object[]{this.chamber().tier().displayName()})
            : Component.translatable("gui.ae2.chamber.header_evolve", new Object[]{next.displayName()});
      } else {
         header = Component.translatable(
            "gui.ae2.chamber.header_track", new Object[]{track.displayName(), this.chamber().trackLevel(track), track.levels().size()}
         );
      }

      this.drawCentered(graphics, this.font.plainSubstrByWidth(header.getString(), 108), 249, 7, track == null ? -1776404 : -3555585);
      if (track != null) {
         this.renderTrackFooter(graphics, track);
      } else {
         int coprocessors = ((RitualChamberMenu)this.menu).coprocessors();
         if (coprocessors == 0) {
            this.footer(graphics, Component.translatable("gui.ae2.chamber.no_coprocessors"), 122, -1938067);
         } else {
            this.footer(graphics, Component.translatable("gui.ae2.chamber.coprocessors", new Object[]{coprocessors}), 122, -7434590);
            this.footer(
               graphics,
               ((RitualChamberMenu)this.menu).running() > 0
                  ? Component.translatable(
                     "gui.ae2.chamber.rituals_time",
                     new Object[]{
                        ((RitualChamberMenu)this.menu).running(),
                        ((RitualChamberMenu)this.menu).capacity(),
                        (((RitualChamberMenu)this.menu).ritualRemainingTicks() + 19) / 20
                     }
                  )
                  : Component.translatable(
                     "gui.ae2.chamber.rituals", new Object[]{((RitualChamberMenu)this.menu).running(), ((RitualChamberMenu)this.menu).capacity()}
                  ),
               132,
               -7434590
            );
         }

         ThaumaturgicCardItem.Effect card = this.chamber().bestCard();
         if (card != null) {
            this.footer(
               graphics,
               Component.translatable("gui.ae2.chamber.speed", new Object[]{Component.translatable("gui.ae2.chamber.speed." + card.id())}),
               142,
               -7434590
            );
         }
      }
   }

   private void footer(GuiGraphics graphics, Component text, int y, int color) {
      String line = text.getString();
      if (this.font.width(line) > 136) {
         line = this.font.plainSubstrByWidth(line, 136 - this.font.width("…")) + "…";
      }

      graphics.drawString(this.font, line, 183, y, color, false);
   }

   private void renderTrackFooter(GuiGraphics graphics, ChamberTrack track) {
      int reached = this.chamber().trackLevel(track);
      Component current = (Component)(reached == 0 ? Component.translatable("gui.ae2.chamber.track_none") : track.levels().get(reached - 1).displayName());
      this.footer(graphics, Component.translatable("gui.ae2.chamber.track_current", new Object[]{current}), 122, -7434590);
      Optional<ChamberTrack.Level> next = this.chamber().nextLevel(track);
      if (!next.isEmpty()) {
         this.footer(graphics, Component.translatable("gui.ae2.chamber.track_next", new Object[]{next.get().displayName()}), 132, -1776404);
         if (reached + 1 < track.levels().size()) {
            this.footer(
               graphics, Component.translatable("gui.ae2.chamber.track_then", new Object[]{track.levels().get(reached + 1).displayName()}), 142, -7434590
            );
         }

         if (this.chamber().tier().ordinal() < next.get().minTier().ordinal()) {
            this.footer(
               graphics, Component.translatable("gui.ae2.chamber.track_needs_tier", new Object[]{next.get().minTier().displayName()}), 152, -1938067
            );
         } else {
            List<MaterialAllocation.Line> lines = this.lines();
            long short_ = lines.stream().filter(l -> l.missing() > 0).count();
            if (short_ > 0L) {
               this.footer(
                  graphics, Component.translatable("gui.ae2.chamber.track_missing" + (short_ == 1L ? "_one" : ""), new Object[]{short_}), 152, -1938067
               );
            }
         }
      }
   }

   private void drawCentered(GuiGraphics graphics, String text, int centerX, int y, int color) {
      graphics.drawString(this.font, text, centerX - this.font.width(text) / 2, y, color, false);
   }

   private void renderGrid(GuiGraphics graphics, int mouseX, int mouseY) {
      List<MaterialAllocation.Line> lines = this.lines();
      if (!lines.isEmpty() && (!MaterialAllocation.complete(lines) || this.track() == null || !this.chamber().nextLevel(this.track()).isEmpty())) {
         MaterialAllocation.Line hovered = null;

         for (int i = 0; i < Math.min(lines.size(), 28); i++) {
            MaterialAllocation.Line line = lines.get(i);
            int x = this.leftPos + 184 + i % 7 * 18;
            int y = this.topPos + 21 + i / 7 * 18;
            graphics.renderItem(line.material().icon(), x, y);
            graphics.pose().pushPose();
            graphics.pose().translate(0.0F, 0.0F, 200.0F);
            if (line.missing() > 0) {
               String missing = String.valueOf(line.missing());
               graphics.drawString(this.font, missing, x + 17 - this.font.width(missing), y + 9, -1938067, true);
            }

            graphics.pose().popPose();
            if (mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16) {
               hovered = line;
            }
         }

         if (hovered != null) {
            graphics.renderComponentTooltip(this.font, tooltip(hovered), mouseX, mouseY);
         }
      } else {
         this.renderCompleteLine(graphics);
      }
   }

   private void renderProgressBar(GuiGraphics graphics, int mouseX, int mouseY) {
      int x0 = this.leftPos + 183;
      int y0 = this.topPos + 116;
      UiStyle.box(graphics, x0, y0, x0 + 126, y0 + 5, -12829622, -15329764);
      boolean running = ((RitualChamberMenu)this.menu).running() > 0;
      if (running) {
         int fill = 124 * ((RitualChamberMenu)this.menu).ritualProgressPermille() / 1000;
         if (fill > 0) {
            graphics.fill(x0 + 1, y0 + 1, x0 + 1 + fill, y0 + 5 - 1, -6451969);
         }
      }

      if (mouseX >= x0 && mouseX < x0 + 126 && mouseY >= y0 && mouseY < y0 + 5) {
         List<Component> tooltip = new ArrayList<>();
         if (running) {
            int seconds = (((RitualChamberMenu)this.menu).ritualRemainingTicks() + 19) / 20;
            tooltip.add(
               Component.translatable("gui.ae2.chamber.progress", new Object[]{((RitualChamberMenu)this.menu).ritualProgressPermille() / 10, seconds})
            );
            if (((RitualChamberMenu)this.menu).running() > 1) {
               tooltip.add(
                  Component.translatable("gui.ae2.chamber.progress_more", new Object[]{((RitualChamberMenu)this.menu).running()})
                     .withStyle(ChatFormatting.GRAY)
               );
            }
         } else {
            tooltip.add(Component.translatable("gui.ae2.chamber.progress_idle").withStyle(ChatFormatting.GRAY));
         }

         graphics.renderComponentTooltip(this.font, tooltip, mouseX, mouseY);
      }
   }

   private void renderCompleteLine(GuiGraphics graphics) {
      int centerX = this.leftPos + 249;
      int y = this.topPos + 21 + 20;
      this.drawCentered(graphics, Component.translatable("gui.ae2.chamber.track_complete").getString(), centerX, y, -8660849);
      ChamberTrack track = this.track();
      if (track != null && this.minecraft != null && this.minecraft.level != null) {
         List<ChamberUnlocks.Unlock> unlocks = this.unlocksOf(track);
         long summoner = unlocks.stream().filter(ChamberUnlocks.Unlock::summoner).count();
         this.drawCentered(
            graphics,
            Component.translatable("gui.ae2.chamber.rituals_unlocked" + (unlocks.size() == 1 ? "_one" : ""), new Object[]{unlocks.size()}).getString(),
            centerX,
            y + 12,
            -7434590
         );
         if (summoner > 0L) {
            this.drawCentered(
               graphics, Component.translatable("gui.ae2.chamber.rituals_at_summoner", new Object[]{summoner}).getString(), centerX, y + 24, -4608257
            );
         }
      }
   }

   private void renderCompleteLineTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
      ChamberTrack track = this.track();
      if (track != null
         && this.minecraft != null
         && this.minecraft.level != null
         && !this.lines().isEmpty()
         && MaterialAllocation.complete(this.lines())
         && this.chamber().nextLevel(track).isEmpty()) {
         int x0 = this.leftPos + 184;
         int y0 = this.topPos + 21;
         if (mouseX >= x0 && mouseX < x0 + 126 && mouseY >= y0 && mouseY < y0 + 54) {
            graphics.renderComponentTooltip(this.font, unlockLines(this.unlocksOf(track)), mouseX, mouseY);
         }
      }
   }

   private static List<Component> unlockLines(List<ChamberUnlocks.Unlock> unlocks) {
      LinkedHashMap<String, int[]> counts = new LinkedHashMap<>();
      Map<String, Boolean> summoner = new HashMap<>();

      for (ChamberUnlocks.Unlock unlock : unlocks) {
         String name = unlock.name().getString();
         counts.computeIfAbsent(name, k -> new int[1])[0]++;
         summoner.merge(name, unlock.summoner(), Boolean::logicalOr);
      }

      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("gui.ae2.chamber.unlocks", new Object[]{unlocks.size()}).withStyle(ChatFormatting.LIGHT_PURPLE));
      int shown = 0;

      for (Entry<String, int[]> entry : counts.entrySet()) {
         if (shown == 12) {
            break;
         }

         boolean atSummoner = summoner.get(entry.getKey());
         int n = entry.getValue()[0];
         lines.add(
            Component.literal((atSummoner ? "✦ " : "• ") + entry.getKey() + (n > 1 ? " ×" + n : ""))
               .withStyle(atSummoner ? ChatFormatting.AQUA : ChatFormatting.GRAY)
         );
         shown++;
      }

      if (counts.size() > shown) {
         lines.add(Component.translatable("gui.ae2.chamber.unlocks_more", new Object[]{counts.size() - shown}).withStyle(ChatFormatting.DARK_GRAY));
      }

      if (summoner.containsValue(true)) {
         lines.add(Component.translatable("gui.ae2.chamber.unlocks_summoner").withStyle(ChatFormatting.DARK_AQUA));
      }

      return lines;
   }

   private List<ChamberUnlocks.Unlock> unlocksOf(ChamberTrack track) {
      if (this.unlocksTrack != track) {
         List<ChamberUnlocks.Unlock> all = new ArrayList<>();

         for (ChamberTrack.Level level : track.levels()) {
            all.addAll(ChamberUnlocks.forPentacle(level.pentacle(), this.minecraft.level));
         }

         this.unlocksCache = all;
         this.unlocksTrack = track;
      }

      return this.unlocksCache;
   }

   private Optional<ResourceLocation> nextPentacle() {
      if (this.track() == null) {
         ChamberTier next = this.chamber().tier().next();
         return next == null ? Optional.empty() : Optional.ofNullable(next.pentacle());
      } else {
         return this.chamber().nextLevel(this.track()).map(ChamberTrack.Level::pentacle);
      }
   }

   private void renderUnlocksTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
      if (this.action.visible && this.action.isHovered() && this.minecraft != null && this.minecraft.level != null) {
         Optional<ResourceLocation> pentacle = this.nextPentacle();
         if (!pentacle.isEmpty()) {
            List<Component> lines = unlockLines(ChamberUnlocks.forPentacle(pentacle.get(), this.minecraft.level));
            graphics.renderComponentTooltip(this.font, lines, mouseX, mouseY);
         }
      }
   }

   private void renderPreRitualTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
      List<RecipeHolder<RitualRecipe>> pre = this.preRituals();

      for (int i = 0; i < pre.size() && i < this.preButtons.length; i++) {
         if (this.preButtons[i].visible && this.preButtons[i].isHovered()) {
            RitualRecipe recipe = (RitualRecipe)pre.get(i).value();
            int missing = ((RitualChamberMenu)this.menu).preRitualMissing(i);
            List<Component> lines = new ArrayList<>();
            lines.add(recipe.getResultItem(this.minecraft.level.registryAccess()).getHoverName());
            List<Ingredient> items = new ArrayList<>();
            items.add(recipe.getActivationItem());
            items.addAll(recipe.getIngredients());
            int craftable = ((RitualChamberMenu)this.menu).preRitualCraftable(i);

            for (int j = 0; j < items.size(); j++) {
               ItemStack[] options = items.get(j).getItems();
               lines.add(
                  ingredientLine(
                     (Component)(options.length == 0 ? Component.empty() : options[0].getHoverName()), (missing >> j & 1) != 0, (craftable >> j & 1) != 0
                  )
               );
            }

            if (recipe.requiresSacrifice()) {
               lines.add(
                  ingredientLine(
                     Component.translatable("gui.ae2.summoner.sacrifice", new Object[]{Component.translatable(recipe.getEntityToSacrificeDisplayName())}),
                     (missing >> items.size() & 1) != 0,
                     false
                  )
               );
            }

            if (recipe.requiresItemUse() && recipe.getItemToUse().getItems().length > 0) {
               lines.add(
                  ingredientLine(
                     Component.translatable("gui.ae2.summoner.catalyst", new Object[]{recipe.getItemToUse().getItems()[0].getHoverName()}),
                     (missing >> 14 & 1) != 0,
                     (craftable >> 14 & 1) != 0
                  )
               );
            }

            lines.add(Component.translatable("gui.ae2.chamber.pre_ritual_from_network").withStyle(ChatFormatting.GRAY));
            lines.add(
               ((RitualChamberMenu)this.menu).hasSummoner()
                  ? Component.translatable("gui.ae2.chamber.pre_ritual_at_summoner").withStyle(ChatFormatting.AQUA)
                  : Component.translatable("gui.ae2.chamber.pre_ritual_no_summoner").withStyle(ChatFormatting.RED)
            );
            lines.add(Component.translatable("gui.ae2.chamber.pre_ritual_steps_" + pentacleSpirit(recipe)).withStyle(ChatFormatting.DARK_PURPLE));
            graphics.renderComponentTooltip(this.font, lines, mouseX, mouseY);
         }
      }
   }

   private static Component ingredientLine(Component name, boolean absent, boolean craftable) {
      MutableComponent line = Component.literal(absent ? "✖ " : "✔ ").append(name).append(Component.literal(absent ? "  0/1" : "  1/1"));
      if (absent && craftable) {
         line.append(Component.translatable("gui.ae2.chamber.craftable"));
      }

      return line.withStyle(!absent ? ChatFormatting.GREEN : (craftable ? ChatFormatting.GOLD : ChatFormatting.RED));
   }

   private static String pentacleSpirit(RitualRecipe recipe) {
      return recipe.getPentacleId().getPath().contains("marid") ? "marid" : "afrit";
   }

   private static List<Component> tooltip(MaterialAllocation.Line line) {
      List<Component> tooltip = new ArrayList<>();
      tooltip.add(line.material().icon().getHoverName());
      tooltip.add(
         Component.translatable("gui.ae2.chamber.tooltip_have", new Object[]{line.have(), line.required()})
            .withStyle(line.missing() > 0 ? ChatFormatting.RED : ChatFormatting.GREEN)
      );
      tooltip.add(
         Component.translatable("gui.ae2.chamber.tooltip_sources", new Object[]{line.embedded(), line.fromStorage()}).withStyle(ChatFormatting.GRAY)
      );
      if (line.material().chalk()) {
         tooltip.add(Component.translatable("gui.ae2.chamber.tooltip_chalk").withStyle(ChatFormatting.DARK_PURPLE));
         String path = line.material().key().getPath();
         if (path.equals("chalk_glyph_red") || path.equals("chalk_glyph_blue")) {
            tooltip.add(
               Component.translatable("gui.ae2.chamber.tooltip_chalk_from_" + (path.endsWith("red") ? "afrit" : "marid"))
                  .withStyle(ChatFormatting.LIGHT_PURPLE)
            );
         }
      }

      return tooltip;
   }
}
