package appeng.helpers.occult;

import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public enum ChamberTrack {
   SUMMON(
      "summon",
      level("summon_foliot", ChamberTier.FOLIOT),
      level("summon_djinni", ChamberTier.DJINNI),
      level("summon_unbound_afrit", ChamberTier.DJINNI),
      level("summon_afrit", ChamberTier.AFRIT),
      level("summon_unbound_marid", ChamberTier.AFRIT),
      level("summon_marid", ChamberTier.MARID)
   ),
   POSSESS(
      "possess",
      level("possess_foliot", ChamberTier.FOLIOT),
      level("possess_djinni", ChamberTier.DJINNI),
      level("possess_unbound_afrit", ChamberTier.DJINNI),
      level("possess_afrit", ChamberTier.AFRIT),
      level("possess_marid", ChamberTier.MARID)
   ),
   CONTACT("contact", level("contact_wild_spirit", ChamberTier.DJINNI), level("contact_eldritch_spirit", ChamberTier.MARID)),
   RESURRECT("resurrect", level("resurrect_spirit", ChamberTier.FOLIOT)),
   ANIMA("anima", animaLevel("anima_djinni", ChamberTier.DJINNI), animaLevel("anima_afrit", ChamberTier.AFRIT), animaLevel("anima_marid", ChamberTier.MARID));

   private final String id;
   private final List<ChamberTrack.Level> levels;

   ChamberTrack(String id, ChamberTrack.Level... levels) {
      this.id = id;
      this.levels = List.of(levels);
   }

   private static ChamberTrack.Level level(String pentacle, ChamberTier minTier) {
      return new ChamberTrack.Level(ResourceLocation.fromNamespaceAndPath("occultism", pentacle), minTier);
   }

   private static ChamberTrack.Level animaLevel(String pentacle, ChamberTier minTier) {
      return new ChamberTrack.Level(ResourceLocation.fromNamespaceAndPath("ae2", pentacle), minTier);
   }

   public String id() {
      return this.id;
   }

   public List<ChamberTrack.Level> levels() {
      return this.levels;
   }

   public Component displayName() {
      return Component.translatable("track.ae2." + this.id);
   }

   public static int spiritFactor(ResourceLocation pentacle) {
      return 1 << Math.max(0, spiritTier(pentacle).ordinal() - ChamberTier.FOLIOT.ordinal());
   }

   public static ChamberTier spiritTier(ResourceLocation pentacle) {
      return of(pentacle)
         .flatMap(track -> track.levels.stream().filter(l -> l.pentacle().equals(pentacle)).findFirst())
         .map(ChamberTrack.Level::minTier)
         .orElse(ChamberTier.FOLIOT);
   }

   public static Optional<ChamberTrack> of(ResourceLocation pentacle) {
      for (ChamberTrack track : values()) {
         if (track.levels.stream().anyMatch(l -> l.pentacle().equals(pentacle))) {
            return Optional.of(track);
         }
      }

      return Optional.empty();
   }

   public record Level(ResourceLocation pentacle, ChamberTier minTier) {
      public Component displayName() {
         return Component.translatableWithFallback("track_level.ae2." + this.pentacle.getPath(), this.pentacle.getPath());
      }
   }
}
