package appeng.api.integrations.occultism.guide;

import appeng.helpers.occult.ChamberTier;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import guideme.compiler.tags.RecipeTypeMappingSupplier;
import guideme.compiler.tags.RecipeTypeMappingSupplier.RecipeTypeMappings;
import guideme.document.block.LytBlock;
import guideme.document.block.LytParagraph;
import guideme.document.block.LytSlotGrid;
import guideme.document.block.recipes.LytStandardRecipeBox;
import guideme.document.block.recipes.LytStandardRecipeBox.Builder;
import guideme.document.flow.LytFlowText;
import java.util.Arrays;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

public class RitualRecipeGuide implements RecipeTypeMappingSupplier {
   private static final int COLUMNS = 5;

   public void collect(RecipeTypeMappings mappings) {
      if (!appeng.core.definitions.occult.OccultModule.isActive()) {
         return;
      }

      mappings.add(OccultismRecipes.RITUAL_TYPE.get(), RitualRecipeGuide::box);
   }

   private static LytBlock box(RecipeHolder<RitualRecipe> holder) {
      RitualRecipe recipe = (RitualRecipe)holder.value();
      NonNullList<Ingredient> ingredients = recipe.getIngredients();
      int rows = Math.max(1, (ingredients.size() + 5 - 1) / 5);
      LytSlotGrid grid = new LytSlotGrid(Math.min(5, Math.max(1, ingredients.size())), rows);

      for (int i = 0; i < ingredients.size(); i++) {
         grid.setIngredient(i % 5, i / 5, (Ingredient)ingredients.get(i));
      }

      ItemStack activation = Arrays.stream(recipe.getActivationItem().getItems()).findFirst().orElse(ItemStack.EMPTY);
      Builder builder = LytStandardRecipeBox.builder()
         .title(Component.translatable("guide.ae2.ritual.title", new Object[]{pentacle(recipe), ingredients.size()}).getString())
         .input(grid)
         .outputFromResultOf(holder);
      if (!activation.isEmpty()) {
         builder.icon(activation);
         builder.addBottom(line(Component.translatable("guide.ae2.ritual.activation", new Object[]{activation.getHoverName()})));
      }

      if (recipe.requiresSacrifice()) {
         builder.addBottom(
            line(Component.translatable("guide.ae2.ritual.sacrifice", new Object[]{Component.translatable(recipe.getEntityToSacrificeDisplayName())}))
         );
      }

      builder.addBottom(line(Component.translatable("guide.ae2.ritual.duration", new Object[]{recipe.getDuration()})));
      return builder.build(holder);
   }

   private static Component pentacle(RitualRecipe recipe) {
      for (ChamberTier tier : ChamberTier.values()) {
         if (recipe.getPentacleId().equals(tier.pentacle())) {
            return tier.displayName();
         }
      }

      return Component.literal(recipe.getPentacleId().getPath());
   }

   private static LytParagraph line(Component text) {
      LytParagraph paragraph = new LytParagraph();
      paragraph.append(LytFlowText.of(text.getString()));
      return paragraph;
   }
}
