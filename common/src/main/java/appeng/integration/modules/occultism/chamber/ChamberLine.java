package appeng.integration.modules.occultism.chamber;

import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import appeng.core.AppEng;
import appeng.integration.modules.occultism.OccultismText;

/**
 * Pentacles that a Ritual Chamber learns one after the other. Those of {@link #CRAFT} are its tiers.
 */
public enum ChamberLine {
    CRAFT(OccultismText.LineCraft,
            occultism("craft_foliot", ChamberTier.EMPTY, OccultismText.SpiritFoliot),
            occultism("craft_djinni", ChamberTier.FOLIOT, OccultismText.SpiritDjinni),
            occultism("craft_afrit", ChamberTier.DJINNI, OccultismText.SpiritAfrit),
            occultism("craft_marid", ChamberTier.AFRIT, OccultismText.SpiritMarid)),
    SUMMON(OccultismText.LineSummon,
            occultism("summon_foliot", ChamberTier.FOLIOT, OccultismText.SpiritFoliot),
            occultism("summon_djinni", ChamberTier.DJINNI, OccultismText.SpiritDjinni),
            occultism("summon_unbound_afrit", ChamberTier.DJINNI, OccultismText.SpiritUnboundAfrit),
            occultism("summon_afrit", ChamberTier.AFRIT, OccultismText.SpiritAfrit),
            occultism("summon_unbound_marid", ChamberTier.AFRIT, OccultismText.SpiritUnboundMarid),
            occultism("summon_marid", ChamberTier.MARID, OccultismText.SpiritMarid)),
    POSSESS(OccultismText.LinePossess,
            occultism("possess_foliot", ChamberTier.FOLIOT, OccultismText.SpiritFoliot),
            occultism("possess_djinni", ChamberTier.DJINNI, OccultismText.SpiritDjinni),
            occultism("possess_unbound_afrit", ChamberTier.DJINNI, OccultismText.SpiritUnboundAfrit),
            occultism("possess_afrit", ChamberTier.AFRIT, OccultismText.SpiritAfrit),
            occultism("possess_marid", ChamberTier.MARID, OccultismText.SpiritMarid)),
    CONTACT(OccultismText.LineContact,
            occultism("contact_wild_spirit", ChamberTier.DJINNI, OccultismText.SpiritWild),
            occultism("contact_eldritch_spirit", ChamberTier.MARID, OccultismText.SpiritEldritch)),
    RESURRECT(OccultismText.LineResurrect,
            occultism("resurrect_spirit", ChamberTier.FOLIOT, OccultismText.SpiritResurrected)),
    ANIMA(OccultismText.LineAnima,
            new Level(AppEng.makeId("anima_djinni"), ChamberTier.DJINNI, OccultismText.AnimaCircle),
            new Level(AppEng.makeId("anima_afrit"), ChamberTier.AFRIT, OccultismText.GreaterAnimaCircle),
            new Level(AppEng.makeId("anima_marid"), ChamberTier.MARID, OccultismText.SolomonCircle));

    /**
     * @param minTier The tier that the chamber needs before it can learn this
     */
    public record Level(ResourceLocation pentacle, ChamberTier minTier, OccultismText text) {
        public Component getDisplayName() {
            return text.text();
        }
    }

    private final OccultismText text;
    private final List<Level> levels;

    ChamberLine(OccultismText text, Level... levels) {
        this.text = text;
        this.levels = List.of(levels);
    }

    private static Level occultism(String pentacle, ChamberTier minTier, OccultismText text) {
        return new Level(ResourceLocation.fromNamespaceAndPath("occultism", pentacle), minTier, text);
    }

    public Component getDisplayName() {
        return text.text();
    }

    public List<Level> getLevels() {
        return levels;
    }

    /**
     * The spirit that does the rituals of a pentacle, and sets their price.
     */
    public static ChamberTier getSpirit(ResourceLocation pentacle) {
        for (var line : values()) {
            for (var i = 0; i < line.levels.size(); i++) {
                if (line.levels.get(i).pentacle.equals(pentacle)) {
                    return line == CRAFT ? ChamberTier.values()[i + 1] : line.levels.get(i).minTier;
                }
            }
        }
        return ChamberTier.FOLIOT;
    }
}
