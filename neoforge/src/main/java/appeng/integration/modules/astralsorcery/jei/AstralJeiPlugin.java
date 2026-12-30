package appeng.integration.modules.astralsorcery.jei;

import java.util.List;

import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;

import hellfirepvp.astralsorcery.common.integration.jei.category.AltarRecipeCategory;
import hellfirepvp.astralsorcery.common.integration.jei.category.FocalCombinationRecipeCategory;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;

import appeng.client.gui.astral.AutoChiselScreen;
import appeng.client.gui.astral.MEChaliceScreen;
import appeng.client.gui.astral.MELumenArrayScreen;
import appeng.client.gui.astral.MELumenFilamentScreen;
import appeng.client.gui.astral.StarlightTransmutationScreen;
import appeng.client.gui.implementations.IOBusScreen;
import appeng.client.gui.implementations.StorageBusScreen;
import appeng.core.AppEng;
import appeng.core.definitions.astral.AstralContent;
import appeng.core.definitions.astral.AstralModule;
import appeng.menu.astral.StarlightTransmutationMenu;

@JeiPlugin
@SuppressWarnings("unused") // JEI discovers this entry point by scanning @JeiPlugin annotations.
public final class AstralJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(AppEng.MOD_ID, "astral");
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        if (!AstralModule.isActive()) {
            return;
        }
        // A category-specific handler takes precedence over AE2 JEI Integration's universal handler.
        registration.addRecipeTransferHandler(new AltarPatternTransferHandler(registration.getTransferHelper()),
                AltarRecipeCategory.RECIPE_TYPE);
        registration.addRecipeTransferHandler(StarlightTransmutationMenu.class, AstralContent.TRANSMUTATION_MENU.get(),
                FocalCombinationRecipeCategory.RECIPE_TYPE, 0, 9, 18, 36);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (!AstralModule.isActive()) {
            return;
        }
        registration.addRecipeCatalyst(AstralContent.STARLIGHT_TRANSMUTATION_CHAMBER_ITEM.toStack(),
                FocalCombinationRecipeCategory.RECIPE_TYPE);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        if (!AstralModule.isActive()) {
            return;
        }
        registration.addRecipeClickArea(StarlightTransmutationScreen.class,
                StarlightTransmutationScreen.RECIPE_X, StarlightTransmutationScreen.RECIPE_Y,
                StarlightTransmutationScreen.RECIPE_WIDTH, StarlightTransmutationScreen.RECIPE_HEIGHT,
                FocalCombinationRecipeCategory.RECIPE_TYPE);
        registration.addGhostIngredientHandler(StarlightTransmutationScreen.class,
                new TransmutationGhostIngredientHandler());
        registration.addGhostIngredientHandler(MEChaliceScreen.class, new ChaliceGhostIngredientHandler());
        registration.addGhostIngredientHandler(MELumenFilamentScreen.class, new FilamentGhostIngredientHandler());
        registration.addGhostIngredientHandler(MELumenArrayScreen.class, new ArrayGhostIngredientHandler());
        registration.addGuiContainerHandler(AutoChiselScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(AutoChiselScreen screen) {
                return screen.getExtraAreas();
            }
        });
        if (ModList.get().isLoaded("ae2jeiintegration")) {
            LumenIngredientConverter.register();
        } else {
            registration.addGhostIngredientHandler(IOBusScreen.class, new BusGhostIngredientHandler<>());
            registration.addGhostIngredientHandler(StorageBusScreen.class, new BusGhostIngredientHandler<>());
        }
    }
}
