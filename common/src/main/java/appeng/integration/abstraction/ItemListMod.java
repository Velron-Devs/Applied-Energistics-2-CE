package appeng.integration.abstraction;

import java.util.List;

import com.google.common.base.Strings;

import org.jetbrains.annotations.Nullable;

import appeng.api.stacks.GenericStack;

/**
 * Abstraction for accessing functionality of mods like JEI/REI/EMI.
 */
public class ItemListMod {

    private static ItemListModAdapter adapter = ItemListModAdapter.none();

    private ItemListMod() {
    }

    /**
     * @return True when an item-list mod like JEI/REI is active.
     */
    public static boolean isEnabled() {
        return adapter.isEnabled();
    }

    /**
     * @return The name of the item-list mod that is present.
     */
    public static String getShortName() {
        return adapter.getShortName();
    }

    public static String getSearchText() {
        return Strings.nullToEmpty(adapter.getSearchText());
    }

    public static void setSearchText(String text) {
        adapter.setSearchText(Strings.nullToEmpty(text));
    }

    public static boolean hasSearchFocus() {
        return adapter.hasSearchFocus();
    }

    /**
     * @return The name of the ingredient under the mouse cursor in the item list or bookmarks, or null.
     */
    @Nullable
    public static String getHoveredIngredientName() {
        return adapter.getHoveredIngredientName();
    }

    public static boolean hasBookmarks() {
        return adapter.hasBookmarks();
    }

    public static List<GenericStack> getBookmarks() {
        return adapter.getBookmarks();
    }

    public static void setAdapter(ItemListModAdapter adapter) {
        ItemListMod.adapter = adapter;
    }
}
