package appeng.integration.modules.jei;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.world.item.ItemStack;

import mezz.jei.api.fabric.ingredients.fluids.IJeiFluidIngredient;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.runtime.IJeiRuntime;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;

/**
 * Reads the bookmark list of JEI. The API does not expose it, so this relies on internals of JEI's GUI module. If they
 * change, bookmarks are no longer available, but nothing else is affected.
 */
final class JeiBookmarks {
    private static final Logger LOG = LoggerFactory.getLogger(JeiBookmarks.class);

    private final IJeiRuntime runtime;
    private boolean broken;

    JeiBookmarks(IJeiRuntime runtime) {
        this.runtime = runtime;
    }

    boolean isAvailable() {
        if (!broken) {
            read();
        }
        return !broken;
    }

    List<GenericStack> read() {
        var result = new ArrayList<GenericStack>();
        if (broken) {
            return result;
        }

        try {
            var overlay = runtime.getBookmarkOverlay();
            var field = overlay.getClass().getDeclaredField("bookmarkList");
            field.setAccessible(true);
            var bookmarkList = field.get(overlay);
            var elements = (List<?>) bookmarkList.getClass().getMethod("getElements").invoke(bookmarkList);
            var getIngredient = Class
                    .forName("mezz.jei.gui.overlay.elements.IElement", false, overlay.getClass().getClassLoader())
                    .getMethod("getTypedIngredient");

            for (var element : elements) {
                var ingredient = (ITypedIngredient<?>) getIngredient.invoke(element);
                var stack = toGenericStack(ingredient.getIngredient());
                if (stack != null) {
                    result.add(stack);
                }
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            broken = true;
            LOG.warn("Cannot read JEI bookmarks, sorting by them is disabled.", e);
            result.clear();
        }
        return result;
    }

    @Nullable
    private static GenericStack toGenericStack(Object ingredient) {
        if (ingredient instanceof ItemStack stack) {
            var wrapped = GenericStack.unwrapItemStack(stack);
            return wrapped != null ? wrapped : GenericStack.fromItemStack(stack);
        } else if (ingredient instanceof IJeiFluidIngredient fluid) {
            var key = AEFluidKey.of(fluid.getFluidVariant());
            return key != null ? new GenericStack(key, fluid.getAmount()) : null;
        }
        return null;
    }
}
