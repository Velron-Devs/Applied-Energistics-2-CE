package appeng.api.integrations.occultism.summoner;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public final class RitualNames {
   private RitualNames() {
   }

   public static Component of(ResourceLocation recipeId) {
      String path = recipeId.getPath();
      if (path.startsWith("ritual/")) {
         path = path.substring("ritual/".length());
      }

      return Component.translatable("item." + recipeId.getNamespace() + ".ritual_dummy." + path.replace('/', '.'));
   }
}
