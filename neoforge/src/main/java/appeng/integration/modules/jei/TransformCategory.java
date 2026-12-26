package appeng.integration.modules.jei;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.fluids.FluidType;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.localization.ItemModText;
import appeng.recipes.transform.TransformRecipe;

class TransformCategory extends AbstractCategory<RecipeHolder<TransformRecipe>> {
    static final RecipeType<RecipeHolder<TransformRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("item_transformation"));

    private final IDrawable arrow;

    TransformCategory(IGuiHelper helper) {
        super(TYPE, ItemModText.TRANSFORM_CATEGORY.text(),
                helper.createDrawableItemStack(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED.stack()), 150, 72);
        this.arrow = helper.getRecipeArrow();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<TransformRecipe> holder, IFocusGroup focuses) {
        var recipe = holder.value();

        // First column contains ingredients
        int x = 10;
        int y = 10;
        int inputCount = recipe.getIngredients().size();
        if (inputCount < 3) {
            y += 9 * (3 - inputCount);
        }
        for (var ingredient : recipe.getIngredients()) {
            builder.addInputSlot(x, y).setStandardSlotBackground().addIngredients(ingredient);
            y += 18;
            if (y >= 64) {
                y -= 54;
                x += 18;
            }
        }

        int circumstanceX = 10 + 25 + arrow.getWidth() + 6;
        if (recipe.circumstance.isFluid()) {
            IRecipeSlotBuilder slot = builder.addInputSlot(circumstanceX, 28)
                    .setCustomRenderer(NeoForgeTypes.FLUID_STACK, new FluidBlockIngredientRenderer());
            for (var fluid : recipe.circumstance.getFluidsForRendering()) {
                slot.addFluidStack(fluid, FluidType.BUCKET_VOLUME);
            }
        } else if (recipe.circumstance.isExplosion()) {
            builder.addInputSlot(circumstanceX, 28)
                    .addItemStack(AEBlocks.TINY_TNT.stack())
                    .addItemStack(new ItemStack(Blocks.TNT));
        }

        int resultX = circumstanceX + 16 + 5 + arrow.getWidth() + 10;
        builder.addOutputSlot(resultX, 28).setStandardSlotBackground().addItemStack(recipe.getResultItem());
    }

    @Override
    public void draw(RecipeHolder<TransformRecipe> holder, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        arrow.draw(guiGraphics, 35, 28);
        arrow.draw(guiGraphics, 10 + 25 + arrow.getWidth() + 6 + 16 + 5, 28);

        var text = holder.value().circumstance.isExplosion() ? ItemModText.EXPLOSION.text()
                : ItemModText.SUBMERGE_IN.text();
        drawCentered(guiGraphics, text, getWidth() / 2, 15);
    }
}
