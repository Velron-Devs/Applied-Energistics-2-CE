package appeng.resourcecells;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;

/**
 * The only key of a {@link SimpleKeyType}. There is one subclass per resource since key types are told apart by the
 * class of their keys.
 */
public abstract class SimpleKey extends AEKey {
    private final ResourceType resource;

    private SimpleKey(ResourceType resource) {
        this.resource = resource;
    }

    public static final class Energy extends SimpleKey {
        Energy(ResourceType resource) {
            super(resource);
        }
    }

    public static final class Xp extends SimpleKey {
        Xp(ResourceType resource) {
            super(resource);
        }
    }

    public static final class Source extends SimpleKey {
        Source(ResourceType resource) {
            super(resource);
        }
    }

    public static final class Mana extends SimpleKey {
        Mana(ResourceType resource) {
            super(resource);
        }
    }

    public static final class Blood extends SimpleKey {
        Blood(ResourceType resource) {
            super(resource);
        }
    }

    public static final class Soul extends SimpleKey {
        Soul(ResourceType resource) {
            super(resource);
        }
    }

    @Override
    public AEKeyType getType() {
        return resource.keyType();
    }

    @Override
    public AEKey dropSecondary() {
        return this;
    }

    @Override
    public CompoundTag toTag(HolderLookup.Provider registries) {
        return new CompoundTag();
    }

    @Override
    public Object getPrimaryKey() {
        return resource;
    }

    @Override
    public ResourceLocation getId() {
        return resource.keyType().getId();
    }

    @Override
    public String getModId() {
        return resource.requiredMod() != null ? resource.requiredMod() : super.getModId();
    }

    @Override
    public void writeToPacket(RegistryFriendlyByteBuf data) {
    }

    @Override
    protected Component computeDisplayName() {
        return resource.keyType().getDescription();
    }

    @Override
    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
        // Voided, like fluids
    }

    @Override
    public boolean hasComponents() {
        return false;
    }

    @Override
    public String toString() {
        return getId().toString();
    }
}
