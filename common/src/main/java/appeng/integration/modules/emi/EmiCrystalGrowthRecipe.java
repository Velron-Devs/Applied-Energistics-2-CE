package appeng.integration.modules.emi;

import net.minecraft.world.item.crafting.RecipeHolder;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

import appeng.core.definitions.AEBlocks;
import appeng.core.localization.GuiText;
import appeng.recipes.handlers.CrystalGrowthRecipe;

class EmiCrystalGrowthRecipe extends BasicEmiRecipe {
    public static final EmiRecipeCategory CATEGORY = new AppEngRecipeCategory("crystal_growth",
            EmiStack.of(AEBlocks.CRYSTAL_GROWTH_CHAMBER), EmiText.CATEGORY_CRYSTAL_GROWTH);

    private final CrystalGrowthRecipe recipe;

    public EmiCrystalGrowthRecipe(RecipeHolder<CrystalGrowthRecipe> holder) {
        super(CATEGORY, holder.id(), 130, 46);
        recipe = holder.value();
        for (int stage = CrystalGrowthRecipe.FLAWLESS; stage <= CrystalGrowthRecipe.DAMAGED; stage++) {
            recipe.stage(stage).ifPresent(item -> inputs.add(EmiStack.of(item)));
        }
        recipe.base().ifPresent(item -> catalysts.add(EmiStack.of(item)));
        recipe.catalyst().ifPresent(item -> catalysts.add(EmiStack.of(item)));
        outputs.add(EmiStack.of(recipe.getResultItem()));
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        for (int i = 0; i < inputs.size(); i++) {
            widgets.addSlot(inputs.get(i), 2 + i * 18, 2);
        }
        recipe.base().ifPresent(base -> widgets.addSlot(EmiStack.of(base), 2, 25)
                .appendTooltip(GuiText.SlotBase.text(base.getDescription())));
        recipe.catalyst().ifPresent(catalyst -> widgets.addSlot(EmiStack.of(catalyst), 20, 25)
                .appendTooltip(GuiText.SlotCatalyst.text(catalyst.getDescription())));
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 79, 3);
        widgets.addSlot(outputs.get(0), 108, 2).recipeContext(this);
    }
}
