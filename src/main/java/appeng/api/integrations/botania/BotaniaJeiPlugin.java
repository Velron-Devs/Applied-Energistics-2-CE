package appeng.api.integrations.botania;

import net.minecraft.resources.ResourceLocation;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;

import velrondevs.botania.client.integration.jei.ManaPoolRecipeCategory;

import appeng.core.AppEng;

/**
 * Lists the Fluix Mana Pool as a place for mana infusion.
 */
@JeiPlugin
public class BotaniaJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("botania");
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (BotaniaMod.isActive()) {
            registration.addRecipeCatalyst(BotaniaIntegration.fluixPool().stack(), ManaPoolRecipeCategory.TYPE);
        }
    }
}
