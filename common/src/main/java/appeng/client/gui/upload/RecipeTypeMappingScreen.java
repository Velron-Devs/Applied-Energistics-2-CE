/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.client.gui.upload;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.StyleManager;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.AETextField;
import appeng.core.localization.UploadText;

/**
 * Manages the mappings from recipe types, or category titles, to provider search terms.
 */
public class RecipeTypeMappingScreen extends Screen {
    private static final int ROW_HEIGHT = 22;
    private static final int BUTTON_HEIGHT = 20;
    private static final int FIELD_HEIGHT = 12;

    private final Screen parent;
    private final ScreenStyle style = StyleManager.loadStyleDoc("/screens/common/common.json");
    private final List<Map.Entry<String, String>> filtered = new ArrayList<>();
    private AETextField filterField;
    private AETextField keyField;
    private AETextField valueField;
    @Nullable
    private String selectedKey;
    private Component status = Component.empty();
    private int statusColor;
    private int page;
    private int pageSize = 6;
    private boolean refreshPending;

    RecipeTypeMappingScreen(Screen parent) {
        super(UploadText.MappingTitle.text());
        this.parent = parent;
        UploadPreferences.reload();
    }

    private void applyFilter() {
        var query = filterField == null ? "" : filterField.getValue().trim().toLowerCase(Locale.ROOT);
        filtered.clear();
        for (var mapping : UploadPreferences.mappings().entrySet()) {
            if (mapping.getKey().toLowerCase(Locale.ROOT).contains(query)
                    || mapping.getValue().toLowerCase(Locale.ROOT).contains(query)) {
                filtered.add(Map.entry(mapping.getKey(), mapping.getValue()));
            }
        }
    }

    @Override
    protected void init() {
        var focused = getFocused();
        boolean filterFocused = focused != null && focused == filterField;
        boolean keyFocused = focused != null && focused == keyField;
        boolean valueFocused = focused != null && focused == valueField;
        applyFilter();

        int panelWidth = Math.min(400, width - 20);
        int left = (width - panelWidth) / 2;
        int top = 10;
        int bottom = height - 10;
        pageSize = Math.max(1, (bottom - top - 140) / ROW_HEIGHT);
        page = Math.min(page, Math.max(0, (filtered.size() - 1) / pageSize));

        filterField = createField(filterField, width / 2 - 70, top + 20, 140, UploadText.MappingFilter);
        filterField.setResponder(value -> {
            page = 0;
            refreshPending = true;
        });

        int inputWidth = (panelWidth - 70) / 2;
        keyField = createField(keyField, left, top + 40, inputWidth, UploadText.MappingKey);
        valueField = createField(valueField, left + inputWidth + 5, top + 40, inputWidth, UploadText.MappingValue);
        addRenderableWidget(new AE2Button(left + inputWidth * 2 + 10, top + 36, panelWidth - inputWidth * 2 - 10,
                BUTTON_HEIGHT, UploadText.MappingSave.text(), ignored -> save()));

        int start = page * pageSize;
        for (int i = start; i < Math.min(start + pageSize, filtered.size()); i++) {
            var mapping = filtered.get(i);
            var prefix = mapping.getKey().equals(selectedKey) ? "▶ " : "";
            addRenderableWidget(new AE2Button(left, top + 62 + (i - start) * ROW_HEIGHT, panelWidth, BUTTON_HEIGHT,
                    Component.literal(prefix + mapping.getKey() + "  →  " + mapping.getValue()),
                    ignored -> select(mapping.getKey(), mapping.getValue())));
        }

        var previous = new AE2Button(width / 2 - 102, bottom - 46, 24, BUTTON_HEIGHT, Component.literal("<"),
                ignored -> changePage(-1));
        var next = new AE2Button(width / 2 + 78, bottom - 46, 24, BUTTON_HEIGHT, Component.literal(">"),
                ignored -> changePage(1));
        previous.active = page > 0;
        next.active = (page + 1) * pageSize < filtered.size();
        addRenderableWidget(previous);
        addRenderableWidget(next);

        int actionWidth = (panelWidth - 15) / 4;
        int actionY = bottom - 22;
        addRenderableWidget(new AE2Button(left, actionY, actionWidth, BUTTON_HEIGHT, UploadText.MappingNew.text(),
                ignored -> select(null, "")));
        var delete = new AE2Button(left + actionWidth + 5, actionY, actionWidth, BUTTON_HEIGHT,
                UploadText.MappingDelete.text(), ignored -> delete());
        delete.active = selectedKey != null;
        addRenderableWidget(delete);
        addRenderableWidget(new AE2Button(left + (actionWidth + 5) * 2, actionY, actionWidth, BUTTON_HEIGHT,
                UploadText.MappingReload.text(), ignored -> {
                    UploadPreferences.reload();
                    setStatus(UploadText.MappingReloaded, 0xFF55FF55);
                }));
        addRenderableWidget(new AE2Button(left + (actionWidth + 5) * 3, actionY, actionWidth, BUTTON_HEIGHT,
                Component.translatable("gui.back"), ignored -> onClose()));

        if (filterFocused) {
            setFocused(filterField);
        } else if (keyFocused) {
            setFocused(keyField);
        } else if (valueFocused) {
            setFocused(valueField);
        }
    }

    private AETextField createField(@Nullable AETextField previous, int x, int y, int width, UploadText placeholder) {
        var field = new AETextField(style, font, x, y, width, FIELD_HEIGHT);
        field.setBordered(false);
        field.setMaxLength(256);
        field.setValue(previous == null ? "" : previous.getValue());
        field.setPlaceholder(placeholder.text());
        return addRenderableWidget(field);
    }

    private void select(@Nullable String key, String value) {
        selectedKey = key;
        keyField.setValue(key == null ? "" : key);
        valueField.setValue(value);
        refreshPending = true;
    }

    private void save() {
        var key = keyField.getValue().trim();
        var value = valueField.getValue().trim();
        if (key.isEmpty() || value.isEmpty()) {
            setStatus(UploadText.MappingRequired, 0xFFFF5555);
            return;
        }
        // Renaming a mapping replaces the old entry
        if (selectedKey != null && !selectedKey.equalsIgnoreCase(key)) {
            UploadPreferences.removeMapping(selectedKey);
        }
        if (!UploadPreferences.putMapping(key, value)) {
            setStatus(UploadText.MappingSaveFailed, 0xFFFF5555);
            return;
        }
        selectedKey = key;
        setStatus(UploadText.MappingSaved, 0xFF55FF55);
    }

    private void delete() {
        if (selectedKey == null) {
            return;
        }
        if (!UploadPreferences.removeMapping(selectedKey)) {
            setStatus(UploadText.MappingDeleteFailed, 0xFFFF5555);
            return;
        }
        select(null, "");
        setStatus(UploadText.MappingDeleted, 0xFF55FF55);
    }

    private void changePage(int delta) {
        int nextPage = page + delta;
        if (nextPage >= 0 && nextPage * pageSize < filtered.size()) {
            page = nextPage;
            refreshPending = true;
        }
    }

    private void setStatus(UploadText text, int color) {
        status = text.text();
        statusColor = color;
        refreshPending = true;
    }

    @Override
    public void tick() {
        super.tick();
        if (refreshPending) {
            refreshPending = false;
            rebuildWidgets();
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, 16, 0xFFFFFFFF);
        int pages = Math.max(1, (filtered.size() + pageSize - 1) / pageSize);
        graphics.drawCenteredString(font,
                UploadText.MappingPage.text(filtered.isEmpty() ? 0 : page + 1, pages, filtered.size()),
                width / 2, height - 50, 0xFFB0B0B0);
        graphics.drawCenteredString(font, status, width / 2, height - 68, statusColor);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
