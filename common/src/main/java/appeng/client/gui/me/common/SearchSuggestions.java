package appeng.client.gui.me.common;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;

import appeng.client.ClientWorldData;
import appeng.client.gui.widgets.AETextField;
import appeng.crafting.pattern.PatternInputTags;
import appeng.util.Platform;

/**
 * The dropdown below the search field of a terminal, which shows recent searches and completes item names, @mods and
 * #tags from the contents of the network.
 */
final class SearchSuggestions {
    private static final int MAX_ROWS = 8;
    private static final int MAX_HISTORY_MATCHES = 3;
    private static final int ROW_HEIGHT = 11;
    private static final int MAX_WIDTH = 180;

    private record Suggestion(String label, String value, boolean history) {
    }

    private final AETextField field;
    private final Repo repo;
    private final List<Suggestion> suggestions = new ArrayList<>();
    private boolean open;
    private int selected = -1;
    @Nullable
    private String computedFor;
    /**
     * Candidates collected from the network, cached while the dropdown is open.
     */
    @Nullable
    private List<String> names;
    @Nullable
    private List<String> mods;
    @Nullable
    private List<String> tags;
    @Nullable
    private Rect2i area;
    /**
     * True if the player changed the search text and it was not yet added to the history.
     */
    private boolean dirty;

    SearchSuggestions(AETextField field, Repo repo) {
        this.field = field;
        this.repo = repo;
    }

    void userChangedText() {
        dirty = true;
        open();
    }

    void open() {
        if (!open) {
            open = true;
            names = null;
            mods = null;
            tags = null;
        }
        computedFor = null;
        refresh();
    }

    void close() {
        open = false;
        selected = -1;
        area = null;
    }

    boolean isOpen() {
        return open && field.isFocused() && field.isVisible() && !suggestions.isEmpty();
    }

    /**
     * Adds the current search to the history if the player entered it.
     */
    void commit() {
        if (dirty) {
            ClientWorldData.addSearch(field.getValue());
            dirty = false;
        }
    }

    void tick() {
        if (!field.isFocused()) {
            commit();
            close();
        }
    }

    private void refresh() {
        var text = field.getValue();
        if (text.equals(computedFor)) {
            return;
        }
        computedFor = text;
        selected = -1;
        suggestions.clear();

        if (text.isBlank()) {
            for (var search : ClientWorldData.getSearchHistory()) {
                add(new Suggestion(search, search, true));
            }
            return;
        }

        int tokenStart = Math.max(text.lastIndexOf(' '), text.lastIndexOf('|')) + 1;
        var prefix = text.substring(0, tokenStart);
        var token = text.substring(tokenStart).toLowerCase(Locale.ROOT);

        if (token.startsWith("@")) {
            var term = token.substring(1);
            for (var modId : getMods()) {
                var modName = Platform.getModName(modId);
                if (modId.contains(term) || modName.toLowerCase(Locale.ROOT).contains(term)) {
                    add(new Suggestion("@" + modId + " (" + modName + ")", prefix + "@" + modId, false));
                }
            }
        } else if (token.startsWith("#")) {
            var term = token.substring(1);
            getTags().stream()
                    .filter(tag -> tag.contains(term))
                    // Prefer tags whose path starts with the typed text
                    .sorted(Comparator.comparing(tag -> !tag.substring(tag.indexOf(':') + 1).startsWith(term)))
                    .limit(MAX_ROWS)
                    .forEach(tag -> add(new Suggestion("#" + tag, prefix + "#" + tag, false)));
        } else {
            var lower = text.toLowerCase(Locale.ROOT);
            ClientWorldData.getSearchHistory().stream()
                    .filter(search -> search.toLowerCase(Locale.ROOT).startsWith(lower))
                    .limit(MAX_HISTORY_MATCHES)
                    .forEach(search -> add(new Suggestion(search, search, true)));
            getNames().stream()
                    .filter(name -> name.toLowerCase(Locale.ROOT).contains(lower))
                    .sorted(Comparator.comparing(name -> !name.toLowerCase(Locale.ROOT).startsWith(lower)))
                    .limit(MAX_ROWS)
                    .forEach(name -> add(new Suggestion(name, name, false)));
        }
    }

    private void add(Suggestion suggestion) {
        if (suggestions.size() < MAX_ROWS && !suggestion.value().equalsIgnoreCase(field.getValue())
                && suggestions.stream().noneMatch(s -> s.value().equalsIgnoreCase(suggestion.value()))) {
            suggestions.add(suggestion);
        }
    }

    private List<String> getNames() {
        if (names == null) {
            var result = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
            for (var entry : repo.getAllEntries()) {
                var name = entry.getWhat().getDisplayName().getString();
                // These would be interpreted as search operators
                if (!name.startsWith("@") && !name.startsWith("#") && !name.startsWith("$")
                        && !name.startsWith("*") && !name.contains("|")) {
                    result.add(name);
                }
            }
            names = List.copyOf(result);
        }
        return names;
    }

    private List<String> getMods() {
        if (mods == null) {
            var result = new TreeSet<String>();
            for (var entry : repo.getAllEntries()) {
                result.add(entry.getWhat().getModId());
            }
            mods = List.copyOf(result);
        }
        return mods;
    }

    private List<String> getTags() {
        if (tags == null) {
            var result = new TreeSet<String>();
            for (var entry : repo.getAllEntries()) {
                for (var tag : PatternInputTags.tagsOf(entry.getWhat())) {
                    result.add(tag.toString());
                }
            }
            tags = List.copyOf(result);
        }
        return tags;
    }

    private void accept(int index) {
        var value = suggestions.get(index).value();
        field.setValue(value);
        field.moveCursorToEnd(false);
        dirty = true;
        commit();
        close();
    }

    private void remove(int index) {
        var suggestion = suggestions.get(index);
        if (suggestion.history()) {
            ClientWorldData.removeSearch(suggestion.value());
            computedFor = null;
            refresh();
        }
    }

    /**
     * @return True if the key was used by the dropdown.
     */
    boolean keyPressed(int keyCode) {
        if (!field.isFocused()) {
            return false;
        }

        if (!isOpen()) {
            if (keyCode == GLFW.GLFW_KEY_DOWN) {
                open();
                return true;
            }
            return false;
        }

        switch (keyCode) {
            case GLFW.GLFW_KEY_DOWN -> selected = selected + 1 >= suggestions.size() ? -1 : selected + 1;
            case GLFW.GLFW_KEY_UP -> selected = selected < 0 ? suggestions.size() - 1 : selected - 1;
            case GLFW.GLFW_KEY_TAB -> accept(Math.max(0, selected));
            case GLFW.GLFW_KEY_ESCAPE -> close();
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                if (selected < 0) {
                    return false;
                }
                accept(selected);
            }
            case GLFW.GLFW_KEY_DELETE -> {
                if (selected < 0 || !suggestions.get(selected).history()) {
                    return false;
                }
                remove(selected);
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    /**
     * Refreshes the suggestions after the field handled a key that edits its text.
     */
    void afterEdit() {
        if (open && !field.getValue().equals(computedFor)) {
            dirty = true;
            refresh();
        }
    }

    boolean isMouseOver(double mouseX, double mouseY) {
        return isOpen() && area != null && area.contains((int) mouseX, (int) mouseY);
    }

    /**
     * Left click picks a suggestion, right click removes a recent search.
     */
    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!isMouseOver(mouseX, mouseY)) {
            return false;
        }
        int index = (int) (mouseY - area.getY() - 1) / ROW_HEIGHT;
        if (index >= 0 && index < suggestions.size()) {
            if (button == 0) {
                accept(index);
            } else if (button == 1) {
                remove(index);
            }
        }
        return true;
    }

    void render(GuiGraphics guiGraphics, Font font, int screenWidth, int mouseX, int mouseY) {
        if (open) {
            refresh();
        }
        if (!isOpen()) {
            area = null;
            return;
        }

        var fieldArea = field.getTooltipArea();
        int width = fieldArea.getWidth();
        for (var suggestion : suggestions) {
            width = Math.max(width, font.width(suggestion.label()) + 6);
        }
        width = Math.min(width, MAX_WIDTH);
        int x = Math.max(0, Math.min(fieldArea.getX(), screenWidth - width));
        int y = fieldArea.getY() + fieldArea.getHeight();
        area = new Rect2i(x, y, width, suggestions.size() * ROW_HEIGHT + 2);

        var pose = guiGraphics.pose();
        pose.pushPose();
        pose.translate(0, 0, 350);
        guiGraphics.fill(x, y, x + width, y + area.getHeight(), 0xFF8B8B8B);
        guiGraphics.fill(x + 1, y + 1, x + width - 1, y + area.getHeight() - 1, 0xF0101010);
        for (int i = 0; i < suggestions.size(); i++) {
            var suggestion = suggestions.get(i);
            int rowY = y + 1 + i * ROW_HEIGHT;
            boolean hovered = mouseX >= x && mouseX < x + width && mouseY >= rowY && mouseY < rowY + ROW_HEIGHT;
            if (i == selected || hovered) {
                guiGraphics.fill(x + 1, rowY, x + width - 1, rowY + ROW_HEIGHT, 0x50FFFFFF);
            }
            var label = font.plainSubstrByWidth(suggestion.label(), width - 6);
            guiGraphics.drawString(font, label, x + 3, rowY + 2, suggestion.history() ? 0xFFA0A0A0 : 0xFFFFFFFF,
                    false);
        }
        pose.popPose();
    }
}
