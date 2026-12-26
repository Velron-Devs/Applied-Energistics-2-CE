package appeng.integration.modules.jei;

import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

record AttunementRecipe(List<ItemStack> inputs, ItemStack tunnel, Component description) {
}
