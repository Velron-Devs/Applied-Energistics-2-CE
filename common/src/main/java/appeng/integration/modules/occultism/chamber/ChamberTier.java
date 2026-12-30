package appeng.integration.modules.occultism.chamber;

import java.util.Locale;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;

import appeng.integration.modules.occultism.OccultismText;

/**
 * The spirit that a Ritual Chamber holds. Each is a block of its own.
 */
public enum ChamberTier implements StringRepresentable {
    EMPTY("ritual_chamber", OccultismText.SpiritNone, ""),
    FOLIOT("ritual_chamber_foliot", OccultismText.SpiritFoliot, "Aziel"),
    DJINNI("ritual_chamber_djinni", OccultismText.SpiritDjinni, "Orobas"),
    AFRIT("ritual_chamber_afrit", OccultismText.SpiritAfrit, "Hagenti"),
    MARID("ritual_chamber_marid", OccultismText.SpiritMarid, "Vepar");

    private final String blockId;
    private final OccultismText text;
    private final String spiritName;

    ChamberTier(String blockId, OccultismText text, String spiritName) {
        this.blockId = blockId;
        this.text = text;
        this.spiritName = spiritName;
    }

    @Override
    public String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public String getBlockId() {
        return blockId;
    }

    public Component getDisplayName() {
        return text.text();
    }

    /**
     * Occultism makes up a name for every spirit bound to an item. Autocrafting has to know the result beforehand, so
     * those of the chamber always have the same.
     */
    public String getSpiritName() {
        return spiritName;
    }

    /** How much more this spirit costs and does than a foliot. */
    public int getFactor() {
        return 1 << Math.max(0, ordinal() - 1);
    }

    @Nullable
    public ChamberTier next() {
        return this == MARID ? null : values()[ordinal() + 1];
    }
}
