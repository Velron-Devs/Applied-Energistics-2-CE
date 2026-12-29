/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.client.gui.upload;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import appeng.client.gui.me.items.PatternEncodingTermScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.StyleManager;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.AETextField;
import appeng.core.AEConfig;
import appeng.core.localization.UploadText;
import appeng.core.network.clientbound.PatternProviderListPacket;

/**
 * Picks the pattern provider the encoded pattern is uploaded to. Providers with the same name are listed once, and
 * right-clicking an entry pins it to the top.
 */
public class ProviderSelectScreen extends Screen {
    private static final int BUTTON_HEIGHT = 20;
    private static final int ENTRY_GAP = 5;
    private static final int ENTRY_WIDTH = 240;
    private static final int FIELD_WIDTH = 140;
    private static final int FIELD_HEIGHT = 12;

    private final PatternEncodingTermScreen<?> parent;
    private final ScreenStyle style = StyleManager.loadStyleDoc("/screens/common/common.json");
    private final List<Group> groups;
    private final List<Group> filtered = new ArrayList<>();
    private final List<Button> entryButtons = new ArrayList<>();
    private AETextField searchField;
    private AETextField mappingField;
    private String query;
    private int page;
    private int pageSize = 6;
    private boolean refreshPending;

    private ProviderSelectScreen(PatternEncodingTermScreen<?> parent, List<Group> groups, String query) {
        super(UploadText.ProviderTitle.text());
        this.parent = parent;
        this.groups = groups;
        this.query = query;
        applyFilter();
    }

    /**
     * Shows the providers sent by the server, or uploads right away if auto upload is on and the recipe matches exactly
     * one of them.
     */
    public static void open(int containerId, List<PatternProviderListPacket.Entry> providers) {
        var minecraft = Minecraft.getInstance();
        if (!(minecraft.screen instanceof PatternEncodingTermScreen<?> parent)
                || parent.getMenu().containerId != containerId) {
            return;
        }

        var grouped = new LinkedHashMap<String, Group>();
        for (int i = 0; i < providers.size(); i++) {
            var entry = providers.get(i);
            var group = grouped.computeIfAbsent(entry.name().getString(), Group::new);
            group.add(i, entry.emptySlots());
        }

        var preset = RecipeSearchKey.consume();
        var screen = new ProviderSelectScreen(parent, List.copyOf(grouped.values()), preset);
        if (AEConfig.instance().isPatternUploadAuto() && !preset.isEmpty() && screen.filtered.size() == 1) {
            parent.getMenu().autoUploadPattern(screen.filtered.getFirst().index);
        } else {
            minecraft.setScreen(screen);
        }
    }

    private void applyFilter() {
        var term = UploadPreferences.resolveSearchTerm(query).toLowerCase(Locale.ROOT);
        filtered.clear();
        for (var group : groups) {
            if (group.name.toLowerCase(Locale.ROOT).contains(term)) {
                filtered.add(group);
            }
        }
        filtered.sort(Comparator
                .<Group, Boolean>comparing(group -> !UploadPreferences.isPinned(group.name))
                .thenComparing(group -> group.name, String.CASE_INSENSITIVE_ORDER));
    }

    @Override
    protected void init() {
        boolean searchFocused = searchField == null || searchField.isFocused();
        boolean mappingFocused = mappingField != null && mappingField.isFocused();
        var mappingValue = mappingField == null ? "" : mappingField.getValue();
        entryButtons.clear();

        int centerX = width / 2;
        int entryHeight = BUTTON_HEIGHT + ENTRY_GAP;
        pageSize = Math.max(2, (height - 140) / entryHeight);
        page = Math.min(page, Math.max(0, (filtered.size() - 1) / pageSize));
        int startY = Math.max(30, (height - pageSize * entryHeight - 100) / 2 + 25);

        searchField = new AETextField(style, font, centerX - FIELD_WIDTH / 2, startY - 20, FIELD_WIDTH, FIELD_HEIGHT);
        searchField.setBordered(false);
        searchField.setMaxLength(256);
        searchField.setPlaceholder(UploadText.Search.text());
        searchField.setValue(query);
        searchField.setResponder(value -> {
            if (!value.equals(query)) {
                query = value;
                page = 0;
                applyFilter();
                refreshPending = true;
            }
        });
        addRenderableWidget(searchField);

        int start = page * pageSize;
        for (int i = start; i < Math.min(start + pageSize, filtered.size()); i++) {
            var group = filtered.get(i);
            var button = new AE2Button(centerX - ENTRY_WIDTH / 2, startY + (i - start) * entryHeight, ENTRY_WIDTH,
                    BUTTON_HEIGHT, Component.literal(group.label()), ignored -> choose(group));
            entryButtons.add(button);
            addRenderableWidget(button);
        }

        int y = startY + pageSize * entryHeight;
        var previous = new AE2Button(centerX - 60, y, 20, BUTTON_HEIGHT, Component.literal("<"),
                ignored -> changePage(-1));
        var next = new AE2Button(centerX + 40, y, 20, BUTTON_HEIGHT, Component.literal(">"),
                ignored -> changePage(1));
        previous.active = page > 0;
        next.active = (page + 1) * pageSize < filtered.size();
        addRenderableWidget(previous);
        addRenderableWidget(next);

        y += entryHeight;
        mappingField = new AETextField(style, font, centerX - ENTRY_WIDTH / 2, y + 4, FIELD_WIDTH, FIELD_HEIGHT);
        mappingField.setBordered(false);
        mappingField.setMaxLength(256);
        mappingField.setPlaceholder(UploadText.MappingValue.text());
        mappingField.setValue(mappingValue);
        addRenderableWidget(mappingField);
        addRenderableWidget(new AE2Button(centerX - ENTRY_WIDTH / 2 + FIELD_WIDTH + 5, y,
                ENTRY_WIDTH - FIELD_WIDTH - 5, BUTTON_HEIGHT, UploadText.MappingAdd.text(), ignored -> addMapping()));

        y += entryHeight;
        var autoUpload = new AE2Button(centerX - ENTRY_WIDTH / 2, y, 100, BUTTON_HEIGHT, autoUploadLabel(),
                button -> {
                    AEConfig.instance().setPatternUploadAuto(!AEConfig.instance().isPatternUploadAuto());
                    button.setMessage(autoUploadLabel());
                });
        autoUpload.setTooltip(Tooltip.create(UploadText.AutoUploadTooltip.text()));
        addRenderableWidget(autoUpload);
        addRenderableWidget(new AE2Button(centerX - ENTRY_WIDTH / 2 + 105, y, 75, BUTTON_HEIGHT,
                UploadText.MappingManagement.text(),
                ignored -> minecraft.setScreen(new RecipeTypeMappingScreen(this))));
        var cancel = new AE2Button(centerX - ENTRY_WIDTH / 2 + 185, y, 55, BUTTON_HEIGHT,
                Component.translatable("gui.cancel"), ignored -> onClose());
        cancel.setTooltip(Tooltip.create(UploadText.BackTooltip.text()));
        addRenderableWidget(cancel);

        if (searchFocused) {
            setFocused(searchField);
        } else if (mappingFocused) {
            setFocused(mappingField);
        }
    }

    private static Component autoUploadLabel() {
        return UploadText.AutoUpload
                .text((AEConfig.instance().isPatternUploadAuto() ? UploadText.On : UploadText.Off).text());
    }

    private void choose(Group group) {
        onClose();
        parent.getMenu().uploadPattern(group.index);
    }

    private void changePage(int delta) {
        int nextPage = page + delta;
        if (nextPage >= 0 && nextPage * pageSize < filtered.size()) {
            page = nextPage;
            refreshPending = true;
        }
    }

    /**
     * Maps what is being searched to the entered search term.
     */
    private void addMapping() {
        var value = mappingField.getValue().trim();
        if (UploadPreferences.putMapping(query.trim(), value)) {
            searchField.setValue(value);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 1) {
            if (searchField.isMouseOver(mouseX, mouseY)) {
                searchField.setValue("");
                return true;
            }
            for (int i = 0; i < entryButtons.size(); i++) {
                if (entryButtons.get(i).isMouseOver(mouseX, mouseY)) {
                    UploadPreferences.togglePinned(filtered.get(page * pageSize + i).name);
                    applyFilter();
                    refreshPending = true;
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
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
    public void onClose() {
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, searchField.getY() - 16, 0xFFFFFFFF);
        if (filtered.isEmpty()) {
            graphics.drawCenteredString(font, (groups.isEmpty() ? UploadText.NoProviders : UploadText.NoMatch).text(),
                    width / 2, height / 2, 0xFFFFFFFF);
        }
    }

    private static final class Group {
        private final String name;
        /** Index of the provider of this group with the most free slots. */
        private int index;
        private int mostSlots;
        private int totalSlots;
        private int count;

        private Group(String name) {
            this.name = name;
        }

        private void add(int providerIndex, int emptySlots) {
            totalSlots += emptySlots;
            count++;
            if (emptySlots > mostSlots) {
                index = providerIndex;
                mostSlots = emptySlots;
            }
        }

        private String label() {
            var prefix = UploadPreferences.isPinned(name) ? "★ " : "";
            return prefix + name + "  (" + totalSlots + ")  x" + count;
        }
    }
}
