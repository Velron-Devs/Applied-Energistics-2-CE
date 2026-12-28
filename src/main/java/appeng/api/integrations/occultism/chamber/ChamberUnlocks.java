package appeng.api.integrations.occultism.chamber;

import appeng.api.integrations.occultism.pattern.RitualCache;
import appeng.api.integrations.occultism.pattern.RitualPatternDetails;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

public final class ChamberUnlocks {
   private ChamberUnlocks() {
   }

   public static List<ChamberUnlocks.Unlock> forPentacle(ResourceLocation pentacle, Level level) {
      List<ChamberUnlocks.Unlock> unlocks = new ArrayList<>();

      for (RecipeHolder<RitualRecipe> holder : RitualCache.chamberRecipes(level)) {
         if (((RitualRecipe)holder.value()).getPentacleId().equals(pentacle)) {
            unlocks.add(new ChamberUnlocks.Unlock(holder, icon((RitualRecipe)holder.value(), level), false));
         }
      }

      for (RecipeHolder<RitualRecipe> holder : RitualCache.summonerRecipes(level)) {
         if (((RitualRecipe)holder.value()).getPentacleId().equals(pentacle)) {
            unlocks.add(new ChamberUnlocks.Unlock(holder, icon((RitualRecipe)holder.value(), level), true));
         }
      }

      unlocks.sort(Comparator.comparing(ChamberUnlocks.Unlock::summoner).thenComparing(u -> u.name().getString()));
      return unlocks;
   }

   private static ItemStack icon(RitualRecipe recipe, Level level) {
      ItemStack result = recipe.getResultItem(level.registryAccess());
      return RitualPatternDetails.isLootSummon(recipe, level) && !RitualPatternDetails.isPreRitual(recipe) ? new ItemStack(result.getItem()) : result.copy();
   }

   public record Unlock(RecipeHolder<RitualRecipe> recipe, ItemStack icon, boolean summoner) {
      public Component name() {
         return this.icon.getHoverName();
      }
   }
}
