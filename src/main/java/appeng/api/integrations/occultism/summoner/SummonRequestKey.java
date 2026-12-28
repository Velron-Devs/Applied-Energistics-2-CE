package appeng.api.integrations.occultism.summoner;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class SummonRequestKey extends AEKey {
   public static final MapCodec<SummonRequestKey> MAP_CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(
            Codec.BOOL.fieldOf("soul").forGetter(key -> key.target.soul()), ResourceLocation.CODEC.fieldOf("id").forGetter(key -> key.target.id())
         )
         .apply(instance, (soul, id) -> of(new SummonTarget(soul, id)))
   );
   private static final Map<SummonTarget, SummonRequestKey> CACHE = new ConcurrentHashMap<>();
   private final SummonTarget target;

   private SummonRequestKey(SummonTarget target) {
      this.target = target;
   }

   public static SummonRequestKey of(SummonTarget target) {
      return CACHE.computeIfAbsent(target, SummonRequestKey::new);
   }

   public SummonTarget target() {
      return this.target;
   }

   public EntityType<?> soulType() {
      return (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(this.target.id());
   }

   public AEKeyType getType() {
      return SummonRequestKeyType.INSTANCE;
   }

   public AEKey dropSecondary() {
      return this;
   }

   public CompoundTag toTag(Provider registries) {
      return this.target.save();
   }

   public Object getPrimaryKey() {
      return this.target;
   }

   public ResourceLocation getId() {
      return this.target.id();
   }

   public void writeToPacket(RegistryFriendlyByteBuf buf) {
      buf.writeBoolean(this.target.soul());
      buf.writeResourceLocation(this.target.id());
   }

   static SummonRequestKey readFromPacket(RegistryFriendlyByteBuf buf) {
      boolean soul = buf.readBoolean();
      return of(new SummonTarget(soul, buf.readResourceLocation()));
   }

   protected Component computeDisplayName() {
      return this.target.soul()
         ? Component.translatable("key.ae2.summon_soul", new Object[]{this.soulType().getDescription()})
         : Component.translatable("key.ae2.summon_ritual", new Object[]{RitualNames.of(this.target.id())});
   }

   public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
   }

   public boolean hasComponents() {
      return false;
   }

   public boolean equals(Object o) {
      return o instanceof SummonRequestKey other && other.target.equals(this.target);
   }

   public int hashCode() {
      return this.target.hashCode();
   }

   public String toString() {
      return "SummonRequestKey[" + (this.target.soul() ? "soul " : "ritual ") + this.target.id() + "]";
   }
}
