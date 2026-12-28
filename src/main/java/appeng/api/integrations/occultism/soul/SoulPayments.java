package appeng.api.integrations.occultism.soul;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public final class SoulPayments {
   private SoulPayments() {
   }

   public static boolean take(IGrid grid, long amount, IActionSource source, boolean powered) {
      return take(grid, amount, source, powered, soul -> true);
   }

   public static boolean take(IGrid grid, long amount, IActionSource source, boolean powered, Predicate<SoulKey> accepts) {
      if (amount <= 0L) {
         return true;
      }

      MEStorage storage = grid.getStorageService().getInventory();
      List<Entry<AEKey>> souls = new ArrayList<>();

      for (Entry<AEKey> entry : grid.getStorageService().getCachedInventory()) {
         if (entry.getKey() instanceof SoulKey soul && accepts.test(soul) && entry.getLongValue() > 0L) {
            souls.add(entry);
         }
      }

      souls.sort(Comparator.<Entry<AEKey>>comparingLong(Entry::getLongValue).reversed());
      Map<AEKey, Long> plan = new LinkedHashMap<>();
      long planned = 0L;

      for (Entry<AEKey> entry : souls) {
         if (planned >= amount) {
            break;
         }

         long want = Math.min(amount - planned, entry.getLongValue());
         long can = extract(grid, storage, (AEKey)entry.getKey(), want, source, powered, Actionable.SIMULATE);
         if (can > 0L) {
            plan.put((AEKey)entry.getKey(), can);
            planned += can;
         }
      }

      if (planned < amount) {
         return false;
      }

      Map<AEKey, Long> taken = new LinkedHashMap<>();
      long total = 0L;

      for (java.util.Map.Entry<AEKey, Long> step : plan.entrySet()) {
         long got = extract(grid, storage, step.getKey(), step.getValue(), source, powered, Actionable.MODULATE);
         if (got > 0L) {
            taken.merge(step.getKey(), got, Long::sum);
            total += got;
         }
      }

      if (total >= amount) {
         return true;
      }

      taken.forEach((key, gotx) -> storage.insert(key, gotx, Actionable.MODULATE, source));
      return false;
   }

   private static long extract(IGrid grid, MEStorage storage, AEKey key, long amount, IActionSource source, boolean powered, Actionable mode) {
      return powered
         ? StorageHelper.poweredExtraction(grid.getEnergyService(), storage, key, amount, source, mode)
         : storage.extract(key, amount, mode, source);
   }
}
