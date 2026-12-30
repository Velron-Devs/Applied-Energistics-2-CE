package appeng.integration.modules.astralsorcery.guide;

import guideme.compiler.tags.RecipeTypeMappingSupplier;

import appeng.core.definitions.astral.AstralModule;

/**
 * Service entry for the guide. {@link GuideRecipes} uses Astral Sorcery classes, so it must not be loaded without it.
 */
public final class AstralGuideRecipes implements RecipeTypeMappingSupplier {
    @Override
    public void collect(RecipeTypeMappings mappings) {
        if (AstralModule.isActive()) {
            new GuideRecipes().collect(mappings);
        }
    }
}
