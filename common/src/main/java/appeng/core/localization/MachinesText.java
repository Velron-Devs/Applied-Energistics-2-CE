package appeng.core.localization;

public enum MachinesText implements LocalizationEnum {
    EnergyStored("Energy: %s / %s AE"),
    Offline("No channel or power"),
    FishingFilter("Catch Filter"),
    FishingFish("Only fish"),
    FishingTreasure("Only treasure"),
    FishingModded("Only items from mods"),
    FishingSkipUnstackable("Leave out unstackable items"),
    ClickToTurnOn("Click to turn on"),
    ClickToTurnOff("Click to turn off"),
    BrewingWater("Water"),
    BrewingWaterHint("Glass bottles are filled for free"),
    EnchantStart("Enchant"),
    EnchantCost("Costs %s AE"),
    EnchantProgress("Paid %s of %s AE"),
    EnchantNothing("Choose enchantments first"),
    EnchantConflict("Conflicts with another enchantment"),
    EnchantAtMaximum("Already at the highest level"),
    EnchantClick("Click: one level more. Right-click: one level less. With Shift: highest or none."),
    ProtectionThreshold("Highest item count"),
    ProtectionThresholdHint("Suffixes: k, M, G, T, P and E"),
    ProtectionProtect("Protect: %s"),
    ProtectionProtectHint("You cannot break containers that hold more items than this."),
    ProtectionCollect("Collect: %s"),
    ProtectionCollectHint(
            "While Protect is off, the contents and drops of the containers that you break go into the network."),
    ProtectionOn("On"),
    ProtectionOff("Off"),
    ProtectionActive("Active"),
    ProtectionNotOwner("Only its owner can change it"),
    ProtectionRefused("This container is protected: it holds %s items, more than %s"),
    ProtectionNoRoom("The network has no room for the contents of this container"),
    ProtectionPending("The AE Container Protection still has items that do not fit into the network");

    private final String englishText;

    MachinesText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.machines." + name();
    }
}
