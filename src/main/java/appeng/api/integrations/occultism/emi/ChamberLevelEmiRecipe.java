package appeng.api.integrations.occultism.emi;

import appeng.api.integrations.occultism.chamber.ChamberMaterials;
import appeng.api.integrations.occultism.chamber.ChamberUnlocks;
import appeng.api.integrations.occultism.jei.ChamberLevelEntry;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;

public class ChamberLevelEmiRecipe implements EmiRecipe {
   private static final int WIDTH = 162;
   private static final int COLUMNS = 9;
   private static final int MATERIALS_Y = 22;
   private static final int MATERIAL_ROWS = 2;
   private static final int UNLOCKS_LABEL_Y = 61;
   private static final int UNLOCKS_Y = 72;
   private static final int UNLOCK_ROWS = 4;
   private final EmiRecipeCategory category;
   private final ResourceLocation id;
   private final ChamberLevelEntry entry;
   private final List<EmiIngredient> inputs;
   private final List<EmiStack> outputs;

   public ChamberLevelEmiRecipe(EmiRecipeCategory category, ResourceLocation id, ChamberLevelEntry entry) {
      this.category = category;
      this.id = id;
      this.entry = entry;
      this.inputs = entry.materials()
         .stream()
         .limit(18L)
         .<EmiIngredient>map(material -> EmiStack.of(material.icon().copyWithCount(Math.min(material.required(), 99))))
         .toList();
      this.outputs = entry.unlocks().stream().limit(36L).map(unlock -> EmiStack.of(unlock.icon())).toList();
   }

   public EmiRecipeCategory getCategory() {
      return this.category;
   }

   public ResourceLocation getId() {
      return this.id;
   }

   public List<EmiIngredient> getInputs() {
      return this.inputs;
   }

   public List<EmiStack> getOutputs() {
      return this.outputs;
   }

   public int getDisplayWidth() {
      return 162;
   }

   public int getDisplayHeight() {
      return 144;
   }

   public boolean supportsRecipeTree() {
      return false;
   }

   public void addWidgets(WidgetHolder widgets) {
      Font font = Minecraft.getInstance().font;
      Component title = Component.translatable(
         "jei.ae2.chamber_levels.title", new Object[]{this.entry.line(), this.entry.index(), this.entry.total(), this.entry.levelName()}
      );
      widgets.addText(FormattedCharSequence.forward(font.plainSubstrByWidth(title.getString(), 162), title.getStyle()), 0, 0, 7024544, false);
      widgets.addText(Component.translatable("jei.ae2.chamber_levels.min_tier", new Object[]{this.entry.minTier().displayName()}), 0, 10, 5263440, false);
      int more = this.entry.unlocks().size() - 36;
      widgets.addText(
         more > 0
            ? Component.translatable("jei.ae2.chamber_levels.unlocks_more", new Object[]{this.entry.unlocks().size(), more})
            : Component.translatable("jei.ae2.chamber_levels.unlocks", new Object[]{this.entry.unlocks().size()}),
         0,
         61,
         5263440,
         false
      );
      List<ChamberMaterials.Material> materials = this.entry.materials();

      for (int i = 0; i < Math.min(materials.size(), 18); i++) {
         ChamberMaterials.Material material = materials.get(i);
         widgets.addSlot(this.inputs.get(i), i % 9 * 18, 22 + i / 9 * 18)
            .appendTooltip(
               Component.translatable(
                     material.chalk() ? "jei.ae2.chamber_levels.glyphs" : "jei.ae2.chamber_levels.items", new Object[]{material.required()}
                  )
                  .withStyle(ChatFormatting.GRAY)
            );
      }

      List<ChamberUnlocks.Unlock> unlocks = this.entry.unlocks();

      for (int i = 0; i < Math.min(unlocks.size(), 36); i++) {
         ChamberUnlocks.Unlock unlock = unlocks.get(i);
         widgets.addSlot((EmiIngredient)this.outputs.get(i), i % 9 * 18, 72 + i / 9 * 18)
            .appendTooltip(
               Component.translatable(unlock.summoner() ? "jei.ae2.chamber_levels.at_summoner" : "jei.ae2.chamber_levels.at_chamber")
                  .withStyle(unlock.summoner() ? ChatFormatting.AQUA : ChatFormatting.GRAY)
            );
      }
   }
}
