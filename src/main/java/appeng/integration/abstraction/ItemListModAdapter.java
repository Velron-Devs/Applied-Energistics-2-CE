package appeng.integration.abstraction;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import appeng.api.stacks.GenericStack;

public interface ItemListModAdapter {

    boolean isEnabled();

    String getShortName();

    default String getSearchText() {
        return "";
    }

    default void setSearchText(String text) {
    }

    default boolean hasSearchFocus() {
        return false;
    }

    /**
     * @return The name of the ingredient under the mouse cursor in the item list or bookmarks, or null.
     */
    @Nullable
    default String getHoveredIngredientName() {
        return null;
    }

    /**
     * @return True if the bookmarked ingredients can be read.
     */
    default boolean hasBookmarks() {
        return false;
    }

    /**
     * @return The bookmarked items and fluids, in the order of the bookmark list.
     */
    default List<GenericStack> getBookmarks() {
        return List.of();
    }

    static ItemListModAdapter none() {
        return new ItemListModAdapter() {
            @Override
            public boolean isEnabled() {
                return false;
            }

            @Override
            public String getShortName() {
                return "REI/EMI";
            }
        };
    }

}
