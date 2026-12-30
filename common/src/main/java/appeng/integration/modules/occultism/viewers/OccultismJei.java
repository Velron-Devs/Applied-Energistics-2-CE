package appeng.integration.modules.occultism.viewers;

import java.util.Objects;
import java.util.Optional;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.integration.jei.impl.JeiRecipeTypes;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;

import appeng.core.AppEng;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;
import appeng.integration.modules.occultism.summoner.SummonerMenu;

/**
 * Only call this with Occultism.
 */
public final class OccultismJei {
    private static final RecipeType<ChamberLevel> CHAMBER_LEVELS = RecipeType.create(AppEng.MOD_ID,
            ChamberLevel.ID.getPath(), ChamberLevel.class);

    private OccultismJei() {
    }

    public static void registerSubtypes(ISubtypeRegistration registration) {
        for (var machine : OccultismContent.SPIRIT_MACHINES.values()) {
            registration.registerSubtypeInterpreter(machine.asItem(), new ISubtypeInterpreter<ItemStack>() {
                @Nullable
                @Override
                public Object getSubtypeData(ItemStack stack, UidContext context) {
                    var spirit = stack.get(OccultismContent.CAPTURED_SPIRIT);
                    return spirit == null ? null : spirit.type();
                }

                @SuppressWarnings("removal")
                @Override
                public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
                    return Objects.toString(getSubtypeData(stack, context), "");
                }
            });
        }
    }

    public static void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new Category(registration.getJeiHelpers().getGuiHelper()));
    }

    public static void registerRecipes(IRecipeRegistration registration) {
        var level = Minecraft.getInstance().level;
        if (level != null) {
            registration.addRecipes(CHAMBER_LEVELS, ChamberLevel.getAll(level));
        }
    }

    public static void registerCatalysts(IRecipeCatalystRegistration registration) {
        for (var chamber : OccultismContent.RITUAL_CHAMBERS.values()) {
            registration.addRecipeCatalyst(chamber.stack(), CHAMBER_LEVELS);
        }
        registration.addRecipeCatalyst(OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID).stack(),
                JeiRecipeTypes.RITUAL, JeiRecipeTypes.SPIRIT_FIRE);
        registration.addRecipeCatalyst(OccultismContent.SUMMONER.stack(), JeiRecipeTypes.RITUAL);
        var machines = OccultismContent.SPIRIT_MACHINES;
        registration.addRecipeCatalyst(machines.get(SpiritMachineKind.MILL).stack(), JeiRecipeTypes.CRUSHING);
        registration.addRecipeCatalyst(machines.get(SpiritMachineKind.FURNACE).stack(), RecipeTypes.SMELTING,
                RecipeTypes.BLASTING, RecipeTypes.SMOKING, RecipeTypes.CAMPFIRE_COOKING);
        registration.addRecipeCatalyst(machines.get(SpiritMachineKind.CRYSTALLIZER).stack(),
                JeiRecipeTypes.CRYSTALLIZE);
        registration.addRecipeCatalyst(machines.get(SpiritMachineKind.TRADER).stack(), JeiRecipeTypes.SPIRIT_TRADE);
    }

    public static void registerTransfer(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(new Transfer(registration.getTransferHelper()), JeiRecipeTypes.RITUAL);
    }

    private static class Category implements IRecipeCategory<ChamberLevel> {
        private final IDrawable icon;

        Category(IGuiHelper helper) {
            icon = helper.createDrawableItemLike(OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.MARID));
        }

        @Override
        public RecipeType<ChamberLevel> getRecipeType() {
            return CHAMBER_LEVELS;
        }

        @Override
        public Component getTitle() {
            return OccultismText.ViewerCategory.text();
        }

        @Override
        public IDrawable getIcon() {
            return icon;
        }

        @Override
        public int getWidth() {
            return ChamberLevel.WIDTH;
        }

        @Override
        public int getHeight() {
            return ChamberLevel.HEIGHT;
        }

        @Override
        public void setRecipe(IRecipeLayoutBuilder builder, ChamberLevel recipe, IFocusGroup focuses) {
            for (var entry : recipe.getEntries()) {
                builder.addSlot(entry.input() ? RecipeIngredientRole.INPUT : RecipeIngredientRole.OUTPUT,
                        entry.x() + 1, entry.y() + 1).setStandardSlotBackground().addItemStack(entry.stack())
                        .addRichTooltipCallback((slot, tooltip) -> tooltip.add(entry.hint()));
            }
        }

        @Override
        public void draw(ChamberLevel recipe, IRecipeSlotsView slots, GuiGraphics guiGraphics, double mouseX,
                double mouseY) {
            var font = Minecraft.getInstance().font;
            guiGraphics.drawString(font, recipe.getTitle(font), 0, 0, ChamberLevel.TITLE_COLOR, false);
            guiGraphics.drawString(font, recipe.getRequirement(), 0, 10, ChamberLevel.TEXT_COLOR, false);
            guiGraphics.drawString(font, recipe.getResultsLabel(), 0, recipe.getResultsLabelY(),
                    ChamberLevel.TEXT_COLOR, false);
        }
    }

    private record Transfer(IRecipeTransferHandlerHelper helper)
            implements
                IRecipeTransferHandler<SummonerMenu, RecipeHolder<RitualRecipe>> {
        @Override
        public Class<? extends SummonerMenu> getContainerClass() {
            return SummonerMenu.class;
        }

        @Override
        public Optional<MenuType<SummonerMenu>> getMenuType() {
            return Optional.of(SummonerMenu.TYPE);
        }

        @Override
        public RecipeType<RecipeHolder<RitualRecipe>> getRecipeType() {
            return JeiRecipeTypes.RITUAL;
        }

        @Nullable
        @Override
        public IRecipeTransferError transferRecipe(SummonerMenu menu, RecipeHolder<RitualRecipe> recipe,
                IRecipeSlotsView slots, Player player, boolean maxTransfer, boolean doTransfer) {
            var problem = SummonRequest.getProblem(menu, recipe.id());
            if (problem != null) {
                return helper.createUserErrorWithTooltip(problem.text());
            }
            if (doTransfer) {
                SummonRequest.send(menu, recipe.id(), maxTransfer);
            }
            return null;
        }
    }
}
