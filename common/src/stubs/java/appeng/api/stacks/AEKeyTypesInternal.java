package appeng.api.stacks;

import java.util.Set;

import org.jetbrains.annotations.ApiStatus;

import net.minecraft.core.Registry;

@ApiStatus.Internal
public final class AEKeyTypesInternal {
    public static Registry<AEKeyType> getRegistry() {
        throw new AssertionError();
    }

    public static Set<AEKeyType> getAllTypes() {
        throw new AssertionError();
    }

    public static void register(AEKeyType keyType) {
    }
}
