package appeng.api.integrations.occultism.jei;

import appeng.api.integrations.occultism.chamber.ChamberMaterials;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.ChamberTrack;
import appeng.api.integrations.occultism.chamber.ChamberUnlocks;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public record ChamberLevelEntry(
   ResourceLocation pentacle,
   Component line,
   Component levelName,
   int index,
   int total,
   ChamberTier minTier,
   List<ChamberMaterials.Material> materials,
   List<ChamberUnlocks.Unlock> unlocks
) {
   public static List<ChamberLevelEntry> all(Level level) {
      List<ChamberLevelEntry> entries = new ArrayList<>();
      List<ChamberTier> tiers = List.of(ChamberTier.FOLIOT, ChamberTier.DJINNI, ChamberTier.AFRIT, ChamberTier.MARID);

      for (int i = 0; i < tiers.size(); i++) {
         ChamberTier tier = tiers.get(i);
         entries.add(
            new ChamberLevelEntry(
               tier.pentacle(),
               Component.translatable("track.ae2.craft"),
               tier.displayName(),
               i + 1,
               tiers.size(),
               tier,
               ChamberMaterials.forTier(tier, level),
               ChamberUnlocks.forPentacle(tier.pentacle(), level)
            )
         );
      }

      for (ChamberTrack track : ChamberTrack.values()) {
         for (int i = 0; i < track.levels().size(); i++) {
            ChamberTrack.Level step = track.levels().get(i);
            entries.add(
               new ChamberLevelEntry(
                  step.pentacle(),
                  track.displayName(),
                  step.displayName(),
                  i + 1,
                  track.levels().size(),
                  step.minTier(),
                  ChamberMaterials.forTrackLevel(step.pentacle(), level),
                  ChamberUnlocks.forPentacle(step.pentacle(), level)
               )
            );
         }
      }

      return entries;
   }
}
