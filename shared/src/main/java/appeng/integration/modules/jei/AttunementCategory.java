package appeng.integration.modules.jei;

import net.minecraft.client.gui.GuiGraphics;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.core.AppEng;
import appeng.core.definitions.AEParts;
import appeng.core.localization.ItemModText;

class AttunementCategory extends AbstractCategory<AttunementRecipe> {
    static final RecipeType<AttunementRecipe> TYPE = RecipeType.create(AppEng.MOD_ID, "p2p_attunement",
            AttunementRecipe.class);

    private final IDrawable arrow;

    AttunementCategory(IGuiHelper helper) {
        super(TYPE, ItemModText.P2P_TUNNEL_ATTUNEMENT.text(),
                helper.createDrawableItemStack(AEParts.ME_P2P_TUNNEL.stack()), 150, 36);
        this.arrow = helper.getRecipeArrow();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, AttunementRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(38, 10)
                .setStandardSlotBackground()
                .addItemStacks(recipe.inputs())
                .addRichTooltipCallback((view, tooltip) -> tooltip.add(recipe.description()));
        builder.addOutputSlot(95, 10).setStandardSlotBackground().addItemStack(recipe.tunnel());
    }

    @Override
    public void draw(AttunementRecipe recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics, double mouseX,
            double mouseY) {
        arrow.draw(guiGraphics, 61, 9);
    }
}
