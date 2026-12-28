package appeng.api.integrations.occultism.jei;

import net.minecraft.resources.ResourceLocation;

import appeng.core.AppEng;
import appeng.core.definitions.occult.OccultModule;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;

/**
 * JEI finds its plugins by annotation, so this one only forwards to the real plugin when Occultism is installed.
 */
@JeiPlugin
public class OccultJeiEntry implements IModPlugin {
    private final IModPlugin delegate = OccultModule.isActive() ? new OccultaeJeiPlugin() : null;

    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("occult");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime) {
        if (delegate != null) {
            delegate.onRuntimeAvailable(runtime);
        }
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        if (delegate != null) {
            delegate.registerItemSubtypes(registration);
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        if (delegate != null) {
            delegate.registerCategories(registration);
        }
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (delegate != null) {
            delegate.registerRecipes(registration);
        }
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        if (delegate != null) {
            delegate.registerRecipeTransferHandlers(registration);
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (delegate != null) {
            delegate.registerRecipeCatalysts(registration);
        }
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        if (delegate != null) {
            delegate.registerGuiHandlers(registration);
        }
    }
}
