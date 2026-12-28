package appeng.api.integrations.occultism.soul;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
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

public final class SoulKey extends AEKey {
   public static final MapCodec<SoulKey> MAP_CODEC = BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("id").xmap(SoulKey::of, SoulKey::entityType);
   public static final Codec<SoulKey> CODEC = MAP_CODEC.codec();
   private static final Map<EntityType<?>, SoulKey> CACHE = new ConcurrentHashMap<>();
   private final EntityType<?> entityType;

   private SoulKey(EntityType<?> entityType) {
      this.entityType = entityType;
   }

   public static SoulKey of(EntityType<?> entityType) {
      return CACHE.computeIfAbsent(entityType, SoulKey::new);
   }

   public EntityType<?> entityType() {
      return this.entityType;
   }

   public AEKeyType getType() {
      return SoulKeyType.INSTANCE;
   }

   public AEKey dropSecondary() {
      return this;
   }

   public CompoundTag toTag(Provider registries) {
      CompoundTag tag = new CompoundTag();
      tag.putString("id", this.getId().toString());
      return tag;
   }

   public Object getPrimaryKey() {
      return this.entityType;
   }

   public ResourceLocation getId() {
      return BuiltInRegistries.ENTITY_TYPE.getKey(this.entityType);
   }

   public void writeToPacket(RegistryFriendlyByteBuf buf) {
      buf.writeResourceLocation(this.getId());
   }

   static SoulKey readFromPacket(RegistryFriendlyByteBuf buf) {
      return of((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(buf.readResourceLocation()));
   }

   protected Component computeDisplayName() {
      return Component.translatable("key.ae2.soul", new Object[]{this.entityType.getDescription()});
   }

   public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
   }

   public boolean hasComponents() {
      return false;
   }

   public boolean isTagged(TagKey<?> tag) {
      return tag.registry() == Registries.ENTITY_TYPE && this.entityType.is((TagKey)tag.cast(Registries.ENTITY_TYPE).orElseThrow());
   }

   public boolean equals(Object o) {
      return o instanceof SoulKey other && other.entityType == this.entityType;
   }

   public int hashCode() {
      return this.entityType.hashCode();
   }

   public String toString() {
      return "SoulKey[" + this.getId() + "]";
   }
}
