package appeng.me.storage.connector;

import appeng.api.integrations.functionalstorage.FunctionalIdentity;
import appeng.api.integrations.sophisticatedcore.SophisticatedIdentity;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.neoforged.fml.ModList;

/**
 * Says which physical storage is behind a block, so that nothing is ever counted twice.
 *
 * @param keys      what this inventory gives access to; two inventories sharing a key hold the same items
 * @param members   other positions whose contents are part of this inventory
 * @param aggregate a controller (or access point) standing for many storages; it wins over its single storages
 */
public record StorageIdentity(Set<Object> keys, List<BlockPos> members, boolean aggregate) {

    /**
     * @return null if the block is only a proxy with nothing behind it
     */
    @Nullable
    public static StorageIdentity resolve(ServerLevel level, BlockPos pos, BlockState state) {
        var blockEntity = level.getBlockEntity(pos);
        if (ModList.get().isLoaded("sophisticatedcore")) {
            var result = SophisticatedIdentity.resolve(level, pos, blockEntity);
            if (result != null) {
                return result;
            }
        }
        if (ModList.get().isLoaded("functionalstorage")) {
            if (FunctionalIdentity.isDeadProxy(level, blockEntity)) {
                return null;
            }
            var result = FunctionalIdentity.resolve(level, pos, blockEntity);
            if (result != null) {
                return result;
            }
        }
        return new StorageIdentity(singleKeys(level, pos, state), List.of(), false);
    }

    /** Keys of one storage, not following controllers. */
    public static Set<Object> singleKeys(ServerLevel level, BlockPos pos, BlockState state) {
        var keys = new LinkedHashSet<>();
        keys.add(GlobalPos.of(level.dimension(), pos.immutable()));
        // Both halves of a double chest expose the same combined inventory
        if (state.getBlock() instanceof ChestBlock && state.hasProperty(ChestBlock.TYPE)
                && state.getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
            keys.add(GlobalPos.of(level.dimension(), pos.relative(ChestBlock.getConnectedDirection(state))));
        }
        return keys;
    }

    /** Keys of a storage linked to a controller, including those shared through other mods. */
    static Set<Object> memberKeys(ServerLevel level, BlockPos pos) {
        if (!level.isLoaded(pos)) {
            return Set.of(GlobalPos.of(level.dimension(), pos.immutable()));
        }
        var keys = singleKeys(level, pos, level.getBlockState(pos));
        var blockEntity = level.getBlockEntity(pos);
        if (ModList.get().isLoaded("sophisticatedcore")) {
            SophisticatedIdentity.addSharedKeys(level, blockEntity, keys);
        }
        if (ModList.get().isLoaded("functionalstorage")) {
            FunctionalIdentity.addSharedKeys(blockEntity, keys);
        }
        return keys;
    }

    public static StorageIdentity controller(ServerLevel level, BlockPos controller, List<BlockPos> storages) {
        var keys = new LinkedHashSet<>();
        keys.add(GlobalPos.of(level.dimension(), controller.immutable()));
        for (var storage : storages) {
            keys.addAll(memberKeys(level, storage));
        }
        return new StorageIdentity(keys, List.copyOf(storages), true);
    }
}
