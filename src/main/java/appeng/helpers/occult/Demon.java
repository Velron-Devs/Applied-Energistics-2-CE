package appeng.helpers.occult;

import appeng.core.definitions.occult.ModRegistry;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public enum Demon implements StringRepresentable {
   GLASYA_LABOLAS(
      "glasya_labolas",
      Demon.Rank.PRESIDENT,
      ChatFormatting.DARK_RED,
      8,
      souls(EntityType.PILLAGER, 16, EntityType.VINDICATOR, 4),
      () -> items(ModRegistry.IESNIUM_ALLOY_INGOT.get(), 4, occultism("marid_essence"), 1),
      theme(EntityType.PILLAGER, EntityType.VINDICATOR, EntityType.SPIDER, EntityType.HOGLIN)
   ),
   BUNE(
      "bune",
      Demon.Rank.DUKE,
      ChatFormatting.GOLD,
      8,
      souls(EntityType.PIGLIN, 32),
      () -> items(Items.GOLD_BLOCK, 16, Items.EMERALD_BLOCK, 8, ModRegistry.IESNIUM_ALLOY_INGOT.get(), 4),
      theme(EntityType.PIGLIN, EntityType.ZOMBIFIED_PIGLIN, EntityType.ZOMBIE, EntityType.SKELETON)
   ),
   BELIAL(
      "belial",
      Demon.Rank.KING,
      ChatFormatting.RED,
      32,
      souls(EntityType.BLAZE, 32, EntityType.WITHER_SKELETON, 16),
      () -> items(Items.NETHER_STAR, 2, occultism("marid_essence"), 2, ModRegistry.IESNIUM_ALLOY_INGOT.get(), 8),
      theme(EntityType.BLAZE, EntityType.WITHER_SKELETON, EntityType.GHAST, EntityType.MAGMA_CUBE)
   ),
   PAIMON(
      "paimon",
      Demon.Rank.KING,
      ChatFormatting.AQUA,
      32,
      souls(EntityType.VILLAGER, 32, EntityType.EVOKER, 4),
      () -> items(Items.NETHER_STAR, 2, occultism("marid_essence"), 2, ModRegistry.ANIMA_PROCESSOR.get(), 8),
      theme(EntityType.VILLAGER, EntityType.WITCH, EntityType.ENDERMAN, EntityType.EVOKER)
   ),
   MARBAS(
      "marbas",
      Demon.Rank.PRESIDENT,
      ChatFormatting.YELLOW,
      8,
      souls(EntityType.IRON_GOLEM, 8, EntityType.ZOMBIE, 16),
      () -> items(ModRegistry.IESNIUM_ALLOY_INGOT.get(), 4, ae2("engineering_processor"), 8, occultism("marid_essence"), 1),
      theme(EntityType.IRON_GOLEM, EntityType.ZOMBIE, EntityType.HUSK, EntityType.CAVE_SPIDER)
   ),
   ZAGAN(
      "zagan",
      Demon.Rank.KING,
      ChatFormatting.GREEN,
      32,
      souls(EntityType.COW, 32, EntityType.DROWNED, 16),
      () -> items(Items.NETHER_STAR, 2, occultism("marid_essence"), 2, Items.RAW_GOLD_BLOCK, 8, Items.RAW_IRON_BLOCK, 8),
      theme(EntityType.COW, EntityType.DROWNED, EntityType.WITCH, EntityType.ZOMBIFIED_PIGLIN)
   );

   private final String id;
   private final Demon.Rank rank;
   private final ChatFormatting color;
   private final int tribute;
   private final Map<EntityType<?>, Integer> souls;
   private final Supplier<Map<Item, Integer>> items;
   private final List<EntityType<?>> theme;

   Demon(
      String id,
      Demon.Rank rank,
      ChatFormatting color,
      int tribute,
      Map<EntityType<?>, Integer> souls,
      Supplier<Map<Item, Integer>> items,
      List<EntityType<?>> theme
   ) {
      this.id = id;
      this.rank = rank;
      this.color = color;
      this.tribute = tribute;
      this.souls = souls;
      this.items = items;
      this.theme = theme;
   }

   public String id() {
      return this.id;
   }

   public Demon.Rank rank() {
      return this.rank;
   }

   public int tribute() {
      return this.tribute;
   }

   public List<EntityType<?>> theme() {
      return this.theme;
   }

   public Map<EntityType<?>, Integer> souls() {
      return this.souls;
   }

   public Map<Item, Integer> items() {
      return this.items.get();
   }

   public Component displayName() {
      return Component.translatable("demon.ae2." + this.id).withStyle(this.color);
   }

   public Component boon() {
      return Component.translatable("demon.ae2." + this.id + ".boon");
   }

   public String getSerializedName() {
      return this.id;
   }

   private static Map<EntityType<?>, Integer> souls(Object... pairs) {
      Map<EntityType<?>, Integer> map = new LinkedHashMap<>();

      for (int i = 0; i < pairs.length; i += 2) {
         map.put((EntityType<?>)pairs[i], (Integer)pairs[i + 1]);
      }

      return map;
   }

   private static Map<Item, Integer> items(Object... pairs) {
      Map<Item, Integer> map = new LinkedHashMap<>();

      for (int i = 0; i < pairs.length; i += 2) {
         map.put((Item)pairs[i], (Integer)pairs[i + 1]);
      }

      return map;
   }

   private static List<EntityType<?>> theme(EntityType<?>... types) {
      return List.of(types);
   }

   private static Item occultism(String path) {
      return (Item)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("occultism", path));
   }

   private static Item ae2(String path) {
      return (Item)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("ae2", path));
   }

   public enum Rank {
      PRESIDENT(false),
      DUKE(false),
      KING(true);

      private final boolean king;

      Rank(boolean king) {
         this.king = king;
      }

      public boolean isKing() {
         return this.king;
      }

      public Component displayName() {
         return Component.translatable("conclave.ae2.rank." + this.name().toLowerCase());
      }
   }
}
