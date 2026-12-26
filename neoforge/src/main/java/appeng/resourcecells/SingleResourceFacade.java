package appeng.resourcecells;

import java.util.Set;

import org.jetbrains.annotations.Nullable;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.me.storage.ExternalStorageFacade;

/**
 * Exposes a container holding a single number (energy, source, mana) as external storage.
 */
public abstract class SingleResourceFacade extends ExternalStorageFacade {
    private final SimpleKey key;

    protected SingleResourceFacade(ResourceType resource) {
        this.key = resource.key();
    }

    protected abstract long getStored();

    protected abstract boolean canExtractAny();

    protected abstract int insertAmount(int amount, boolean simulate);

    protected abstract int extractAmount(int amount, boolean simulate);

    @Override
    public int getSlots() {
        return 1;
    }

    @Nullable
    @Override
    public GenericStack getStackInSlot(int slot) {
        var stored = getStored();
        return stored > 0 && canExtractAny() ? new GenericStack(key, stored) : null;
    }

    @Override
    public AEKeyType getKeyType() {
        return key.getType();
    }

    @Override
    protected int insertExternal(AEKey what, int amount, Actionable mode) {
        if (what != key || amount <= 0) {
            return 0;
        }
        return insertAmount(amount, mode.isSimulate());
    }

    @Override
    protected int extractExternal(AEKey what, int amount, Actionable mode) {
        if (what != key || amount <= 0) {
            return 0;
        }
        return extractAmount(amount, mode.isSimulate());
    }

    @Override
    public boolean containsAnyFuzzy(Set<AEKey> keys) {
        return getStored() > 0 && keys.contains(key);
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        var stored = getStored();
        if (stored > 0 && (!extractableOnly || canExtractAny())) {
            out.add(key, stored);
        }
    }
}
