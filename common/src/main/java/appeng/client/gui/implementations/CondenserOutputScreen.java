/*
 * Ported from AE2 Matter Condenser Recipe, Copyright (c) 2026 FalAut.
 * MIT License, see META-INF/licenses/AE2MatterCondenserRecipe.txt
 */

package appeng.client.gui.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.ICompositeWidget;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.Scrollbar;
import appeng.client.gui.widgets.TabButton;
import appeng.core.definitions.AEBlocks;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.menu.implementations.CondenserMenu;
import appeng.recipes.condenser.CondenserRecipes;

/**
 * Lists all outputs of the matter condenser to pick one.
 */
public class CondenserOutputScreen extends AESubScreen<CondenserMenu, CondenserScreen> {
    private static final int ROW_HEIGHT = 20;
    private static final int VISIBLE_ROWS = 7;

    private final Scrollbar scrollbar = new Scrollbar(Scrollbar.SMALL);

    public CondenserOutputScreen(CondenserScreen parent) {
        super(parent, "/screens/condenser_selector.json");

        widgets.add("back", new TabButton(Icon.BACK, AEBlocks.CONDENSER.stack().getHoverName(),
                button -> returnToParent()));
        widgets.add("scrollbar", scrollbar);
        widgets.add("outputs", new OutputList());
        scrollbar.setCaptureMouseWheel(true);
    }

    private record Entry(@Nullable ResourceLocation id, ItemStack icon, Component name, int requiredPower) {
    }

    private List<Entry> entries() {
        var entries = new ArrayList<Entry>();
        entries.add(new Entry(null, ItemStack.EMPTY, ButtonToolTips.Trash.text(), 0));
        for (var holder : CondenserRecipes.list(menu.getPlayer().level().getRecipeManager())) {
            var recipe = holder.value();
            entries.add(new Entry(holder.id(), recipe.result(), recipe.result().getHoverName(),
                    recipe.requiredPower()));
        }
        return entries;
    }

    private class OutputList implements ICompositeWidget {
        private final List<OutputRow> rows = new ArrayList<>();
        private Point position = Point.ZERO;
        private int width;
        private int height;

        @Override
        public void setPosition(Point position) {
            this.position = position;
        }

        @Override
        public void setSize(int width, int height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public Rect2i getBounds() {
            return new Rect2i(position.getX(), position.getY(), width, height);
        }

        @Override
        public void populateScreen(Consumer<AbstractWidget> addWidget, Rect2i bounds, AEBaseScreen<?> screen) {
            rows.clear();
            for (int i = 0; i < VISIBLE_ROWS; i++) {
                var row = new OutputRow(bounds.getX() + position.getX(),
                        bounds.getY() + position.getY() + i * ROW_HEIGHT, width);
                rows.add(row);
                addWidget.accept(row);
            }
            refresh();
        }

        @Override
        public void updateBeforeRender() {
            refresh();
        }

        private void refresh() {
            var entries = entries();
            scrollbar.setRange(0, Math.max(0, entries.size() - VISIBLE_ROWS), 1);
            var first = scrollbar.getCurrentScroll();
            for (int i = 0; i < rows.size(); i++) {
                rows.get(i).set(first + i < entries.size() ? entries.get(first + i) : null);
            }
        }
    }

    private class OutputRow extends AE2Button {
        @Nullable
        private Entry entry;

        OutputRow(int x, int y, int width) {
            super(x, y, width, ROW_HEIGHT, Component.empty(), button -> {
            });
        }

        void set(@Nullable Entry entry) {
            if (Objects.equals(this.entry, entry) && visible == (entry != null)) {
                return;
            }
            this.entry = entry;
            this.visible = entry != null;
            if (entry == null) {
                return;
            }
            this.active = !Objects.equals(entry.id(), menu.getSelectedRecipe());
            setTooltip(entry.id() == null ? null
                    : Tooltip.create(entry.name().copy().append("\n")
                            .append(GuiText.CondenserRequiredPower.text(entry.requiredPower()))));
        }

        @Override
        public void onPress() {
            if (entry != null) {
                menu.selectRecipe(entry.id());
                returnToParent();
            }
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
            if (entry == null) {
                return;
            }

            if (entry.id() == null) {
                Icon.CONDENSER_OUTPUT_TRASH.getBlitter().dest(getX() + 3, getY() + 2).blit(guiGraphics);
            } else {
                guiGraphics.renderItem(entry.icon(), getX() + 3, getY() + 2);
            }

            var font = CondenserOutputScreen.this.font;
            var name = font.plainSubstrByWidth(entry.name().getString(), getWidth() - 26);
            guiGraphics.drawString(font, name, getX() + 22, getY() + (getHeight() - 8) / 2,
                    active ? 0xF2F2F2 : 0x8A8A8A, false);
        }
    }
}
