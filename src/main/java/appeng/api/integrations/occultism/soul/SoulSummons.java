package appeng.api.integrations.occultism.soul;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

public final class SoulSummons {
   private static final String TAG = "ae2:soul_summoned";
   private static final String OWNER = "ae2:summoner";
   private static final String TAKEN = "ae2:soul_taken";

   private SoulSummons() {
   }

   public static void mark(Entity entity) {
      entity.getPersistentData().putBoolean("ae2:soul_summoned", true);
   }

   public static boolean isSoulSummoned(Entity entity) {
      return entity.getPersistentData().getBoolean("ae2:soul_summoned");
   }

   public static void markSoulTaken(Entity entity) {
      entity.getPersistentData().putBoolean("ae2:soul_taken", true);
   }

   public static boolean isSoulTaken(Entity entity) {
      return entity.getPersistentData().getBoolean("ae2:soul_taken");
   }

   public static void markSaved(CompoundTag entityData) {
      CompoundTag persistent = entityData.getCompound("NeoForgeData");
      persistent.putBoolean("ae2:soul_summoned", true);
      entityData.put("NeoForgeData", persistent);
   }

   public static void inherit(Entity parent, Entity child) {
      if (isSoulSummoned(parent)) {
         mark(child);
      }
   }

   public static void markOwner(Entity entity, BlockPos summoner) {
      entity.getPersistentData().putLong("ae2:summoner", summoner.asLong());
   }

   public static boolean isOwnedBy(Entity entity, BlockPos summoner) {
      return entity.getPersistentData().contains("ae2:summoner") && entity.getPersistentData().getLong("ae2:summoner") == summoner.asLong();
   }
}
