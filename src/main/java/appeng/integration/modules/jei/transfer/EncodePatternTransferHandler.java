package appeng.integration.modules.jei.transfer;

import static appeng.integration.modules.itemlists.TransferHelper.BLUE_PLUS_BUTTON_COLOR;
import static appeng.integration.modules.itemlists.TransferHelper.BLUE_SLOT_HIGHLIGHT_COLOR;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IUniversalRecipeTransferHandler;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.localization.ItemModText;
import appeng.integration.modules.itemlists.EncodingHelper;
import appeng.integration.modules.itemlists.TransferHelper;
import appeng.integration.modules.jei.JeiStackHelper;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.items.PatternEncodingTermMenu;

/**
 * Encodes patterns in the {@link PatternEncodingTermMenu} from any recipe shown in JEI.
 */
public class EncodePatternTransferHandler<T extends PatternEncodingTermMenu>
        implements IUniversalRecipeTransferHandler<T> {
    private final Class<T> containerClass;
    private final MenuType<T> menuType;
    private final IJeiHelpers jeiHelpers;

    public EncodePatternTransferHandler(Class<T> containerClass, MenuType<T> menuType, IJeiHelpers jeiHelpers) {
        this.containerClass = containerClass;
        this.menuType = menuType;
        this.jeiHelpers = jeiHelpers;
    }

    @Override
    public Class<? extends T> getContainerClass() {
        return containerClass;
    }

    @Override
    public Optional<MenuType<T>> getMenuType() {
        return Optional.of(menuType);
    }

    @Nullable
    @Override
    public IRecipeTransferError transferRecipe(T menu, Object recipeObject, IRecipeSlotsView recipeSlots,
            Player player, boolean maxTransfer, boolean doTransfer) {
        var holder = recipeObject instanceof RecipeHolder<?> recipeHolder ? recipeHolder : null;
        var recipe = holder != null ? holder.value() : null;

        boolean craftingRecipe = EncodingHelper.isSupportedCraftingRecipe(recipe);
        if (craftingRecipe && !recipe.canCraftInDimensions(3, 3)) {
            return jeiHelperError(ItemModText.RECIPE_TOO_LARGE);
        }

        var inputViews = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);

        if (doTransfer) {
            appeng.api.integrations.jei.upload.JeiRecipeCategories.record(recipeObject);
            if (craftingRecipe) {
                EncodingHelper.encodeCraftingRecipe(menu,
                        holder,
                        getCraftingInputs(inputViews),
                        stack -> jeiHelpers.getIngredientVisibility()
                                .isIngredientVisible(VanillaTypes.ITEM_STACK, stack));
            } else {
                EncodingHelper.encodeProcessingRecipe(menu,
                        getProcessingInputs(recipe != null ? recipe : recipeObject, inputViews),
                        getOutputs(recipeSlots));
            }
            return null;
        }

        var repo = menu.getClientRepo();
        if (repo == null) {
            return null;
        }
        var craftableKeys = repo.getAllEntries().stream()
                .filter(GridInventoryEntry::isCraftable)
                .map(GridInventoryEntry::getWhat)
                .collect(Collectors.toSet());
        var craftableViews = inputViews.stream()
                .filter(view -> JeiStackHelper.toGenericStacks(view)
                        .stream()
                        .anyMatch(stack -> craftableKeys.contains(stack.what())))
                .toList();
        return craftableViews.isEmpty() ? null : new CraftableIngredientsHint(craftableViews);
    }

    private static IRecipeTransferError jeiHelperError(ItemModText text) {
        return new IRecipeTransferError() {
            @Override
            public Type getType() {
                return Type.USER_FACING;
            }

            @Override
            public void getTooltip(ITooltipBuilder tooltip) {
                tooltip.add(text.text());
            }
        };
    }

    private static List<List<GenericStack>> getProcessingInputs(Object recipe, List<IRecipeSlotView> inputViews) {
        var compressorInputs = EncodingHelper.compressorInputs(recipe);
        if (compressorInputs != null) {
            return compressorInputs;
        }
        return inputViews.stream().map(JeiStackHelper::toGenericStacks).toList();
    }

    private static List<List<GenericStack>> getCraftingInputs(List<IRecipeSlotView> inputViews) {
        var result = new ArrayList<List<GenericStack>>(9);
        for (int i = 0; i < 9; i++) {
            if (i < inputViews.size()) {
                result.add(JeiStackHelper.toGenericStacks(inputViews.get(i))
                        .stream()
                        .filter(stack -> stack.what() instanceof AEItemKey)
                        .toList());
            } else {
                result.add(List.of());
            }
        }
        return result;
    }

    private static List<GenericStack> getOutputs(IRecipeSlotsView recipeSlots) {
        var result = new ArrayList<GenericStack>();
        for (var view : recipeSlots.getSlotViews(RecipeIngredientRole.OUTPUT)) {
            var stacks = JeiStackHelper.toGenericStacks(view);
            if (!stacks.isEmpty()) {
                result.add(stacks.get(0));
            }
        }
        return result;
    }

    private record CraftableIngredientsHint(List<IRecipeSlotView> craftableViews) implements IRecipeTransferError {
        @Override
        public Type getType() {
            return Type.COSMETIC;
        }

        @Override
        public int getButtonHighlightColor() {
            return BLUE_PLUS_BUTTON_COLOR;
        }

        @Override
        public void getTooltip(ITooltipBuilder tooltip) {
            tooltip.addAll(TransferHelper.createEncodingTooltip(true, true));
        }

        @Override
        public void showError(GuiGraphics guiGraphics, int mouseX, int mouseY, IRecipeSlotsView recipeSlotsView,
                int recipeX, int recipeY) {
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(recipeX, recipeY, 0);
            for (var view : craftableViews) {
                view.drawHighlight(guiGraphics, BLUE_SLOT_HIGHLIGHT_COLOR);
            }
            poseStack.popPose();
        }
    }
}
