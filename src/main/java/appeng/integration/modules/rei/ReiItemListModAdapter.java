package appeng.integration.modules.rei;

import java.util.Objects;

import com.google.common.base.Strings;

import me.shedaniel.rei.api.client.REIRuntime;

import appeng.integration.abstraction.ItemListModAdapter;

class ReiItemListModAdapter implements ItemListModAdapter {

    private final REIRuntime runtime;

    ReiItemListModAdapter() {
        this.runtime = Objects.requireNonNull(REIRuntime.getInstance(), "REI helper was null");
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getShortName() {
        return "REI";
    }

    @Override
    public String getSearchText() {
        var searchField = this.runtime.getSearchTextField();
        if (searchField == null) {
            return "";
        }
        return Strings.nullToEmpty(searchField.getText());
    }

    @Override
    public void setSearchText(String text) {
        var searchField = this.runtime.getSearchTextField();
        if (searchField != null) {
            searchField.setText(text);
        }
    }

    @Override
    public String getHoveredIngredientName() {
        var overlay = runtime.getOverlay().orElse(null);
        if (overlay == null) {
            return null;
        }
        var stack = overlay.getEntryList().getFocusedStack();
        if (stack.isEmpty()) {
            var favorite = overlay.getFavoritesList().map(list -> list.getFocusedStack()).orElse(null);
            if (favorite == null || favorite.isEmpty()) {
                return null;
            }
            stack = favorite;
        }
        return stack.asFormattedText().getString();
    }

    @Override
    public boolean hasSearchFocus() {
        var searchField = this.runtime.getSearchTextField();
        return searchField != null && searchField.isFocused();
    }
}
