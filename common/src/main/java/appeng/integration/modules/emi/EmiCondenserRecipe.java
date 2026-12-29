package appeng.integration.modules.emi;

import java.util.List;

import com.google.common.base.Splitter;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.recipes.condenser.CondenserRecipe;
import appeng.recipes.condenser.CondenserRecipes;

/**
 * A condenser recipe: matter balls, singularities and whatever data packs add.
 */
class EmiCondenserRecipe extends BasicEmiRecipe {
    public static final EmiRecipeCategory CATEGORY = new AppEngRecipeCategory("condenser",
            EmiStack.of(AEBlocks.CONDENSER), EmiText.CATEGORY_CONDENSER);
    private final CondenserRecipe recipe;
    private final EmiIngredient viableStorageComponents;
    private final EmiStack output;

    public EmiCondenserRecipe(RecipeHolder<CondenserRecipe> holder) {
        super(CATEGORY, holder.id(), 96, 48);
        this.recipe = holder.value();
        this.output = EmiStack.of(recipe.result());
        this.outputs.add(this.output);
        this.viableStorageComponents = EmiIngredient.of(
                CondenserRecipes.viableCatalysts(recipe).stream().map(EmiStack::of).toList());
        this.catalysts.add(this.viableStorageComponents);
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {

        var background = AppEng.makeId("textures/guis/condenser.png");
        widgets.addTexture(background, 0, 0, 96, 48, 48, 25);

        var statesLocation = AppEng.makeId("textures/guis/states.png");
        widgets.addTexture(statesLocation, 4, 28, 14, 14, 241, 81);
        widgets.addTexture(statesLocation, 80, 28, 16, 16, 240, 240);

        widgets.addAnimatedTexture(background, 72, 0, 6, 18, 176, 0,
                2000, false, true, false);

        if (CondenserRecipes.MATTER_BALL.equals(getId())) {
            widgets.addTexture(statesLocation, 80, 28, 14, 14, 16, 112);
        } else if (CondenserRecipes.SINGULARITY.equals(getId())) {
            widgets.addTexture(statesLocation, 80, 28, 14, 14, 32, 112);
        } else {
            widgets.addDrawable(80, 28, 16, 16,
                    (guiGraphics, mouseX, mouseY, delta) -> guiGraphics.renderFakeItem(recipe.result(), 0, 0));
        }
        widgets.addTooltipText(getTooltip(), 80, 28, 16, 16);

        widgets.addSlot(output, 56, 26).drawBack(false);
        widgets.addSlot(viableStorageComponents, 52, 0).drawBack(false);

    }

    private List<Component> getTooltip() {
        String key;
        if (CondenserRecipes.MATTER_BALL.equals(getId())) {
            key = ButtonToolTips.MatterBalls.getTranslationKey();
        } else if (CondenserRecipes.SINGULARITY.equals(getId())) {
            key = ButtonToolTips.Singularity.getTranslationKey();
        } else {
            return List.of(GuiText.CondenserRequiredPower.text(recipe.requiredPower()));
        }

        return Splitter.on("\n")
                .splitToList(Component.translatable(key, recipe.requiredPower()).getString())
                .stream()
                .<Component>map(Component::literal)
                .toList();
    }

}
