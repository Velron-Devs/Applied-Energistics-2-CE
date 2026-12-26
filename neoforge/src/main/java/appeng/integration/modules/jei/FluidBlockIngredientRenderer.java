package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.fluids.FluidStack;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.neoforge.NeoForgeTypes;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEFluidKey;
import appeng.integration.modules.itemlists.FluidBlockRendering;

/**
 * Renders a fluid as a block placed in the world.
 */
class FluidBlockIngredientRenderer implements IIngredientRenderer<FluidStack> {
    static final IIngredientType<FluidStack> TYPE = NeoForgeTypes.FLUID_STACK;

    @Override
    public void render(GuiGraphics guiGraphics, FluidStack ingredient) {
        FluidBlockRendering.render(guiGraphics, ingredient.getFluid(), 0, 0, 16, 16);
    }

    @Override
    public List<Component> getTooltip(FluidStack ingredient, TooltipFlag tooltipFlag) {
        var key = AEFluidKey.of(ingredient);
        return key != null ? new ArrayList<>(AEKeyRendering.getTooltip(key)) : new ArrayList<>();
    }
}
