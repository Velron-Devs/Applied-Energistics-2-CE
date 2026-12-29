package appeng.integration.modules.jei;

import java.util.List;

import com.google.common.base.Strings;

import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.runtime.IJeiRuntime;

import appeng.api.stacks.GenericStack;
import appeng.integration.abstraction.ItemListModAdapter;

class JeiItemListModAdapter implements ItemListModAdapter {
    private final IJeiRuntime runtime;
    private final JeiBookmarks bookmarks;

    JeiItemListModAdapter(IJeiRuntime runtime) {
        this.runtime = runtime;
        this.bookmarks = new JeiBookmarks(runtime);
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getShortName() {
        return "JEI";
    }

    @Override
    public String getSearchText() {
        return Strings.nullToEmpty(runtime.getIngredientFilter().getFilterText());
    }

    @Override
    public void setSearchText(String text) {
        runtime.getIngredientFilter().setFilterText(Strings.nullToEmpty(text));
    }

    @Override
    public String getHoveredIngredientName() {
        return runtime.getIngredientListOverlay().getIngredientUnderMouse()
                .or(() -> runtime.getBookmarkOverlay().getIngredientUnderMouse())
                .map(this::getDisplayName)
                .orElse(null);
    }

    private <T> String getDisplayName(ITypedIngredient<T> ingredient) {
        return runtime.getIngredientManager().getIngredientHelper(ingredient.getType())
                .getDisplayName(ingredient.getIngredient());
    }

    @Override
    public boolean hasSearchFocus() {
        return runtime.getIngredientListOverlay().hasKeyboardFocus();
    }

    @Override
    public boolean hasBookmarks() {
        return bookmarks.isAvailable();
    }

    @Override
    public List<GenericStack> getBookmarks() {
        return bookmarks.read();
    }
}
