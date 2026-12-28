package appeng.api.integrations.occultism.pattern;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class NetworkRitualInputs {
   public static final int CATALYST_BIT = 30;

   private NetworkRitualInputs() {
   }

   public static NetworkRitualInputs.Plan plan(IGrid grid, RitualRecipe recipe, Level level) {
      KeyCounter inventory = grid.getStorageService().getCachedInventory();
      KeyCounter reserved = new KeyCounter();
      List<AEKey> keys = new ArrayList<>();

      for (IInput input : RitualPatternDetails.ritualInputs(recipe, level)) {
         AEKey chosen = choose(input, inventory, reserved, level);
         if (chosen != null) {
            reserved.add(chosen, 1L);
         }

         keys.add(chosen);
      }

      boolean catalyst = !recipe.requiresItemUse() || hasCatalyst(recipe, inventory);
      return new NetworkRitualInputs.Plan(keys, catalyst);
   }

   @Nullable
   private static AEKey choose(IInput input, KeyCounter inventory, KeyCounter reserved, Level level) {
      for (GenericStack possible : input.getPossibleInputs()) {
         if (free(inventory, reserved, possible.what()) > 0L && input.isValid(possible.what(), level)) {
            return possible.what();
         }

         for (Entry<AEKey> entry : inventory.findFuzzy(possible.what(), FuzzyMode.IGNORE_ALL)) {
            if (free(inventory, reserved, (AEKey)entry.getKey()) > 0L && input.isValid((AEKey)entry.getKey(), level)) {
               return (AEKey)entry.getKey();
            }
         }
      }

      return null;
   }

   private static long free(KeyCounter inventory, KeyCounter reserved, AEKey key) {
      return inventory.get(key) - reserved.get(key);
   }

   private static boolean hasCatalyst(RitualRecipe recipe, KeyCounter inventory) {
      for (ItemStack option : recipe.getItemToUse().getItems()) {
         for (Entry<AEKey> entry : inventory.findFuzzy(AEItemKey.of(option), FuzzyMode.IGNORE_ALL)) {
            if (entry.getLongValue() > 0L && entry.getKey() instanceof AEItemKey item && recipe.getItemToUse().test(item.getReadOnlyStack())) {
               return true;
            }
         }
      }

      return false;
   }

   public static Optional<ItemStack> extract(IGrid grid, NetworkRitualInputs.Plan plan, IActionSource source, Consumer<GenericStack> recovery) {
      return extract(grid.getStorageService().getInventory(), plan, source, recovery);
   }

   public static Optional<ItemStack> extract(MEStorage storage, NetworkRitualInputs.Plan plan, IActionSource source, Consumer<GenericStack> recovery) {
      if (!plan.ready()) {
         return Optional.empty();
      }

      KeyCounter needed = new KeyCounter();
      plan.keys().forEach(key -> needed.add(key, 1L));

      for (Entry<AEKey> entry : needed) {
         if (storage.extract((AEKey)entry.getKey(), entry.getLongValue(), Actionable.SIMULATE, source) < entry.getLongValue()) {
            return Optional.empty();
         }
      }

      KeyCounter extracted = new KeyCounter();

      for (Entry<AEKey> entry : needed) {
         long amount = storage.extract((AEKey)entry.getKey(), entry.getLongValue(), Actionable.MODULATE, source);
         if (amount > 0L) {
            extracted.add((AEKey)entry.getKey(), amount);
         }

         if (amount < entry.getLongValue()) {
            for (Entry<AEKey> removed : extracted) {
               long restored = storage.insert((AEKey)removed.getKey(), removed.getLongValue(), Actionable.MODULATE, source);
               if (restored < removed.getLongValue()) {
                  recovery.accept(new GenericStack((AEKey)removed.getKey(), removed.getLongValue() - restored));
               }
            }

            return Optional.empty();
         }
      }

      return Optional.of(plan.keys().getFirst() instanceof AEItemKey activation ? activation.toStack() : ItemStack.EMPTY);
   }

   public record Plan(List<AEKey> keys, boolean catalystPresent) {
      public boolean ready() {
         return this.catalystPresent && this.keys.stream().allMatch(Objects::nonNull);
      }

      public int missingMask() {
         int mask = this.catalystPresent ? 0 : 1073741824;

         for (int i = 0; i < this.keys.size() && i < 30; i++) {
            if (this.keys.get(i) == null) {
               mask |= 1 << i;
            }
         }

         return mask;
      }
   }
}
