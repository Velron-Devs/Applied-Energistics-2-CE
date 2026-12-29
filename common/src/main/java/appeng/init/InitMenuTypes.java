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

package appeng.init;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;

import appeng.core.MachinesConfig;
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

public final class InitMenuTypes {
    private static final Map<ResourceLocation, MenuType<?>> REGISTRATION_QUEUE = new HashMap<>();

    private InitMenuTypes() {
    }

    public static void init(Registry<MenuType<?>> registry) {
        if (MachinesConfig.enabled()) {
            // Loading them puts them in the queue
            Objects.requireNonNull(EnchantingMachineMenu.TYPE);
            Objects.requireNonNull(FishingMachineMenu.TYPE);
            Objects.requireNonNull(BrewingMachineMenu.TYPE);
            Objects.requireNonNull(ContainerProtectionMenu.TYPE);
        }
        registerAll(registry,
                BasicCellChestMenu.TYPE,
                CellWorkbenchMenu.TYPE,
                CellWorkbenchMenu.PORTABLE_TYPE,
                CellDockMenu.TYPE,
                MEChestMenu.TYPE,
                CondenserMenu.TYPE,
                CraftAmountMenu.TYPE,
                CraftConfirmMenu.TYPE,
                CraftingCPUMenu.TYPE,
                CraftingStatusMenu.TYPE,
                CraftingTermMenu.TYPE,
                DriveMenu.TYPE,
                EnergyLevelEmitterMenu.TYPE,
                FormationPlaneMenu.TYPE,
                IOBusMenu.EXPORT_TYPE,
                IOBusMenu.IMPORT_TYPE,
                IOPortMenu.TYPE,
                InscriberMenu.TYPE,
                CrystalGrowthChamberMenu.TYPE,
                CrystalGrowthChamberMenu.MEGA_TYPE,
                InterfaceMenu.TYPE,
                InterfaceMenu.MEGA_TYPE,
                ReplenisherMenu.TYPE,
                MEStorageMenu.TYPE,
                MEStorageMenu.PORTABLE_FLUID_CELL_TYPE,
                MEStorageMenu.PORTABLE_ITEM_CELL_TYPE,
                MEStorageMenu.WIRELESS_TYPE,
                MolecularAssemblerMenu.TYPE,
                MegaMolecularAssemblerMenu.TYPE,
                appeng.menu.tiers.TieredAssemblerMenu.TYPE,
                appeng.menu.tiers.ProviderMenu.TYPE,
                appeng.menu.tiers.ProviderInterfaceMenu.TYPE,
                NetworkStatusMenu.NETWORK_TOOL_TYPE,
                NetworkStatusMenu.CONTROLLER_TYPE,
                NetworkToolMenu.TYPE,
                PatternAccessTermMenu.TYPE,
                FilterTerminalMenu.TYPE,
                DriveTerminalMenu.TYPE,
                PatternProviderMenu.TYPE,
                PatternProviderMenu.MEGA_TYPE,
                PatternEncodingTermMenu.TYPE,
                PriorityMenu.TYPE,
                QNBMenu.TYPE,
                QuartzKnifeMenu.TYPE,
                SetStockAmountMenu.TYPE,
                SkyChestMenu.TYPE,
                SpatialAnchorMenu.TYPE,
                SpatialIOPortMenu.TYPE,
                StorageBusMenu.TYPE,
                StorageLevelEmitterMenu.TYPE,
                VibrationChamberMenu.TYPE,
                WirelessCraftingTermMenu.TYPE,
                WirelessPatternEncodingTermMenu.TYPE,
                WirelessPatternAccessTermMenu.TYPE,
                WirelessFilterTermMenu.TYPE,
                WirelessDriveTermMenu.TYPE,
                WirelessFilterMenu.MAGNET_TYPE,
                TransferCardMenu.IMPORT_TYPE,
                TransferCardMenu.EXPORT_TYPE,
                WirelessTrashMenu.TYPE,
                WirelessAccessPointMenu.TYPE,
                WirelessTransceiverMenu.TYPE,
                MESpawnerMenu.TYPE,
                SpawnerControllerMenu.TYPE,
                ExperienceLiquefierMenu.TYPE);
    }

    private static void registerAll(Registry<MenuType<?>> registry, MenuType<?>... types) {
        // Flush the registration queue. Calling the static ctor of each menu class will have
        // filled it.
        for (var entry : REGISTRATION_QUEUE.entrySet()) {
            Registry.register(registry, entry.getKey(), entry.getValue());
        }
        REGISTRATION_QUEUE.clear();

        for (var type : types) {
            if (registry.getResourceKey(type).isEmpty()) {
                throw new IllegalStateException("Menu Type " + type + " is not registered");
            }
        }
    }

    public static void queueRegistration(ResourceLocation id, MenuType<?> menuType) {
        if (REGISTRATION_QUEUE.put(id, menuType) != null) {
            throw new IllegalStateException("Duplicate menu id: " + id);
        }
    }
}
