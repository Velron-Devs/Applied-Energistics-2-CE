package appeng.integration.modules.jei;


import com.google.common.base.Splitter;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.integration.modules.emi.EmiText;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;

class CondenserCategory extends AbstractCategory<RecipeHolder<CondenserRecipe>> {
    static final RecipeType<RecipeHolder<CondenserRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("condenser"));

    private final IDrawable background;
    private final IDrawable progress;
    private final IDrawable trashButton;
    private final IDrawable slotIcon;
    private final IDrawable matterBallIcon;
    private final IDrawable singularityIcon;

    CondenserCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_CONDENSER.text(), helper.createDrawableItemLike(AEBlocks.CONDENSER), 96, 48);
        var texture = AppEng.makeId("textures/guis/condenser.png");
        var states = AppEng.makeId("textures/guis/states.png");
        this.background = helper.createDrawable(texture, 48, 25, 96, 48);
        this.progress = helper.drawableBuilder(texture, 176, 0, 6, 18)
                .buildAnimated(40, IDrawableAnimated.StartDirection.BOTTOM, false);
        this.trashButton = helper.createDrawable(states, 241, 81, 14, 14);
        this.slotIcon = helper.createDrawable(states, 240, 240, 16, 16);
        this.matterBallIcon = helper.createDrawable(states, 16, 112, 14, 14);
        this.singularityIcon = helper.createDrawable(states, 32, 112, 14, 14);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<CondenserRecipe> holder, IFocusGroup focuses) {
        builder.addOutputSlot(57, 27).addItemStack(holder.value().result());
        builder.addInputSlot(53, 1).addItemStacks(CondenserRecipes.viableCatalysts(holder.value()));
    }

    @Override
    public void draw(RecipeHolder<CondenserRecipe> holder, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        background.draw(guiGraphics, 0, 0);
        progress.draw(guiGraphics, 72, 0);
        trashButton.draw(guiGraphics, 4, 28);
        slotIcon.draw(guiGraphics, 80, 28);
        if (holder.id().equals(CondenserRecipes.MATTER_BALL)) {
            matterBallIcon.draw(guiGraphics, 80, 28);
        } else if (holder.id().equals(CondenserRecipes.SINGULARITY)) {
            singularityIcon.draw(guiGraphics, 80, 28);
        } else {
            guiGraphics.renderFakeItem(holder.value().result(), 80, 28);
        }
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CondenserRecipe> holder, IRecipeSlotsView slots,
            double mouseX, double mouseY) {
        if (mouseX < 80 || mouseX >= 96 || mouseY < 28 || mouseY >= 44) {
            return;
        }

        var requiredPower = holder.value().requiredPower();
        if (holder.id().equals(CondenserRecipes.MATTER_BALL) || holder.id().equals(CondenserRecipes.SINGULARITY)) {
            var key = holder.id().equals(CondenserRecipes.MATTER_BALL)
                    ? ButtonToolTips.MatterBalls.getTranslationKey()
                    : ButtonToolTips.Singularity.getTranslationKey();
            for (var line : Splitter.on("\n").split(Component.translatable(key, requiredPower).getString())) {
                tooltip.add(Component.literal(line));
            }
        } else {
            tooltip.add(GuiText.CondenserRequiredPower.text(requiredPower));
        }
    }
}
