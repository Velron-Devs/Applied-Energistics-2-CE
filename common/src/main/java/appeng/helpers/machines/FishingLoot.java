package appeng.helpers.machines;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

/**
 * What the fishing machine catches.
 */
public final class FishingLoot {
    /** Enough to find the rare catches of mods. */
    private static final int MAX_ROLLS = 100;

    public enum Mode {
        ALL(BuiltInLootTables.FISHING),
        FISH(BuiltInLootTables.FISHING_FISH),
        TREASURE(BuiltInLootTables.FISHING_TREASURE),
        /** Only the items of mods. */
        MODDED(BuiltInLootTables.FISHING);

        private final ResourceKey<LootTable> table;

        Mode(ResourceKey<LootTable> table) {
            this.table = table;
        }

        public static Mode byName(String name) {
            for (var mode : values()) {
                if (mode.name().equals(name)) {
                    return mode;
                }
            }
            return ALL;
        }

        public Mode next() {
            return values()[(ordinal() + 1) % values().length];
        }
    }

    private FishingLoot() {
    }

    /**
     * Rolls until something passes the filters, which keeps the proportions of the loot table. Empty if nothing does.
     */
    public static List<ItemStack> roll(ServerLevel level, BlockPos pos, ItemStack rod, Mode mode,
            boolean skipUnstackable) {
        var center = Vec3.atCenterOf(pos);
        // Treasure depends on the hook being in open water, which a new one is
        var hook = new FishingHook(EntityType.FISHING_BOBBER, level);
        hook.setPos(center);
        var params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, center)
                .withParameter(LootContextParams.TOOL, rod)
                .withParameter(LootContextParams.THIS_ENTITY, hook)
                .create(LootContextParamSets.FISHING);
        var table = level.getServer().reloadableRegistries().getLootTable(mode.table);
        for (var i = 0; i < MAX_ROLLS; i++) {
            var caught = table.getRandomItems(params).stream()
                    .filter(stack -> !stack.isEmpty())
                    .filter(stack -> !skipUnstackable || stack.isStackable())
                    .filter(stack -> mode != Mode.MODDED || isModded(stack))
                    .toList();
            if (!caught.isEmpty()) {
                return caught;
            }
        }
        return List.of();
    }

    private static boolean isModded(ItemStack stack) {
        return !BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace()
                .equals(ResourceLocation.DEFAULT_NAMESPACE);
    }
}
