package appeng.client.gui.occult;

import appeng.client.render.occult.AltarRangeView;
import appeng.client.render.occult.MobIconRenderer;
import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.items.occult.ReliquaryCardItem;
import appeng.menu.occult.SoulReliquaryMenu;
import appeng.core.network.occult.AddReliquaryFilterPayload;
import appeng.core.network.occult.AddReliquaryTagPayload;
import appeng.api.integrations.occultism.soul.FilterEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredItem;

public class SoulReliquaryScreen extends AbstractContainerScreen<SoulReliquaryMenu> {
   private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("ae2", "textures/gui/soul_reliquary.png");
   private static final int GRID_X = 8;
   private static final int GRID_Y = 18;
   private static final int GRID_COLUMNS = 9;
   private static final int PANEL_X = 183;
   private static final int PANEL_WIDTH = 128;
   private static final int TEXT = -1776404;
   private static final int TEXT_DIM = -7434590;
   private static final int OK = -8660849;
   private static final int BAD = -1938067;
   private static final int FLUIX = -4608257;
   private static final int SOUL = -3555585;
   private static final int TAG_X = 8;
   private static final int TAG_Y = 58;
   private static final int TAG_WIDTH = 160;
   private Button mode;
   private Button range;
   private EditBox tagBox;
   private List<String> knownTags = List.of();
   private String suggestedTag;

   public SoulReliquaryScreen(SoulReliquaryMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title);
      this.imageWidth = 346;
      this.imageHeight = 166;
      this.inventoryLabelY = 72;
   }

   protected void init() {
      super.init();
      this.mode = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> this.clickButton(0)).bounds(this.leftPos + 183, this.topPos + 21, 128, 18).build()
      );
      this.range = (Button)this.addRenderableWidget(
         UiStyle.button(Component.empty(), b -> AltarRangeView.toggle(this.reliquary().getBlockPos()))
            .bounds(this.leftPos + 183, this.topPos + 144, 128, 16)
            .tooltip(Tooltip.create(Component.translatable("gui.ae2.reliquary.range_tip")))
            .build()
      );
      this.knownTags = BuiltInRegistries.ENTITY_TYPE.getTagNames().map(tag -> "#" + tag.location()).sorted().toList();
      this.tagBox = (EditBox)this.addRenderableWidget(
         new EditBox(this.font, this.leftPos + 8 + 2, this.topPos + 58 + 1, 156, 10, Component.translatable("gui.ae2.reliquary.tag_hint"))
      );
      this.tagBox.setBordered(false);
      this.tagBox.setMaxLength(80);
      this.tagBox.setTextColor(-1776404);
      this.tagBox.setHint(Component.translatable("gui.ae2.reliquary.tag_hint").withStyle(ChatFormatting.DARK_GRAY));
      this.tagBox.setResponder(this::suggestTag);
   }

   private void suggestTag(String typed) {
      String text = typed.trim().toLowerCase(Locale.ROOT);
      this.suggestedTag = null;
      this.tagBox.setSuggestion(null);
      if (!text.isEmpty()) {
         String withHash = text.startsWith("#") ? text : "#" + text;
         String bare = withHash.substring(1);

         for (String tag : this.knownTags) {
            if (tag.startsWith(withHash)) {
               this.suggestedTag = tag;
               this.tagBox.setSuggestion(tag.substring(withHash.length()));
               return;
            }
         }

         for (String tag : this.knownTags) {
            String path = tag.substring(tag.indexOf(58) + 1);
            if (path.startsWith(bare)) {
               this.suggestedTag = tag;
               this.tagBox.setSuggestion("  → " + tag);
               return;
            }
         }
      }
   }

   private void submitTag() {
      String text = this.tagBox.getValue().trim().toLowerCase(Locale.ROOT);
      String candidate = text.startsWith("#") ? text : "#" + text;
      String chosen = this.knownTags.contains(candidate) ? candidate : this.suggestedTag;
      ResourceLocation id = chosen == null ? null : ResourceLocation.tryParse(chosen.substring(1));
      if (id != null) {
         PacketDistributor.sendToServer(new AddReliquaryTagPayload(((SoulReliquaryMenu)this.menu).containerId, id), new CustomPacketPayload[0]);
         this.tagBox.setValue("");
      }
   }

   private SoulReliquaryBlockEntity reliquary() {
      return ((SoulReliquaryMenu)this.menu).reliquary();
   }

   private void clickButton(int id) {
      if (this.minecraft != null && this.minecraft.gameMode != null) {
         this.minecraft.gameMode.handleInventoryButtonClick(((SoulReliquaryMenu)this.menu).containerId, id);
      }
   }

   public Rect2i filterArea() {
      return new Rect2i(this.leftPos + 8 - 1, this.topPos + 18 - 1, 162, 36);
   }

   public void requestAdd(EntityType<?> type) {
      PacketDistributor.sendToServer(
         new AddReliquaryFilterPayload(((SoulReliquaryMenu)this.menu).containerId, EntityType.getKey(type)), new CustomPacketPayload[0]
      );
   }

   protected void containerTick() {
      super.containerTick();
      this.mode
         .setMessage(Component.translatable(this.reliquary().isBlacklist() ? "gui.ae2.reliquary.mode_blacklist" : "gui.ae2.reliquary.mode_whitelist"));
      this.range
         .setMessage(
            Component.translatable(
               AltarRangeView.isShown(this.reliquary().getBlockPos()) ? "gui.ae2.reliquary.hide_range" : "gui.ae2.reliquary.show_range"
            )
         );
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      graphics.blit(TEXTURE, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 256);
      int x = this.leftPos + 8 - 1;
      int y = this.topPos + 58 - 1;
      graphics.fill(x, y, x + 160 + 2, y + 12, this.tagBox.isFocused() ? -9805904 : -15329764);
      graphics.fill(x + 1, y + 1, x + 160 + 1, y + 11, -15329764);

      for (int i = 0; i < 2; i++) {
         if (this.reliquary().upgrades().getStackInSlot(i).isEmpty()) {
            graphics.blit(TEXTURE, this.leftPos + 326, this.topPos + 8 + i * 18, 352.0F, 0.0F, 16, 16, 512, 256);
         }
      }
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderFilter(graphics, mouseX, mouseY);
      this.renderTooltip(graphics, mouseX, mouseY);
      if (this.hoveredSlot instanceof SlotItemHandler slot
         && slot.getItemHandler() == this.reliquary().upgrades()
         && !slot.hasItem()
         && ((SoulReliquaryMenu)this.menu).getCarried().isEmpty()) {
         List<Component> lines = new ArrayList<>();
         lines.add(Component.translatable("gui.ae2.chamber.compatible_upgrades"));

         for (DeferredItem<ReliquaryCardItem> card : List.of(ModRegistry.RANGE_CARD, ModRegistry.AMPLIFIER_CARD)) {
            lines.add(
               Component.translatable(
                     "gui.ae2.chamber.compatible_upgrade_entry",
                     new Object[]{new ItemStack((ItemLike)card.get()).getHoverName(), ((ReliquaryCardItem)card.get()).effect().max()}
                  )
                  .withStyle(ChatFormatting.GRAY)
            );
         }

         graphics.renderComponentTooltip(this.font, lines, mouseX, mouseY);
      }
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
      graphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, -1776404, false);
      graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, -7434590, false);
      Component header = Component.translatable("gui.ae2.reliquary.header");
      graphics.drawString(this.font, header, 247 - this.font.width(header) / 2, 7, -3555585, false);
      SoulReliquaryBlockEntity reliquary = this.reliquary();
      String modeKey = reliquary.isBlacklist()
         ? "gui.ae2.reliquary.explain_blacklist"
         : (reliquary.filter().isEmpty() ? "gui.ae2.reliquary.explain_whitelist_empty" : "gui.ae2.reliquary.explain_whitelist");
      int y = 44;

      for (FormattedCharSequence line : this.font.split(Component.translatable(modeKey), 128)) {
         graphics.drawString(this.font, line, 183, y, reliquary.isBlacklist() ? -20368 : -8660849, false);
         y += 10;
      }

      int side = 2 * reliquary.harvestRadius() + 1;
      graphics.drawString(this.font, Component.translatable("gui.ae2.reliquary.area", new Object[]{side, side, side}), 183, 73, -7434590, false);
      graphics.drawString(
         this.font,
         Component.translatable("gui.ae2.reliquary.souls", new Object[]{((SoulReliquaryMenu)this.menu).soulsCollected()}),
         183,
         82,
         -1776404,
         false
      );
      graphics.drawString(
         this.font, Component.translatable("gui.ae2.reliquary.filter_count", new Object[]{reliquary.filter().size(), 18}), 183, 91, -7434590, false
      );
      graphics.drawString(
         this.font,
         Component.translatable(((SoulReliquaryMenu)this.menu).online() ? "gui.ae2.reliquary.online" : "gui.ae2.reliquary.offline"),
         183,
         100,
         ((SoulReliquaryMenu)this.menu).online() ? -4608257 : -1938067,
         false
      );
      int var11 = 114;

      for (FormattedCharSequence line : this.font.split(Component.translatable("gui.ae2.reliquary.hint"), 128)) {
         graphics.drawString(this.font, line, 183, var11, -7434590, false);
         var11 += 9;
      }
   }

   private int cellAt(double mouseX, double mouseY) {
      int col = (int)Math.floor((mouseX - this.leftPos - 8.0 + 1.0) / 18.0);
      int row = (int)Math.floor((mouseY - this.topPos - 18.0 + 1.0) / 18.0);
      return col >= 0 && col < 9 && row >= 0 && row * 9 < 18 ? row * 9 + col : -1;
   }

   private void renderFilter(GuiGraphics graphics, int mouseX, int mouseY) {
      List<FilterEntry> filter = this.reliquary().filter();
      boolean blacklist = this.reliquary().isBlacklist();
      int hovered = this.cellAt(mouseX, mouseY);

      for (int i = 0; i < 18; i++) {
         int x = this.leftPos + 8 + i % 9 * 18;
         int y = this.topPos + 18 + i / 9 * 18;
         if (i < filter.size()) {
            FilterEntry entry = filter.get(i);
            List<EntityType<?>> members = entry.members();
            if (!members.isEmpty()) {
               MobIconRenderer.draw(graphics, members.getFirst(), x, y);
            }

            graphics.pose().pushPose();
            graphics.pose().translate(0.0F, 0.0F, 200.0F);
            graphics.drawString(this.font, blacklist ? "✖" : "✔", x + 10, y + 9, blacklist ? -1938067 : -8660849, true);
            if (entry.isTag()) {
               graphics.drawString(this.font, "#", x, y, -3555585, true);
            }

            graphics.pose().popPose();
         }

         if (i == hovered) {
            graphics.fillGradient(x, y, x + 16, y + 16, -2130706433, -2130706433);
         }
      }

      if (hovered >= 0 && ((SoulReliquaryMenu)this.menu).getCarried().isEmpty()) {
         if (hovered < filter.size()) {
            FilterEntry entry = filter.get(hovered);
            List<Component> lines = new ArrayList<>();
            lines.add(entry.displayName());
            if (entry.isTag()) {
               List<EntityType<?>> members = entry.members();
               String names = members.stream().limit(5L).map(t -> t.getDescription().getString()).collect(Collectors.joining(", "));
               lines.add(
                  Component.translatable("gui.ae2.reliquary.tooltip_tag", new Object[]{members.size(), members.size() > 5 ? names + "…" : names})
                     .withStyle(ChatFormatting.GRAY)
               );
            }

            lines.add(
               Component.translatable(blacklist ? "gui.ae2.reliquary.tooltip_spared" : "gui.ae2.reliquary.tooltip_reaped")
                  .withStyle(blacklist ? ChatFormatting.GOLD : ChatFormatting.GREEN)
            );
            lines.add(Component.translatable("gui.ae2.reliquary.tooltip_remove").withStyle(ChatFormatting.GRAY));
            graphics.renderComponentTooltip(this.font, lines, mouseX, mouseY);
         } else {
            graphics.renderComponentTooltip(
               this.font,
               List.of(
                  Component.translatable("gui.ae2.reliquary.tooltip_empty"),
                  Component.translatable("gui.ae2.reliquary.tooltip_empty_how").withStyle(ChatFormatting.GRAY)
               ),
               mouseX,
               mouseY
            );
         }
      }
   }

   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      if (keyCode != 256 && this.tagBox.isFocused()) {
         if (keyCode == 257 || keyCode == 335) {
            this.submitTag();
         } else if (keyCode == 258 && this.suggestedTag != null) {
            this.tagBox.setValue(this.suggestedTag);
         } else {
            this.tagBox.keyPressed(keyCode, scanCode, modifiers);
         }

         return true;
      } else {
         return super.keyPressed(keyCode, scanCode, modifiers);
      }
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      int cell = this.cellAt(mouseX, mouseY);
      if (cell < 0) {
         return super.mouseClicked(mouseX, mouseY, button);
      }

      if (button == 1 && cell < this.reliquary().filter().size()) {
         this.clickButton(100 + cell);
      } else if (button == 0 && SoulReliquaryMenu.entityOf(((SoulReliquaryMenu)this.menu).getCarried()).isPresent()) {
         this.clickButton(1);
      }

      return true;
   }
}
