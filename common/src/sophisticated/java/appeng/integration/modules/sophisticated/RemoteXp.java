package appeng.integration.modules.sophisticated;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.p3pp3rf1y.sophisticatedcore.util.XpHelper;

import appeng.api.config.Actionable;
import appeng.resourcecells.ResourceType;

/**
 * Experience pump between a player and the network. The network stores experience points.
 */
final class RemoteXp {
    /** Values of the "direction" setting. Off by default, so that installing the upgrade never drains anyone. */
    static final int OFF = 0;
    static final int KEEP = 1;
    static final int STORE = 2;
    static final int TAKE = 3;
    static final int DIRECTIONS = 4;

    static final int MAX_LEVEL = 1000;
    static final double PLAYER_RANGE = 3;
    /** Most experience spent on mending per step. */
    private static final int MEND_PER_STEP = 20;

    private RemoteXp() {
    }

    static void tick(RemoteUpgradeWrapper upgrade, RemoteNetwork network, ServerPlayer player) {
        if (player.isCreative() || player.isSpectator()) {
            return;
        }
        if (upgrade.getSetting("mend") != 0) {
            mend(network, player);
        }
        int direction = upgrade.getSetting("direction");
        int target = XpHelper.getExperienceForLevel(upgrade.targetLevel());
        int current = XpHelper.getPlayerTotalExperience(player);
        if (current > target && (direction == KEEP || direction == STORE)) {
            store(network, player, current - target);
        } else if (current < target && (direction == KEEP || direction == TAKE)) {
            take(network, player, target - current);
        }
    }

    /** Moves up to the given points from the player into the network. */
    static void store(RemoteNetwork network, ServerPlayer player, long points) {
        points = Math.min(points, XpHelper.getPlayerTotalExperience(player));
        if (points <= 0) {
            return;
        }
        long stored = network.insert(ResourceType.XP.key(), points, Actionable.MODULATE);
        if (stored > 0) {
            player.giveExperiencePoints(-(int) stored);
        }
    }

    /** Moves up to the given points from the network to the player. */
    static void take(RemoteNetwork network, ServerPlayer player, long points) {
        points = Math.min(points, Integer.MAX_VALUE - (long) XpHelper.getPlayerTotalExperience(player));
        if (points <= 0) {
            return;
        }
        long taken = network.extract(ResourceType.XP.key(), points, Actionable.MODULATE);
        if (taken > 0) {
            player.giveExperiencePoints((int) taken);
        }
    }

    static void storeLevels(RemoteNetwork network, ServerPlayer player, int levels) {
        int level = Math.max(0, player.experienceLevel - levels);
        // Storing from a partially filled level first empties the bar
        if (player.experienceProgress > 0) {
            level = Math.min(player.experienceLevel, level + 1);
        }
        store(network, player,
                XpHelper.getPlayerTotalExperience(player) - (long) XpHelper.getExperienceForLevel(level));
    }

    static void takeLevels(RemoteNetwork network, ServerPlayer player, int levels) {
        int level = Math.min(MAX_LEVEL, player.experienceLevel + levels);
        take(network, player,
                XpHelper.getExperienceForLevel(level) - (long) XpHelper.getPlayerTotalExperience(player));
    }

    /** Repairs one damaged equipped item with mending, like picking up experience orbs does. */
    private static void mend(RemoteNetwork network, ServerPlayer player) {
        var found = EnchantmentHelper.getRandomItemWith(EnchantmentEffectComponents.REPAIR_WITH_XP, player,
                ItemStack::isDamaged);
        if (found.isEmpty()) {
            return;
        }
        var stack = found.get().itemStack();
        var key = ResourceType.XP.key();
        int points = (int) network.extract(key, MEND_PER_STEP, Actionable.SIMULATE);
        if (points <= 0) {
            return;
        }
        int repairable = EnchantmentHelper.modifyDurabilityToRepairFromXp(player.serverLevel(), stack,
                SophisticatedPlatform.repairPoints(stack, points));
        int repaired = Math.min(repairable, stack.getDamageValue());
        if (repaired <= 0) {
            return;
        }
        // Only pay for the part that was needed
        int cost = (int) Math.ceil((double) repaired * points / repairable);
        if (network.extract(key, cost, Actionable.MODULATE) >= cost) {
            stack.setDamageValue(stack.getDamageValue() - repaired);
        }
    }
}
