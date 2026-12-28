/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.me.service.soul;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;

import appeng.api.integrations.industrialforegoingsouls.SoulDistributor;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridService;
import appeng.api.networking.IGridServiceProvider;

/** Runs the soul cards of a grid once per server tick. */
public class SoulService implements IGridService, IGridServiceProvider {
    private final Map<IGridNode, SoulDistributor> distributors = new IdentityHashMap<>();
    private long lastTick = -1;

    @Override
    public void onLevelEndTick(Level level) {
        var server = level.getServer();
        if (server == null || lastTick == server.getTickCount() || distributors.isEmpty()) {
            return;
        }
        lastTick = server.getTickCount();
        // Ticking a target may change the grid
        for (var distributor : List.copyOf(distributors.values())) {
            distributor.tick();
        }
    }

    @Override
    public void addNode(IGridNode node, @Nullable CompoundTag savedData) {
        var distributor = node.getService(SoulDistributor.class);
        if (distributor != null) {
            distributors.put(node, distributor);
        }
    }

    @Override
    public void removeNode(IGridNode node) {
        var distributor = distributors.remove(node);
        if (distributor != null) {
            distributor.release();
        }
    }
}
