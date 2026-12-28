/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.core.localization;


public enum MultiplierText implements LocalizationEnum {
    StatusIdle("Idle"),
    StatusWorking("Working"),
    StatusNoPower("No power"),
    StatusOutputFull("Output is full"),
    StatusNeedSeeds("Needs %s crystals"),
    StatusRedstone("Stopped by redstone"),
    Lanes("Parallel lanes: %s"),
    PowerDraw("Power: %s AE/t"),
    Progress("Progress: %s%%"),
    Seeds("Seeds"),
    StorageMode("Storage Mode"),
    StoreInNetwork("Products go into the ME network"),
    PushToSides("Products are pushed into adjacent inventories"),
    RecipeLock("Recipe Lock"),
    RecipeLocked("Only the locked recipe is crafted"),
    RecipeUnlocked("Follows the grid"),
    AutoInput("Auto Input"),
    AutoInputOn("Pulls ingredients from adjacent inventories"),
    AutoInputOff("Off"),
    SlotLimit("Items per grid slot: %s"),
    UpgradeGroupMultiplier("Crystal Multipliers"),
    UpgradeGroupProcessing("Crystal Processing Machines"),
    MultiplicationCategory("Crystal Multiplication"),
    ProcessingCategory("Crystal Processing"),
    SeedNotConsumed("Seed is not consumed"),
    PerLane("%s crystals per lane"),
    RecipeCost("%s FE/t, %s ticks");

    private final String englishText;

    MultiplierText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.multiplier." + name();
    }
}
