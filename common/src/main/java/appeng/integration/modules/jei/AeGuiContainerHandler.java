package appeng.integration.modules.jei;

import java.util.List;
import java.util.Optional;

import net.minecraft.client.renderer.Rect2i;

import mezz.jei.api.gui.builder.IClickableIngredientFactory;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.runtime.IClickableIngredient;

import appeng.client.gui.AEBaseScreen;

/**
 * Exclusion zones and R/U lookup for ingredients shown in AE2 screens.
 */
class AeGuiContainerHandler implements IGuiContainerHandler<AEBaseScreen<?>> {
    @Override
    public List<Rect2i> getGuiExtraAreas(AEBaseScreen<?> screen) {
        return screen.getExclusionZones();
    }

    @Override
    public Optional<? extends IClickableIngredient<?>> getClickableIngredientUnderMouse(
            IClickableIngredientFactory builder, AEBaseScreen<?> screen, double mouseX, double mouseY) {
        var stack = screen.getStackUnderMouse(mouseX, mouseY);
        if (stack != null) {
            return JeiStackHelper.toClickableIngredient(builder, stack.stack(), stack.bounds());
        }
        return Optional.empty();
    }
}
