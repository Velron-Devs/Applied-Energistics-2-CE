package appeng.helpers.agriculture;

import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * What the chambers accept as templates.
 */
public final class Templates {
    public static final List<Item> MUSHROOMS = List.of(Items.BROWN_MUSHROOM, Items.RED_MUSHROOM,
            Items.CRIMSON_FUNGUS, Items.WARPED_FUNGUS);

    private static final Map<Item, Item> VANILLA_LOGS = Map.of(
            Items.OAK_SAPLING, Items.OAK_LOG,
            Items.SPRUCE_SAPLING, Items.SPRUCE_LOG,
            Items.BIRCH_SAPLING, Items.BIRCH_LOG,
            Items.JUNGLE_SAPLING, Items.JUNGLE_LOG,
            Items.ACACIA_SAPLING, Items.ACACIA_LOG,
            Items.DARK_OAK_SAPLING, Items.DARK_OAK_LOG,
            Items.MANGROVE_PROPAGULE, Items.MANGROVE_LOG,
            Items.CHERRY_SAPLING, Items.CHERRY_LOG);

    private Templates() {
    }

    /** Flowers, chorus flowers and anything that plants a block with an age, which covers Mystical Agriculture. */
    public static boolean isSeedLike(ItemStack stack) {
        return stack.is(Items.CHORUS_FLOWER) || isFlower(stack) || cropBlock(stack) != null;
    }

    public static boolean isFlower(ItemStack stack) {
        if (stack.is(ItemTags.FLOWERS)) {
            return true;
        }
        return stack.getItem() instanceof BlockItem item
                && (item.getBlock() instanceof FlowerBlock || item.getBlock() instanceof TallFlowerBlock);
    }

    @Nullable
    public static Block cropBlock(ItemStack stack) {
        if (stack.getItem() instanceof BlockItem item) {
            var block = item.getBlock();
            if (block instanceof CropBlock || block.defaultBlockState().getProperties().stream()
                    .anyMatch(p -> p instanceof IntegerProperty && p.getName().equals("age"))) {
                return block;
            }
        }
        return null;
    }

    /** Modded saplings are matched by name: ns:name_sapling grows ns:name_log. */
    @Nullable
    public static Item logOf(Item sapling) {
        var known = VANILLA_LOGS.get(sapling);
        if (known != null) {
            return known;
        }
        var id = BuiltInRegistries.ITEM.getKey(sapling);
        if (!id.getPath().endsWith("_sapling")) {
            return null;
        }
        var logId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(),
                id.getPath().substring(0, id.getPath().length() - "_sapling".length()) + "_log");
        return BuiltInRegistries.ITEM.getOptional(logId).orElse(null);
    }
}
