/*
 * Draconic fusion autocrafting, ported from AE2 Draconic Fusion Autocrafter.
 * Copyright (c) 2026 Franchino961, MIT License (META-INF/licenses/AE2DraconicFusionAutocrafter.txt).
 */
package appeng.integration.modules.draconicevolution;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import com.brandon3055.draconicevolution.api.DraconicAPI;
import com.brandon3055.draconicevolution.api.crafting.IFusionInjector;
import com.brandon3055.draconicevolution.api.crafting.IFusionRecipe;
import com.brandon3055.draconicevolution.api.crafting.StackIngredient;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.KeyCounter;

/**
 * The only class that touches Draconic Evolution, so it must only be loaded while that mod is installed.
 */
public final class FusionCrafting {
    /** How far from the provider the fusion core may be, on each axis. */
    private static final int CORE_RANGE = 8;

    private FusionCrafting() {
    }

    /**
     * Places the inputs into the fusion core and its injectors and starts the craft. Either everything is placed and
     * the core is crafting when this returns true, or nothing is changed and it returns false.
     */
    public static boolean start(ServerLevel level, BlockPos origin, Set<Direction> sides, KeyCounter inputs,
            AEItemKey output) {
        var core = findCore(level, origin, sides);
        // A busy core or a result that has not been taken out yet: the crafting CPU tries again later
        if (core == null || core.isCrafting() || !core.getCatalystStack().isEmpty()
                || !core.getOutputStack().isEmpty() || !core.updateInjectors()) {
            return false;
        }

        var injectors = new ArrayList<>(core.getInjectors());
        for (var injector : injectors) {
            if (!injector.validate() || !injector.getInjectorStack().isEmpty()) {
                return false;
            }
        }
        injectors.sort(Comparator.comparingDouble(injector -> ((BlockEntity) injector).getBlockPos().distSqr(
                core.getBlockPos())));

        long total = 0;
        for (var entry : inputs) {
            total += entry.getLongValue();
        }

        for (var holder : level.getRecipeManager().getAllRecipesFor(DraconicAPI.FUSION_RECIPE_TYPE.get())) {
            var recipe = holder.value();
            if (!makes(level, recipe, output)) {
                continue;
            }

            var catalystCount = catalystCount(recipe);
            var ingredientCount = recipe.fusionIngredients().size();
            if (total != catalystCount + ingredientCount) {
                continue;
            }

            var usable = injectors.stream()
                    .filter(injector -> injector.getInjectorTier().index >= recipe.getRecipeTier().index)
                    .toList();
            if (ingredientCount > usable.size()) {
                continue;
            }

            for (var entry : inputs) {
                var catalyst = (AEItemKey) entry.getKey();
                if (entry.getLongValue() >= catalystCount && catalystCount <= catalyst.getMaxStackSize()
                        && recipe.getCatalyst().test(catalyst.toStack(catalystCount))
                        && tryStart(level, core, usable, inputs, catalyst, catalystCount, output)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean tryStart(ServerLevel level, TileFusionCraftingCore core, List<IFusionInjector> injectors,
            KeyCounter inputs, AEItemKey catalyst, int catalystCount, AEItemKey output) {
        // One item per injector
        var singles = new ArrayList<ItemStack>();
        for (var entry : inputs) {
            var key = (AEItemKey) entry.getKey();
            var amount = entry.getLongValue() - (key.equals(catalyst) ? catalystCount : 0);
            for (long i = 0; i < amount; i++) {
                singles.add(key.toStack());
            }
        }

        core.setCatalystStack(catalyst.toStack(catalystCount));
        for (int i = 0; i < singles.size(); i++) {
            injectors.get(i).setInjectorStack(singles.get(i));
        }

        // Draconic Evolution does its own recipe, tier and output checks here
        core.startCraft();
        if (core.isCrafting()) {
            var active = core.getActiveRecipe();
            if (active != null && makes(level, active.value(), output)) {
                return true;
            }
            core.cancelCraft();
        }

        // Everything in the core and these injectors was put there above, the inputs stay with the crafting CPU
        core.setCatalystStack(ItemStack.EMPTY);
        for (int i = 0; i < singles.size(); i++) {
            injectors.get(i).setInjectorStack(ItemStack.EMPTY);
        }
        return false;
    }

    private static boolean makes(ServerLevel level, IFusionRecipe recipe, AEItemKey output) {
        return ItemStack.isSameItem(recipe.getResultItem(level.registryAccess()), output.getReadOnlyStack());
    }

    /** Matches the amount Draconic Evolution takes from the core when the craft completes. */
    private static int catalystCount(IFusionRecipe recipe) {
        return recipe.getCatalyst().getCustomIngredient() instanceof StackIngredient stack ? stack.getCount() : 1;
    }

    /** A core touching a target side of the provider wins, otherwise the closest one in range. */
    @Nullable
    private static TileFusionCraftingCore findCore(ServerLevel level, BlockPos origin, Set<Direction> sides) {
        for (var side : sides) {
            var pos = origin.relative(side);
            if (level.isLoaded(pos) && level.getBlockEntity(pos) instanceof TileFusionCraftingCore core) {
                return core;
            }
        }

        TileFusionCraftingCore closest = null;
        var closestDistance = Double.MAX_VALUE;
        for (int x = SectionPos.blockToSectionCoord(origin.getX() - CORE_RANGE); x <= SectionPos
                .blockToSectionCoord(origin.getX() + CORE_RANGE); x++) {
            for (int z = SectionPos.blockToSectionCoord(origin.getZ() - CORE_RANGE); z <= SectionPos
                    .blockToSectionCoord(origin.getZ() + CORE_RANGE); z++) {
                var chunk = level.getChunkSource().getChunkNow(x, z);
                if (chunk == null) {
                    continue;
                }
                for (var blockEntity : chunk.getBlockEntities().values()) {
                    var pos = blockEntity.getBlockPos();
                    var distance = pos.distSqr(origin);
                    if (blockEntity instanceof TileFusionCraftingCore core && !core.isRemoved()
                            && Math.abs(pos.getX() - origin.getX()) <= CORE_RANGE
                            && Math.abs(pos.getY() - origin.getY()) <= CORE_RANGE
                            && Math.abs(pos.getZ() - origin.getZ()) <= CORE_RANGE
                            && (distance < closestDistance
                                    || distance == closestDistance && pos.compareTo(closest.getBlockPos()) < 0)) {
                        closest = core;
                        closestDistance = distance;
                    }
                }
            }
        }
        return closest;
    }
}
