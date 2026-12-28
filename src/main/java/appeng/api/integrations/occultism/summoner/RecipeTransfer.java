package appeng.api.integrations.occultism.summoner;

import java.util.List;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public final class RecipeTransfer {
   public static final int SHIFT_COUNT = 10;

   private RecipeTransfer() {
   }

   public static RecipeTransfer.Outcome decide(List<SummonerEntry> entries, ResourceLocation recipeId, boolean maxTransfer) {
      SummonTarget target = new SummonTarget(false, recipeId);

      for (SummonerEntry entry : entries) {
         if (entry.target().equals(target)) {
            return entry.ready()
               ? new RecipeTransfer.Outcome(RecipeTransfer.Status.OK, target, maxTransfer ? 10 : 1)
               : new RecipeTransfer.Outcome(RecipeTransfer.Status.NOT_READY, target, 0);
         }
      }

      return new RecipeTransfer.Outcome(RecipeTransfer.Status.NOT_LISTED, null, 0);
   }

   public record Outcome(RecipeTransfer.Status status, @Nullable SummonTarget target, int count) {
   }

   public enum Status {
      OK,
      NOT_LISTED,
      NOT_READY;
   }
}
