package appeng.resourcecells.compat.client;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
import velrondevs.botania.client.integration.rei.BotaniaReiCategories;

import appeng.core.definitions.ResourceContent;
import appeng.resourcecells.ResourceType;

/**
 * Lists the Fluix Mana Pool as a place for mana infusion. REI also loads this without Botania.
 */
@REIPluginClient
public class BotaniaReiPlugin implements REIClientPlugin {
    @Override
    public void registerCategories(CategoryRegistry registry) {
        if (ResourceType.MANA.isModLoaded()) {
            registry.addWorkstations(BotaniaReiCategories.MANA_INFUSION,
                    EntryStacks.of(ResourceContent.FLUIX_MANA_POOL.stack()));
        }
    }
}
