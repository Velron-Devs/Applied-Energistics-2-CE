package appeng.client.gui.machines;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.enchantment.Enchantment;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.Scrollbar;
import appeng.core.localization.MachinesText;
import appeng.helpers.machines.EnchantingRules;
import appeng.menu.machines.EnchantingMachineMenu;

public class EnchantingMachineScreen extends AEBaseScreen<EnchantingMachineMenu> {
    private static final Blitter TEXTURE = Blitter.texture("guis/machines/enchanting_table.png");
    private static final int ROWS = 3;
    private static final int ROW_X = 32;
    private static final int ROW_Y = 18;
    private static final int ROW_WIDTH = 90;
    private static final int ROW_HEIGHT = 19;
    private static final int LEVEL_WIDTH = 36;
    /** Of the texture, whose rows are wider. */
    private static final int ROW_SPRITE_WIDTH = 108;
    private static final int START_X = 8;
    private static final int START_Y = 59;

    private static final int NORMAL = 0;
    private static final int BLOCKED = 1;
    private static final int SELECTED = 2;

    private final Scrollbar scrollbar;
    private List<Holder.Reference<Enchantment>> options = List.of();
    private long cost;

    public EnchantingMachineScreen(EnchantingMachineMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        scrollbar = widgets.addScrollBar("scrollbar", Scrollbar.SMALL);
    }

    private RegistryAccess registries() {
        return getPlayer().registryAccess();
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        options = EnchantingRules.getOptions(registries(), menu.getInput());
        cost = EnchantingRules.getCost(registries(), menu.getInput(), menu.targets.levels());
        scrollbar.setRange(0, Math.max(0, options.size() - ROWS), 1);
        setTextContent("status", !menu.online ? MachinesText.Offline.text()
                : menu.working ? MachinesText.EnchantProgress.text(format(menu.paid), format(cost))
                        : cost > 0 ? MachinesText.EnchantCost.text(format(cost)) : Component.empty());
    }

    private static String format(long amount) {
        return String.format("%,d", amount);
    }

    private int getState(Holder.Reference<Enchantment> enchantment) {
        if (menu.targets.levels().containsKey(enchantment.key().location())) {
            return SELECTED;
        }
        return getBlockReason(enchantment) != null ? BLOCKED : NORMAL;
    }

    private MachinesText getBlockReason(Holder.Reference<Enchantment> enchantment) {
        var stack = menu.getInput();
        if (EnchantingRules.getLevel(stack, enchantment) >= enchantment.value().getMaxLevel()) {
            return MachinesText.EnchantAtMaximum;
        }
        return EnchantingRules.isBlocked(registries(), stack, enchantment, menu.targets.levels())
                ? MachinesText.EnchantConflict
                : null;
    }

    private int getTarget(Holder.Reference<Enchantment> enchantment) {
        return menu.targets.levels().getOrDefault(enchantment.key().location(),
                EnchantingRules.getLevel(menu.getInput(), enchantment));
    }

    @Override
    public void drawBG(GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY,
            float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);

        for (var row = 0; row < ROWS; row++) {
            var index = scrollbar.getCurrentScroll() + row;
            if (index >= options.size()) {
                break;
            }
            var enchantment = options.get(index);
            var state = getState(enchantment);
            var x = offsetX + ROW_X;
            var y = offsetY + ROW_Y + row * ROW_HEIGHT;
            var sourceY = 170 + state * ROW_HEIGHT;
            TEXTURE.copy().src(0, sourceY, ROW_WIDTH / 2, ROW_HEIGHT).dest(x, y).blit(guiGraphics);
            TEXTURE.copy().src(ROW_SPRITE_WIDTH - ROW_WIDTH / 2, sourceY, ROW_WIDTH / 2, ROW_HEIGHT)
                    .dest(x + ROW_WIDTH / 2, y).blit(guiGraphics);

            var name = enchantment.value().description();
            var scale = Math.min(1f, (ROW_WIDTH - 8f) / font.width(name));
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(x + 4, y + ROW_HEIGHT / 2f - 4 * scale, 0);
            guiGraphics.pose().scale(scale, scale, 1);
            guiGraphics.drawString(font, name, 0, 0, state == BLOCKED ? 0xffa0a0b0 : 0xff413f54, false);
            guiGraphics.pose().popPose();

            var level = getTarget(enchantment) + "/" + enchantment.value().getMaxLevel();
            guiGraphics.drawString(font, level, x + ROW_WIDTH + (LEVEL_WIDTH - font.width(level)) / 2,
                    y + 6, 0xff413f54, false);
        }

        var column = !canStart() ? 224 : isOverStart(mouseX, mouseY) ? 208 : 192;
        TEXTURE.copy().src(column, 16, 16, 16).dest(offsetX + START_X, offsetY + START_Y).blit(guiGraphics);
    }

    private boolean canStart() {
        return menu.online && !menu.working && cost > 0;
    }

    private boolean isOverStart(double mouseX, double mouseY) {
        return isHovering(START_X, START_Y, 16, 16, mouseX, mouseY);
    }

    private Holder.Reference<Enchantment> getHovered(double mouseX, double mouseY) {
        for (var row = 0; row < ROWS; row++) {
            var index = scrollbar.getCurrentScroll() + row;
            if (index < options.size() && isHovering(ROW_X, ROW_Y + row * ROW_HEIGHT, ROW_WIDTH + LEVEL_WIDTH,
                    ROW_HEIGHT - 1, mouseX, mouseY)) {
                return options.get(index);
            }
        }
        return null;
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (button == 0 && isOverStart(x, y)) {
            if (canStart()) {
                click();
                menu.start();
            }
            return true;
        }
        var enchantment = getHovered(x, y);
        if (enchantment != null && button <= 1) {
            if (!menu.working) {
                click();
                var current = getTarget(enchantment);
                var target = button == 0 ? hasShiftDown() ? enchantment.value().getMaxLevel() : current + 1
                        : hasShiftDown() ? 0 : current - 1;
                menu.setTarget(enchantment.key().location(), target);
            }
            return true;
        }
        return super.mouseClicked(x, y, button);
    }

    private void click() {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1));
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var enchantment = getHovered(mouseX, mouseY);
        if (enchantment != null) {
            var lines = new ArrayList<Component>();
            lines.add(enchantment.value().description());
            var reason = getState(enchantment) == BLOCKED ? getBlockReason(enchantment) : null;
            lines.add(reason != null ? reason.text().withStyle(ChatFormatting.RED)
                    : MachinesText.EnchantClick.text().withStyle(ChatFormatting.GRAY));
            drawTooltip(guiGraphics, mouseX, mouseY, lines);
        } else if (isOverStart(mouseX, mouseY)) {
            drawTooltip(guiGraphics, mouseX, mouseY, List.of(
                    MachinesText.EnchantStart.text(),
                    cost > 0 ? MachinesText.EnchantCost.text(format(cost)) : MachinesText.EnchantNothing.text(),
                    MachinesText.EnergyStored.text(format(menu.energy), format(menu.getMaxEnergy()))));
        } else {
            super.renderTooltip(guiGraphics, mouseX, mouseY);
        }
    }
}
