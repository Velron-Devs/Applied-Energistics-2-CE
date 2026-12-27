package appeng.integration.modules.jei;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.GuiText;
import appeng.integration.modules.emi.EmiText;
import appeng.recipes.handlers.CrystalGrowthRecipe;

/**
 * The budding blocks on top, and below them the base they break into and the catalyst that renews them.
 */
class CrystalGrowthCategory extends AbstractCategory<RecipeHolder<CrystalGrowthRecipe>> {
    static final RecipeType<RecipeHolder<CrystalGrowthRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("crystal_growth"));

    private final IDrawable arrow;

    CrystalGrowthCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_CRYSTAL_GROWTH.text(),
                helper.createDrawableItemLike(AEBlocks.CRYSTAL_GROWTH_CHAMBER), 130, 46);
        this.arrow = helper.getRecipeArrow();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<CrystalGrowthRecipe> holder,
            IFocusGroup focuses) {
        var recipe = holder.value();
        int x = 3;
        for (int stage = CrystalGrowthRecipe.FLAWLESS; stage <= CrystalGrowthRecipe.DAMAGED; stage++) {
            var item = recipe.stage(stage);
            if (item.isPresent()) {
                builder.addInputSlot(x, 3).setStandardSlotBackground().addItemStack(new ItemStack(item.get()));
                x += 18;
            }
        }
        recipe.base().ifPresent(base -> builder.addInputSlot(3, 26).setStandardSlotBackground()
                .addItemStack(new ItemStack(base))
                .addRichTooltipCallback((slot, tooltip) -> tooltip.add(GuiText.SlotBase.text(
                        base.getDescription()))));
        recipe.catalyst().ifPresent(catalyst -> builder.addInputSlot(21, 26).setStandardSlotBackground()
                .addItemStack(new ItemStack(catalyst))
                .addRichTooltipCallback((slot, tooltip) -> tooltip.add(GuiText.SlotCatalyst.text(
                        catalyst.getDescription()))));
        builder.addOutputSlot(109, 3).setStandardSlotBackground().addItemStack(recipe.getResultItem());
    }

    @Override
    public void draw(RecipeHolder<CrystalGrowthRecipe> recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        arrow.draw(guiGraphics, 79, 3);
    }
}
