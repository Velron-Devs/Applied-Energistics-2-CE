/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.client.gui.upload;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;

/**
 * Remembers the category of the recipe last encoded from a recipe viewer, to preset the provider search with it.
 */
public final class RecipeSearchKey {
    @Nullable
    private static String pending;

    private RecipeSearchKey() {
    }

    public static void record(@Nullable ResourceLocation recipeType, String categoryTitle) {
        String term = null;
        if (recipeType != null) {
            term = UploadPreferences.findMapping(recipeType.toString());
            if (term == null) {
                term = UploadPreferences.findMapping(recipeType.getPath());
            }
        }
        if (term == null) {
            term = UploadPreferences.resolveSearchTerm(categoryTitle);
        }
        pending = term.isBlank() ? null : term;
    }

    /**
     * Forgets the recipe, so that a pattern made by hand is not sent to the provider of an earlier recipe.
     */
    public static void clear() {
        pending = null;
    }

    /**
     * @return The preset for the provider search, which is only used once. Empty if there is none.
     */
    static String consume() {
        var result = pending == null ? "" : pending;
        pending = null;
        return result;
    }
}
