package appeng.integration.modules.sophisticated.recipeviewers;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeTransferRegistration;

import appeng.integration.modules.jei.transfer.UseCraftingRecipeTransferHandler;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteMenus;

/** Recipe transfer into the remote crafting terminal. Only touched if JEI and Sophisticated Core are loaded. */
public final class SophisticatedJei {
    private SophisticatedJei() {
    }

    public static void registerTransfer(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(
                new UseCraftingRecipeTransferHandler<>(RemoteCraftingTermMenu.class, RemoteMenus.CRAFTING.get(),
                        registration.getTransferHelper()),
                RecipeTypes.CRAFTING);
    }
}
