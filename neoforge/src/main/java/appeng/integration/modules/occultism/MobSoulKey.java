package appeng.integration.modules.occultism;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;

/**
 * The soul of a kind of mob. There is a single instance for each.
 */
public final class MobSoulKey extends AEKey {
    static final MapCodec<MobSoulKey> MAP_CODEC = BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("id")
            .xmap(MobSoulKey::of, MobSoulKey::getEntityType);

    private static final Map<EntityType<?>, MobSoulKey> KEYS = new ConcurrentHashMap<>();

    private final EntityType<?> entityType;

    private MobSoulKey(EntityType<?> entityType) {
        this.entityType = entityType;
    }

    public static MobSoulKey of(EntityType<?> entityType) {
        return KEYS.computeIfAbsent(entityType, MobSoulKey::new);
    }

    public EntityType<?> getEntityType() {
        return entityType;
    }

    @Override
    public AEKeyType getType() {
        return MobSoulKeyType.INSTANCE;
    }

    @Override
    public AEKey dropSecondary() {
        return this;
    }

    @Override
    public CompoundTag toTag(HolderLookup.Provider registries) {
        var tag = new CompoundTag();
        tag.putString("id", getId().toString());
        return tag;
    }

    @Override
    public Object getPrimaryKey() {
        return entityType;
    }

    @Override
    public ResourceLocation getId() {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
    }

    @Override
    public void writeToPacket(RegistryFriendlyByteBuf data) {
        data.writeVarInt(BuiltInRegistries.ENTITY_TYPE.getId(entityType));
    }

    @Override
    protected Component computeDisplayName() {
        return OccultismText.SoulOf.text(entityType.getDescription());
    }

    @Override
    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
        // A loose soul escapes
    }

    @Override
    public boolean hasComponents() {
        return false;
    }

    @Override
    public boolean isTagged(TagKey<?> tag) {
        return tag.cast(Registries.ENTITY_TYPE).map(entityType::is).orElse(false);
    }

    @Override
    public String toString() {
        return "MobSoulKey[" + getId() + "]";
    }
}
