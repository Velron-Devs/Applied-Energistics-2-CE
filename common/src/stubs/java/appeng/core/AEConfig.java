package appeng.core;

import java.util.function.DoubleSupplier;

import net.minecraft.resources.ResourceLocation;

import appeng.api.config.PowerUnit;
import appeng.api.config.TerminalStyle;
import appeng.api.networking.pathing.ChannelMode;

public final class AEConfig {
    public static AEConfig instance() {
        throw new AssertionError();
    }

    public double wireless_getDrainRate(double range) {
        throw new AssertionError();
    }

    public double wireless_getMaxRange(int boosters) {
        throw new AssertionError();
    }

    public double wireless_getPowerDrain(int boosters) {
        throw new AssertionError();
    }

    public boolean isSearchModNameInTooltips() {
        throw new AssertionError();
    }

    public boolean isUseExternalSearch() {
        throw new AssertionError();
    }

    public void setUseExternalSearch(boolean enable) {
    }

    public boolean isClearExternalSearchOnOpen() {
        throw new AssertionError();
    }

    public void setClearExternalSearchOnOpen(boolean enable) {
    }

    public boolean isRememberLastSearch() {
        throw new AssertionError();
    }

    public void setRememberLastSearch(boolean enable) {
    }

    public boolean isAutoFocusSearch() {
        throw new AssertionError();
    }

    public void setAutoFocusSearch(boolean enable) {
    }

    public boolean isSyncWithExternalSearch() {
        throw new AssertionError();
    }

    public void setSyncWithExternalSearch(boolean enable) {
    }

    public TerminalStyle getTerminalStyle() {
        throw new AssertionError();
    }

    public void setTerminalStyle(TerminalStyle setting) {
    }

    public double getGridEnergyStoragePerNode() {
        throw new AssertionError();
    }

    public double getCrystalResonanceGeneratorRate() {
        throw new AssertionError();
    }

    public PowerUnit getSelectedEnergyUnit() {
        throw new AssertionError();
    }

    public void nextEnergyUnit(boolean backwards) {
    }

    public boolean isDebugToolsEnabled() {
        throw new AssertionError();
    }

    public int getFormationPlaneEntityLimit() {
        throw new AssertionError();
    }

    public int getSoulAltarRadius() {
        throw new AssertionError();
    }

    public double getSoulAltarEnergyPerMob() {
        throw new AssertionError();
    }

    public double getSoulAltarEnergyPerHealth() {
        throw new AssertionError();
    }

    public double getSoulAltarAmplifierEnergyFactor() {
        throw new AssertionError();
    }

    public boolean isSoulAltarCleaningStuckMobs() {
        throw new AssertionError();
    }

    public int getSoulAltarStuckMobTicks() {
        throw new AssertionError();
    }

    public double getRitualChamberDurationFactor() {
        throw new AssertionError();
    }

    public double getRitualChamberEnergyPerRitual() {
        throw new AssertionError();
    }

    public int getRitualChamberParallelRituals() {
        throw new AssertionError();
    }

    public boolean isRitualChamberUsingSpiritFire() {
        throw new AssertionError();
    }

    public double getRitualChamberEnergyPerSpiritFire() {
        throw new AssertionError();
    }

    public boolean isRitualChamberFillingSoulGems() {
        throw new AssertionError();
    }

    public double getSummonerDurationFactor() {
        throw new AssertionError();
    }

    public int getSummonerSoulTicks() {
        throw new AssertionError();
    }

    public double getSummonerEnergyPerSoul() {
        throw new AssertionError();
    }

    public double getSummonerEnergyPerHealth() {
        throw new AssertionError();
    }

    public double getSummonerEnergyPerRitual() {
        throw new AssertionError();
    }

    public int getSummonerKeepRadius() {
        throw new AssertionError();
    }

    public int getInfusionAegisSouls() {
        throw new AssertionError();
    }

    public int getInfusionAegisCooldown() {
        throw new AssertionError();
    }

    public double getSpiritMachineSpeed() {
        throw new AssertionError();
    }

    public int getSpiritMachineItems() {
        throw new AssertionError();
    }

    public double getSpiritMachineEnergy() {
        throw new AssertionError();
    }

    public double getLampWardenWear() {
        throw new AssertionError();
    }

    public int getLampWardenSpares() {
        throw new AssertionError();
    }

    public int getConnectorScanRange() {
        throw new AssertionError();
    }

    public int getConnectorMaxScannedBlocks() {
        throw new AssertionError();
    }

    public boolean isConnectorOnlyThroughTrims() {
        throw new AssertionError();
    }

    public double getOritechDockPower() {
        throw new AssertionError();
    }

    public double getOritechAddonPower() {
        throw new AssertionError();
    }

    public int getOritechEnergyPerTransfer() {
        throw new AssertionError();
    }

    public boolean isOritechAutoReturn() {
        throw new AssertionError();
    }

    public double getConnectorIdlePower() {
        throw new AssertionError();
    }

    public int getConnectorSafetyRefreshTicks() {
        throw new AssertionError();
    }

    public java.util.List<String> getConnectorBlacklist() {
        throw new AssertionError();
    }

    public java.util.List<String> getLampWardenRanking() {
        throw new AssertionError();
    }

    public int getConclaveTributeInterval() {
        throw new AssertionError();
    }

    public int getConclaveMaxKings() {
        throw new AssertionError();
    }

    public int getConclaveMaxLesser() {
        throw new AssertionError();
    }

    public int getConclaveGlasyaRadius() {
        throw new AssertionError();
    }

    public int getConclaveZaganCapacity() {
        throw new AssertionError();
    }

    public int getSpawnerEnergyCost() {
        throw new AssertionError();
    }

    public double getWirelessTransceiverPowerDrain() {
        throw new AssertionError();
    }

    public double getWirelessTransceiverCrossDimensionDrain() {
        throw new AssertionError();
    }

    public boolean isWirelessTransceiverCrossDimension() {
        throw new AssertionError();
    }

    public double getInfinityCellPowerDrain() {
        throw new AssertionError();
    }

    public boolean isEnableEffects() {
        throw new AssertionError();
    }

    public boolean isUseLargeFonts() {
        throw new AssertionError();
    }

    public boolean isUseColoredCraftingStatus() {
        throw new AssertionError();
    }

    public boolean isDisableColoredCableRecipesInRecipeViewer() {
        throw new AssertionError();
    }

    public boolean isEnableFacadesInRecipeViewer() {
        throw new AssertionError();
    }

    public boolean isEnableFacadeRecipesInRecipeViewer() {
        throw new AssertionError();
    }

    public boolean isExposeNetworkInventoryToEmi() {
        throw new AssertionError();
    }

    public boolean isNotifyMissingCraftingIngredients() {
        throw new AssertionError();
    }

    public boolean isSpatialAnchorEnablesRandomTicks() {
        throw new AssertionError();
    }

    public double getSpatialPowerExponent() {
        throw new AssertionError();
    }

    public double getSpatialPowerMultiplier() {
        throw new AssertionError();
    }

    public double getChargerChargeRate() {
        throw new AssertionError();
    }

    public DoubleSupplier getWirelessTerminalBattery() {
        throw new AssertionError();
    }

    public DoubleSupplier getEntropyManipulatorBattery() {
        throw new AssertionError();
    }

    public DoubleSupplier getMatterCannonBattery() {
        throw new AssertionError();
    }

    public DoubleSupplier getPortableCellBattery() {
        throw new AssertionError();
    }

    public DoubleSupplier getColorApplicatorBattery() {
        throw new AssertionError();
    }

    public DoubleSupplier getChargedStaffBattery() {
        throw new AssertionError();
    }

    public boolean isShowDebugGuiOverlays() {
        throw new AssertionError();
    }

    public boolean isMeteoriteCertusBlocksEnabled() {
        throw new AssertionError();
    }

    public boolean isMeteoriteBuddingQuartzEnabled() {
        throw new AssertionError();
    }

    public boolean isMeteoriteCraterEnabled() {
        throw new AssertionError();
    }

    public boolean isSpawnPressesInMeteoritesEnabled() {
        throw new AssertionError();
    }

    public boolean isSpawnFlawlessOnlyEnabled() {
        throw new AssertionError();
    }

    public boolean isMatterCanonBlockDamageEnabled() {
        throw new AssertionError();
    }

    public int getTypelessCellTypeLimit() {
        throw new AssertionError();
    }

    public boolean isNotifyFullStorageCells() {
        throw new AssertionError();
    }

    public int getGrowthAcceleratorSpeed() {
        throw new AssertionError();
    }

    public boolean isBlockUpdateLogEnabled() {
        throw new AssertionError();
    }

    public ChannelMode getChannelMode() {
        throw new AssertionError();
    }

    public void setChannelModel(ChannelMode mode) {
    }

    public boolean isTooltipShowCellUpgrades() {
        throw new AssertionError();
    }

    public boolean isTooltipShowCellContent() {
        throw new AssertionError();
    }

    public int getTooltipMaxCellContentShown() {
        throw new AssertionError();
    }

    public int getManualPinRows() {
        throw new AssertionError();
    }

    public int getFavoriteRows() {
        throw new AssertionError();
    }

    public boolean isPinAutoCraftedItems() {
        throw new AssertionError();
    }

    public void setPinAutoCraftedItems(boolean enabled) {
    }

    public boolean isNotifyForFinishedCraftingJobs() {
        throw new AssertionError();
    }

    public void setNotifyForFinishedCraftingJobs(boolean enabled) {
    }

    public boolean isChatMessageForFinishedCraftingJobs() {
        throw new AssertionError();
    }

    public boolean isClearGridOnClose() {
        throw new AssertionError();
    }

    public void setClearGridOnClose(boolean enabled) {
    }

    public boolean isRestockBlankPatterns() {
        throw new AssertionError();
    }

    public void setRestockBlankPatterns(boolean enabled) {
    }

    public boolean isReturnPatternButton() {
        throw new AssertionError();
    }

    public void setReturnPatternButton(boolean enabled) {
    }

    public boolean isPatternUploadButton() {
        throw new AssertionError();
    }

    public void setPatternUploadButton(boolean enabled) {
    }

    public boolean isClassicTextures() {
        throw new AssertionError();
    }

    public void setClassicTextures(boolean enabled) {
    }

    public boolean isPatternUploadAuto() {
        throw new AssertionError();
    }

    public void setPatternUploadAuto(boolean enabled) {
    }

    public boolean isDarkMode() {
        throw new AssertionError();
    }

    public void setDarkMode(boolean enabled) {
    }

    public int getStorageWarningThreshold() {
        throw new AssertionError();
    }

    public boolean isStorageWarnings() {
        throw new AssertionError();
    }

    public void setStorageWarnings(boolean enabled) {
    }

    public boolean isStorageWarningFor(ResourceLocation keyType) {
        throw new AssertionError();
    }

    public void setStorageWarningFor(ResourceLocation keyType, boolean enabled) {
    }

    public double getVibrationChamberBaseEnergyPerFuelTick() {
        throw new AssertionError();
    }

    public int getVibrationChamberMinEnergyPerGameTick() {
        throw new AssertionError();
    }

    public int getVibrationChamberMaxEnergyPerGameTick() {
        throw new AssertionError();
    }

    public int getTerminalMargin() {
        throw new AssertionError();
    }
}
