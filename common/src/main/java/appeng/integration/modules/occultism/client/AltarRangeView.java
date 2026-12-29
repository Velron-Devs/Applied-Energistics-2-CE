package appeng.integration.modules.occultism.client;

import java.util.HashSet;
import java.util.Set;

import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.world.phys.AABB;

import appeng.integration.modules.occultism.SoulAltarBlockEntity;

/**
 * Marks the edges of the area of Soul Altars with particles, for this player only.
 */
public final class AltarRangeView {
    private static final DustParticleOptions DUST = new DustParticleOptions(new Vector3f(0.22F, 0.78F, 0.82F), 1.2F);
    private static final int INTERVAL = 10;

    private static final Set<BlockPos> SHOWN = new HashSet<>();
    @Nullable
    private static ClientLevel shownIn;

    private AltarRangeView() {
    }

    public static boolean isShown(BlockPos pos) {
        return shownIn == Minecraft.getInstance().level && SHOWN.contains(pos);
    }

    public static void setShown(BlockPos pos, boolean shown) {
        leaveOtherLevel();
        if (shown) {
            SHOWN.add(pos.immutable());
        } else {
            SHOWN.remove(pos);
        }
    }

    private static void leaveOtherLevel() {
        var level = Minecraft.getInstance().level;
        if (shownIn != level) {
            SHOWN.clear();
            shownIn = level;
        }
    }

    static void tick() {
        leaveOtherLevel();
        var level = shownIn;
        if (level == null || SHOWN.isEmpty() || level.getGameTime() % INTERVAL != 0
                || Minecraft.getInstance().isPaused()) {
            return;
        }
        SHOWN.removeIf(pos -> {
            if (level.getBlockEntity(pos) instanceof SoulAltarBlockEntity altar) {
                drawEdges(level, altar.getArea());
                return false;
            }
            return true;
        });
    }

    private static void drawEdges(ClientLevel level, AABB box) {
        var steps = (int) Math.round(box.getXsize());
        for (int i = 0; i <= steps; i++) {
            for (int side = 0; side < 4; side++) {
                var a = (side & 1) * steps;
                var b = (side >> 1) * steps;
                particle(level, box, i, a, b);
                particle(level, box, a, i, b);
                particle(level, box, a, b, i);
            }
        }
    }

    private static void particle(ClientLevel level, AABB box, int x, int y, int z) {
        level.addParticle(DUST, true, box.minX + x, box.minY + y, box.minZ + z, 0, 0, 0);
    }
}
