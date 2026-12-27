package appeng.resourcecells.compat.soul;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import appeng.core.worlddata.AESavedData;

/**
 * Which machines are accelerated with souls by a Soul Broadcast or Soul Card, and by which one: only one per machine,
 * so two of them never accelerate the same block, and a Soul Surge leaves it alone (see
 * {@code SoulSurgeBlockEntityMixin}). That way nothing gets faster than Soul Surges alone could make it.
 */
public final class SoulClaims extends AESavedData {
    private static final String NAME = "ae2_soul_claims";
    private static final SavedData.Factory<SoulClaims> FACTORY = new SavedData.Factory<>(SoulClaims::new,
            SoulClaims::load, null);

    private final Map<GlobalPos, GlobalPos> owners = new HashMap<>();
    /** Those of Soul Cards are not saved, since they are claimed again while they work. */
    private final Map<GlobalPos, GlobalPos> transientOwners = new HashMap<>();

    public static SoulClaims get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(FACTORY, NAME);
    }

    private static SoulClaims load(CompoundTag data, HolderLookup.Provider registries) {
        var claims = new SoulClaims();
        for (var entry : data.getList("claims", Tag.TAG_COMPOUND)) {
            var claim = (CompoundTag) entry;
            var machine = GlobalPos.CODEC.parse(NbtOps.INSTANCE, claim.get("machine")).result();
            var owner = GlobalPos.CODEC.parse(NbtOps.INSTANCE, claim.get("owner")).result();
            if (machine.isPresent() && owner.isPresent()) {
                claims.owners.put(machine.get(), owner.get());
            }
        }
        return claims;
    }

    @Override
    public CompoundTag save(CompoundTag data, HolderLookup.Provider registries) {
        var list = new ListTag();
        owners.forEach((machine, owner) -> {
            var claim = new CompoundTag();
            claim.put("machine", GlobalPos.CODEC.encodeStart(NbtOps.INSTANCE, machine).getOrThrow());
            claim.put("owner", GlobalPos.CODEC.encodeStart(NbtOps.INSTANCE, owner).getOrThrow());
            list.add(claim);
        });
        data.put("claims", list);
        return data;
    }

    /**
     * @return True if a Soul Broadcast or Soul Card accelerates the block.
     */
    public static boolean isClaimed(ServerLevel level, BlockPos machine) {
        var claims = get(level);
        var key = GlobalPos.of(level.dimension(), machine);
        return claims.owners.containsKey(key) || claims.transientOwners.containsKey(key);
    }

    /**
     * @return False if the machine has another owner.
     */
    public boolean claim(GlobalPos machine, GlobalPos owner) {
        if (transientOwners.containsKey(machine)) {
            return false;
        }
        var previous = owners.putIfAbsent(machine, owner);
        if (previous == null) {
            setDirty();
            return true;
        }
        return previous.equals(owner);
    }

    public void release(GlobalPos machine, GlobalPos owner) {
        if (owners.remove(machine, owner)) {
            setDirty();
        }
    }

    /**
     * Like {@link #claim}, but only until it is released or the server stops.
     */
    public boolean claimTransient(GlobalPos machine, GlobalPos owner) {
        if (owners.containsKey(machine)) {
            return false;
        }
        var previous = transientOwners.putIfAbsent(machine, owner);
        return previous == null || previous.equals(owner);
    }

    public void releaseTransient(GlobalPos machine, GlobalPos owner) {
        transientOwners.remove(machine, owner);
    }
}
