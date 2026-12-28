package appeng.helpers.occult;

import appeng.api.integrations.occultism.chamber.ChamberMaterials;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public final class MaterialAllocation {
   private MaterialAllocation() {
   }

   public static List<MaterialAllocation.Line> allocate(
      List<ChamberMaterials.Material> materials, Map<ResourceLocation, Integer> embedded, IItemHandlerModifiable storage, boolean commit
   ) {
      List<ItemStack> pool = new ArrayList<>();

      for (int slot = 0; slot < storage.getSlots(); slot++) {
         pool.add(storage.getStackInSlot(slot).copy());
      }

      int[] need = new int[materials.size()];
      int[] taken = new int[materials.size()];

      for (int i = 0; i < materials.size(); i++) {
         need[i] = Math.max(0, materials.get(i).required() - embedded.getOrDefault(materials.get(i).key(), 0));
      }

      for (int pass = 0; pass < 2; pass++) {
         for (int i = 0; i < materials.size(); i++) {
            ChamberMaterials.Material material = materials.get(i);

            for (ItemStack stack : pool) {
               if (taken[i] >= need[i]) {
                  break;
               }

               if (!stack.isEmpty() && material.accepts().test(stack)) {
                  boolean exact = Objects.equals(ChamberMaterials.exactKey(stack), material.key());
                  if (pass != 0 || exact) {
                     taken[i] += material.chalk() ? takeChalkUses(stack, need[i] - taken[i]) : takeItems(stack, need[i] - taken[i]);
                  }
               }
            }
         }
      }

      if (commit) {
         for (int slot = 0; slot < storage.getSlots(); slot++) {
            storage.setStackInSlot(slot, pool.get(slot));
         }
      }

      List<MaterialAllocation.Line> lines = new ArrayList<>();

      for (int i = 0; i < materials.size(); i++) {
         ChamberMaterials.Material material = materials.get(i);
         lines.add(new MaterialAllocation.Line(material, material.required(), embedded.getOrDefault(material.key(), 0), taken[i]));
      }

      return lines;
   }

   public static boolean complete(List<MaterialAllocation.Line> lines) {
      return lines.stream().allMatch(line -> line.missing() == 0);
   }

   static int takeChalkUses(ItemStack stack, int wanted) {
      int taken = 0;

      while (!stack.isEmpty() && taken < wanted) {
         int uses = ChamberMaterials.chalkUses(stack);
         int use = Math.min(uses, wanted - taken);
         taken += use;
         if (use >= uses) {
            stack.shrink(1);
         } else {
            stack.setDamageValue(stack.getDamageValue() + use);
         }
      }

      return taken;
   }

   static int takeItems(ItemStack stack, int wanted) {
      int taken = Math.min(stack.getCount(), wanted);
      stack.shrink(taken);
      return taken;
   }

   public record Line(ChamberMaterials.Material material, int required, int embedded, int fromStorage) {
      public int have() {
         return Math.min(this.required, this.embedded + this.fromStorage);
      }

      public int missing() {
         return Math.max(0, this.required - this.embedded - this.fromStorage);
      }
   }
}
