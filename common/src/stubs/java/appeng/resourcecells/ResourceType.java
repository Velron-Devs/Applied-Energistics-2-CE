package appeng.resourcecells;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.Item;

public enum ResourceType {
    ENERGY, XP, SOURCE, MANA, BLOOD, SOUL;

    public String id() {
        throw new AssertionError();
    }

    @Nullable
    public String requiredMod() {
        throw new AssertionError();
    }

    public boolean isAvailable() {
        throw new AssertionError();
    }

    public String englishName() {
        throw new AssertionError();
    }

    public Item icon() {
        throw new AssertionError();
    }

    public SimpleKeyType keyType() {
        throw new AssertionError();
    }

    public SimpleKey key() {
        throw new AssertionError();
    }
}
