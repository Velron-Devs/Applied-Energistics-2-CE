package appeng.api.integrations.industrialforegoing;

import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

/**
 * Optional Industrial Foregoing support. Its classes are only reached through reflection.
 */
public final class IndustrialForegoingCompat {
    private IndustrialForegoingCompat() {
    }

    public static boolean isLoaded() {
        return ModList.get().isLoaded("industrialforegoing");
    }

    @Nullable
    public static Fluid latex() {
        return fluid("latex");
    }

    @Nullable
    public static Fluid pinkSlime() {
        return fluid("pink_slime");
    }

    @Nullable
    public static Fluid liquidMeat() {
        return fluid("meat");
    }

    @Nullable
    private static Fluid fluid(String path) {
        return BuiltInRegistries.FLUID.getOptional(id(path)).orElse(null);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("industrialforegoing", path);
    }

    /** The fluid its fluid laser drill gets from this entity, if it has a recipe for it. */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Nullable
    public static Fluid laserDrillFluid(ServerLevel level, EntityType<?> type) {
        var recipeType = BuiltInRegistries.RECIPE_TYPE.getOptional(id("laser_drill_fluid")).orElse(null);
        if (recipeType == null) {
            return null;
        }
        for (var holder : level.getRecipeManager().getAllRecipesFor((RecipeType) recipeType)) {
            Recipe<?> recipe = ((RecipeHolder<?>) holder).value();
            try {
                var fields = recipe.getClass().getSuperclass();
                var entityData = (Optional<?>) fields.getField("entityData").get(recipe);
                if (entityData.isEmpty()) {
                    continue;
                }
                var ingredient = entityData.get().getClass().getMethod("getEntity").invoke(entityData.get());
                if (ingredient.getClass().getMethod("getType").invoke(ingredient) != type) {
                    continue;
                }
                var output = (SizedFluidIngredient) fields.getField("output").get(recipe);
                var stacks = output.ingredient().getStacks();
                if (stacks.length > 0) {
                    return stacks[0].getFluid();
                }
            } catch (ReflectiveOperationException ignored) {
                // A recipe that cannot be read produces nothing
            }
        }
        return null;
    }
}
