package appeng.resourcecells.compat;

import java.util.ArrayList;
import java.util.List;

import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import velrondevs.botania.api.corporea.CorporeaNode;
import velrondevs.botania.api.corporea.CorporeaRequest;
import velrondevs.botania.api.corporea.CorporeaSpark;
import velrondevs.botania.common.impl.corporea.AbstractCorporeaNode;

import appeng.api.AECapabilities;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.MEStorage;

/**
 * With a corporea spark on an interface, corporea can count and request the items of the network.
 * <p>
 * Taken from AE2 Legacy Addons (LGPL-3.0, ArrivedBog593), adapted from Applied Botanics (LGPL-3.0, ramidzkh).
 */
final class NetworkCorporeaNode extends AbstractCorporeaNode {
    private NetworkCorporeaNode(Level level, BlockPos pos, CorporeaSpark spark) {
        super(level, pos, spark);
    }

    @Nullable
    static CorporeaNode find(Level level, CorporeaSpark spark) {
        var pos = spark.getAttachPos();
        return findStorage(level, pos) != null ? new NetworkCorporeaNode(level, pos, spark) : null;
    }

    /**
     * Corporea remembers the nodes, while an interface has another storage once it is configured.
     */
    @Nullable
    private static MEStorage findStorage(Level level, BlockPos pos) {
        return level.getCapability(AECapabilities.ME_STORAGE, pos, Direction.UP);
    }

    @Override
    public List<ItemStack> countItems(CorporeaRequest request) {
        return work(request, false);
    }

    @Override
    public List<ItemStack> extractItems(CorporeaRequest request) {
        return work(request, true);
    }

    private List<ItemStack> work(CorporeaRequest request, boolean execute) {
        var stacks = new ArrayList<ItemStack>();
        var storage = findStorage(getWorld(), getPos());
        if (storage == null) {
            return stacks;
        }
        var source = request.getEntity() instanceof Player player ? IActionSource.ofPlayer(player)
                : IActionSource.empty();
        for (var entry : storage.getAvailableStacks()) {
            if (!(entry.getKey() instanceof AEItemKey key) || entry.getLongValue() <= 0
                    || !request.getMatcher().test(key.toStack())) {
                continue;
            }
            var amount = Ints.saturatedCast(entry.getLongValue());
            request.trackFound(amount);
            var needed = request.getStillNeeded();
            var taken = needed == -1 ? amount : Math.min(amount, needed);
            if (taken <= 0) {
                continue;
            }
            if (execute && !getSpark().isCreative()) {
                taken = (int) storage.extract(key, taken, Actionable.MODULATE, source);
            }
            request.trackSatisfied(taken);
            if (execute && taken > 0) {
                getSpark().onItemExtracted(key.toStack());
                request.trackExtracted(taken);
            }
            for (int left = taken; left > 0; left -= key.getMaxStackSize()) {
                stacks.add(key.toStack(Math.min(left, key.getMaxStackSize())));
            }
        }
        return stacks;
    }
}
