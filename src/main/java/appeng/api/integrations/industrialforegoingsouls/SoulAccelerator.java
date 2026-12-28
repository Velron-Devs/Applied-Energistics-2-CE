/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.api.integrations.industrialforegoingsouls;

import java.util.Set;

import com.buuz135.industrialforegoingsouls.config.ConfigSoulSurge;
import com.buuz135.industrialforegoingsouls.tag.SoulTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.networking.IInWorldGridNodeHost;
import appeng.blockentity.AEBaseBlockEntity;

/** Ticks a block the way a Soul Surge does. Machines of AE2 and its addons are left alone. */
final class SoulAccelerator {
    private static final Set<String> AE_NETWORK_MODS = Set.of("ae2", "advanced_ae", "appflux", "extendedae",
            "expandedae");

    private SoulAccelerator() {
    }

    static boolean canAccelerate(Level level, BlockPos pos, BlockState state) {
        if (state.isAir() || state.is(SoulTags.Blocks.CANT_ACCELERATE)
                || state.is(SoulTags.Blocks.FORGE_CANT_ACCELERATE)
                || AE_NETWORK_MODS.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace())) {
            return false;
        }

        var target = level.getBlockEntity(pos);
        if (target == null) {
            return state.isRandomlyTicking();
        }
        return !isNetworkMachine(target) && state.getTicker(level, target.getType()) != null;
    }

    private static boolean isNetworkMachine(BlockEntity target) {
        if (target instanceof AEBaseBlockEntity || target instanceof IInWorldGridNodeHost) {
            return true;
        }
        var id = BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(target.getType());
        return id != null && AE_NETWORK_MODS.contains(id.getNamespace());
    }

    /** Expects a target accepted by {@link #canAccelerate}. */
    @SuppressWarnings("unchecked")
    static boolean accelerate(Level level, BlockPos pos, BlockState state, int multiplier) {
        var target = level.getBlockEntity(pos);
        if (target != null) {
            var ticker = (BlockEntityTicker<BlockEntity>) state.getTicker(level, target.getType());
            if (ticker == null) {
                return false;
            }
            for (int i = 0; i < multiplier * ConfigSoulSurge.ACCELERATION_TICK && !target.isRemoved(); i++) {
                ticker.tick(level, pos, state, target);
            }
            return true;
        }

        if (state.isRandomlyTicking() && level instanceof ServerLevel serverLevel) {
            if (serverLevel.random.nextDouble() < ConfigSoulSurge.RANDOM_TICK_ACCELERATION_CHANCE) {
                for (int i = 0; i < multiplier * ConfigSoulSurge.BLOCK_ACCELERATION_TICK; i++) {
                    state.randomTick(serverLevel, pos, serverLevel.random);
                }
            }
            return true;
        }
        return false;
    }
}
