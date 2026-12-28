package appeng.init.client.agriculture;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import appeng.client.gui.agriculture.ChamberScreen;
import appeng.client.render.agriculture.ChamberRenderer;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.init.client.InitScreens;
import appeng.menu.agriculture.BiomaterialChamberMenu;
import appeng.menu.agriculture.CropChamberMenu;

/**
 * Client only registrations.
 */
public final class AgricultureClient {
    private AgricultureClient() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterMenuScreensEvent event) -> {
            InitScreens.<CropChamberMenu, ChamberScreen<CropChamberMenu>>register(event, CropChamberMenu.TYPE,
                    ChamberScreen::new, "/screens/crop_assembly_chamber.json");
            InitScreens.<BiomaterialChamberMenu, ChamberScreen<BiomaterialChamberMenu>>register(event,
                    BiomaterialChamberMenu.TYPE, ChamberScreen::new, "/screens/biomaterial_synthesis_chamber.json");
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
            event.registerBlockEntityRenderer(AgricultureModule.cropChamberEntity().get(),
                    context -> new ChamberRenderer<>());
            event.registerBlockEntityRenderer(AgricultureModule.biomaterialChamberEntity().get(),
                    context -> new ChamberRenderer<>());
        });
    }
}
