package appeng.client.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import appeng.core.AEConfig;
import appeng.platform.config.ModConfigSpec;
import appeng.platform.config.ModConfigSpec.BooleanValue;
import appeng.platform.config.ModConfigSpec.ConfigValue;
import appeng.platform.config.ModConfigSpec.EnumValue;

/**
 * FABRIC: Edits every value of one config file. Nothing changes until "Done".
 */
class ConfigFileScreen extends Screen {
    private static final int VALUE_WIDTH = 120;
    private static final int RESET_WIDTH = 50;
    private static final int TEXT_COLOR = 0xE0E0E0;
    private static final int ERROR_COLOR = 0xFF5555;

    private final Screen parent;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);
    /**
     * Kept when the window changes its size, with what was already edited.
     */
    private final List<Row> rows = new ArrayList<>();
    private final ModConfigSpec spec;
    @Nullable
    private ValueList list;
    @Nullable
    private Button done;

    ConfigFileScreen(Screen parent, Component title, ModConfigSpec spec) {
        super(title);
        this.parent = parent;
        this.spec = spec;
    }

    @Override
    protected void init() {
        if (rows.isEmpty()) {
            addRows();
        }

        layout.addTitleHeader(title, font);
        list = layout.addToContents(new ValueList());
        var buttons = layout.addToFooter(LinearLayout.horizontal().spacing(8));
        done = buttons.addChild(Button.builder(CommonComponents.GUI_DONE, button -> save()).build());
        buttons.addChild(Button.builder(CommonComponents.GUI_CANCEL, button -> onClose()).build());
        layout.visitWidgets(this::addRenderableWidget);
        repositionElements();
        updateDone();
    }

    @Override
    protected void repositionElements() {
        layout.arrangeElements();
        if (list != null) {
            list.updateSize(width, layout);
        }
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    private void save() {
        for (var row : rows) {
            if (row instanceof ValueRow<?> valueRow) {
                valueRow.apply();
            }
        }
        spec.save();
        AEConfig.instance().onValuesChanged();
        onClose();
    }

    private void updateDone() {
        if (done != null) {
            done.active = rows.stream().allMatch(Row::isValid);
        }
    }

    private void addRows() {
        String section = null;
        for (var value : spec.getValues()) {
            var path = value.getPath();
            var dot = path.lastIndexOf('.');
            var valueSection = dot < 0 ? "" : path.substring(0, dot);
            if (!valueSection.equals(section)) {
                section = valueSection;
                rows.add(new SectionRow(name(section)));
            }
            rows.add(createRow(value));
        }
    }

    private ValueRow<?> createRow(ConfigValue<?> value) {
        if (value instanceof BooleanValue booleanValue) {
            return new CycleRow<>(booleanValue, List.of(true, false),
                    on -> on ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF);
        } else if (value instanceof EnumValue<?> enumValue) {
            return createEnumRow(enumValue);
        }
        return new TextRow<>(value);
    }

    private <T extends Enum<T>> ValueRow<T> createEnumRow(EnumValue<T> value) {
        return new CycleRow<>(value, Arrays.asList(value.getDefault().getDeclaringClass().getEnumConstants()),
                constant -> Component.literal(constant.name()));
    }

    /**
     * The same translation keys as NeoForge's screen. Without a translation, "terminalStyle" is "Terminal Style".
     */
    private static Component name(String path) {
        var key = path.substring(path.lastIndexOf('.') + 1);
        var words = key.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
        if (!words.isEmpty()) {
            words = Character.toUpperCase(words.charAt(0)) + words.substring(1);
        }
        return Component.translatableWithFallback("ae2.configuration." + key, words);
    }

    private class ValueList extends ContainerObjectSelectionList<Row> {
        ValueList() {
            super(ConfigFileScreen.this.minecraft, ConfigFileScreen.this.width, layout.getContentHeight(),
                    layout.getHeaderHeight(), 24);
            rows.forEach(this::addEntry);
        }

        @Override
        public int getRowWidth() {
            return Math.min(400, ConfigFileScreen.this.width - 30);
        }

        @Override
        protected int getScrollbarPosition() {
            return getRowRight() + 4;
        }
    }

    private abstract static class Row extends ContainerObjectSelectionList.Entry<Row> {
        boolean isValid() {
            return true;
        }
    }

    private class SectionRow extends Row {
        private final Component name;

        SectionRow(Component name) {
            this.name = name.copy().withStyle(style -> style.withBold(true));
        }

        @Override
        public void render(GuiGraphics graphics, int index, int top, int left, int width, int height, int mouseX,
                int mouseY, boolean hovering, float partialTick) {
            graphics.drawCenteredString(font, name, left + width / 2, top + (height - font.lineHeight) / 2, 0xFFFFFF);
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return List.of();
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return List.of();
        }
    }

    private abstract class ValueRow<T> extends Row {
        protected final ConfigValue<T> value;
        protected final Component name;
        private final List<Component> description = new ArrayList<>();
        private final Button reset;

        ValueRow(ConfigValue<T> value) {
            this.value = value;
            this.name = name(value.getPath());
            description.add(name);
            if (value.getComment() != null) {
                description.add(Component.literal(value.getComment().strip()));
            }
            if (value.getRangeComment() != null) {
                description.add(Component.literal(value.getRangeComment()));
            }
            this.reset = Button.builder(Component.translatable("controls.reset"), button -> {
                show(value.getDefault());
                updateDone();
            }).width(RESET_WIDTH).build();
        }

        protected abstract AbstractWidget widget();

        protected abstract void show(T newValue);

        protected abstract boolean showsDefault();

        abstract void apply();

        protected Tooltip tooltip() {
            var text = Component.empty();
            for (int i = 0; i < description.size(); i++) {
                text.append(i == 0 ? "" : "\n").append(description.get(i));
            }
            return Tooltip.create(text);
        }

        @Override
        public void render(GuiGraphics graphics, int index, int top, int left, int width, int height, int mouseX,
                int mouseY, boolean hovering, float partialTick) {
            var resetX = left + width - RESET_WIDTH - 4;
            var valueX = resetX - VALUE_WIDTH - 4;
            var nameWidth = valueX - left - 6;
            var lines = font.split(name, nameWidth);
            var y = top + (height - Math.min(2, lines.size()) * font.lineHeight) / 2;
            for (int i = 0; i < Math.min(2, lines.size()); i++) {
                graphics.drawString(font, lines.get(i), left, y + i * font.lineHeight, 0xFFFFFF);
            }

            widget().setPosition(valueX, top);
            widget().render(graphics, mouseX, mouseY, partialTick);
            reset.setPosition(resetX, top);
            reset.active = !showsDefault();
            reset.render(graphics, mouseX, mouseY, partialTick);
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return List.of(widget(), reset);
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return List.of(widget(), reset);
        }
    }

    private class CycleRow<T> extends ValueRow<T> {
        private final CycleButton<T> button;

        CycleRow(ConfigValue<T> value, List<T> choices, java.util.function.Function<T, Component> label) {
            super(value);
            button = CycleButton.builder(label)
                    .withValues(choices)
                    .withInitialValue(value.get())
                    .displayOnlyValue()
                    .create(0, 0, VALUE_WIDTH, 20, name);
            button.setTooltip(tooltip());
        }

        @Override
        protected AbstractWidget widget() {
            return button;
        }

        @Override
        protected void show(T newValue) {
            button.setValue(newValue);
        }

        @Override
        protected boolean showsDefault() {
            return button.getValue().equals(value.getDefault());
        }

        @Override
        void apply() {
            value.set(button.getValue());
        }
    }

    /**
     * Numbers, and lists as they are written in the file.
     */
    private class TextRow<T> extends ValueRow<T> {
        private final EditBox box;

        TextRow(ConfigValue<T> value) {
            super(value);
            box = new EditBox(font, VALUE_WIDTH, 20, name);
            box.setMaxLength(Short.MAX_VALUE);
            show(value.get());
            box.setResponder(text -> {
                box.setTextColor(isValid() ? TEXT_COLOR : ERROR_COLOR);
                updateDone();
            });
            box.setTooltip(tooltip());
        }

        @Override
        protected AbstractWidget widget() {
            return box;
        }

        @Override
        protected void show(T newValue) {
            box.setValue(value.toText(newValue));
            box.moveCursorToStart(false);
        }

        @Override
        protected boolean showsDefault() {
            return box.getValue().equals(value.toText(value.getDefault()));
        }

        @Override
        boolean isValid() {
            return value.isValid(box.getValue());
        }

        @Override
        void apply() {
            value.setFromText(box.getValue());
        }
    }
}
