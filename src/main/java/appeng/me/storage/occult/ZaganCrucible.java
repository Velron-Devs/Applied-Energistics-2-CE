package appeng.me.storage.occult;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.occult.Config;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.api.integrations.occultism.infusion.RitualInfusions;
import appeng.helpers.occult.Demon;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags.Items;

public final class ZaganCrucible implements MEStorage {
   public static final int PRIORITY = 2147483646;
   private final ConclaveThroneBlockEntity throne;
   private final ServerLevel level;
   private final Map<AEItemKey, ItemStack> results = new HashMap<>();

   public ZaganCrucible(ConclaveThroneBlockEntity throne, ServerLevel level) {
      this.throne = throne;
      this.level = level;
   }

   public static boolean transmutable(ItemStack stack) {
      return stack.is(Items.RAW_MATERIALS) || stack.is(Items.ORES);
   }

   public ItemStack result(AEItemKey key) {
      return this.results.computeIfAbsent(key, k -> {
         ItemStack stack = k.toStack();
         return transmutable(stack) ? RitualInfusions.smeltingResult(this.level, stack) : ItemStack.EMPTY;
      });
   }

   public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
      if (what instanceof AEItemKey item && amount > 0L && this.throne.pact() == Demon.ZAGAN && this.throne.pactHolds()) {
         ItemStack result = this.result(item);
         if (result.isEmpty()) {
            return 0L;
         }

         long perUnit = 2L * result.getCount();
         long room = Math.max(0L, ((Integer)Config.CONCLAVE_ZAGAN_CAPACITY.get()).intValue() - this.throne.pendingAmount()) / perUnit;
         long accepted = Math.min(amount, room);
         if (accepted > 0L && mode == Actionable.MODULATE) {
            this.throne.queueTransmuted(AEItemKey.of(result), accepted * perUnit);
         }

         return accepted;
      } else {
         return 0L;
      }
   }

   public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
      return 0L;
   }

   public void getAvailableStacks(KeyCounter out) {
   }

   public Component getDescription() {
      return Component.translatable("conclave.ae2.zagan_crucible");
   }
}
