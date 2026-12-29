package appeng.client.gui.machines;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.client.gui.widgets.ITooltip;

/**
 * A small button with an item that can be on or off.
 */
class MachineButton extends Button implements ITooltip {
    private final ItemStack item;
    private final BooleanSupplier selected;
    private final Supplier<List<Component>> tooltip;

    MachineButton(ItemLike item, BooleanSupplier selected, Supplier<List<Component>> tooltip, Runnable onPress) {
        super(0, 0, 16, 16, Component.empty(), button -> onPress.run(), DEFAULT_NARRATION);
        this.item = new ItemStack(item);
        this.selected = selected;
        this.tooltip = tooltip;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        var x = getX();
        var y = getY();
        guiGraphics.fill(x, y, x + 16, y + 16, 0xff413f54);
        guiGraphics.fill(x + 1, y + 1, x + 15, y + 15, isHoveredOrFocused() ? 0xfff2f2f2 : 0xff9a9ab0);
        guiGraphics.fill(x + 2, y + 2, x + 14, y + 14, selected.getAsBoolean() ? 0xff8bd0ff : 0xffadafc4);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(x + 2, y + 2, 0);
        guiGraphics.pose().scale(0.75f, 0.75f, 1);
        guiGraphics.renderItem(item, 0, 0);
        guiGraphics.pose().popPose();
    }

    @Override
    public List<Component> getTooltipMessage() {
        return tooltip.get();
    }

    @Override
    public Rect2i getTooltipArea() {
        return new Rect2i(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public boolean isTooltipAreaVisible() {
        return visible;
    }
}
