package appeng.api.integrations.occultism.spirit;

import appeng.core.definitions.occult.Config;
import com.klikli_dev.occultism.common.item.spirit.MinerSpiritItem;
import com.klikli_dev.occultism.util.ItemNBTUtil;
import java.util.Optional;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class SpiritNames {
   private SpiritNames() {
   }

   public static Optional<String> canonicalFor(ItemStack stack) {
      if (!stack.isEmpty() && Config.SPEC.isLoaded() && (Boolean)Config.CANONICAL_SPIRIT_NAMES.get()) {
         ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
         if (!"occultism".equals(id.getNamespace())) {
            return Optional.empty();
         } else {
            String path = id.getPath();
            if (!path.startsWith("book_of_binding_bound_") && !path.startsWith("book_of_calling_") && !path.startsWith("miner_")) {
               return Optional.empty();
            } else if (path.contains("foliot")) {
               return Optional.of((String)Config.FOLIOT_NAME.get());
            } else if (path.contains("djinni")) {
               return Optional.of((String)Config.DJINNI_NAME.get());
            } else if (path.contains("afrit")) {
               return Optional.of((String)Config.AFRIT_NAME.get());
            } else {
               return path.contains("marid") ? Optional.of((String)Config.MARID_NAME.get()) : Optional.empty();
            }
         }
      } else {
         return Optional.empty();
      }
   }

   public static ItemStack canonicalize(ItemStack stack) {
      canonicalFor(stack).ifPresent(name -> ItemNBTUtil.setBoundSpiritName(stack, name));
      return stack;
   }

   public static ItemStack normalize(ItemStack stack, Level level) {
      if (stack.getItem() instanceof MinerSpiritItem) {
         stack.getItem().onCraftedBy(stack, level, null);
      }

      return canonicalize(stack);
   }
}
