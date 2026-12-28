package appeng.api.integrations.occultism.jei;

import appeng.core.definitions.occult.ModRegistry;
import appeng.api.integrations.occultism.chamber.ChamberMaterials;
import appeng.helpers.occult.ChamberTier;
import appeng.api.integrations.occultism.chamber.ChamberUnlocks;
import java.util.List;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

public class ChamberLevelCategory implements IRecipeCategory<ChamberLevelEntry> {
   public static final RecipeType<ChamberLevelEntry> TYPE = RecipeType.create("ae2", "chamber_levels", ChamberLevelEntry.class);
   private static final int WIDTH = 162;
   private static final int COLUMNS = 9;
   private static final int MATERIALS_Y = 22;
   private static final int MATERIAL_ROWS = 2;
   private static final int UNLOCKS_LABEL_Y = 61;
   private static final int UNLOCKS_Y = 72;
   private static final int UNLOCK_ROWS = 4;
   private final IDrawable icon;

   public ChamberLevelCategory(IGuiHelper guiHelper) {
      this.icon = guiHelper.createDrawableItemLike((ItemLike)ModRegistry.RITUAL_CHAMBER_ITEMS.get(ChamberTier.MARID).get());
   }

   public RecipeType<ChamberLevelEntry> getRecipeType() {
      return TYPE;
   }

   public Component getTitle() {
      return Component.translatable("jei.ae2.chamber_levels");
   }

   public IDrawable getIcon() {
      return this.icon;
   }

   public int getWidth() {
      return 162;
   }

   public int getHeight() {
      return 144;
   }

   public void setRecipe(IRecipeLayoutBuilder builder, ChamberLevelEntry entry, IFocusGroup focuses) {
      List<ChamberMaterials.Material> materials = entry.materials();

      for (int i = 0; i < Math.min(materials.size(), 18); i++) {
         ChamberMaterials.Material material = materials.get(i);
         ((IRecipeSlotBuilder)builder.addSlot(RecipeIngredientRole.INPUT, i % 9 * 18 + 1, 22 + i / 9 * 18 + 1)
               .setStandardSlotBackground()
               .addItemStack(material.icon().copyWithCount(Math.min(material.required(), 99))))
            .addRichTooltipCallback(
               (view, tooltip) -> tooltip.add(
                  Component.translatable(
                        material.chalk() ? "jei.ae2.chamber_levels.glyphs" : "jei.ae2.chamber_levels.items", new Object[]{material.required()}
                     )
                     .withStyle(ChatFormatting.GRAY)
               )
            );
      }

      List<ChamberUnlocks.Unlock> unlocks = entry.unlocks();

      for (int i = 0; i < Math.min(unlocks.size(), 36); i++) {
         ChamberUnlocks.Unlock unlock = unlocks.get(i);
         ((IRecipeSlotBuilder)builder.addSlot(RecipeIngredientRole.OUTPUT, i % 9 * 18 + 1, 72 + i / 9 * 18 + 1)
               .setStandardSlotBackground()
               .addItemStack(unlock.icon()))
            .addRichTooltipCallback(
               (view, tooltip) -> tooltip.add(
                  Component.translatable(unlock.summoner() ? "jei.ae2.chamber_levels.at_summoner" : "jei.ae2.chamber_levels.at_chamber")
                     .withStyle(unlock.summoner() ? ChatFormatting.AQUA : ChatFormatting.GRAY)
               )
            );
      }
   }

   public void draw(ChamberLevelEntry entry, IRecipeSlotsView slots, GuiGraphics graphics, double mouseX, double mouseY) {
      Font font = Minecraft.getInstance().font;
      Component title = Component.translatable("jei.ae2.chamber_levels.title", new Object[]{entry.line(), entry.index(), entry.total(), entry.levelName()});
      graphics.drawString(font, font.plainSubstrByWidth(title.getString(), 162), 0, 0, 7024544, false);
      graphics.drawString(
         font, Component.translatable("jei.ae2.chamber_levels.min_tier", new Object[]{entry.minTier().displayName()}), 0, 10, 5263440, false
      );
      int more = entry.unlocks().size() - 36;
      Component label = more > 0
         ? Component.translatable("jei.ae2.chamber_levels.unlocks_more", new Object[]{entry.unlocks().size(), more})
         : Component.translatable("jei.ae2.chamber_levels.unlocks", new Object[]{entry.unlocks().size()});
      graphics.drawString(font, label, 0, 61, 5263440, false);
   }
}
