package appeng.integration.modules.occultism;

import appeng.core.localization.LocalizationEnum;

public enum OccultismText implements LocalizationEnum {
    MobSouls("Mob Souls"),
    SoulOf("Soul of %s"),
    RangeCardHint("+%s radius"),
    AmplifierCardHint("+1 soul per mob, but each soul costs much more energy"),
    AltarArea("Area: %s×%s×%s"),
    AltarHarvested("Souls harvested: %s"),
    AltarNoRoom("The network has no room for this soul"),
    AltarOffline("No channel or power"),
    AltarFilterMode("Filter Mode"),
    AltarWhitelist("Harvests only the mobs in the filter, or all if it is empty."),
    AltarBlacklist("Harvests all mobs except those in the filter."),
    AltarShowRange("Show Range"),
    AltarShowRangeHint("Marks the area where mobs give their soul with particles."),
    AltarTagTooltip("Also filters mobs by their tags: | & ! ( ) *. Example: minecraft:undead & !minecraft:skeletons"),
    DesignatorLinked("Linked to the Soul Altar at %s, %s, %s"),
    DesignatorNotLinked("Not linked: sneak + right-click a Soul Altar"),
    DesignatorUnavailable("The Soul Altar is gone, not loaded or in another dimension"),
    DesignatorAdded("%s added to the filter"),
    DesignatorRemoved("%s removed from the filter"),
    DesignatorFull("The filter is full"),
    DesignatorSoulless("%s has no soul to harvest"),
    DesignatorTarget("Soul Altar: %s, %s, %s"),
    DesignatorHint("Right-click a mob to add it to the filter, or to remove it"),
    ;

    private final String englishText;

    OccultismText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.occultism." + name();
    }
}
