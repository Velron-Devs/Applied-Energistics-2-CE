package appeng.integration.modules.jei;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.blockentity.misc.InscriberRecipes;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.integration.modules.emi.EmiText;
import appeng.recipes.handlers.InscriberRecipe;

class InscriberCategory extends AbstractCategory<RecipeHolder<InscriberRecipe>> {
    static final RecipeType<RecipeHolder<InscriberRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("inscriber"));

    private final IDrawable background;
    private final IDrawable progress;

    InscriberCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_INSCRIBER.text(), helper.createDrawableItemLike(AEBlocks.INSCRIBER), 105, 54);
        var texture = AppEng.makeId("textures/guis/inscriber.png");
        this.background = helper.createDrawable(texture, 36, 20, 105, 54);
        this.progress = helper.drawableBuilder(texture, 177, 0, 6, 18)
                .buildAnimated(40, IDrawableAnimated.StartDirection.BOTTOM, false);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<InscriberRecipe> holder, IFocusGroup focuses) {
        var recipe = holder.value();
        builder.addInputSlot(3, 3).addIngredients(InscriberRecipes.getDisplayedPress(recipe, recipe.getTopOptional()));
        builder.addInputSlot(27, 19).addIngredients(recipe.getMiddleInput());
        builder.addInputSlot(3, 35)
                .addIngredients(InscriberRecipes.getDisplayedPress(recipe, recipe.getBottomOptional()));
        builder.addOutputSlot(77, 20).addItemStack(recipe.getResultItem());
    }

    @Override
    public void draw(RecipeHolder<InscriberRecipe> recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        background.draw(guiGraphics, 0, 0);
        progress.draw(guiGraphics, 100, 19);
    }
}
