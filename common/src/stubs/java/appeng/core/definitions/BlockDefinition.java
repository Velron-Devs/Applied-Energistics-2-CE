package appeng.core.definitions;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import appeng.platform.registries.DeferredBlock;

public class BlockDefinition<T extends Block> implements ItemLike {
    public BlockDefinition(String englishName, DeferredBlock<T> block, ItemDefinition<BlockItem> item) {
    }

    public String getEnglishName() {
        throw new AssertionError();
    }

    public ResourceLocation id() {
        throw new AssertionError();
    }

    public final T block() {
        throw new AssertionError();
    }

    public ItemStack stack() {
        throw new AssertionError();
    }

    public boolean is(ItemStack comparableStack) {
        throw new AssertionError();
    }

    public ItemDefinition<BlockItem> item() {
        throw new AssertionError();
    }

    public Item asItem() {
        throw new AssertionError();
    }
}
