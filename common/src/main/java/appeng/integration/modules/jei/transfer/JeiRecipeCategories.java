/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.integration.modules.jei.transfer;

import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.runtime.IJeiRuntime;

import appeng.client.gui.upload.RecipeSearchKey;

/**
 * Finds the JEI category of a recipe, since JEI's universal transfer handlers only receive the recipe itself. Only load
 * this class if JEI is present.
 */
public final class JeiRecipeCategories {
    @Nullable
    private static IJeiRuntime runtime;

    private JeiRecipeCategories() {
    }

    public static void setRuntime(IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    public static void record(Object recipe) {
        if (runtime == null) {
            return;
        }
        var manager = runtime.getRecipeManager();
        var candidates = runtime.getJeiHelpers().getAllRecipeTypes()
                .filter(type -> type.getRecipeClass().isInstance(recipe))
                .toList();
        var matched = candidates.size() == 1 ? candidates.getFirst()
                : candidates.stream().filter(type -> contains(manager, type, recipe)).findFirst().orElse(null);
        if (matched != null) {
            RecipeSearchKey.record(matched.getUid(),
                    manager.getRecipeCategory(matched).getTitle().getString());
        }
    }

    private static <T> boolean contains(IRecipeManager manager, RecipeType<T> type, Object recipe) {
        return manager.createRecipeLookup(type).includeHidden().get()
                .anyMatch(candidate -> Objects.equals(candidate, recipe));
    }
}
