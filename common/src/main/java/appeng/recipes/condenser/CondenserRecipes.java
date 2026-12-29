package appeng.recipes.condenser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

import appeng.api.implementations.items.IStorageComponent;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEItems;
import appeng.recipes.AERecipeTypes;

/**
 * Lookup of the matter condenser recipes.
 */
public final class CondenserRecipes {
    public static final ResourceLocation MATTER_BALL = AppEng.makeId("condenser/matter_ball");
    public static final ResourceLocation SINGULARITY = AppEng.makeId("condenser/singularity");

    private CondenserRecipes() {
    }

    @Nullable
    public static CondenserRecipe get(@Nullable Level level, @Nullable ResourceLocation id) {
        if (id == null) {
            return null;
        }
        if (level == null) {
            // There are no recipes yet, but these two always need the same
            return id.equals(MATTER_BALL) ? createBuiltIn(AEItems.MATTER_BALL.stack())
                    : id.equals(SINGULARITY) ? createBuiltIn(AEItems.SINGULARITY.stack()) : null;
        }
        var holder = level.getRecipeManager().byKey(id).orElse(null);
        return holder != null && holder.value() instanceof CondenserRecipe recipe ? recipe : null;
    }

    /**
     * A recipe without a required power follows the AE2 config.
     */
    public static CondenserRecipe createBuiltIn(ItemStack result) {
        return new CondenserRecipe(result, Optional.empty(), List.of());
    }

    /**
     * All recipes in the order in which they are offered: matter balls, singularities, then the rest by id.
     */
    public static List<RecipeHolder<CondenserRecipe>> list(RecipeManager recipeManager) {
        var result = new ArrayList<>(recipeManager.getAllRecipesFor(AERecipeTypes.CONDENSER));
        result.sort(Comparator
                .<RecipeHolder<CondenserRecipe>>comparingInt(holder -> holder.id().equals(MATTER_BALL) ? 0
                        : holder.id().equals(SINGULARITY) ? 1 : 2)
                .thenComparing(RecipeHolder::id));
        return result;
    }

    /**
     * The items to show in item list mods as usable in the component slot for this recipe.
     */
    public static List<ItemStack> viableCatalysts(CondenserRecipe recipe) {
        var result = new ArrayList<ItemStack>();
        if (!recipe.catalysts().isEmpty()) {
            for (var catalyst : recipe.catalysts()) {
                for (var stack : catalyst.getItems()) {
                    result.add(stack.copy());
                }
            }
            return result;
        }

        var components = new ArrayList<ItemLike>();
        components.add(AEItems.CELL_COMPONENT_1K);
        components.add(AEItems.CELL_COMPONENT_4K);
        components.add(AEItems.CELL_COMPONENT_16K);
        components.add(AEItems.CELL_COMPONENT_64K);
        components.add(AEItems.CELL_COMPONENT_256K);
        for (var tier : AEItems.HIGH_TIERS) {
            components.add(tier.component());
        }
        for (var item : components) {
            var stack = new ItemStack(item);
            var component = (IStorageComponent) stack.getItem();
            double storage = component.getBytesLong(stack) * (double) CondenserBlockEntity.BYTE_MULTIPLIER;
            if (storage >= recipe.requiredPower()) {
                result.add(stack);
            }
        }
        return result;
    }
}
