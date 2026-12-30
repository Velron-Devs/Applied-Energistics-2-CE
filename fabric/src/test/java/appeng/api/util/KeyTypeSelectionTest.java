package appeng.api.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;

import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.util.BootstrapMinecraft;

@BootstrapMinecraft
class KeyTypeSelectionTest {
    private final KeyTypeSelection selection = new KeyTypeSelection(() -> {
    }, type -> true);

    @Test
    void everythingIsEnabledWithoutSavedData() {
        selection.readFromNBT(new CompoundTag(), RegistryAccess.EMPTY);

        assertEquals(AEKeyTypes.getAll().size(), selection.enabledSet().size());
    }

    @Test
    void selectionIsSaved() {
        selection.setEnabledSet(List.of(AEKeyType.fluids()));
        var tag = new CompoundTag();
        selection.writeToNBT(tag);

        var loaded = new KeyTypeSelection(() -> {
        }, type -> true);
        loaded.readFromNBT(tag, RegistryAccess.EMPTY);

        assertEquals(List.of(AEKeyType.fluids()), loaded.enabledSet());
    }
}
