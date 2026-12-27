package appeng.integration.abstraction;

import java.util.List;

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
