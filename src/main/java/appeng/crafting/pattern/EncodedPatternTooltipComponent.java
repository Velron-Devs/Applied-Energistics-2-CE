package appeng.crafting.pattern;

import java.util.List;

import net.minecraft.world.inventory.tooltip.TooltipComponent;

import appeng.api.stacks.GenericStack;

/**
 * Shows the inputs and outputs of an encoded pattern as icons in its tooltip.
 *
 * @param color RGB color identifying the type of pattern.
 */
public record EncodedPatternTooltipComponent(
        List<GenericStack> outputs,
        List<GenericStack> inputs,
        int color) implements TooltipComponent {
}
