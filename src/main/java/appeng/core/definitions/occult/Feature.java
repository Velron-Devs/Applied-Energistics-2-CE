package appeng.core.definitions.occult;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public enum Feature {
   ALTAR("altar", "the Soul Altar and its cards", "soul_reliquary", "reliquary_card_range", "reliquary_card_amplifier"),
   SUMMONER("summoner", "the Summoner and the Summoning Anchor", "summoner", "summon_anchor"),
   SPIRIT_MACHINES(
      "spirit_machines", "the Spirit Mill, Furnace, Crystallizer and Trader", "spirit_mill", "spirit_furnace", "spirit_crystallizer", "spirit_trader"
   ),
   ETHEREAL_CABLE("ethereal_cable", "the Ethereal ME Cables", "ethereal_cable", "ethereal_cable_dense"),
   LAMP_WARDEN("lamp_warden", "the Lamp Warden", "lamp_warden"),
   SOUL_EMITTER("soul_emitter", "the Soul Emitter", "soul_emitter"),
   SOUL_CELLS("soul_cells", "the ME Soul Cells", "soul_storage_cell_1k", "soul_storage_cell_4k", "soul_storage_cell_16k", "soul_storage_cell_64k"),
   CONCLAVE(
      "conclave",
      "the Conclave (Throne, Stone, Pillars and Sigils)",
      "conclave_throne",
      "conclave_stone",
      "conclave_pillar",
      "sigil_paimon",
      "sigil_belial",
      "sigil_bune",
      "sigil_glasya_labolas",
      "sigil_marbas",
      "sigil_zagan"
   ),
   INFUSIONS("infusions", "the ritual infusions (Third Eye Helm, Reaping Blade, Soul Aegis...)");

   private final String key;
   private final String description;
   private final List<ResourceLocation> items;
   private static final Map<ResourceLocation, Feature> BY_ITEM = new HashMap<>();

   Feature(String key, String description, String... itemPaths) {
      this.key = key;
      this.description = description;
      this.items = Arrays.stream(itemPaths).map(path -> ResourceLocation.fromNamespaceAndPath("ae2", path)).toList();
   }

   public String key() {
      return this.key;
   }

   public String description() {
      return this.description;
   }

   public List<ResourceLocation> items() {
      return this.items;
   }

   public boolean enabled() {
      return (Boolean)Config.FEATURES.get(this.key).get();
   }

   @Nullable
   public static Feature byKey(String key) {
      return Arrays.stream(values()).filter(feature -> feature.key.equals(key)).findFirst().orElse(null);
   }

   @Nullable
   public static Feature of(Item item) {
      return BY_ITEM.get(BuiltInRegistries.ITEM.getKey(item));
   }

   public static boolean allows(Item item) {
      Feature feature = of(item);
      return feature == null || feature.enabled();
   }

   static {
      for (Feature feature : values()) {
         feature.items.forEach(id -> BY_ITEM.put(id, feature));
      }
   }
}
