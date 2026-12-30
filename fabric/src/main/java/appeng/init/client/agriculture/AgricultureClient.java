package appeng.init.client.agriculture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

import appeng.client.gui.agriculture.ChamberScreen;
import appeng.client.render.agriculture.ChamberRenderer;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.init.client.InitScreens;
import appeng.menu.agriculture.BiomaterialChamberMenu;
import appeng.menu.agriculture.CropChamberMenu;

/**
 * Client only registrations.
 */
@Environment(EnvType.CLIENT)
public final class AgricultureClient {
    private AgricultureClient() {
    }

    public static void init() {
        InitScreens.<CropChamberMenu, ChamberScreen<CropChamberMenu>>register(MenuScreens::register,
                CropChamberMenu.TYPE, ChamberScreen::new, "/screens/crop_assembly_chamber.json");
        InitScreens.<BiomaterialChamberMenu, ChamberScreen<BiomaterialChamberMenu>>register(MenuScreens::register,
                BiomaterialChamberMenu.TYPE, ChamberScreen::new, "/screens/biomaterial_synthesis_chamber.json");

        BlockEntityRenderers.register(AgricultureModule.cropChamberEntity().get(),
                context -> new ChamberRenderer<>());
        BlockEntityRenderers.register(AgricultureModule.biomaterialChamberEntity().get(),
                context -> new ChamberRenderer<>());

        // Their lights are translucent
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(), AgricultureModule.cropChamber().block(),
                AgricultureModule.biomaterialChamber().block());
    }
}
