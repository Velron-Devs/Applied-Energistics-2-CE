/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.api.integrations.jei.multiplier;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;

import appeng.core.AppEng;
import appeng.recipes.multiplier.CrystalRecipes;
import appeng.core.definitions.multiplier.MultiplierModule;
import appeng.core.localization.MultiplierText;

@JeiPlugin
public class MultiplierJeiPlugin implements IModPlugin {
    private static final RecipeType<Display> MULTIPLICATION = RecipeType.create(AppEng.MOD_ID,
            "crystal_multiplication", Display.class);
    private static final RecipeType<Display> PROCESSING = RecipeType.create(AppEng.MOD_ID, "crystal_processing",
            Display.class);

    record Display(Ingredient input, ItemStack output, List<Component> notes) {
    }

    @Override
    public ResourceLocation getPluginUid() {
        return AppEng.makeId("crystal_multiplier");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        if (!MultiplierModule.isActive()) {
            return;
        }
        var helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new Category(MULTIPLICATION, MultiplierText.MultiplicationCategory.text(),
                        helper.createDrawableItemLike(MultiplierModule.multipliers().get(0))),
                new Category(PROCESSING, MultiplierText.ProcessingCategory.text(),
                        helper.createDrawableItemLike(MultiplierModule.processors().get(0))));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        var level = Minecraft.getInstance().level;
        if (!MultiplierModule.isActive() || level == null) {
            return;
        }
        registration.addRecipes(MULTIPLICATION, CrystalRecipes.allMultiplications(level).stream()
                .map(recipe -> new Display(recipe.seed(), recipe.result(), List.of(
                        MultiplierText.SeedNotConsumed.text(),
                        MultiplierText.PerLane.text(recipe.crystalsPerLane()),
                        MultiplierText.RecipeCost.text(recipe.energy(), recipe.ticks()))))
                .toList());
        registration.addRecipes(PROCESSING, CrystalRecipes.allProcessing(level).stream()
                .map(recipe -> new Display(recipe.input(), recipe.result(),
                        List.of(MultiplierText.RecipeCost.text(recipe.energy(), recipe.ticks()))))
                .toList());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (MultiplierModule.isActive()) {
            MultiplierModule.multipliers()
                    .forEach(block -> registration.addRecipeCatalyst(block.stack(), MULTIPLICATION));
            MultiplierModule.processors()
                    .forEach(block -> registration.addRecipeCatalyst(block.stack(), PROCESSING));
        }
    }

    private static class Category implements IRecipeCategory<Display> {
        private final RecipeType<Display> type;
        private final Component title;
        private final IDrawable icon;

        Category(RecipeType<Display> type, Component title, IDrawable icon) {
            this.type = type;
            this.title = title;
            this.icon = icon;
        }

        @Override
        public RecipeType<Display> getRecipeType() {
            return type;
        }

        @Override
        public Component getTitle() {
            return title;
        }

        @Override
        public IDrawable getIcon() {
            return icon;
        }

        @Override
        public int getWidth() {
            return 150;
        }

        @Override
        public int getHeight() {
            return 56;
        }

        @Override
        public void setRecipe(IRecipeLayoutBuilder builder, Display recipe, IFocusGroup focuses) {
            builder.addSlot(RecipeIngredientRole.INPUT, 40, 2).addIngredients(recipe.input());
            builder.addOutputSlot(94, 2).addItemStack(recipe.output());
        }

        @Override
        public void draw(Display recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics, double mouseX,
                double mouseY) {
            var font = Minecraft.getInstance().font;
            guiGraphics.drawString(font, "->", 70, 6, 0x7E7E7E, false);
            int y = 24;
            for (var note : recipe.notes()) {
                guiGraphics.drawString(font, note, 2, y, 0x7E7E7E, false);
                y += 10;
            }
        }
    }
}
