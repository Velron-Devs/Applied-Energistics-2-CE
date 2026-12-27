package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.renderer.Rect2i;

import mezz.jei.api.gui.handlers.IGhostIngredientHandler;
import mezz.jei.api.ingredients.ITypedIngredient;

import appeng.client.gui.AEBaseScreen;
import appeng.integration.modules.itemlists.DropTarget;
import appeng.integration.modules.itemlists.DropTargets;

/**
 * Allows dragging ingredients from the JEI panel onto filter slots (interfaces, storage buses, etc.).
 */
@SuppressWarnings("rawtypes")
class AeGhostIngredientHandler implements IGhostIngredientHandler<AEBaseScreen> {
    @Override
    public <I> List<Target<I>> getTargetsTyped(AEBaseScreen screen, ITypedIngredient<I> ingredient, boolean doStart) {
        var result = new ArrayList<Target<I>>();

        var stack = JeiStackHelper.toGenericStack(ingredient);
        if (stack == null) {
            return result;
        }

        for (var dropTarget : DropTargets.getTargets(screen)) {
            if (dropTarget.canDrop(stack)) {
                result.add(createTarget(dropTarget, () -> dropTarget.drop(stack)));
            }
        }
        return result;
    }

    private static <I> Target<I> createTarget(DropTarget dropTarget, Runnable onDrop) {
        return new Target<>() {
            @Override
            public Rect2i getArea() {
                return dropTarget.area();
            }

            @Override
            public void accept(I ignored) {
                onDrop.run();
            }
        };
    }

    @Override
    public void onComplete() {
    }
}
