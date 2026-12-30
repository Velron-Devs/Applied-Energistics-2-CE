/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2015, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.DoubleSupplier;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.DoubleValue;
import net.neoforged.neoforge.common.ModConfigSpec.EnumValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;

import appeng.api.config.CondenserOutput;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnit;
import appeng.api.config.Settings;
import appeng.api.config.TerminalStyle;
import appeng.api.networking.pathing.ChannelMode;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.core.settings.TickRates;
import appeng.util.EnumCycler;
import appeng.util.Platform;

public final class AEConfig {

    private final ClientConfig client = new ClientConfig();
    private final CommonConfig common = new CommonConfig();

    // Default Energy Conversion Rates
    private static final double DEFAULT_FE_EXCHANGE = 0.5;

    private static AEConfig instance;

    private AEConfig(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, client.spec);
        container.registerConfig(ModConfig.Type.COMMON, common.spec);
        container.getEventBus().addListener((ModConfigEvent.Loading evt) -> {
            if (evt.getConfig().getSpec() == common.spec) {
                common.sync();
            }
        });
        container.getEventBus().addListener((ModConfigEvent.Reloading evt) -> {
            if (evt.getConfig().getSpec() == common.spec) {
                common.sync();
            }
        });
    }

    public static void register(ModContainer container) {
        if (!container.getModId().equals(AppEng.MOD_ID)) {
            throw new IllegalArgumentException();
        }
        instance = new AEConfig(container);
    }

    public static AEConfig instance() {
        return instance;
    }

    // Tunnels
    public double getP2PTunnelEnergyTax() {
        return common.p2pTunnelEnergyTax.get();
    }

    public double getP2PTunnelTransportTax() {
        return common.p2pTunnelTransportTax.get();
    }

    public double getMagnetCardRange() {
        return common.wirelessMagnetCardRange.get();
    }

    public boolean isWirelessChunkLoading() {
        return common.wirelessChunkLoading.get();
    }

    public int getWirelessChunkLoadingLimit() {
        return common.wirelessChunkLoadingMaxChunks.get();
    }

    public boolean allowsCardExport(AEKey what) {
        if (what instanceof AEItemKey) {
            return !common.cardExportBlockedItems.get().contains(what.getId().toString());
        }
        if (what instanceof AEFluidKey) {
            return !common.cardExportBlockedFluids.get().contains(what.getId().toString());
        }
        return common.cardExportEnergy.get() || !what.getType().getId().getPath().equals("energy");
    }

    public int getWirelessTransferInterval() {
        return common.wirelessTransferInterval.get();
    }

    public double wireless_getDrainRate(double range) {
        return common.wirelessTerminalDrainMultiplier.get() * range;
    }

    public double wireless_getMaxRange(int boosters) {
        return common.wirelessBaseRange.get()
                + common.wirelessBoosterRangeMultiplier.get() * Math.pow(boosters, common.wirelessBoosterExp.get());
    }

    public double wireless_getPowerDrain(int boosters) {
        return common.wirelessBaseCost.get()
                + common.wirelessCostMultiplier.get()
                        * Math.pow(boosters, 1 + boosters / common.wirelessHighWirelessCount.get());
    }

    public boolean isSearchModNameInTooltips() {
        return client.searchModNameInTooltips.get();
    }

    public void setSearchModNameInTooltips(boolean enable) {
        if (enable != client.searchModNameInTooltips.getAsBoolean()) {
            client.searchModNameInTooltips.set(enable);
            client.spec.save();
        }
    }

    public boolean isUseExternalSearch() {
        return client.useExternalSearch.get();
    }

    public void setUseExternalSearch(boolean enable) {
        if (enable != client.useExternalSearch.getAsBoolean()) {
            client.useExternalSearch.set(enable);
            client.spec.save();
        }
    }

    public boolean isClearExternalSearchOnOpen() {
        return client.clearExternalSearchOnOpen.get();
    }

    public void setClearExternalSearchOnOpen(boolean enable) {
        if (enable != client.clearExternalSearchOnOpen.getAsBoolean()) {
            client.clearExternalSearchOnOpen.set(enable);
            client.spec.save();
        }
    }

    public boolean isRememberLastSearch() {
        return client.rememberLastSearch.get();
    }

    public void setRememberLastSearch(boolean enable) {
        if (enable != client.rememberLastSearch.getAsBoolean()) {
            client.rememberLastSearch.set(enable);
            client.spec.save();
        }
    }

    public boolean isAutoFocusSearch() {
        return client.autoFocusSearch.get();
    }

    public void setAutoFocusSearch(boolean enable) {
        if (enable != client.autoFocusSearch.getAsBoolean()) {
            client.autoFocusSearch.set(enable);
            client.spec.save();
        }
    }

    public boolean isSyncWithExternalSearch() {
        return client.syncWithExternalSearch.get();
    }

    public void setSyncWithExternalSearch(boolean enable) {
        if (enable != client.syncWithExternalSearch.getAsBoolean()) {
            client.syncWithExternalSearch.set(enable);
            client.spec.save();
        }
    }

    public TerminalStyle getTerminalStyle() {
        return client.terminalStyle.get();
    }

    public void setTerminalStyle(TerminalStyle setting) {
        if (setting != client.terminalStyle.get()) {
            client.terminalStyle.set(setting);
            client.spec.save();
        }
    }

    public double getGridEnergyStoragePerNode() {
        return common.gridEnergyStoragePerNode.get();
    }

    public double getCrystalResonanceGeneratorRate() {
        return common.crystalResonanceGeneratorRate.get();
    }

    public double getSourceAcceptorEnergy() {
        return common.sourceAcceptorEnergy.get();
    }

    public PowerUnit getSelectedEnergyUnit() {
        return this.client.selectedPowerUnit.get();
    }

    public void nextEnergyUnit(boolean backwards) {
        var selected = EnumCycler.rotateEnum(getSelectedEnergyUnit(), backwards,
                Settings.POWER_UNITS.getValues());
        client.selectedPowerUnit.set(selected);
        client.spec.save();
    }

    // Getters
    public boolean isDebugToolsEnabled() {
        return common.debugTools.get();
    }

    public int getFormationPlaneEntityLimit() {
        return common.formationPlaneEntityLimit.get();
    }

    public double getRitualChamberDurationFactor() {
        return common.ritualChamberDurationFactor.get();
    }

    public double getRitualChamberEnergyPerRitual() {
        return common.ritualChamberEnergyPerRitual.get();
    }

    public int getRitualChamberParallelRituals() {
        return common.ritualChamberParallelRituals.get();
    }

    public boolean isRitualChamberUsingSpiritFire() {
        return common.ritualChamberSpiritFire.get();
    }

    public double getRitualChamberEnergyPerSpiritFire() {
        return common.ritualChamberEnergyPerSpiritFire.get();
    }

    public boolean isRitualChamberFillingSoulGems() {
        return common.ritualChamberSoulGems.get();
    }

    public double getSummonerDurationFactor() {
        return common.summonerDurationFactor.get();
    }

    public int getSummonerSoulTicks() {
        return common.summonerSoulTicks.get();
    }

    public double getSummonerEnergyPerSoul() {
        return common.summonerEnergyPerSoul.get();
    }

    public double getSummonerEnergyPerHealth() {
        return common.summonerEnergyPerHealth.get();
    }

    public double getSummonerEnergyPerRitual() {
        return common.summonerEnergyPerRitual.get();
    }

    public int getSummonerKeepRadius() {
        return common.summonerKeepRadius.get();
    }

    public int getInfusionAegisSouls() {
        return common.infusionAegisSouls.get();
    }

    public int getInfusionAegisCooldown() {
        return common.infusionAegisCooldown.get();
    }

    public double getSpiritMachineSpeed() {
        return common.spiritMachineSpeed.get();
    }

    public int getSpiritMachineItems() {
        return common.spiritMachineItems.get();
    }

    public double getSpiritMachineEnergy() {
        return common.spiritMachineEnergy.get();
    }

    public double getLampWardenWear() {
        return common.lampWardenWear.get();
    }

    public int getLampWardenSpares() {
        return common.lampWardenSpares.get();
    }

    public boolean isSchematicannonAddGathered() {
        return common.schematicannonAddGathered.get();
    }

    public boolean isSchematicannonShowNotLoadedMessage() {
        return common.schematicannonShowNotLoadedMessage.get();
    }

    public boolean isSchematicannonShowFileName() {
        return common.schematicannonShowFileName.get();
    }

    public String getSchematicannonOutputItem() {
        return common.schematicannonOutputItem.get();
    }

    /** How far from an ME connector its inventories can be. */
    public int getConnectorScanRange() {
        return common.connectorScanRange.get();
    }

    public int getConnectorMaxScannedBlocks() {
        return common.connectorMaxScannedBlocks.get();
    }

    public boolean isConnectorOnlyThroughTrims() {
        return common.connectorOnlyThroughTrims.get();
    }

    /** AE per tick of an ME Dock. */
    public double getOritechDockPower() {
        return common.oritechDockPower.get();
    }

    /** AE per tick of an ME addon or ME core for Oritech. */
    public double getOritechAddonPower() {
        return common.oritechAddonPower.get();
    }

    /** What the machine pays for each stack moved. */
    public int getOritechEnergyPerTransfer() {
        return common.oritechEnergyPerTransfer.get();
    }

    public boolean isOritechAutoReturn() {
        return common.oritechAutoReturn.get();
    }

    public double getConnectorIdlePower() {
        return common.connectorIdlePower.get();
    }

    public int getConnectorSafetyRefreshTicks() {
        return common.connectorSafetyRefreshTicks.get();
    }

    public List<String> getConnectorBlacklist() {
        return List.copyOf(common.connectorBlacklist.get());
    }

    public List<String> getLampWardenRanking() {
        return List.copyOf(common.lampWardenRanking.get());
    }

    public int getConclaveTributeInterval() {
        return common.conclaveTributeInterval.get();
    }

    public int getConclaveMaxKings() {
        return common.conclaveMaxKings.get();
    }

    public int getConclaveMaxLesser() {
        return common.conclaveMaxLesser.get();
    }

    public int getConclaveGlasyaRadius() {
        return common.conclaveGlasyaRadius.get();
    }

    public int getConclaveZaganCapacity() {
        return common.conclaveZaganCapacity.get();
    }

    public int getSpawnerEnergyCost() {
        return common.spawnerEnergyCost.get();
    }

    public int getSoulAltarRadius() {
        return common.soulAltarRadius.get();
    }

    public double getSoulAltarEnergyPerMob() {
        return common.soulAltarEnergyPerMob.get();
    }

    public double getSoulAltarEnergyPerHealth() {
        return common.soulAltarEnergyPerHealth.get();
    }

    public double getSoulAltarAmplifierEnergyFactor() {
        return common.soulAltarAmplifierEnergyFactor.get();
    }

    public boolean isSoulAltarCleaningStuckMobs() {
        return common.soulAltarCleanStuckMobs.get();
    }

    public int getSoulAltarStuckMobTicks() {
        return common.soulAltarStuckMobTicks.get();
    }

    public double getWirelessTransceiverPowerDrain() {
        return common.wirelessTransceiverPowerDrain.get();
    }

    public double getWirelessTransceiverCrossDimensionDrain() {
        return common.wirelessTransceiverCrossDimensionDrain.get();
    }

    public boolean isWirelessTransceiverCrossDimension() {
        return common.wirelessTransceiverCrossDimension.get();
    }

    public double getInfinityCellPowerDrain() {
        return common.infinityCellPowerDrain.get();
    }

    public boolean isEnableEffects() {
        return client.enableEffects.getAsBoolean();
    }

    public boolean isUseLargeFonts() {
        return client.useLargeFonts.getAsBoolean();
    }

    public boolean isUseColoredCraftingStatus() {
        return client.useColoredCraftingStatus.getAsBoolean();
    }

    public boolean isDisableColoredCableRecipesInRecipeViewer() {
        return client.disableColoredCableRecipesInRecipeViewer.getAsBoolean();
    }

    public boolean isEnableFacadesInRecipeViewer() {
        return client.enableFacadesInRecipeViewer.getAsBoolean();
    }

    public boolean isEnableFacadeRecipesInRecipeViewer() {
        return client.enableFacadeRecipesInRecipeViewer.getAsBoolean();
    }

    public boolean isExposeNetworkInventoryToEmi() {
        return client.exposeNetworkInventoryToEmi.getAsBoolean();
    }

    public boolean isNotifyMissingCraftingIngredients() {
        return common.notifyMissingCraftingIngredients.get();
    }

    public int getCraftingCalculationTimePerTick() {
        return common.craftingCalculationTimePerTick.get();
    }

    public boolean isSpatialAnchorEnablesRandomTicks() {
        return common.spatialAnchorEnableRandomTicks.get();
    }

    public double getSpatialPowerExponent() {
        return common.spatialPowerExponent.get();
    }

    public double getSpatialPowerMultiplier() {
        return common.spatialPowerMultiplier.get();
    }

    public double getChargerChargeRate() {
        return common.chargerChargeRate.get();
    }

    public DoubleSupplier getWirelessTerminalBattery() {
        return common.wirelessTerminalBattery::get;
    }

    public DoubleSupplier getEntropyManipulatorBattery() {
        return common.entropyManipulatorBattery::get;
    }

    public DoubleSupplier getMatterCannonBattery() {
        return common.matterCannonBattery::get;
    }

    public DoubleSupplier getPortableCellBattery() {
        return common.portableCellBattery::get;
    }

    public DoubleSupplier getColorApplicatorBattery() {
        return common.colorApplicatorBattery::get;
    }

    public DoubleSupplier getChargedStaffBattery() {
        return common.chargedStaffBattery::get;
    }

    public boolean isShowDebugGuiOverlays() {
        return client.debugGuiOverlays.get();
    }

    public void setShowDebugGuiOverlays(boolean enable) {
        if (enable != client.debugGuiOverlays.getAsBoolean()) {
            client.debugGuiOverlays.set(enable);
            client.spec.save();
        }
    }

    public boolean isMeteoriteCertusBlocksEnabled() {
        return common.spawnCertusBlocksInMeteorites.get();
    }

    public boolean isMeteoriteBuddingQuartzEnabled() {
        return common.spawnBuddingQuartzInMeteorites.get();
    }

    public boolean isMeteoriteCraterEnabled() {
        return common.spawnMeteoriteCraters.get();
    }

    public boolean isSpawnPressesInMeteoritesEnabled() {
        return common.spawnPressesInMeteorites.get();
    }

    public boolean isSpawnFlawlessOnlyEnabled() {
        return common.spawnFlawlessOnly.get();
    }

    public boolean isMatterCanonBlockDamageEnabled() {
        return common.matterCannonBlockDamage.get();
    }

    public int getTypelessCellTypeLimit() {
        return common.typelessCellTypeLimit.get();
    }

    public boolean isNotifyFullStorageCells() {
        return common.notifyFullStorageCells.get();
    }

    public int getStorageWarningThreshold() {
        return common.storageWarningThreshold.get();
    }

    public boolean isTinyTntBlockDamageEnabled() {
        return common.tinyTntBlockDamage.get();
    }

    public int getGrowthAcceleratorSpeed() {
        return common.growthAcceleratorSpeed.get();
    }

    public boolean isAnnihilationPlaneSkyDustGenerationEnabled() {
        return common.annihilationPlaneSkyDustGeneration.get();
    }

    public boolean isBlockUpdateLogEnabled() {
        return common.blockUpdateLog.get();
    }

    public boolean isChunkLoggerTraceEnabled() {
        return common.chunkLoggerTrace.get();
    }

    public ChannelMode getChannelMode() {
        return common.channels.get();
    }

    public void setChannelModel(ChannelMode mode) {
        if (mode != common.channels.get()) {
            common.channels.set(mode);
            common.spec.save();
        }
    }

    /**
     * @return True if an in-world preview of parts and facade placement should be shown when holding one in hand.
     */
    public boolean isPlacementPreviewEnabled() {
        return client.showPlacementPreview.get();
    }

    // Tooltip settings

    /**
     * Show upgrade inventory in tooltips of storage cells and similar devices.
     */
    public boolean isTooltipShowCellUpgrades() {
        return client.tooltipShowCellUpgrades.get();
    }

    /**
     * Show part of the content in tooltips of storage cells and similar devices.
     */
    public boolean isTooltipShowCellContent() {
        return client.tooltipShowCellContent.get();
    }

    /**
     * How much of the content to show in storage cellls and similar devices.
     */
    public int getTooltipMaxCellContentShown() {
        return client.tooltipMaxCellContentShown.get();
    }

    /**
     * @return Maximum number of rows used for manually pinned entries in terminals.
     */
    public int getManualPinRows() {
        return client.manualPinRows.get();
    }

    /**
     * @return Number of rows reserved for favorite entries in terminals.
     */
    public int getFavoriteRows() {
        return client.favoriteRows.get();
    }

    public boolean isPinAutoCraftedItems() {
        return client.pinAutoCraftedItems.get();
    }

    public void setPinAutoCraftedItems(boolean enabled) {
        if (enabled != client.pinAutoCraftedItems.getAsBoolean()) {
            client.pinAutoCraftedItems.set(enabled);
            client.spec.save();
        }
    }

    public boolean isNotifyForFinishedCraftingJobs() {
        return client.notifyForFinishedCraftingJobs.get();
    }

    public void setNotifyForFinishedCraftingJobs(boolean enabled) {
        if (enabled != client.notifyForFinishedCraftingJobs.getAsBoolean()) {
            client.notifyForFinishedCraftingJobs.set(enabled);
            client.spec.save();
        }
    }

    public boolean isChatMessageForFinishedCraftingJobs() {
        return client.chatMessageForFinishedCraftingJobs.get();
    }

    public boolean isClearGridOnClose() {
        return client.clearGridOnClose.get();
    }

    public void setClearGridOnClose(boolean enabled) {
        if (enabled != client.clearGridOnClose.getAsBoolean()) {
            client.clearGridOnClose.set(enabled);
            client.spec.save();
        }
    }

    public boolean isRestockBlankPatterns() {
        return client.restockBlankPatterns.get();
    }

    public void setRestockBlankPatterns(boolean enabled) {
        if (enabled != client.restockBlankPatterns.getAsBoolean()) {
            client.restockBlankPatterns.set(enabled);
            client.spec.save();
        }
    }

    public boolean isReturnPatternButton() {
        return client.returnPatternButton.get();
    }

    public void setReturnPatternButton(boolean enabled) {
        if (enabled != client.returnPatternButton.getAsBoolean()) {
            client.returnPatternButton.set(enabled);
            client.spec.save();
        }
    }

    public boolean isPatternUploadButton() {
        return client.patternUploadButton.get();
    }

    public void setPatternUploadButton(boolean enabled) {
        if (enabled != client.patternUploadButton.getAsBoolean()) {
            client.patternUploadButton.set(enabled);
            client.spec.save();
        }
    }

    public boolean isClassicTextures() {
        return client.classicTextures.get();
    }

    public void setClassicTextures(boolean enabled) {
        if (enabled != client.classicTextures.getAsBoolean()) {
            client.classicTextures.set(enabled);
            client.spec.save();
        }
    }

    public boolean isPatternUploadAuto() {
        return client.patternUploadAuto.get();
    }

    public void setPatternUploadAuto(boolean enabled) {
        if (enabled != client.patternUploadAuto.getAsBoolean()) {
            client.patternUploadAuto.set(enabled);
            client.spec.save();
        }
    }

    public boolean isDarkMode() {
        // Styles can be used before the config is loaded
        return client.spec.isLoaded() && client.darkMode.get();
    }

    public void setDarkMode(boolean enabled) {
        if (enabled != client.darkMode.getAsBoolean()) {
            client.darkMode.set(enabled);
            client.spec.save();
        }
    }

    public boolean isStorageWarnings() {
        return client.storageWarnings.get();
    }

    public void setStorageWarnings(boolean enabled) {
        if (enabled != client.storageWarnings.getAsBoolean()) {
            client.storageWarnings.set(enabled);
            client.spec.save();
        }
    }

    public boolean isStorageWarningFor(ResourceLocation keyType) {
        return !client.storageWarningDisabledTypes.get().contains(keyType.toString());
    }

    public void setStorageWarningFor(ResourceLocation keyType, boolean enabled) {
        if (enabled != isStorageWarningFor(keyType)) {
            var disabled = new ArrayList<String>(client.storageWarningDisabledTypes.get());
            if (enabled) {
                disabled.remove(keyType.toString());
            } else {
                disabled.add(keyType.toString());
            }
            client.storageWarningDisabledTypes.set(disabled);
            client.spec.save();
        }
    }

    public double getVibrationChamberBaseEnergyPerFuelTick() {
        return common.vibrationChamberBaseEnergyPerFuelTick.get();
    }

    public int getVibrationChamberMinEnergyPerGameTick() {
        return common.vibrationChamberMinEnergyPerTick.get();
    }

    public int getVibrationChamberMaxEnergyPerGameTick() {
        return common.vibrationChamberMaxEnergyPerTick.get();
    }

    public int getTerminalMargin() {
        return client.terminalMargin.get();
    }

    private static class ClientConfig {
        private final ModConfigSpec spec;

        // Misc
        public final BooleanValue enableEffects;
        public final BooleanValue useLargeFonts;
        public final BooleanValue useColoredCraftingStatus;
        public final BooleanValue disableColoredCableRecipesInRecipeViewer;
        public final BooleanValue enableFacadesInRecipeViewer;
        public final BooleanValue enableFacadeRecipesInRecipeViewer;
        public final BooleanValue exposeNetworkInventoryToEmi;
        public final EnumValue<PowerUnit> selectedPowerUnit;
        public final BooleanValue debugGuiOverlays;
        public final BooleanValue showPlacementPreview;
        public final BooleanValue notifyForFinishedCraftingJobs;
        public final BooleanValue chatMessageForFinishedCraftingJobs;

        // Terminal Settings
        public final EnumValue<TerminalStyle> terminalStyle;
        public final BooleanValue pinAutoCraftedItems;
        public final IntValue manualPinRows;
        public final IntValue favoriteRows;
        public final BooleanValue clearGridOnClose;
        public final BooleanValue restockBlankPatterns;
        public final BooleanValue returnPatternButton;
        public final BooleanValue patternUploadButton;
        public final BooleanValue classicTextures;
        public final BooleanValue patternUploadAuto;
        public final BooleanValue darkMode;
        public final IntValue terminalMargin;
        public final BooleanValue storageWarnings;
        public final ModConfigSpec.ConfigValue<List<? extends String>> storageWarningDisabledTypes;

        // Search Settings
        public final BooleanValue searchModNameInTooltips;
        public final BooleanValue useExternalSearch;
        public final BooleanValue clearExternalSearchOnOpen;
        public final BooleanValue syncWithExternalSearch;
        public final BooleanValue rememberLastSearch;
        public final BooleanValue autoFocusSearch;

        // Tooltip settings
        public final BooleanValue tooltipShowCellUpgrades;
        public final BooleanValue tooltipShowCellContent;
        public final IntValue tooltipMaxCellContentShown;

        public ClientConfig() {
            var builder = new ModConfigSpec.Builder();

            builder.push("recipeViewers");
            this.disableColoredCableRecipesInRecipeViewer = define(builder, "disableColoredCableRecipesInRecipeViewer",
                    true);
            this.enableFacadesInRecipeViewer = define(builder, "enableFacadesInRecipeViewer", false,
                    "Show facades in REI/JEI/EMI item list");
            this.enableFacadeRecipesInRecipeViewer = define(builder, "enableFacadeRecipesInRecipeViewer", true,
                    "Show facade recipes in REI/JEI/EMI for supported blocks");
            this.exposeNetworkInventoryToEmi = define(builder, "provideNetworkInventoryToEmi", false,
                    "Expose the full network inventory to EMI, which might cause performance problems.");
            builder.pop();

            builder.push("client");
            this.enableEffects = define(builder, "enableEffects", true);
            this.useLargeFonts = define(builder, "useTerminalUseLargeFont", false);
            this.useColoredCraftingStatus = define(builder, "useColoredCraftingStatus", true);
            this.selectedPowerUnit = defineEnum(builder, "powerUnit", PowerUnit.AE, "Unit of power shown in AE UIs");
            this.debugGuiOverlays = define(builder, "showDebugGuiOverlays", false, "Show debugging GUI overlays");
            this.showPlacementPreview = define(builder, "showPlacementPreview", true,
                    "Show a preview of part and facade placement");
            this.notifyForFinishedCraftingJobs = define(builder, "notifyForFinishedCraftingJobs", true,
                    "Show toast when long-running crafting jobs finish.");
            this.chatMessageForFinishedCraftingJobs = define(builder, "chatMessageForFinishedCraftingJobs", true,
                    "Send a chat message when a crafting job you requested finishes.");
            builder.pop();

            var terminals = builder.push("terminals");
            this.terminalStyle = defineEnum(terminals, "terminalStyle", TerminalStyle.SMALL);
            this.pinAutoCraftedItems = define(builder, "pinAutoCraftedItems", true,
                    "Pin items that the player auto-crafts to the top of the terminal");
            this.manualPinRows = define(builder, "manualPinRows", 3, 0, 9,
                    "Maximum number of rows for manually pinned entries in terminals");
            this.favoriteRows = define(builder, "favoriteRows", 1, 0, 20,
                    "Number of rows for favorite entries in terminals. Limited by the height of the terminal");
            this.clearGridOnClose = define(builder, "clearGridOnClose", false,
                    "Automatically clear the crafting/encoding grid when closing the terminal");
            this.restockBlankPatterns = define(builder, "restockBlankPatterns", true,
                    "Refill the blank pattern slot of the pattern encoding terminal with a whole stack");
            this.returnPatternButton = define(builder, "returnPatternButton", true,
                    "Show the button that turns an encoded pattern back into a blank one");
            this.patternUploadButton = define(builder, "patternUploadButton", true,
                    "Show the button that uploads the encoded pattern to a pattern provider");
            this.classicTextures = define(builder, "classicTextures", false,
                    "Use the AE2 textures from Minecraft 1.20.1");
            this.patternUploadAuto = define(builder, "patternUploadAuto", true,
                    "Upload the pattern without asking when exactly one provider matches the recipe");
            this.darkMode = define(builder, "darkMode", false,
                    "Use the dark theme for AE2 screens");
            this.terminalMargin = define(builder, "terminalMargin", 25,
                    "The vertical margin to apply when sizing terminals. Used to make room for centered item mod search bars");
            this.storageWarnings = define(builder, "storageWarnings", true,
                    "Warn when opening a terminal while the storage cells of its network are almost full");
            this.storageWarningDisabledTypes = builder
                    .comment("Resource types for which no storage warnings are shown, such as ae2:f for fluids")
                    .defineListAllowEmpty("storageWarningDisabledTypes", List.of(), () -> "ae2:f",
                            value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
            builder.pop();

            // Search Settings
            builder.push("search");
            this.searchModNameInTooltips = define(builder, "searchModNameInTooltips", false,
                    "Should the mod name be included when searching in tooltips.");
            this.useExternalSearch = define(builder, "useExternalSearch", false,
                    "Replaces AEs own search with the search of REI or JEI");
            this.clearExternalSearchOnOpen = define(builder, "clearExternalSearchOnOpen", true,
                    "When using useExternalSearch, clears the search when the terminal opens");
            this.syncWithExternalSearch = define(builder, "syncWithExternalSearch", true,
                    "When REI/JEI is installed, automatically set the AE or REI/JEI search text when either is changed while the terminal is open");
            this.rememberLastSearch = define(builder, "rememberLastSearch", true,
                    "Remembers the last search term and restores it when the terminal opens");
            this.autoFocusSearch = define(builder, "autoFocusSearch", false,
                    "Automatically focuses the search field when the terminal opens");
            builder.pop();

            builder.push("tooltips");
            this.tooltipShowCellUpgrades = define(builder, "showCellUpgrades", true,
                    "Show installed upgrades in the tooltips of storage cells, color applicators and matter cannons");
            this.tooltipShowCellContent = define(builder, "showCellContent", true,
                    "Show a preview of the content in the tooltips of storage cells, color applicators and matter cannons");
            this.tooltipMaxCellContentShown = define(builder, "maxCellContentShown", 5, 1, 32,
                    "The maximum number of content entries to show in the tooltip of storage cells, color applicators and matter cannons");
            builder.pop();

            this.spec = builder.build();
        }

    }

    private static class CommonConfig {
        private final ModConfigSpec spec;

        // Misc
        public final IntValue formationPlaneEntityLimit;
        public final DoubleValue infinityCellPowerDrain;
        public final IntValue craftingCalculationTimePerTick;
        public final BooleanValue notifyMissingCraftingIngredients;
        public final BooleanValue debugTools;
        public final BooleanValue notifyFullStorageCells;
        public final IntValue storageWarningThreshold;
        public final IntValue typelessCellTypeLimit;
        public final BooleanValue matterCannonBlockDamage;
        public final BooleanValue tinyTntBlockDamage;
        public final EnumValue<ChannelMode> channels;
        public final BooleanValue spatialAnchorEnableRandomTicks;

        public final IntValue growthAcceleratorSpeed;
        public final BooleanValue annihilationPlaneSkyDustGeneration;

        // Spatial IO/Dimension
        public final DoubleValue spatialPowerExponent;
        public final DoubleValue spatialPowerMultiplier;

        // Logging
        public final BooleanValue blockUpdateLog;
        public final BooleanValue craftingLog;
        public final BooleanValue debugLog;
        public final BooleanValue gridLog;
        public final BooleanValue chunkLoggerTrace;

        // Batteries
        public final DoubleValue chargerChargeRate;
        public final IntValue wirelessTerminalBattery;
        public final IntValue entropyManipulatorBattery;
        public final IntValue matterCannonBattery;
        public final IntValue portableCellBattery;
        public final IntValue colorApplicatorBattery;
        public final IntValue chargedStaffBattery;

        // Meteors
        public final BooleanValue spawnPressesInMeteorites;
        public final BooleanValue spawnCertusBlocksInMeteorites;
        public final BooleanValue spawnBuddingQuartzInMeteorites;
        public final BooleanValue spawnMeteoriteCraters;
        public final BooleanValue spawnFlawlessOnly;

        // Wireless
        public final DoubleValue wirelessBaseCost;
        public final DoubleValue wirelessCostMultiplier;
        public final DoubleValue wirelessTerminalDrainMultiplier;
        public final DoubleValue wirelessBaseRange;
        public final DoubleValue wirelessBoosterRangeMultiplier;
        public final DoubleValue wirelessBoosterExp;
        public final DoubleValue wirelessHighWirelessCount;
        public final DoubleValue wirelessMagnetCardRange;
        public final IntValue wirelessTransferInterval;
        public final BooleanValue cardExportEnergy;
        public final IntValue spawnerEnergyCost;

        // Soul Altar, with Occultism
        public final IntValue soulAltarRadius;
        public final DoubleValue soulAltarEnergyPerMob;
        public final DoubleValue soulAltarEnergyPerHealth;
        public final DoubleValue soulAltarAmplifierEnergyFactor;
        public final BooleanValue soulAltarCleanStuckMobs;
        public final IntValue soulAltarStuckMobTicks;
        public final DoubleValue ritualChamberDurationFactor;
        public final DoubleValue ritualChamberEnergyPerRitual;
        public final IntValue ritualChamberParallelRituals;
        public final BooleanValue ritualChamberSpiritFire;
        public final DoubleValue ritualChamberEnergyPerSpiritFire;
        public final BooleanValue ritualChamberSoulGems;
        public final DoubleValue summonerDurationFactor;
        public final IntValue summonerSoulTicks;
        public final DoubleValue summonerEnergyPerSoul;
        public final DoubleValue summonerEnergyPerHealth;
        public final DoubleValue summonerEnergyPerRitual;
        public final IntValue summonerKeepRadius;
        public final IntValue infusionAegisSouls;
        public final IntValue infusionAegisCooldown;
        public final DoubleValue spiritMachineSpeed;
        public final IntValue spiritMachineItems;
        public final DoubleValue spiritMachineEnergy;
        public final DoubleValue lampWardenWear;
        public final IntValue lampWardenSpares;
        public final ModConfigSpec.ConfigValue<List<? extends String>> lampWardenRanking;
        public final BooleanValue schematicannonAddGathered;
        public final BooleanValue schematicannonShowNotLoadedMessage;
        public final BooleanValue schematicannonShowFileName;
        public final ModConfigSpec.ConfigValue<String> schematicannonOutputItem;
        public final DoubleValue oritechDockPower;
        public final DoubleValue oritechAddonPower;
        public final IntValue oritechEnergyPerTransfer;
        public final BooleanValue oritechAutoReturn;
        public final IntValue connectorScanRange;
        public final IntValue connectorMaxScannedBlocks;
        public final BooleanValue connectorOnlyThroughTrims;
        public final DoubleValue connectorIdlePower;
        public final IntValue connectorSafetyRefreshTicks;
        public final ModConfigSpec.ConfigValue<List<? extends String>> connectorBlacklist;
        public final IntValue conclaveTributeInterval;
        public final IntValue conclaveMaxKings;
        public final IntValue conclaveMaxLesser;
        public final IntValue conclaveGlasyaRadius;
        public final IntValue conclaveZaganCapacity;
        public final DoubleValue wirelessTransceiverPowerDrain;
        public final DoubleValue wirelessTransceiverCrossDimensionDrain;
        public final BooleanValue wirelessTransceiverCrossDimension;
        public final BooleanValue wirelessChunkLoading;
        public final IntValue wirelessChunkLoadingMaxChunks;
        public final ModConfigSpec.ConfigValue<List<? extends String>> cardExportBlockedItems;
        public final ModConfigSpec.ConfigValue<List<? extends String>> cardExportBlockedFluids;

        // Power Ratios
        public final DoubleValue powerRatioForgeEnergy;
        public final DoubleValue powerRatioEnergyUnit;
        public final DoubleValue powerUsageMultiplier;
        public final DoubleValue gridEnergyStoragePerNode;
        public final DoubleValue crystalResonanceGeneratorRate;
        public final DoubleValue sourceAcceptorEnergy;
        public final DoubleValue p2pTunnelEnergyTax;
        public final DoubleValue p2pTunnelTransportTax;

        // Vibration Chamber
        public final DoubleValue vibrationChamberBaseEnergyPerFuelTick;
        public final IntValue vibrationChamberMinEnergyPerTick;
        public final IntValue vibrationChamberMaxEnergyPerTick;

        // Condenser Power Requirement
        public final IntValue condenserMatterBallsPower;
        public final IntValue condenserSingularityPower;

        public final Map<TickRates, IntValue> tickRateMin = new HashMap<>();
        public final Map<TickRates, IntValue> tickRateMax = new HashMap<>();

        public CommonConfig() {
            var builder = new ModConfigSpec.Builder();

            builder.push("general");
            debugTools = define(builder, "unsupportedDeveloperTools", Platform.isDevelopmentEnvironment());
            typelessCellTypeLimit = define(builder, "typelessCellTypeLimit", 0);
            notifyFullStorageCells = define(builder, "notifyFullStorageCells", true,
                    "Tell the owner of a drive or ME chest when one of its storage cells becomes full.");
            storageWarningThreshold = define(builder, "storageWarningThreshold", 10, 0, 100,
                    "Terminals warn when at most this percentage of the bytes or types of the network's cells is free.");
            matterCannonBlockDamage = define(builder, "matterCannonBlockDamage", true,
                    "Enables the ability of the Matter Cannon to break blocks.");
            tinyTntBlockDamage = define(builder, "tinyTntBlockDamage", true,
                    "Enables the ability of Tiny TNT to break blocks.");
            channels = defineEnum(builder, "channels", ChannelMode.DEFAULT,
                    "Changes the channel capacity that cables provide in AE2.");
            spatialAnchorEnableRandomTicks = define(builder, "spatialAnchorEnableRandomTicks", true,
                    "Whether Spatial Anchors should force random chunk ticks and entity spawning.");
            builder.pop();

            builder.push("automation");
            formationPlaneEntityLimit = define(builder, "formationPlaneEntityLimit", 128);
            infinityCellPowerDrain = define(builder, "infinityCellPowerDrain", 8.0, 0.0, 1_000_000.0,
                    "Idle power drain of each infinity cell, in AE/t.");
            builder.pop();

            builder.push("craftingCPU");
            this.craftingCalculationTimePerTick = define(builder, "craftingCalculationTimePerTick", 5);
            this.notifyMissingCraftingIngredients = define(builder, "notifyMissingCraftingIngredients", true,
                    "Tell the owner of a machine when it cannot start an autocrafting job due to missing ingredients");
            builder.pop();

            builder.push("crafting");
            growthAcceleratorSpeed = define(builder, "growthAccelerator", 10, 1, 100,
                    "Number of ticks between two crystal growth accelerator ticks");
            annihilationPlaneSkyDustGeneration = define(builder, "annihilationPlaneSkyDustGeneration", true,
                    "If enabled, an annihilation placed face up at the maximum world height will generate sky stone passively.");
            builder.pop();

            builder.push("schematicannon");
            schematicannonAddGathered = define(builder, "addGathered", false,
                    "Also add the materials the cannon already gathered to its processing pattern.");
            schematicannonShowNotLoadedMessage = define(builder, "showBlocksNotLoadedMessage", true,
                    "Add a note to the pattern when some chunks of the schematic were not loaded.");
            schematicannonShowFileName = define(builder, "showFileName", true,
                    "Name the pattern output after the schematic file.");
            schematicannonOutputItem = builder
                    .comment(
                            "Placeholder output of the pattern, e.g. minecraft:paper. Empty uses the schematic itself.")
                    .define("outputItem", "");
            builder.pop();

            builder.push("spatialio");
            this.spatialPowerMultiplier = define(builder, "spatialPowerMultiplier", 1250.0);
            this.spatialPowerExponent = define(builder, "spatialPowerExponent", 1.35);
            builder.pop();

            builder.push("logging");
            blockUpdateLog = define(builder, "blockUpdateLog", false);
            craftingLog = define(builder, "craftingLog", false);
            debugLog = define(builder, "debugLog", false);
            gridLog = define(builder, "gridLog", false);
            chunkLoggerTrace = define(builder, "chunkLoggerTrace", false,
                    "Enable stack trace logging for the chunk loading debug command");
            builder.pop();

            builder.push("battery");
            this.chargerChargeRate = define(builder, "chargerChargeRate", 1.0,
                    0.1, 10.0,
                    "The chargers charging rate factor, which is applied to the charged items charge rate. 2 means it charges everything twice as fast. 0.5 half as fast.");
            this.wirelessTerminalBattery = define(builder, "wirelessTerminal", 1600000);
            this.chargedStaffBattery = define(builder, "chargedStaff", 8000);
            this.entropyManipulatorBattery = define(builder, "entropyManipulator", 200000);
            this.portableCellBattery = define(builder, "portableCell", 20000);
            this.colorApplicatorBattery = define(builder, "colorApplicator", 20000);
            this.matterCannonBattery = define(builder, "matterCannon", 200000);
            builder.pop();

            builder.push("worldGen");
            this.spawnPressesInMeteorites = define(builder, "spawnPressesInMeteorites", true,
                    "Place the mysterious cube (source of the inscriber presses) inside meteorites");
            this.spawnCertusBlocksInMeteorites = define(builder, "spawnCertusBlocksInMeteorites", true,
                    "Place certus quartz blocks inside meteorites");
            this.spawnBuddingQuartzInMeteorites = define(builder, "spawnBuddingQuartzInMeteorites", true,
                    "Place budding certus quartz (and its buds) inside meteorites");
            this.spawnMeteoriteCraters = define(builder, "spawnMeteoriteCraters", true,
                    "Let meteorites leave a crater. When disabled they generate without one");
            this.spawnFlawlessOnly = define(builder, "spawnFlawlessOnly", false);
            builder.pop();

            builder.push("wireless");
            this.wirelessBaseCost = define(builder, "wirelessBaseCost", 8.0);
            this.wirelessCostMultiplier = define(builder, "wirelessCostMultiplier", 1.0);
            this.wirelessBaseRange = define(builder, "wirelessBaseRange", 16.0);
            this.wirelessBoosterRangeMultiplier = define(builder, "wirelessBoosterRangeMultiplier", 1.0);
            this.wirelessBoosterExp = define(builder, "wirelessBoosterExp", 1.5);
            this.wirelessHighWirelessCount = define(builder, "wirelessHighWirelessCount", 64.0);
            this.wirelessTerminalDrainMultiplier = define(builder, "wirelessTerminalDrainMultiplier", 1.0);
            this.wirelessMagnetCardRange = builder
                    .comment("Range in blocks of the magnet card")
                    .defineInRange("magnetCardRange", 16.0, 1.0, 64.0);
            this.wirelessTransferInterval = builder
                    .comment("Ticks between two runs of the import and export cards")
                    .defineInRange("cardTransferIntervalTicks", 1, 1, 1200);
            this.ritualChamberDurationFactor = define(builder, "ritualChamberDurationFactor", 1.0, 0.01, 10.0,
                    "How long the rituals of the Ritual Chamber take, compared to those of Occultism");
            this.ritualChamberEnergyPerRitual = define(builder, "ritualChamberEnergyPerRitual", 1000.0, 0.0,
                    1_000_000.0,
                    "AE used by the Ritual Chamber per ritual of a foliot. It doubles with each stronger spirit");
            this.ritualChamberParallelRituals = define(builder, "ritualChamberParallelRituals", 2, 0, 1024,
                    "How many rituals a Ritual Chamber with a foliot does at once. It doubles with each stronger spirit. 0 leaves only the limit of the co-processors");
            this.ritualChamberSpiritFire = define(builder, "ritualChamberSpiritFire", true,
                    "Whether the Ritual Chamber offers the recipes of the spirit fire");
            this.ritualChamberEnergyPerSpiritFire = define(builder, "ritualChamberEnergyPerSpiritFire", 50.0, 0.0,
                    1_000_000.0,
                    "AE used by the Ritual Chamber per recipe of the spirit fire");
            this.ritualChamberSoulGems = define(builder, "ritualChamberSoulGems", false,
                    "Whether the Ritual Chamber offers to fill Soul Gems, one recipe for each kind of soul in the network");
            this.summonerDurationFactor = define(builder, "summonerDurationFactor", 1.0, 0.01, 10.0,
                    "How long the rituals of the Summoner take, compared to those of Occultism");
            this.summonerSoulTicks = define(builder, "summonerSoulTicks", 20, 1, 1200,
                    "Ticks that the Summoner takes for a mob from its soul");
            this.summonerEnergyPerSoul = define(builder, "summonerEnergyPerSoul", 200.0, 0.0, 1_000_000.0,
                    "AE used by the Summoner per mob from its soul");
            this.summonerEnergyPerHealth = define(builder, "summonerEnergyPerHealth", 10.0, 0.0, 1_000_000.0,
                    "Extra AE used by the Summoner per point of maximum health of that mob");
            this.summonerEnergyPerRitual = define(builder, "summonerEnergyPerRitual", 1000.0, 0.0, 1_000_000.0,
                    "AE used by the Summoner per ritual of a foliot. It doubles with each stronger spirit");
            this.summonerKeepRadius = define(builder, "summonerKeepRadius", 16, 1, 64,
                    "How far from the Summoner or its anchor the mobs that it keeps are counted");
            this.infusionAegisSouls = define(builder, "infusionAegisSouls", 16, 1, 100_000,
                    "Mob souls that a Soul Aegis takes from its network to save its owner from death");
            this.infusionAegisCooldown = define(builder, "infusionAegisCooldown", 300, 0, 86_400,
                    "Seconds until a Soul Aegis can save its owner again");
            this.spiritMachineSpeed = define(builder, "spiritMachineSpeed", 15.0, 0.1, 10_000.0,
                    "How many times as fast as a spirit of Occultism the spirit machines are, without cards");
            this.spiritMachineItems = define(builder, "spiritMachineItems", 8, 1, 64,
                    "Items that the spirit machines process at once, for each one that the spirit would");
            this.spiritMachineEnergy = define(builder, "spiritMachineEnergy", 5.0, 0.0, 1_000_000.0,
                    "AE used by the spirit machines per item");
            this.lampWardenWear = define(builder, "lampWardenWear", 0.9, 0.05, 1.0,
                    "How worn a lamp is when the Lamp Warden takes it out. 1.0 is broken");
            this.lampWardenSpares = define(builder, "lampWardenSpares", 1, 0, 64,
                    "The Lamp Warden orders a lamp that it took out again if the network has fewer of that kind");
            this.lampWardenRanking = builder
                    .comment("The lamps that the Lamp Warden chooses from, the best first")
                    .defineListAllowEmpty("lampWardenRanking", List.of("occultism:miner_marid_master",
                            "occultism:miner_afrit_deeps", "occultism:miner_djinni_ores",
                            "occultism:miner_foliot_unspecialized"), () -> "occultism:miner_foliot_unspecialized",
                            o -> o instanceof String);
            this.conclaveTributeInterval = define(builder, "conclaveTributeInterval", 1200, 20, 72000,
                    "Ticks between the tributes that a demon of the Conclave takes");
            this.conclaveMaxKings = define(builder, "conclaveMaxKings", 1, 0, 16,
                    "Kings of the Conclave that can serve a network at once");
            this.conclaveMaxLesser = define(builder, "conclaveMaxLesser", 2, 0, 16,
                    "Dukes and presidents of the Conclave that can serve a network at once");
            this.conclaveGlasyaRadius = define(builder, "conclaveGlasyaRadius", 4, 0, 16,
                    "Blocks that Glasya-Labolas adds to the radius of the Soul Altars");
            this.conclaveZaganCapacity = define(builder, "conclaveZaganCapacity", 4096, 64, 1_000_000,
                    "Smelted items that Zagan can hold before the network takes them. More ore is stored as it is");
            this.oritechDockPower = define(builder, "oritechDockPower", 1.0, 0.0, 1024.0,
                    "AE per tick that each ME Dock on an Oritech machine uses");
            this.oritechAddonPower = define(builder, "oritechAddonPower", 2.0, 0.0, 1024.0,
                    "AE per tick that each ME addon and ME core of an Oritech machine uses");
            this.oritechEnergyPerTransfer = define(builder, "oritechEnergyPerTransfer", 20, 0, Integer.MAX_VALUE,
                    "Energy taken from the Oritech machine for each stack moved in or out of it. 0 makes it free");
            this.oritechAutoReturn = define(builder, "oritechAutoReturn", true,
                    "Whether newly placed ME addons and cores put the results of the Oritech machine into the network. Each one can change it in its screen");
            this.connectorScanRange = define(builder, "connectorScanRange", 16, 1, 64,
                    "How many blocks away from an ME connector, such as the one for Tom's Storage, its inventories can be");
            this.connectorMaxScannedBlocks = define(builder, "connectorMaxScannedBlocks", 8192, 64, 1_000_000,
                    "The most blocks an ME connector looks at when it searches for inventories");
            this.connectorOnlyThroughTrims = define(builder, "connectorOnlyThroughTrims", false,
                    "ME connectors only reach further through trims, and not through inventories");
            this.connectorIdlePower = define(builder, "connectorIdlePower", 1.0, 0.0, 1000.0,
                    "AE per tick that each ME connector uses");
            this.connectorSafetyRefreshTicks = define(builder, "connectorSafetyRefreshTicks", 200, 0, 72000,
                    "Ticks after which ME connectors read all inventories again, for those that do not tell about changes. 0 turns it off");
            this.connectorBlacklist = builder
                    .comment("Blocks that ME connectors never use, on top of the tag ae2:inventory_connector_skip. "
                            + "A block (minecraft:furnace), a tag of blocks (#c:barrels) or all blocks of a mod (@toms_storage)")
                    .defineListAllowEmpty("connectorBlacklist", List.of(), () -> "minecraft:furnace",
                            o -> o instanceof String);
            this.spawnerEnergyCost = define(builder, "spawnerEnergyCost", 100000, 0, Integer.MAX_VALUE,
                    "AE used by the ME Spawner per mob and work cycle");
            this.soulAltarRadius = define(builder, "soulAltarRadius", 4, 1, 32,
                    "Radius in blocks in which the Soul Altar harvests souls, without cards");
            this.soulAltarEnergyPerMob = define(builder, "soulAltarEnergyPerMob", 100.0, 0.0, 1_000_000.0,
                    "AE used by the Soul Altar per mob");
            this.soulAltarEnergyPerHealth = define(builder, "soulAltarEnergyPerHealth", 5.0, 0.0, 1_000_000.0,
                    "Extra AE used by the Soul Altar per point of maximum health of the mob");
            this.soulAltarAmplifierEnergyFactor = define(builder, "soulAltarAmplifierEnergyFactor", 3.0, 1.0, 1000.0,
                    "How many times more AE the Soul Altar uses with each Amplifier Card");
            this.soulAltarCleanStuckMobs = define(builder, "soulAltarCleanStuckMobs", true,
                    "Whether the Soul Altar removes mobs without health that never go away");
            this.soulAltarStuckMobTicks = define(builder, "soulAltarStuckMobTicks", 100, 21, 72000,
                    "Ticks after which it removes them");
            this.wirelessTransceiverPowerDrain = define(builder, "wirelessTransceiverPowerDrain", 10.0, 0.0, 100_000.0,
                    "AE/t used by each wireless transceiver");
            this.wirelessTransceiverCrossDimensionDrain = define(builder, "wirelessTransceiverCrossDimensionDrain",
                    40.0,
                    0.0, 100_000.0, "Extra AE/t used by a receiver whose sender is in another dimension");
            this.wirelessTransceiverCrossDimension = define(builder, "wirelessTransceiverCrossDimension", true,
                    "Allow wireless transceivers to link across dimensions");
            this.wirelessChunkLoading = define(builder, "wirelessChunkLoading", true,
                    "Keep the network of a wireless access point with an infinite range or dimensional card loaded");
            this.wirelessChunkLoadingMaxChunks = builder
                    .comment("Maximum number of chunks loaded for each such access point")
                    .defineInRange("wirelessChunkLoadingMaxChunks", 128, 1, 4096);
            this.cardExportEnergy = define(builder, "cardExportEnergy", true,
                    "Allow the export card to export energy, including into the terminal itself");
            this.cardExportBlockedItems = builder
                    .comment("Ids of items the export card may not export")
                    .defineListAllowEmpty("cardExportBlockedItems", List.of(), () -> "minecraft:diamond",
                            value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
            this.cardExportBlockedFluids = builder
                    .comment("Ids of fluids the export card may not export")
                    .defineListAllowEmpty("cardExportBlockedFluids", List.of(), () -> "minecraft:lava",
                            value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
            builder.pop();

            builder.push("powerRatios");
            powerRatioForgeEnergy = define(builder, "forgeEnergy", DEFAULT_FE_EXCHANGE);
            powerRatioEnergyUnit = define(builder, "energyUnit", 2.0, 0.0001, 1000000.0,
                    "How much AE energy one EU is worth. Only used to display energy values in EU.");
            powerUsageMultiplier = define(builder, "usageMultiplier", 1.0, 0.01, Double.MAX_VALUE);
            gridEnergyStoragePerNode = define(builder, "gridEnergyStoragePerNode", 25.0, 1.0, 1000000.0,
                    "How much energy can the internal grid buffer storage per node attached to the grid.");
            crystalResonanceGeneratorRate = define(builder, "crystalResonanceGeneratorRate", 20.0, 0.0, 1000000.0,
                    "How much energy a crystal resonance generator generates per tick.");
            sourceAcceptorEnergy = define(builder, "sourceAcceptorEnergy", 16.0, 0.0, 1000000.0,
                    "How much energy a source acceptor generates from each source of Ars Nouveau. 0 turns it off.");
            p2pTunnelEnergyTax = define(builder, "p2pTunnelEnergyTax", 0.025, 0.0, 1.0,
                    "The cost to transport energy through an energy P2P tunnel expressed as a factor of the transported energy.");
            p2pTunnelTransportTax = define(builder, "p2pTunnelTransportTax", 0.025, 0.0, 1.0,
                    "The cost to transport items/fluids/etc. through P2P tunnels, expressed in AE energy per equivalent I/O bus operation for the transported object type (i.e. items=per 1 item, fluids=per 125mb).");
            builder.pop();

            builder.push("condenser");
            condenserMatterBallsPower = define(builder, "matterBalls", 256);
            condenserSingularityPower = define(builder, "singularity", 256000);
            builder.pop();

            builder.comment(
                    " Min / Max Tickrates for dynamic ticking, most of these components also use sleeping, to prevent constant ticking, adjust with care, non standard rates are not supported or tested.");
            builder.push("tickRates");
            for (TickRates tickRate : TickRates.values()) {
                tickRateMin.put(tickRate, define(builder, tickRate.name() + "Min", tickRate.getDefaultMin()));
                tickRateMax.put(tickRate, define(builder, tickRate.name() + "Max", tickRate.getDefaultMax()));
            }
            builder.pop();

            builder.comment("Settings for the Vibration Chamber");
            builder.push("vibrationChamber");
            vibrationChamberBaseEnergyPerFuelTick = define(builder, "baseEnergyPerFuelTick", 5.0, 0.1, 1000.0,
                    "AE energy produced per fuel burn tick (reminder: coal = 1600, block of coal = 16000, lava bucket = 20000 burn ticks)");
            vibrationChamberMinEnergyPerTick = define(builder, "minEnergyPerGameTick", 4, 0, 1000,
                    "Minimum amount of AE/t the vibration chamber can slow down to when energy is being wasted.");
            vibrationChamberMaxEnergyPerTick = define(builder, "baseMaxEnergyPerGameTick", 40, 1, 1000,
                    "Maximum amount of AE/t the vibration chamber can speed up to when generated energy is being fully consumed.");
            builder.pop();

            spec = builder.build();
        }

        public void sync() {
            PowerUnit.FE.conversionRatio = powerRatioForgeEnergy.get();
            PowerUnit.EU.conversionRatio = powerRatioEnergyUnit.get();
            PowerMultiplier.CONFIG.multiplier = powerUsageMultiplier.get();

            CondenserOutput.MATTER_BALLS.requiredPower = condenserMatterBallsPower.get();
            CondenserOutput.SINGULARITY.requiredPower = condenserSingularityPower.get();

            for (TickRates tr : TickRates.values()) {
                tr.setMin(tickRateMin.get(tr).get());
                tr.setMax(tickRateMax.get(tr).get());
            }

            AELog.setCraftingLogEnabled(craftingLog.get());
            AELog.setDebugLogEnabled(debugLog.get());
            AELog.setGridLogEnabled(gridLog.get());
        }
    }

    private static BooleanValue define(ModConfigSpec.Builder builder, String name, boolean defaultValue,
            String comment) {
        builder.comment(comment);
        return define(builder, name, defaultValue);
    }

    private static BooleanValue define(ModConfigSpec.Builder builder, String name, boolean defaultValue) {
        return builder.define(name, defaultValue);
    }

    private static IntValue define(ModConfigSpec.Builder builder, String name, int defaultValue, String comment) {
        builder.comment(comment);
        return define(builder, name, defaultValue);
    }

    private static DoubleValue define(ModConfigSpec.Builder builder, String name, double defaultValue) {
        return define(builder, name, defaultValue, Double.MIN_VALUE, Double.MAX_VALUE);
    }

    private static DoubleValue define(ModConfigSpec.Builder builder, String name, double defaultValue, String comment) {
        builder.comment(comment);
        return define(builder, name, defaultValue);
    }

    private static DoubleValue define(ModConfigSpec.Builder builder, String name, double defaultValue, double min,
            double max, String comment) {
        builder.comment(comment);
        return define(builder, name, defaultValue, min, max);
    }

    private static DoubleValue define(ModConfigSpec.Builder builder, String name, double defaultValue, double min,
            double max) {
        return builder.defineInRange(name, defaultValue, min, max);
    }

    private static IntValue define(ModConfigSpec.Builder builder, String name, int defaultValue, int min, int max,
            String comment) {
        builder.comment(comment);
        return define(builder, name, defaultValue, min, max);
    }

    private static IntValue define(ModConfigSpec.Builder builder, String name, int defaultValue, int min, int max) {
        return builder.defineInRange(name, defaultValue, min, max);
    }

    private static IntValue define(ModConfigSpec.Builder builder, String name, int defaultValue) {
        return define(builder, name, defaultValue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static <T extends Enum<T>> EnumValue<T> defineEnum(ModConfigSpec.Builder builder, String name,
            T defaultValue) {
        return builder.defineEnum(name, defaultValue);
    }

    private static <T extends Enum<T>> EnumValue<T> defineEnum(ModConfigSpec.Builder builder, String name,
            T defaultValue, String comment) {
        builder.comment(comment);
        return defineEnum(builder, name, defaultValue);
    }

}
