package appeng.api.integrations.jei.agriculture;

import java.util.List;

import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;

/** The input is not consumed. */
public record ChamberDisplay(ItemStack input, List<GenericStack> outputs) {
}
