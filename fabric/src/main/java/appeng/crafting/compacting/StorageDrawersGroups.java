package appeng.crafting.compacting;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.storagedrawers.inventory.DrawerStorageImpl;

import org.jetbrains.annotations.Nullable;

/** The drawer group behind a storage of Storage Drawers. Only loaded with the mod. */
final class StorageDrawersGroups {
    private static final VarHandle GROUP;

    static {
        try {
            GROUP = MethodHandles.privateLookupIn(DrawerStorageImpl.class, MethodHandles.lookup())
                    .findVarHandle(DrawerStorageImpl.class, "group", IDrawerGroup.class);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unsupported Storage Drawers version", e);
        }
    }

    private StorageDrawersGroups() {
    }

    @Nullable
    static IDrawerGroup of(Object handler) {
        return handler instanceof DrawerStorageImpl ? (IDrawerGroup) GROUP.get(handler) : null;
    }
}
