package appeng.integration.modules.jei;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientType;

/**
 * For the fluid ingredient of JEI's version for each loader.
 */
class FluidBlockIngredientRenderer implements IIngredientRenderer<Object> {
    static IIngredientType<Object> TYPE;

    @Override
    public void render(GuiGraphics guiGraphics, Object ingredient) {
        throw new AssertionError();
    }

    @Override
    public List<Component> getTooltip(Object ingredient, TooltipFlag tooltipFlag) {
        throw new AssertionError();
    }
}
