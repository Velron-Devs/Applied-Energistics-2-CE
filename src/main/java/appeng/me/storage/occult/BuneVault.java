package appeng.me.storage.occult;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedData.Factory;

public final class BuneVault implements MEStorage {
   public static final Codec<UUID> ID_CODEC = UUIDUtil.CODEC;
   private final BuneVault.Vaults owner;
   private final KeyCounter contents;

   private BuneVault(BuneVault.Vaults owner, KeyCounter contents) {
      this.owner = owner;
      this.contents = contents;
   }

   public static BuneVault get(MinecraftServer server, UUID id) {
      BuneVault.Vaults vaults = (BuneVault.Vaults)server.overworld()
         .getDataStorage()
         .computeIfAbsent(new Factory<>(BuneVault.Vaults::new, BuneVault.Vaults::load), "ae2_bune_vaults");
      return new BuneVault(vaults, vaults.vaults.computeIfAbsent(id, k -> new KeyCounter()));
   }

   public long totalAmount() {
      long total = 0L;

      for (Entry<AEKey> entry : this.contents) {
         total += entry.getLongValue();
      }

      return total;
   }

   public int types() {
      return this.contents.size();
   }

   public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
      long stored = this.contents.get(what);
      long accepted = Math.min(amount, Long.MAX_VALUE - stored);
      if (accepted > 0L && mode == Actionable.MODULATE) {
         this.contents.add(what, accepted);
         this.owner.setDirty();
      }

      return accepted;
   }

   public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
      long taken = Math.min(amount, this.contents.get(what));
      if (taken > 0L && mode == Actionable.MODULATE) {
         this.contents.remove(what, taken);
         if (this.contents.get(what) <= 0L) {
            this.contents.removeZeros();
         }

         this.owner.setDirty();
      }

      return taken;
   }

   public void getAvailableStacks(KeyCounter out) {
      out.addAll(this.contents);
   }

   public Component getDescription() {
      return Component.translatable("conclave.ae2.bune_vault");
   }

   static final class Vaults extends SavedData {
      private final Map<UUID, KeyCounter> vaults = new HashMap<>();

      static BuneVault.Vaults load(CompoundTag tag, Provider registries) {
         BuneVault.Vaults vaults = new BuneVault.Vaults();

         for (Tag entry : tag.getList("vaults", 10)) {
            CompoundTag vault = (CompoundTag)entry;
            KeyCounter contents = new KeyCounter();

            for (Tag stack : vault.getList("contents", 10)) {
               GenericStack generic = GenericStack.readTag(registries, (CompoundTag)stack);
               if (generic != null && generic.amount() > 0L) {
                  contents.add(generic.what(), generic.amount());
               }
            }

            vaults.vaults.put(vault.getUUID("id"), contents);
         }

         return vaults;
      }

      public CompoundTag save(CompoundTag tag, Provider registries) {
         ListTag list = new ListTag();
         this.vaults.forEach((id, contents) -> {
            CompoundTag vault = new CompoundTag();
            vault.putUUID("id", id);
            ListTag stacks = new ListTag();

            for (Entry<AEKey> entry : contents) {
               if (entry.getLongValue() > 0L) {
                  stacks.add(GenericStack.writeTag(registries, new GenericStack((AEKey)entry.getKey(), entry.getLongValue())));
               }
            }

            vault.put("contents", stacks);
            list.add(vault);
         });
         tag.put("vaults", list);
         return tag;
      }
   }
}
