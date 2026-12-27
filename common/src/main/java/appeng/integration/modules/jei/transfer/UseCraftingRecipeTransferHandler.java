package appeng.integration.modules.jei.transfer;

import static appeng.integration.modules.itemlists.TransferHelper.BLUE_PLUS_BUTTON_COLOR;
import static appeng.integration.modules.itemlists.TransferHelper.BLUE_SLOT_HIGHLIGHT_COLOR;
import static appeng.integration.modules.itemlists.TransferHelper.ORANGE_PLUS_BUTTON_COLOR;
import static appeng.integration.modules.itemlists.TransferHelper.RED_SLOT_HIGHLIGHT_COLOR;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;

import appeng.core.localization.ItemModText;
import appeng.integration.modules.itemlists.CraftingHelper;
import appeng.integration.modules.itemlists.TransferHelper;
import appeng.menu.me.items.CraftingTermMenu;

/**
 * Moves the ingredients of a crafting recipe into the crafting terminal grid, optionally requesting missing items from
 * autocrafting when CTRL is held.
 */
public class UseCraftingRecipeTransferHandler<T extends CraftingTermMenu>
        implements IRecipeTransferHandler<T, RecipeHolder<CraftingRecipe>> {
    private final Class<T> containerClass;
    private final MenuType<T> menuType;
    private final IRecipeTransferHandlerHelper helper;

    public UseCraftingRecipeTransferHandler(Class<T> containerClass, MenuType<T> menuType,
            IRecipeTransferHandlerHelper helper) {
        this.containerClass = containerClass;
        this.menuType = menuType;
        this.helper = helper;
    }

    @Override
    public Class<? extends T> getContainerClass() {
        return containerClass;
    }

    @Override
    public Optional<MenuType<T>> getMenuType() {
        return Optional.of(menuType);
    }

    @Override
    public RecipeType<RecipeHolder<CraftingRecipe>> getRecipeType() {
        return RecipeTypes.CRAFTING;
    }

    @Nullable
    @Override
    public IRecipeTransferError transferRecipe(T menu, RecipeHolder<CraftingRecipe> holder,
            IRecipeSlotsView recipeSlots, Player player, boolean maxTransfer, boolean doTransfer) {
        var recipe = holder.value();

        if (!recipe.canCraftInDimensions(3, 3)) {
            return helper.createUserErrorWithTooltip(ItemModText.RECIPE_TOO_LARGE.text());
        }

        // Map the slot indices as displayed by JEI to the ingredients
        Map<Integer, Ingredient> slotToIngredient = new HashMap<>();
        helper.getGuiSlotIndexToIngredientMap(holder).forEach((slot, ingredient) -> {
            if (!ingredient.isEmpty()) {
                slotToIngredient.put(slot, ingredient);
            }
        });
        var missingSlots = menu.findMissingIngredients(slotToIngredient);
        var inputViews = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);

        if (!slotToIngredient.isEmpty() && missingSlots.missingSlots().size() == slotToIngredient.size()) {
            var views = missingSlots.missingSlots()
                    .stream()
                    .filter(i -> i < inputViews.size())
                    .map(inputViews::get)
                    .toList();
            return helper.createUserErrorForMissingSlots(ItemModText.NO_ITEMS.text(), views);
        }

        if (doTransfer) {
            CraftingHelper.performTransfer(menu, holder.id(), recipe, Screen.hasControlDown());
        } else if (missingSlots.anyMissingOrCraftable()) {
            return new MissingIngredientsError(missingSlots, inputViews);
        }

        return null;
    }

    private record MissingIngredientsError(CraftingTermMenu.MissingIngredientSlots missingSlots,
            List<IRecipeSlotView> inputViews) implements IRecipeTransferError {
        @Override
        public Type getType() {
            return Type.COSMETIC;
        }

        @Override
        public int getButtonHighlightColor() {
            return missingSlots.anyMissing() ? ORANGE_PLUS_BUTTON_COLOR : BLUE_PLUS_BUTTON_COLOR;
        }

        @Override
        public void getTooltip(ITooltipBuilder tooltip) {
            tooltip.addAll(TransferHelper.createCraftingTooltip(missingSlots, Screen.hasControlDown(), true));
        }

        @Override
        public void showError(GuiGraphics guiGraphics, int mouseX, int mouseY, IRecipeSlotsView recipeSlotsView,
                int recipeX, int recipeY) {
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(recipeX, recipeY, 0);
            for (int i = 0; i < inputViews.size(); i++) {
                if (missingSlots.missingSlots().contains(i)) {
                    inputViews.get(i).drawHighlight(guiGraphics, RED_SLOT_HIGHLIGHT_COLOR);
                } else if (missingSlots.craftableSlots().contains(i)) {
                    inputViews.get(i).drawHighlight(guiGraphics, BLUE_SLOT_HIGHLIGHT_COLOR);
                }
            }
            poseStack.popPose();
        }
    }
}
