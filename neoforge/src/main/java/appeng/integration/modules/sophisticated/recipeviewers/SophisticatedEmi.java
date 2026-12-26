package appeng.integration.modules.sophisticated.recipeviewers;

import dev.emi.emi.api.EmiRegistry;

import appeng.integration.modules.emi.EmiUseCraftingRecipeHandler;
import appeng.integration.modules.sophisticated.RemoteCraftingTermMenu;
import appeng.integration.modules.sophisticated.RemoteMenus;

/** Recipe transfer into the remote crafting terminal. Only touched if EMI and Sophisticated Core are loaded. */
public final class SophisticatedEmi {
    private SophisticatedEmi() {
    }

    public static void registerTransfer(EmiRegistry registry) {
        registry.addRecipeHandler(RemoteMenus.CRAFTING.get(),
                new EmiUseCraftingRecipeHandler<>(RemoteCraftingTermMenu.class));
    }
}
