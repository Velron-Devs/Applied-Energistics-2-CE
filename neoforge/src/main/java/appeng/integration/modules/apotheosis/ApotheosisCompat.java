/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.integration.modules.apotheosis;

import java.util.ArrayList;
import java.util.function.Consumer;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.loot.RarityRegistry;
import dev.shadowsoffire.apotheosis.socket.gem.Gem;
import dev.shadowsoffire.apotheosis.socket.gem.GemItem;
import dev.shadowsoffire.apotheosis.socket.gem.GemRegistry;
import dev.shadowsoffire.apotheosis.socket.gem.Purity;

/**
 * What the weapon of an ME Spawner adds with Apotheosis. Only call it if Apotheosis is loaded.
 */
public final class ApotheosisCompat {
    private ApotheosisCompat() {
    }

    public static boolean isGem(Item item) {
        return item instanceof GemItem;
    }

    /**
     * A weapon with a rarity adds a gem and a material per cycle: 74% of its own level, 24% one above, 2% two above.
     * Going over the top level doubles the best result.
     */
    public static void addWeaponDrops(ServerLevel level, ItemStack weapon, Consumer<ItemStack> output) {
        var rarity = AffixHelper.getRarity(weapon);
        if (!rarity.isBound()) {
            return;
        }
        var rarities = RarityRegistry.getSortedRarities();
        var index = rarities.indexOf(rarity.get());
        if (index < 0) {
            return;
        }

        var purities = Purity.values();
        var gemLevel = index + rollBonus(level.random);
        var purity = purities[Math.min(gemLevel, purities.length - 1)];
        var gems = new ArrayList<Gem>(GemRegistry.INSTANCE.getValues());
        // Apotheosis would raise the others to the lowest purity they have, however low the weapon is
        gems.removeIf(gem -> gem.getMinPurity().ordinal() > purity.ordinal());
        if (!gems.isEmpty()) {
            var stack = GemRegistry.createGemStack(gems.get(level.random.nextInt(gems.size())), purity);
            stack.setCount(gemLevel >= purities.length ? 2 : 1);
            output.accept(stack);
        }

        var materialLevel = index + rollBonus(level.random);
        var material = rarities.get(Math.min(materialLevel, rarities.size() - 1)).material();
        output.accept(new ItemStack(material, materialLevel >= rarities.size() ? 2 : 1));
    }

    private static int rollBonus(RandomSource random) {
        var roll = random.nextInt(100);
        return roll < 74 ? 0 : roll < 98 ? 1 : 2;
    }
}
