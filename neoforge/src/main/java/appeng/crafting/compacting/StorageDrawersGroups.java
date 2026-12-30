package appeng.crafting.compacting;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemHandler;

import org.jetbrains.annotations.Nullable;

/** The drawer group behind an item handler of Storage Drawers. Only loaded with the mod. */
final class StorageDrawersGroups {
    private static final VarHandle GROUP;

    static {
        try {
            GROUP = MethodHandles.privateLookupIn(DrawerItemHandler.class, MethodHandles.lookup())
                    .findVarHandle(DrawerItemHandler.class, "group", IDrawerGroup.class);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unsupported Storage Drawers version", e);
        }
    }

    private StorageDrawersGroups() {
    }

    @Nullable
    static IDrawerGroup of(Object handler) {
        return handler instanceof DrawerItemHandler ? (IDrawerGroup) GROUP.get(handler) : null;
    }
}
