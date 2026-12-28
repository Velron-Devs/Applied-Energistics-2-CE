package appeng.api.integrations.botania;

import java.util.ArrayList;
import java.util.List;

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
 * Lets the Corporea network count and request the items of an ME storage, by putting a Corporea Spark on a block that
 * exposes it, such as an ME Interface. Ported from Applied Botanics.
 */
final class MECorporeaNode extends AbstractCorporeaNode {
    private final MEStorage storage;

    private MECorporeaNode(Level level, BlockPos pos, CorporeaSpark spark, MEStorage storage) {
        super(level, pos, spark);
        this.storage = storage;
    }

    @Nullable
    static CorporeaNode find(Level level, CorporeaSpark spark) {
        var storage = level.getCapability(AECapabilities.ME_STORAGE, spark.getAttachPos(), Direction.UP);
        return storage != null ? new MECorporeaNode(level, spark.getAttachPos(), spark, storage) : null;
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
        var result = new ArrayList<ItemStack>();
        var source = request.getEntity() instanceof Player player ? IActionSource.ofPlayer(player)
                : IActionSource.empty();

        for (var entry : storage.getAvailableStacks()) {
            if (!(entry.getKey() instanceof AEItemKey itemKey)) {
                continue;
            }
            var stack = itemKey.toStack();
            if (!request.getMatcher().test(stack)) {
                continue;
            }

            var amount = (int) Math.min(Integer.MAX_VALUE, entry.getLongValue());
            request.trackFound(amount);
            var remainder = request.getStillNeeded() == -1 ? amount : Math.min(amount, request.getStillNeeded());
            if (remainder <= 0) {
                continue;
            }
            request.trackSatisfied(remainder);

            if (execute) {
                if (!getSpark().isCreative()) {
                    remainder = (int) storage.extract(itemKey, remainder, Actionable.MODULATE, source);
                }
                if (remainder > 0) {
                    getSpark().onItemExtracted(stack);
                    request.trackExtracted(remainder);
                }
            }

            while (remainder > 0) {
                var taken = Math.min(remainder, stack.getMaxStackSize());
                remainder -= taken;
                result.add(itemKey.toStack(taken));
            }
        }

        return result;
    }
}
