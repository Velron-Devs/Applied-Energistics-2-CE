package appeng.helpers.occult;

import appeng.api.ids.AEComponents;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.items.tools.MemoryCardItem;
import appeng.core.definitions.occult.ModRegistry;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public final class MemoryCardSupport {
   private static final String KIND = "kind";
   private static final String SOURCE = "source";
   private static final String UPGRADES = "upgrades";

   private MemoryCardSupport() {
   }

   public static MemoryCardMessages use(ItemStack card, MemoryCardConfigurable target, Component blockName, Player player, boolean export, Provider registries) {
      if (export) {
         CompoundTag settings = new CompoundTag();
         target.exportSettings(settings, registries);
         settings.putString("kind", target.settingsKind());
         settings.putString("source", blockName.getString());
         MemoryCardItem.clearCard(card);
         card.set(ModRegistry.EXPORTED_SETTINGS.get(), settings);
         card.set(AEComponents.EXPORTED_SETTINGS_SOURCE, blockName);
         return MemoryCardMessages.SETTINGS_SAVED;
      } else {
         CompoundTag saved = (CompoundTag)card.get(ModRegistry.EXPORTED_SETTINGS.get());
         Component source = (Component)card.get(AEComponents.EXPORTED_SETTINGS_SOURCE);
         if (saved != null && target.settingsKind().equals(saved.getString("kind")) && source != null && source.getString().equals(saved.getString("source"))) {
            target.importSettings(saved, registries, player);
            return MemoryCardMessages.SETTINGS_LOADED;
         } else {
            return MemoryCardMessages.INVALID_MACHINE;
         }
      }
   }

   public static void exportUpgrades(ItemStackHandler upgrades, CompoundTag out, Provider registries) {
      out.put("upgrades", upgrades.serializeNBT(registries));
   }

   public static void importUpgrades(ItemStackHandler upgrades, CompoundTag in, Provider registries, Player player) {
      ItemStackHandler wanted = new ItemStackHandler(upgrades.getSlots());
      wanted.deserializeNBT(registries, in.getCompound("upgrades"));

      for (int slot = 0; slot < upgrades.getSlots() && slot < wanted.getSlots(); slot++) {
         ItemStack want = wanted.getStackInSlot(slot);
         ItemStack have = upgrades.getStackInSlot(slot);
         if (!want.isEmpty() && (have.isEmpty() || ItemStack.isSameItemSameComponents(have, want))) {
            for (int missing = want.getCount() - have.getCount(); missing > 0; missing--) {
               ItemStack one = want.copyWithCount(1);
               if (!upgrades.insertItem(slot, one, true).isEmpty() || !player.isCreative() && !takeOne(player, one)) {
                  break;
               }

               upgrades.insertItem(slot, one, false);
            }
         }
      }
   }

   private static boolean takeOne(Player player, ItemStack wanted) {
      for (ItemStack stack : player.getInventory().items) {
         if (ItemStack.isSameItemSameComponents(stack, wanted)) {
            stack.shrink(1);
            return true;
         }
      }

      return false;
   }
}
