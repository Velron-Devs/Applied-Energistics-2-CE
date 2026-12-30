package appeng.integration.modules.mekanism.multiplier;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

import appeng.core.AppEng;
import appeng.core.localization.MultiplierText;

/** The same recipes as {@link MultiplierJeiPlugin}. */
@EmiEntrypoint
public class MultiplierEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        var level = Minecraft.getInstance().level;
        if (!MultiplierModule.isActive() || level == null) {
            return;
        }

        var multiplication = new Category("crystal_multiplication",
                EmiStack.of(MultiplierModule.multipliers().get(0)), MultiplierText.MultiplicationCategory.text());
        registry.addCategory(multiplication);
        MultiplierModule.multipliers().forEach(block -> registry.addWorkstation(multiplication, EmiStack.of(block)));
        int index = 0;
        for (var recipe : CrystalRecipes.allMultiplications(level)) {
            registry.addRecipe(new MachineRecipe(multiplication, index++, recipe.seed(), recipe.result(), List.of(
                    MultiplierText.SeedNotConsumed.text(),
                    MultiplierText.PerLane.text(recipe.crystalsPerLane()),
                    MultiplierText.RecipeCost.text(recipe.energy(), recipe.ticks()))));
        }

        var processing = new Category("crystal_processing",
                EmiStack.of(MultiplierModule.processors().get(0)), MultiplierText.ProcessingCategory.text());
        registry.addCategory(processing);
        MultiplierModule.processors().forEach(block -> registry.addWorkstation(processing, EmiStack.of(block)));
        index = 0;
        for (var recipe : CrystalRecipes.allProcessing(level)) {
            registry.addRecipe(new MachineRecipe(processing, index++, recipe.input(), recipe.result(),
                    List.of(MultiplierText.RecipeCost.text(recipe.energy(), recipe.ticks()))));
        }
    }

    private static class Category extends EmiRecipeCategory {
        private final Component name;

        Category(String id, EmiStack icon, Component name) {
            super(AppEng.makeId(id), icon);
            this.name = name;
        }

        @Override
        public Component getName() {
            return name;
        }
    }

    private static class MachineRecipe extends BasicEmiRecipe {
        private final List<Component> notes;

        // The slash marks ids that are not in the recipe manager. Some of these recipes are derived from others.
        MachineRecipe(Category category, int index, Ingredient input, ItemStack output, List<Component> notes) {
            super(category, AppEng.makeId("/" + category.getId().getPath() + "/" + index + "/"
                    + BuiltInRegistries.ITEM.getKey(output.getItem()).toString().replace(':', '/')), 150,
                    26 + 10 * notes.size());
            this.inputs.add(EmiIngredient.of(input));
            this.outputs.add(EmiStack.of(output));
            this.notes = notes;
        }

        @Override
        public void addWidgets(WidgetHolder widgets) {
            widgets.addSlot(inputs.getFirst(), 36, 2);
            widgets.addTexture(EmiTexture.EMPTY_ARROW, 62, 3);
            widgets.addSlot(outputs.getFirst(), 94, 2).recipeContext(this);
            int y = 25;
            for (var note : notes) {
                widgets.addText(note, 2, y, 0x7E7E7E, false);
                y += 10;
            }
        }
    }
}
