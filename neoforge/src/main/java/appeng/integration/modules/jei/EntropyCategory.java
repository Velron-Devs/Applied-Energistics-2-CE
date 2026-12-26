package appeng.integration.modules.jei;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidType;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;

import appeng.core.AppEng;
import appeng.core.localization.ItemModText;
import appeng.integration.modules.emi.EmiText;
import appeng.items.tools.powered.EntropyManipulatorItem;
import appeng.recipes.entropy.EntropyRecipe;

class EntropyCategory extends AbstractCategory<RecipeHolder<EntropyRecipe>> {
    static final RecipeType<RecipeHolder<EntropyRecipe>> TYPE = RecipeType
            .createRecipeHolderType(AppEng.makeId("entropy"));

    private final IDrawable arrow;
    private final IDrawable heatIcon;
    private final IDrawable coolIcon;
    private final IDrawable consumedOverlay;

    EntropyCategory(IGuiHelper helper) {
        super(TYPE, EmiText.CATEGORY_ENTROPY_MANIPULATOR.text(),
                helper.drawableBuilder(AppEng.makeId("textures/item/entropy_manipulator.png"), 0, 0, 16, 16)
                        .setTextureSize(16, 16)
                        .build(),
                130, 50);
        var texture = AppEng.makeId("textures/guis/jei.png");
        this.arrow = helper.getRecipeArrow();
        this.heatIcon = helper.createDrawable(texture, 0, 68, 6, 6);
        this.coolIcon = helper.createDrawable(texture, 6, 68, 6, 6);
        this.consumedOverlay = helper.createDrawable(texture, 0, 52, 16, 16);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<EntropyRecipe> holder, IFocusGroup focuses) {
        var recipe = holder.value();
        var input = recipe.getInput();
        var output = recipe.getOutput();
        var inputBlock = input.block().map(EntropyRecipe.BlockInput::block).orElse(null);
        var inputFluid = input.fluid().map(EntropyRecipe.FluidInput::fluid).orElse(null);
        var outputBlock = output.block().map(EntropyRecipe.BlockOutput::block).orElse(null);
        var outputFluid = output.fluid().map(EntropyRecipe.FluidOutput::fluid).orElse(null);

        int centerX = getWidth() / 2;
        addBlockOrFluid(builder.addInputSlot(centerX - 34, 15), inputBlock, inputFluid);

        int x = centerX + 20;
        if (isConsumed(recipe)) {
            var slot = builder.addOutputSlot(x, 15)
                    .setOverlay(consumedOverlay, 0, 0)
                    .addRichTooltipCallback((view, tooltip) -> tooltip.add(
                            ItemModText.CONSUMED.text().withStyle(ChatFormatting.RED, ChatFormatting.BOLD)));
            addBlockOrFluid(slot, inputBlock, inputFluid);
            x += 18;
        } else if (hasContent(outputBlock, outputFluid)) {
            addBlockOrFluid(builder.addOutputSlot(x, 15), outputBlock, outputFluid);
            x += 18;
        }

        for (var drop : recipe.getDrops()) {
            builder.addOutputSlot(x, 15).addItemStack(drop);
            x += 18;
        }
    }

    @Override
    public void draw(RecipeHolder<EntropyRecipe> holder, IRecipeSlotsView slots, GuiGraphics guiGraphics,
            double mouseX, double mouseY) {
        var recipe = holder.value();
        int centerX = getWidth() / 2;

        var label = switch (recipe.getMode()) {
            case HEAT -> ItemModText.ENTROPY_MANIPULATOR_HEAT.text(EntropyManipulatorItem.ENERGY_PER_USE);
            case COOL -> ItemModText.ENTROPY_MANIPULATOR_COOL.text(EntropyManipulatorItem.ENERGY_PER_USE);
        };
        var interaction = switch (recipe.getMode()) {
            case HEAT -> ItemModText.RIGHT_CLICK.text();
            case COOL -> ItemModText.SHIFT_RIGHT_CLICK.text();
        };

        drawCentered(guiGraphics, label, centerX + 4, 2);
        var font = net.minecraft.client.Minecraft.getInstance().font;
        var icon = switch (recipe.getMode()) {
            case HEAT -> heatIcon;
            case COOL -> coolIcon;
        };
        icon.draw(guiGraphics, centerX + 4 - font.width(label) / 2 - 9, 3);

        arrow.draw(guiGraphics, centerX - 12, 14);
        drawCentered(guiGraphics, interaction, centerX, 38);
    }

    private static boolean isConsumed(EntropyRecipe recipe) {
        var output = recipe.getOutput();
        return output.block().isPresent() && output.block().get().block().defaultBlockState().isAir()
                && (output.fluid().isEmpty() || output.fluid().get().fluid() == Fluids.EMPTY);
    }

    private static boolean hasContent(Block block, Fluid fluid) {
        if (fluid != null) {
            return fluid != Fluids.EMPTY;
        }
        return block != null && !block.asItem().getDefaultInstance().isEmpty();
    }

    private static void addBlockOrFluid(IRecipeSlotBuilder slot, Block block, Fluid fluid) {
        if (fluid != null) {
            // The manipulator may need to be used on the flowing variant, but only the source can be shown
            var source = fluid;
            if (!fluid.isSource(fluid.defaultFluidState()) && fluid instanceof FlowingFluid flowingFluid) {
                source = flowingFluid.getSource();
                slot.addRichTooltipCallback((view, tooltip) -> tooltip.add(
                        ItemModText.FLOWING_FLUID_NAME.text(flowingFluid.getFluidType().getDescription())));
            }
            if (source != Fluids.EMPTY) {
                slot.addFluidStack(source, FluidType.BUCKET_VOLUME);
            }
        } else if (block != null) {
            var stack = block.asItem().getDefaultInstance();
            if (!stack.isEmpty()) {
                slot.addItemStack(stack);
            }
        }
    }
}
