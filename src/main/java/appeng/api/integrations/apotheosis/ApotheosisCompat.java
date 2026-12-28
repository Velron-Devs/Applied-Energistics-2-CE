/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.api.integrations.apotheosis;

import java.util.ArrayList;
import java.util.function.Consumer;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.loot.RarityRegistry;
import dev.shadowsoffire.apotheosis.socket.gem.Gem;
import dev.shadowsoffire.apotheosis.socket.gem.GemItem;
import dev.shadowsoffire.apotheosis.socket.gem.GemRegistry;
import dev.shadowsoffire.apotheosis.socket.gem.Purity;

import appeng.api.stacks.AEItemKey;

/**
 * All Apotheosis classes are referenced here only. Only call it after checking that Apotheosis is loaded.
 */
public final class ApotheosisCompat {
    private ApotheosisCompat() {
    }

    public static boolean isGem(AEItemKey key) {
        return key.getItem() instanceof GemItem;
    }

    /**
     * A weapon with a rarity adds a gem and a material per cycle: 74% of its own level, 24% one above, 2% two above.
     * Going over the top level doubles the best result.
     */
    public static void generateBonus(ServerLevel level, ItemStack weapon, Consumer<ItemStack> output) {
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
        var gemLevel = index + rollBonus(level);
        var gems = new ArrayList<Gem>(GemRegistry.INSTANCE.getValues());
        if (!gems.isEmpty()) {
            var gem = gems.get(level.random.nextInt(gems.size()));
            var purity = purities[Math.min(gemLevel, purities.length - 1)];
            for (var i = 0; i < (gemLevel >= purities.length ? 2 : 1); i++) {
                output.accept(GemRegistry.createGemStack(gem, purity));
            }
        }

        var materialLevel = index + rollBonus(level);
        var overflow = materialLevel >= rarities.size();
        var material = rarities.get(overflow ? rarities.size() - 1 : materialLevel).material();
        output.accept(new ItemStack(material, overflow ? 2 : 1));
    }

    private static int rollBonus(ServerLevel level) {
        var roll = level.random.nextInt(100);
        return roll < 74 ? 0 : roll < 98 ? 1 : 2;
    }
}
