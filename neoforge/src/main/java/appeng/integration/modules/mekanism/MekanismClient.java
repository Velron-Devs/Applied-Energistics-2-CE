package appeng.integration.modules.mekanism;

import net.minecraft.util.FastColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import appeng.client.gui.me.common.MEStorageScreen;
import appeng.init.client.InitScreens;
import appeng.items.storage.BasicStorageCell;
import appeng.items.tools.powered.PortableCellItem;
import appeng.menu.me.common.MEStorageMenu;

public final class MekanismClient {
    private MekanismClient() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener((RegisterMenuScreensEvent event) -> InitScreens
                .<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(event, ChemicalCells.Menu.TYPE,
                        MEStorageScreen::new, "/screens/terminals/portable_chemical_cell.json"));
        modEventBus.addListener((RegisterColorHandlersEvent.Item event) -> {
            for (var cell : ChemicalCells.cells()) {
                event.register((stack, tint) -> FastColor.ARGB32.opaque(BasicStorageCell.getColor(stack, tint)),
                        cell.cell(), cell.typelessCell());
                event.register((stack, tint) -> FastColor.ARGB32.opaque(PortableCellItem.getColor(stack, tint)),
                        cell.portableCell());
            }
        });
    }
}
