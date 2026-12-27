package appeng.integration.modules.jei;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;

import appeng.blockentity.misc.ChargerBlockEntity;
import appeng.blockentity.misc.CrankBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.ItemModText;
import appeng.integration.modules.emi.EmiText;
import appeng.recipes.handlers.ChargerRecipe;

class ChargerCategory extends AbstractCategory<RecipeHolder<ChargerRecipe>> {
    static final RecipeType<RecipeHolder<ChargerRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("charger"));

    private final IDrawable arrow;

    ChargerCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_CHARGER.text(), helper.createDrawableItemLike(AEBlocks.CHARGER), 130, 50);
        this.arrow = helper.getRecipeArrow();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<ChargerRecipe> holder, IFocusGroup focuses) {
        var recipe = holder.value();
        builder.addInputSlot(31, 8).setStandardSlotBackground().addIngredients(recipe.getIngredient());
        builder.addOutputSlot(81, 8).setStandardSlotBackground().addItemStack(recipe.getResultItem());
        builder.addSlot(RecipeIngredientRole.CATALYST, 3, 30).addItemStack(AEBlocks.CRANK.stack());
    }

    @Override
    public void draw(RecipeHolder<ChargerRecipe> recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        arrow.draw(guiGraphics, 52, 8);

        var turns = (ChargerBlockEntity.POWER_MAXIMUM_AMOUNT + CrankBlockEntity.POWER_PER_CRANK_TURN - 1)
                / CrankBlockEntity.POWER_PER_CRANK_TURN;
        guiGraphics.drawString(Minecraft.getInstance().font,
                ItemModText.CHARGER_REQUIRED_POWER.text(turns, ChargerBlockEntity.POWER_MAXIMUM_AMOUNT),
                20, 35, TEXT_COLOR, false);
    }
}
