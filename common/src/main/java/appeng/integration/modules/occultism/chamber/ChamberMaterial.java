package appeng.integration.modules.occultism.chamber;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import com.klikli_dev.modonomicon.api.ModonomiconAPI;
import com.klikli_dev.modonomicon.api.multiblock.StateMatcher;
import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.klikli_dev.occultism.common.block.SacrificialBowlBlock;
import com.klikli_dev.occultism.common.item.tool.ChalkItem;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.core.AppEng;

/**
 * One kind of block of a pentacle, that a Ritual Chamber takes instead of having the pentacle drawn around it.
 *
 * @param key   Two pentacles with the same key share what was already given.
 * @param chalk Whether {@code required} counts glyphs, which chalk pays with its durability.
 */
public record ChamberMaterial(ResourceLocation key, AEItemKey icon, int required, Predicate<ItemStack> accepts,
        boolean chalk) {

    private static final ResourceLocation BOWLS = AppEng.makeId("sacrificial_bowls");
    private static final ResourceLocation SACRIFICIAL_BOWL = ResourceLocation.fromNamespaceAndPath("occultism",
            "sacrificial_bowl");
    /** The floor below the pentacle. */
    private static final ResourceLocation DISPLAY_ONLY = ResourceLocation.fromNamespaceAndPath("modonomicon",
            "display");

    /**
     * @param given What the chamber already holds for good, of this material
     * @param found What its inventory has for the rest
     */
    public record Progress(ChamberMaterial material, int given, int found) {
        public int missing() {
            return Math.max(0, material.required - given - found);
        }
    }

    /**
     * @param bowls The most ingredients that a ritual of the pentacle has, as each needs a bowl
     */
    static List<ChamberMaterial> collect(ResourceLocation pentacle, List<RitualPattern> rituals, int bowls,
            Level level) {
        var multiblock = ModonomiconAPI.get().getMultiblock(pentacle);
        if (multiblock == null) {
            return List.of();
        }
        var counts = new IdentityHashMap<StateMatcher, Integer>();
        var matchers = new ArrayList<StateMatcher>();
        for (var part : multiblock.simulate(level, BlockPos.ZERO, Rotation.NONE, false, false).getSecond()) {
            if (counts.merge(part.getStateMatcher(), 1, Integer::sum) == 1) {
                matchers.add(part.getStateMatcher());
            }
        }

        var materials = new LinkedHashMap<ResourceLocation, ChamberMaterial>();
        for (var matcher : matchers) {
            var shown = matcher.getDisplayedState(0);
            var item = getItem(shown.getBlock());
            var icon = AEItemKey.of(item);
            if (DISPLAY_ONLY.equals(matcher.getType()) || shown.isAir() || icon == null) {
                continue;
            }
            add(materials, new ChamberMaterial(BuiltInRegistries.BLOCK.getKey(shown.getBlock()), icon,
                    counts.get(matcher), stack -> {
                        var placed = getPlacedState(stack);
                        return placed != null && matcher.getStatePredicate().test(EmptyBlockGetter.INSTANCE,
                                BlockPos.ZERO, placed);
                    }, shown.getBlock() instanceof ChalkGlyphBlock));
        }

        if (bowls > 0) {
            add(materials, new ChamberMaterial(BOWLS, AEItemKey.of(BuiltInRegistries.ITEM.get(SACRIFICIAL_BOWL)), bowls,
                    ChamberMaterial::isBowl, false));
        }
        for (var pattern : rituals) {
            // Something the player has to use near the pentacle
            if (pattern.getRitual().requiresItemUse()) {
                Ingredient used = pattern.getRitual().getItemToUse();
                var icon = used.getItems().length == 0 ? null : AEItemKey.of(used.getItems()[0]);
                if (icon != null) {
                    materials.putIfAbsent(icon.getId(), new ChamberMaterial(icon.getId(), icon, 1, used, false));
                }
            }
        }
        return List.copyOf(materials.values());
    }

    private static void add(Map<ResourceLocation, ChamberMaterial> materials, ChamberMaterial material) {
        materials.merge(material.key, material, (a, b) -> new ChamberMaterial(a.key, a.icon, a.required + b.required,
                a.accepts.or(b.accepts), a.chalk));
    }

    private static boolean isBowl(ItemStack stack) {
        return Block.byItem(stack.getItem()) instanceof SacrificialBowlBlock;
    }

    private static Item getItem(Block block) {
        if (block instanceof ChalkGlyphBlock) {
            for (var item : BuiltInRegistries.ITEM) {
                if (item instanceof ChalkItem chalk && chalk.getGlyphBlock() == block) {
                    return chalk;
                }
            }
        }
        return block.asItem();
    }

    @Nullable
    private static BlockState getPlacedState(ItemStack stack) {
        if (stack.getItem() instanceof ChalkItem chalk) {
            return chalk.getGlyphBlock().defaultBlockState();
        }
        return stack.getItem() instanceof BlockItem item ? item.getBlock().defaultBlockState() : null;
    }

    private boolean isExact(ItemStack stack) {
        var placed = getPlacedState(stack);
        return key.equals(BOWLS) ? isBowl(stack)
                : placed != null && key.equals(BuiltInRegistries.BLOCK.getKey(placed.getBlock()));
    }

    /**
     * Looks for the materials in the inventory, and takes them out of it if {@code take} is set. Every item counts only
     * once, and goes first to the material that it is the very item of, as many accept others too.
     */
    static List<Progress> search(List<ChamberMaterial> materials, Map<ResourceLocation, Integer> given,
            InternalInventory inventory, boolean take) {
        var pool = new ItemStack[inventory.size()];
        for (var slot = 0; slot < pool.length; slot++) {
            pool[slot] = inventory.getStackInSlot(slot).copy();
        }
        var found = new int[materials.size()];
        for (var exact : new boolean[] { true, false }) {
            for (var i = 0; i < found.length; i++) {
                var material = materials.get(i);
                var wanted = material.required - given.getOrDefault(material.key, 0);
                for (var stack : pool) {
                    if (found[i] < wanted && !stack.isEmpty() && material.accepts.test(stack)
                            && (!exact || material.isExact(stack))) {
                        found[i] += material.takeFrom(stack, wanted - found[i]);
                    }
                }
            }
        }
        if (take) {
            for (var slot = 0; slot < pool.length; slot++) {
                inventory.setItemDirect(slot, pool[slot]);
            }
        }
        var result = new ArrayList<Progress>();
        for (var i = 0; i < found.length; i++) {
            result.add(new Progress(materials.get(i), given.getOrDefault(materials.get(i).key, 0), found[i]));
        }
        return result;
    }

    private int takeFrom(ItemStack stack, int wanted) {
        if (!chalk || !stack.isDamageableItem()) {
            var taken = Math.min(wanted, stack.getCount());
            stack.shrink(taken);
            return taken;
        }
        var taken = 0;
        while (!stack.isEmpty() && taken < wanted) {
            var uses = stack.getMaxDamage() - stack.getDamageValue();
            var used = Math.min(uses, wanted - taken);
            taken += used;
            if (used == uses) {
                stack.shrink(1);
            } else {
                stack.setDamageValue(stack.getDamageValue() + used);
            }
        }
        return taken;
    }
}
