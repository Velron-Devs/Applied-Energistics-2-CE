package appeng.init.client.crafting;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;

import appeng.client.gui.crafting.CraftingAssemblerScreen;
import appeng.core.definitions.CraftingAssemblers;
import appeng.init.client.InitScreens;
import appeng.menu.crafting.CraftingAssemblerMenu;

/**
 * Client only: the screen uses the texture of the molecular assembler.
 */
@Environment(EnvType.CLIENT)
public final class CraftingAssemblerClient {
    private CraftingAssemblerClient() {
    }

    public static void init() {
        InitScreens.register(MenuScreens::register, CraftingAssemblerMenu.TYPE, CraftingAssemblerScreen::new,
                "/screens/crafting_assembler.json");
        // Their lights are translucent
        CraftingAssemblers.blocks().values().forEach(
                block -> BlockRenderLayerMap.INSTANCE.putBlock(block.block(), RenderType.translucent()));
    }
}
