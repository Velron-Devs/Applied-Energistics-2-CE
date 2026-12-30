package appeng.integration.modules.occultism.conclave;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.integration.modules.occultism.OccultismText;

/**
 * Holds any amount of anything. The contents are saved with the world, and the throne only knows which vault is its.
 */
public final class BuneVault implements MEStorage {
    private static final String ID = "ae2_bune_vaults";

    private final Vaults owner;
    private final KeyCounter contents;

    private BuneVault(Vaults owner, KeyCounter contents) {
        this.owner = owner;
        this.contents = contents;
    }

    public static BuneVault get(MinecraftServer server, UUID id) {
        var vaults = server.overworld().getDataStorage()
                .computeIfAbsent(new SavedData.Factory<>(Vaults::new, Vaults::load, null), ID);
        return new BuneVault(vaults, vaults.contents.computeIfAbsent(id, key -> new KeyCounter()));
    }

    public int getTypes() {
        return contents.size();
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        var accepted = Math.min(amount, Long.MAX_VALUE - contents.get(what));
        if (accepted > 0 && mode == Actionable.MODULATE) {
            contents.add(what, accepted);
            owner.setDirty();
        }
        return accepted;
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        var taken = Math.min(amount, contents.get(what));
        if (taken > 0 && mode == Actionable.MODULATE) {
            contents.remove(what, taken);
            contents.removeZeros();
            owner.setDirty();
        }
        return taken;
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        out.addAll(contents);
    }

    @Override
    public Component getDescription() {
        return OccultismText.ConclaveVault.text();
    }

    private static final class Vaults extends SavedData {
        private final Map<UUID, KeyCounter> contents = new HashMap<>();

        private static Vaults load(CompoundTag data, HolderLookup.Provider registries) {
            var vaults = new Vaults();
            for (var tag : data.getList("vaults", Tag.TAG_COMPOUND)) {
                var vault = (CompoundTag) tag;
                var contents = new KeyCounter();
                for (var stackTag : vault.getList("contents", Tag.TAG_COMPOUND)) {
                    var stack = GenericStack.readTag(registries, (CompoundTag) stackTag);
                    if (stack != null) {
                        contents.add(stack.what(), stack.amount());
                    }
                }
                vaults.contents.put(vault.getUUID("id"), contents);
            }
            return vaults;
        }

        @Override
        public CompoundTag save(CompoundTag data, HolderLookup.Provider registries) {
            var vaults = new ListTag();
            contents.forEach((id, stored) -> {
                if (stored.isEmpty()) {
                    return;
                }
                var stacks = new ListTag();
                for (var entry : stored) {
                    stacks.add(GenericStack.writeTag(registries,
                            new GenericStack(entry.getKey(), entry.getLongValue())));
                }
                var vault = new CompoundTag();
                vault.putUUID("id", id);
                vault.put("contents", stacks);
                vaults.add(vault);
            });
            data.put("vaults", vaults);
            return data;
        }
    }
}
