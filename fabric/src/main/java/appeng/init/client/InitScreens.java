/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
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

package appeng.init.client;

import java.util.IdentityHashMap;
import java.util.Map;

import com.google.common.annotations.VisibleForTesting;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.implementations.CellDockScreen;
import appeng.client.gui.implementations.CellWorkbenchScreen;
import appeng.client.gui.implementations.CondenserScreen;
import appeng.client.gui.implementations.CrystalGrowthChamberScreen;
import appeng.client.gui.implementations.DriveScreen;
import appeng.client.gui.implementations.DriveTerminalScreen;
import appeng.client.gui.implementations.EnergyLevelEmitterScreen;
import appeng.client.gui.implementations.FilterTerminalScreen;
import appeng.client.gui.implementations.FormationPlaneScreen;
import appeng.client.gui.implementations.IOBusScreen;
import appeng.client.gui.implementations.IOPortScreen;
import appeng.client.gui.implementations.InscriberScreen;
import appeng.client.gui.implementations.InterfaceScreen;
import appeng.client.gui.implementations.MEChestScreen;
import appeng.client.gui.implementations.MegaInterfaceScreen;
import appeng.client.gui.implementations.MegaMolecularAssemblerScreen;
import appeng.client.gui.implementations.MolecularAssemblerScreen;
import appeng.client.gui.implementations.PatternProviderScreen;
import appeng.client.gui.implementations.PriorityScreen;
import appeng.client.gui.implementations.QNBScreen;
import appeng.client.gui.implementations.QuartzKnifeScreen;
import appeng.client.gui.implementations.ReplenisherScreen;
import appeng.client.gui.implementations.SkyChestScreen;
import appeng.client.gui.implementations.SpatialAnchorScreen;
import appeng.client.gui.implementations.SpatialIOPortScreen;
import appeng.client.gui.implementations.StorageBusScreen;
import appeng.client.gui.implementations.StorageLevelEmitterScreen;
import appeng.client.gui.implementations.VibrationChamberScreen;
import appeng.client.gui.implementations.WirelessAccessPointScreen;
import appeng.client.gui.implementations.WirelessTransceiverScreen;
import appeng.client.gui.machines.BrewingMachineScreen;
import appeng.client.gui.machines.ContainerProtectionScreen;
import appeng.client.gui.machines.EnchantingMachineScreen;
import appeng.client.gui.machines.FishingMachineScreen;
import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.crafting.CraftAmountScreen;
import appeng.client.gui.me.crafting.CraftConfirmScreen;
import appeng.client.gui.me.crafting.CraftingCPUScreen;
import appeng.client.gui.me.crafting.CraftingStatusScreen;
import appeng.client.gui.me.crafting.SetStockAmountScreen;
import appeng.client.gui.me.items.CraftingTermScreen;
import appeng.client.gui.me.items.PatternEncodingTermScreen;
import appeng.client.gui.me.networktool.NetworkStatusScreen;
import appeng.client.gui.me.networktool.NetworkToolScreen;
import appeng.client.gui.me.patternaccess.PatternAccessTermScreen;
import appeng.client.gui.me.wireless.TransferCardScreen;
import appeng.client.gui.me.wireless.WirelessCraftingTermScreen;
import appeng.client.gui.me.wireless.WirelessFilterScreen;
import appeng.client.gui.me.wireless.WirelessTrashScreen;
import appeng.client.gui.spawner.ExperienceLiquefierScreen;
import appeng.client.gui.spawner.MESpawnerScreen;
import appeng.client.gui.spawner.SpawnerControllerScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.StyleManager;
import appeng.client.gui.tiers.ProviderInterfaceScreen;
import appeng.client.gui.tiers.ProviderScreen;
import appeng.client.gui.tiers.TieredAssemblerScreen;
import appeng.core.MachinesConfig;
import appeng.menu.AEBaseMenu;
import appeng.menu.implementations.CellDockMenu;
import appeng.menu.implementations.CellWorkbenchMenu;
import appeng.menu.implementations.CondenserMenu;
import appeng.menu.implementations.CrystalGrowthChamberMenu;
import appeng.menu.implementations.DriveMenu;
import appeng.menu.implementations.DriveTerminalMenu;
import appeng.menu.implementations.EnergyLevelEmitterMenu;
import appeng.menu.implementations.FilterTerminalMenu;
import appeng.menu.implementations.FormationPlaneMenu;
import appeng.menu.implementations.IOBusMenu;
import appeng.menu.implementations.IOPortMenu;
import appeng.menu.implementations.InscriberMenu;
import appeng.menu.implementations.InterfaceMenu;
import appeng.menu.implementations.MEChestMenu;
import appeng.menu.implementations.MegaMolecularAssemblerMenu;
import appeng.menu.implementations.MolecularAssemblerMenu;
import appeng.menu.implementations.PatternAccessTermMenu;
import appeng.menu.implementations.PatternProviderMenu;
import appeng.menu.implementations.PriorityMenu;
import appeng.menu.implementations.QNBMenu;
import appeng.menu.implementations.QuartzKnifeMenu;
import appeng.menu.implementations.ReplenisherMenu;
import appeng.menu.implementations.SetStockAmountMenu;
import appeng.menu.implementations.SkyChestMenu;
import appeng.menu.implementations.SpatialAnchorMenu;
import appeng.menu.implementations.SpatialIOPortMenu;
import appeng.menu.implementations.StorageBusMenu;
import appeng.menu.implementations.StorageLevelEmitterMenu;
import appeng.menu.implementations.VibrationChamberMenu;
import appeng.menu.implementations.WirelessAccessPointMenu;
import appeng.menu.implementations.WirelessTransceiverMenu;
import appeng.menu.machines.BrewingMachineMenu;
import appeng.menu.machines.ContainerProtectionMenu;
import appeng.menu.machines.EnchantingMachineMenu;
import appeng.menu.machines.FishingMachineMenu;
import appeng.menu.me.common.MEStorageMenu;
import appeng.menu.me.crafting.CraftAmountMenu;
import appeng.menu.me.crafting.CraftConfirmMenu;
import appeng.menu.me.crafting.CraftingCPUMenu;
import appeng.menu.me.crafting.CraftingStatusMenu;
import appeng.menu.me.items.BasicCellChestMenu;
import appeng.menu.me.items.CraftingTermMenu;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.menu.me.items.WirelessCraftingTermMenu;
import appeng.menu.me.networktool.NetworkStatusMenu;
import appeng.menu.me.networktool.NetworkToolMenu;
import appeng.menu.me.wireless.TransferCardMenu;
import appeng.menu.me.wireless.WirelessDriveTermMenu;
import appeng.menu.me.wireless.WirelessFilterMenu;
import appeng.menu.me.wireless.WirelessFilterTermMenu;
import appeng.menu.me.wireless.WirelessPatternAccessTermMenu;
import appeng.menu.me.wireless.WirelessPatternEncodingTermMenu;
import appeng.menu.me.wireless.WirelessTrashMenu;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.menu.spawner.MESpawnerMenu;
import appeng.menu.spawner.SpawnerControllerMenu;
import appeng.menu.tiers.ProviderInterfaceMenu;
import appeng.menu.tiers.ProviderMenu;
import appeng.menu.tiers.TieredAssemblerMenu;

/**
 * The server sends the client a menu identifier, which the client then maps onto a screen using {@link MenuScreens}.
 * This class registers our screens.
 */
public final class InitScreens {

    @VisibleForTesting
    static final Map<MenuType<?>, String> MENU_STYLES = new IdentityHashMap<>();

    private InitScreens() {
    }

    /**
     * FABRIC: Stand-in for NeoForge's RegisterMenuScreensEvent. Pass {@code MenuScreens::register}.
     */
    @FunctionalInterface
    public interface RegisterMenuScreensEvent {
        <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void register(MenuType<? extends M> type,
                MenuScreens.ScreenConstructor<M, U> factory);
    }

    public static void init(RegisterMenuScreensEvent event) {
        // spotless:off
        register(event, QNBMenu.TYPE, QNBScreen::new, "/screens/qnb.json");
        register(event, SkyChestMenu.TYPE, SkyChestScreen::new, "/screens/sky_chest.json");
        register(event, MEChestMenu.TYPE, MEChestScreen::new, "/screens/me_chest.json");
        register(event, WirelessAccessPointMenu.TYPE, WirelessAccessPointScreen::new, "/screens/wireless_access_point.json");
        register(event, WirelessTransceiverMenu.TYPE, WirelessTransceiverScreen::new,
                "/screens/wireless_transceiver.json");
        register(event, NetworkStatusMenu.NETWORK_TOOL_TYPE, NetworkStatusScreen::new, "/screens/network_status.json");
        register(event, NetworkStatusMenu.CONTROLLER_TYPE, NetworkStatusScreen::new, "/screens/network_status.json");
        register(event, CraftingCPUMenu.TYPE, CraftingCPUScreen<CraftingCPUMenu>::new, "/screens/crafting_cpu.json");
        register(event, NetworkToolMenu.TYPE, NetworkToolScreen::new, "/screens/network_tool.json");
        register(event, QuartzKnifeMenu.TYPE, QuartzKnifeScreen::new, "/screens/quartz_knife.json");
        register(event, DriveMenu.TYPE, DriveScreen::new, "/screens/drive.json");
        register(event, VibrationChamberMenu.TYPE, VibrationChamberScreen::new, "/screens/vibration_chamber.json");
        register(event, CondenserMenu.TYPE, CondenserScreen::new, "/screens/condenser.json");
        register(event, InterfaceMenu.TYPE, InterfaceScreen<InterfaceMenu>::new, "/screens/interface.json");
        register(event, InterfaceMenu.MEGA_TYPE, MegaInterfaceScreen::new, "/screens/mega_interface.json");
        register(event, ReplenisherMenu.TYPE, ReplenisherScreen::new, "/screens/replenisher.json");
        InitScreens.<FilterTerminalMenu, FilterTerminalScreen<FilterTerminalMenu>>register(
                event, FilterTerminalMenu.TYPE, FilterTerminalScreen::new,
                "/screens/filter_terminal.json");
        InitScreens.<DriveTerminalMenu, DriveTerminalScreen<DriveTerminalMenu>>register(
                event, DriveTerminalMenu.TYPE, DriveTerminalScreen::new,
                "/screens/drive_terminal.json");
        register(event, IOBusMenu.EXPORT_TYPE, IOBusScreen::new, "/screens/export_bus.json");
        register(event, IOBusMenu.IMPORT_TYPE, IOBusScreen::new, "/screens/import_bus.json");
        register(event, IOPortMenu.TYPE, IOPortScreen::new, "/screens/io_port.json");
        register(event, StorageBusMenu.TYPE, StorageBusScreen::new, "/screens/storage_bus.json");
        register(event, SetStockAmountMenu.TYPE, SetStockAmountScreen::new, "/screens/set_stock_amount.json");
        register(event, FormationPlaneMenu.TYPE, FormationPlaneScreen::new, "/screens/formation_plane.json");
        register(event, PriorityMenu.TYPE, PriorityScreen::new, "/screens/priority.json");
        register(event, StorageLevelEmitterMenu.TYPE, StorageLevelEmitterScreen::new, "/screens/level_emitter.json");
        register(event, EnergyLevelEmitterMenu.TYPE, EnergyLevelEmitterScreen::new, "/screens/energy_level_emitter.json");
        register(event, SpatialIOPortMenu.TYPE, SpatialIOPortScreen::new, "/screens/spatial_io_port.json");
        register(event, InscriberMenu.TYPE, InscriberScreen::new, "/screens/inscriber.json");
        register(event, CrystalGrowthChamberMenu.TYPE, CrystalGrowthChamberScreen::new, "/screens/crystal_growth_chamber.json");
        InitScreens.<MESpawnerMenu, MESpawnerScreen>register(event, MESpawnerMenu.TYPE, MESpawnerScreen::new, "/screens/me_spawner.json");
        InitScreens.<SpawnerControllerMenu, SpawnerControllerScreen>register(event, SpawnerControllerMenu.TYPE, SpawnerControllerScreen::new, "/screens/spawner_controller.json");
        InitScreens.<ExperienceLiquefierMenu, ExperienceLiquefierScreen>register(event, ExperienceLiquefierMenu.TYPE, ExperienceLiquefierScreen::new, "/screens/experience_liquefier.json");
        if (MachinesConfig.enabled()) {
            register(event, EnchantingMachineMenu.TYPE, EnchantingMachineScreen::new, "/screens/ae_enchanting_table.json");
            register(event, FishingMachineMenu.TYPE, FishingMachineScreen::new, "/screens/ae_fish.json");
            register(event, BrewingMachineMenu.TYPE, BrewingMachineScreen::new, "/screens/ae_brewing.json");
            register(event, ContainerProtectionMenu.TYPE, ContainerProtectionScreen::new, "/screens/ae_container_protection.json");
        }
        register(event, CrystalGrowthChamberMenu.MEGA_TYPE, CrystalGrowthChamberScreen::new, "/screens/mega_crystal_growth_chamber.json");
        register(event, CellWorkbenchMenu.TYPE, CellWorkbenchScreen::new, "/screens/cell_workbench.json");
        register(event, CellWorkbenchMenu.PORTABLE_TYPE, CellWorkbenchScreen::new, "/screens/portable_cell_workbench.json");
        register(event, CellDockMenu.TYPE, CellDockScreen::new, "/screens/cell_dock.json");
        register(event, PatternProviderMenu.TYPE, PatternProviderScreen<PatternProviderMenu>::new, "/screens/pattern_provider.json");
        register(event, PatternProviderMenu.MEGA_TYPE, PatternProviderScreen<PatternProviderMenu>::new, "/screens/mega_pattern_provider.json");
        register(event, MolecularAssemblerMenu.TYPE, MolecularAssemblerScreen::new, "/screens/molecular_assembler.json");
        register(event, MegaMolecularAssemblerMenu.TYPE, MegaMolecularAssemblerScreen::new, "/screens/mega_molecular_assembler.json");
        register(event, TieredAssemblerMenu.TYPE, TieredAssemblerScreen::new, "/screens/tiered_molecular_assembler.json");
        register(event, ProviderMenu.TYPE, ProviderScreen::new, "/screens/tiered_pattern_provider.json");
        register(event, ProviderInterfaceMenu.TYPE, ProviderInterfaceScreen::new, "/screens/tiered_provider_interface.json");
        register(event, CraftAmountMenu.TYPE, CraftAmountScreen::new, "/screens/craft_amount.json");
        register(event, CraftConfirmMenu.TYPE, CraftConfirmScreen::new, "/screens/craft_confirm.json");
        register(event, CraftingStatusMenu.TYPE, CraftingStatusScreen::new, "/screens/crafting_status.json");
        register(event, SpatialAnchorMenu.TYPE, SpatialAnchorScreen::new, "/screens/spatial_anchor.json");

        // Terminals
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event,
                MEStorageMenu.TYPE,
                MEStorageScreen::new,
                "/screens/terminals/terminal.json");
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event,
                BasicCellChestMenu.TYPE,
                MEStorageScreen::new,
                "/screens/terminals/terminal.json");
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event,
                MEStorageMenu.PORTABLE_ITEM_CELL_TYPE,
                MEStorageScreen::new,
                "/screens/terminals/portable_item_cell.json");
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event,
                MEStorageMenu.PORTABLE_FLUID_CELL_TYPE,
                MEStorageScreen::new,
                "/screens/terminals/portable_fluid_cell.json");
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event,
                MEStorageMenu.WIRELESS_TYPE,
                MEStorageScreen::new,
                "/screens/terminals/wireless_terminal.json");
        InitScreens.<CraftingTermMenu, CraftingTermScreen<CraftingTermMenu>>register(event,
                CraftingTermMenu.TYPE,
                CraftingTermScreen::new,
                "/screens/terminals/crafting_terminal.json");
        InitScreens.<WirelessCraftingTermMenu, WirelessCraftingTermScreen>register(event,
                WirelessCraftingTermMenu.TYPE,
                WirelessCraftingTermScreen::new,
                "/screens/wireless/crafting_terminal.json");
        InitScreens.<WirelessPatternEncodingTermMenu, PatternEncodingTermScreen<WirelessPatternEncodingTermMenu>>register(
                event, WirelessPatternEncodingTermMenu.TYPE, PatternEncodingTermScreen::new,
                "/screens/terminals/pattern_encoding_terminal.json");
        InitScreens.<WirelessPatternAccessTermMenu, PatternAccessTermScreen<WirelessPatternAccessTermMenu>>register(
                event, WirelessPatternAccessTermMenu.TYPE, PatternAccessTermScreen::new,
                "/screens/terminals/pattern_access_terminal.json");
        InitScreens.<WirelessFilterTermMenu, FilterTerminalScreen<WirelessFilterTermMenu>>register(
                event, WirelessFilterTermMenu.TYPE, FilterTerminalScreen::new,
                "/screens/filter_terminal.json");
        InitScreens.<WirelessDriveTermMenu, DriveTerminalScreen<WirelessDriveTermMenu>>register(
                event, WirelessDriveTermMenu.TYPE, DriveTerminalScreen::new,
                "/screens/drive_terminal.json");
        register(event, WirelessFilterMenu.MAGNET_TYPE, WirelessFilterScreen::new, "/screens/wireless/filter.json");
        register(event, TransferCardMenu.IMPORT_TYPE, TransferCardScreen::new, "/screens/wireless/transfer_card.json");
        register(event, TransferCardMenu.EXPORT_TYPE, TransferCardScreen::new, "/screens/wireless/transfer_card.json");
        register(event, WirelessTrashMenu.TYPE, WirelessTrashScreen::new, "/screens/wireless/trash.json");
        InitScreens.<PatternEncodingTermMenu, PatternEncodingTermScreen<PatternEncodingTermMenu>>register(event,
                PatternEncodingTermMenu.TYPE,
                PatternEncodingTermScreen::new,
                "/screens/terminals/pattern_encoding_terminal.json");
        InitScreens.<PatternAccessTermMenu, PatternAccessTermScreen<PatternAccessTermMenu>>register(event,
                PatternAccessTermMenu.TYPE, PatternAccessTermScreen::new,
                "/screens/terminals/pattern_access_terminal.json");
        // spotless:on
    }

    /**
     * Registers a screen for a given menu and ensures the given style is applied after opening the screen.
     */
    public static <M extends AEBaseMenu, U extends AEBaseScreen<M>> void register(RegisterMenuScreensEvent event,
            MenuType<M> type,
            StyledScreenFactory<M, U> factory,
            String stylePath) {
        MENU_STYLES.put(type, stylePath);
        event.<M, U>register(type, (menu, playerInv, title) -> {
            var style = StyleManager.loadStyleDoc(stylePath);

            return factory.create(menu, playerInv, title, style);
        });
    }

    /**
     * A type definition that matches the constructors of our screens, which take an additional {@link ScreenStyle}
     * argument.
     */
    @FunctionalInterface
    public interface StyledScreenFactory<T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> {
        U create(T t, Inventory pi, Component title, ScreenStyle style);
    }

}
