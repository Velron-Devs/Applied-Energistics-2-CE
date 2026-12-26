package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;

import mezz.jei.api.fabric.constants.FabricTypes;
import mezz.jei.api.fabric.ingredients.fluids.IJeiFluidIngredient;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientType;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AEFluidKey;
import appeng.integration.modules.itemlists.FluidBlockRendering;

/**
 * Renders a fluid as a block placed in the world.
 */
class FluidBlockIngredientRenderer implements IIngredientRenderer<IJeiFluidIngredient> {
    static final IIngredientType<IJeiFluidIngredient> TYPE = FabricTypes.FLUID_STACK;

    @Override
    public void render(GuiGraphics guiGraphics, IJeiFluidIngredient ingredient) {
        FluidBlockRendering.render(guiGraphics, ingredient.getFluidVariant().getFluid(), 0, 0, 16, 16);
    }

    @Override
    public List<Component> getTooltip(IJeiFluidIngredient ingredient, TooltipFlag tooltipFlag) {
        var key = AEFluidKey.of(ingredient.getFluidVariant());
        return key != null ? new ArrayList<>(AEKeyRendering.getTooltip(key)) : new ArrayList<>();
    }
}
