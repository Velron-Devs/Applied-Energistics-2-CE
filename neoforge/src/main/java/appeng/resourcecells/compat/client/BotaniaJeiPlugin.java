package appeng.resourcecells.compat.client;

import net.minecraft.resources.ResourceLocation;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import velrondevs.botania.client.integration.jei.ManaPoolRecipeCategory;

import appeng.core.AppEng;
import appeng.core.definitions.ResourceContent;
import appeng.resourcecells.ResourceType;

/**
 * Lists the Fluix Mana Pool as a place for mana infusion. JEI also loads this without Botania.
 */
@JeiPlugin
public class BotaniaJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("botania");
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (ResourceType.MANA.isModLoaded()) {
            registration.addRecipeCatalyst(ResourceContent.FLUIX_MANA_POOL.stack(), ManaPoolRecipeCategory.TYPE);
        }
    }
}
