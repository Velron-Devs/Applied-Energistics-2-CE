package appeng.me.cells;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.saveddata.SavedData;

import appeng.api.stacks.GenericStack;
import appeng.core.AELog;
import appeng.core.AppEng;

/**
 * Holds the content of typeless storage cells in the world save, keyed by the id stored on the cell item. This keeps
 * the item itself small, no matter how much is stored on it. The approach follows the DISK drives of AE2 Things (MIT).
 */
public final class TypelessCellStorage extends SavedData {
    private static final String NAME = "ae2_typeless_cells";

    private final Map<UUID, List<GenericStack>> cells = new HashMap<>();

    /**
     * @return Null if the storage cannot be accessed, i.e. on a client or off the server thread.
     */
    @Nullable
    public static TypelessCellStorage get() {
        var server = AppEng.instance().getCurrentServer();
        if (server == null || !server.isSameThread()) {
            return null;
        }
        return server.overworld().getDataStorage()
                .computeIfAbsent(new Factory<>(TypelessCellStorage::new, TypelessCellStorage::load, null), NAME);
    }

    public List<GenericStack> getContent(UUID id) {
        return cells.getOrDefault(id, List.of());
    }

    public Set<UUID> getIds() {
        return Collections.unmodifiableSet(cells.keySet());
    }

    public void setContent(UUID id, List<GenericStack> content) {
        if (content.isEmpty()) {
            cells.remove(id);
        } else {
            cells.put(id, List.copyOf(content));
        }
        setDirty();
    }

    private static TypelessCellStorage load(CompoundTag tag, HolderLookup.Provider registries) {
        var result = new TypelessCellStorage();
        var ops = registries.createSerializationContext(NbtOps.INSTANCE);
        for (var entry : tag.getList("cells", Tag.TAG_COMPOUND)) {
            var cell = (CompoundTag) entry;
            GenericStack.FAULT_TOLERANT_LIST_CODEC.parse(ops, cell.get("content"))
                    .resultOrPartial(error -> AELog.error("Failed to load typeless cell: %s", error))
                    .ifPresent(content -> result.cells.put(cell.getUUID("id"), content));
        }
        return result;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        var ops = registries.createSerializationContext(NbtOps.INSTANCE);
        var list = new ListTag();
        cells.forEach((id, content) -> {
            var cell = new CompoundTag();
            cell.putUUID("id", id);
            cell.put("content", GenericStack.FAULT_TOLERANT_LIST_CODEC.encodeStart(ops, content).getOrThrow());
            list.add(cell);
        });
        tag.put("cells", list);
        return tag;
    }
}
