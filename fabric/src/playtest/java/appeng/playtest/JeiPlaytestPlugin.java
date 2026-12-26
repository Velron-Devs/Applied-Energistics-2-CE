package appeng.playtest;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.runtime.IJeiRuntime;

import appeng.core.AppEng;

/**
 * Opens the recipes of a machine in JEI. JEI is only there if runtime_itemlist_mod says so.
 */
public class JeiPlaytestPlugin implements IModPlugin {
    @Nullable
    private static IJeiRuntime runtime;

    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("playtest");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    static List<RecipeType<?>> getTypes() {
        return runtime.getRecipeManager().createRecipeCategoryLookup().get()
                .<RecipeType<?>>map(category -> category.getRecipeType())
                .filter(type -> type.getUid().getNamespace().equals(AppEng.MOD_ID)).toList();
    }

    static void open(RecipeType<?> type) {
        runtime.getRecipesGui().showTypes(List.of(type));
    }
}
