package appeng.integration.modules.mekanism;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.util.FastColor;

import appeng.client.gui.me.common.MEStorageScreen;
import appeng.init.client.InitScreens;
import appeng.integration.modules.mekanism.multiplier.CrystalCraftingMenu;
import appeng.integration.modules.mekanism.multiplier.CrystalCraftingScreen;
import appeng.integration.modules.mekanism.multiplier.CrystalMultiplierMenu;
import appeng.integration.modules.mekanism.multiplier.CrystalMultiplierScreen;
import appeng.integration.modules.mekanism.multiplier.CrystalProcessingMenu;
import appeng.integration.modules.mekanism.multiplier.CrystalProcessingScreen;
import appeng.items.storage.BasicStorageCell;
import appeng.items.tools.powered.PortableCellItem;
import appeng.menu.me.common.MEStorageMenu;

@Environment(EnvType.CLIENT)
public final class MekanismClient {
    private MekanismClient() {
    }

    public static void initChemicals() {
        InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(MenuScreens::register,
                ChemicalCells.Menu.TYPE, MEStorageScreen::new, "/screens/terminals/portable_chemical_cell.json");
        for (var cell : ChemicalCells.cells()) {
            ColorProviderRegistry.ITEM.register(
                    (stack, tint) -> FastColor.ARGB32.opaque(BasicStorageCell.getColor(stack, tint)),
                    cell.cell(), cell.typelessCell());
            ColorProviderRegistry.ITEM.register(
                    (stack, tint) -> FastColor.ARGB32.opaque(PortableCellItem.getColor(stack, tint)),
                    cell.portableCell());
        }
    }

    public static void initMachines() {
        InitScreens.<CrystalMultiplierMenu, CrystalMultiplierScreen>register(MenuScreens::register,
                CrystalMultiplierMenu.TYPE, CrystalMultiplierScreen::new, "/screens/crystal_multiplier.json");
        InitScreens.<CrystalProcessingMenu, CrystalProcessingScreen>register(MenuScreens::register,
                CrystalProcessingMenu.TYPE, CrystalProcessingScreen::new,
                "/screens/crystal_processing_machine.json");
        InitScreens.<CrystalCraftingMenu, CrystalCraftingScreen>register(MenuScreens::register,
                CrystalCraftingMenu.TYPE, CrystalCraftingScreen::new, "/screens/crystal_crafting_machine.json");
    }
}
