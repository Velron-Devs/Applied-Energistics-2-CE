package appeng.api.integrations.mekanism;

import appeng.core.localization.LocalizationEnum;

/**
 * Texts of the chemical support. This class must not reference any class of Mekanism.
 */
public enum ChemicalText implements LocalizationEnum {
    Chemicals("Chemicals"),
    QioFrequency("QIO Frequency (%s)"),
    PatternFacesTab("Mekanistic Pattern"),
    PatternFacesTabHint(
            "Processing pattern with a chosen insertion face for each input (Mekanistic Pattern Provider)."),
    InsertionFace("Insertion face: %s"),
    InsertionFaceHint("Click: next face. Right click: previous face."),
    FaceAny("Any (provider face)"),
    FaceDown("Bottom"),
    FaceUp("Top"),
    FaceNorth("North"),
    FaceSouth("South"),
    FaceWest("West"),
    FaceEast("East");

    private final String englishText;

    ChemicalText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.chemical." + name();
    }
}
