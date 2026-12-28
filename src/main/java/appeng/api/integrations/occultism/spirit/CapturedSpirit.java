package appeng.api.integrations.occultism.spirit;

import appeng.helpers.occult.ChamberTier;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import com.klikli_dev.occultism.registry.OccultismEntities;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.Nullable;

public record CapturedSpirit(ResourceLocation type, String name, int skin, CompoundTag data, String job) {
   public static final Codec<CapturedSpirit> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("type").forGetter(CapturedSpirit::type),
            Codec.STRING.optionalFieldOf("name", "").forGetter(CapturedSpirit::name),
            Codec.INT.optionalFieldOf("skin", 0).forGetter(CapturedSpirit::skin),
            CompoundTag.CODEC.optionalFieldOf("data", new CompoundTag()).forGetter(CapturedSpirit::data),
            Codec.STRING.optionalFieldOf("job", "").forGetter(CapturedSpirit::job)
         )
         .apply(instance, CapturedSpirit::new)
   );
   public static final StreamCodec<RegistryFriendlyByteBuf, CapturedSpirit> STREAM_CODEC = StreamCodec.composite(
      ResourceLocation.STREAM_CODEC,
      CapturedSpirit::type,
      ByteBufCodecs.STRING_UTF8,
      CapturedSpirit::name,
      ByteBufCodecs.VAR_INT,
      CapturedSpirit::skin,
      ByteBufCodecs.COMPOUND_TAG,
      CapturedSpirit::data,
      ByteBufCodecs.STRING_UTF8,
      CapturedSpirit::job,
      CapturedSpirit::new
   );
   private static final String[] TRANSIENT = new String[]{"UUID", "Pos", "Motion", "Rotation", "Passengers", "FallDistance"};
   private static final Map<ChamberTier, Supplier<? extends EntityType<?>>> TYPES = Map.of(
      ChamberTier.FOLIOT,
      OccultismEntities.FOLIOT,
      ChamberTier.DJINNI,
      OccultismEntities.DJINNI,
      ChamberTier.AFRIT,
      OccultismEntities.AFRIT,
      ChamberTier.MARID,
      OccultismEntities.MARID
   );

   public CapturedSpirit(ResourceLocation type, String name, int skin, CompoundTag data) {
      this(type, name, skin, data, "");
   }

   public CapturedSpirit(ResourceLocation type, String name, int skin) {
      this(type, name, skin, new CompoundTag(), "");
   }

   public static CapturedSpirit ofTier(ChamberTier tier) {
      return new CapturedSpirit(BuiltInRegistries.ENTITY_TYPE.getKey(TYPES.get(tier).get()), "", 0);
   }

   public static boolean canCapture(Entity entity) {
      return entity instanceof SpiritEntity && tierOf(entity.getType()) != null;
   }

   @Nullable
   public static CapturedSpirit of(Entity entity) {
      if (!canCapture(entity)) {
         return null;
      }

      SpiritEntity spirit = (SpiritEntity)entity;
      Component custom = spirit.getCustomName();
      CompoundTag data = new CompoundTag();
      spirit.saveWithoutId(data);

      for (String key : TRANSIENT) {
         data.remove(key);
      }

      return new CapturedSpirit(
         BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()),
         custom == null ? "" : custom.getString(),
         (Integer)spirit.getEntityData().get(SpiritEntity.SKIN),
         data,
         spirit.getJobID()
      );
   }

   @Nullable
   private static ChamberTier tierOf(EntityType<?> type) {
      for (Entry<ChamberTier, Supplier<? extends EntityType<?>>> entry : TYPES.entrySet()) {
         if (entry.getValue().get() == type) {
            return entry.getKey();
         }
      }

      return null;
   }

   public EntityType<?> entityType() {
      return (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(this.type);
   }

   public ChamberTier tier() {
      ChamberTier tier = tierOf(this.entityType());
      return tier == null ? ChamberTier.FOLIOT : tier;
   }

   public Component displayName() {
      return (Component)(this.name.isEmpty() ? this.entityType().getDescription() : Component.literal(this.name));
   }
}
