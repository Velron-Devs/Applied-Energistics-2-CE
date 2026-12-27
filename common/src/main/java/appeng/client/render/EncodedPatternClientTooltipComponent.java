package appeng.client.render;

import java.util.List;

import org.joml.Matrix4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AmountFormat;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.me.common.StackSizeRenderer;
import appeng.crafting.pattern.EncodedPatternTooltipComponent;

/**
 * Renders the outputs of a pattern in a first block of icons, followed by its inputs. Each block is marked by a colored
 * bar on its left.
 */
public class EncodedPatternClientTooltipComponent implements ClientTooltipComponent {
    private static final int COLUMNS = 9;
    private static final int MAX_ROWS = 3;
    private static final int CELL = 18;
    private static final int BAR_WIDTH = 4;
    private static final int GROUP_GAP = 3;
    private static final int INPUT_COLOR = 0xFF808080;

    private final EncodedPatternTooltipComponent data;

    public EncodedPatternClientTooltipComponent(EncodedPatternTooltipComponent data) {
        this.data = data;
    }

    private static int getRows(List<GenericStack> stacks) {
        return Math.min(MAX_ROWS, (stacks.size() + COLUMNS - 1) / COLUMNS);
    }

    /**
     * @return The number of icons shown, the last cell is replaced by an ellipsis if there are too many.
     */
    private static int getShownCount(List<GenericStack> stacks) {
        return stacks.size() > COLUMNS * MAX_ROWS ? COLUMNS * MAX_ROWS - 1 : stacks.size();
    }

    @Override
    public int getHeight() {
        return (getRows(data.outputs()) + getRows(data.inputs())) * CELL + GROUP_GAP + 2;
    }

    @Override
    public int getWidth(Font font) {
        var longest = Math.max(data.outputs().size(), data.inputs().size());
        return BAR_WIDTH + Math.min(COLUMNS, longest) * CELL;
    }

    @Override
    public void renderText(Font font, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource bufferSource) {
        renderEllipsis(font, data.outputs(), x, y, matrix, bufferSource);
        renderEllipsis(font, data.inputs(), x, y + getRows(data.outputs()) * CELL + GROUP_GAP, matrix, bufferSource);
    }

    private static void renderEllipsis(Font font, List<GenericStack> stacks, int x, int y, Matrix4f matrix,
            MultiBufferSource.BufferSource bufferSource) {
        if (stacks.size() > getShownCount(stacks)) {
            font.drawInBatch("\u2026", x + BAR_WIDTH + (COLUMNS - 1) * CELL + 5, y + (MAX_ROWS - 1) * CELL + 5, -1,
                    false, matrix, bufferSource, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        renderGroup(font, data.outputs(), x, y, 0xFF000000 | data.color(), guiGraphics);
        renderGroup(font, data.inputs(), x, y + getRows(data.outputs()) * CELL + GROUP_GAP, INPUT_COLOR, guiGraphics);
    }

    private static void renderGroup(Font font, List<GenericStack> stacks, int x, int y, int color,
            GuiGraphics guiGraphics) {
        if (stacks.isEmpty()) {
            return;
        }

        guiGraphics.fill(x, y, x + 2, y + getRows(stacks) * CELL - 2, color);

        var shown = getShownCount(stacks);
        for (int i = 0; i < shown; i++) {
            var stack = stacks.get(i);
            var cellX = x + BAR_WIDTH + (i % COLUMNS) * CELL;
            var cellY = y + (i / COLUMNS) * CELL;
            AEKeyRendering.drawInGui(Minecraft.getInstance(), guiGraphics, cellX, cellY, stack.what());
            if (stack.amount() > 1) {
                StackSizeRenderer.renderSizeLabel(guiGraphics, font, cellX, cellY,
                        stack.what().formatAmount(stack.amount(), AmountFormat.SLOT), false);
            }
        }
    }
}
