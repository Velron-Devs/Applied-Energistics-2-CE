package appeng.api.integrations.occultism.soul;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.Nullable;

public record FilterEntry(@Nullable EntityType<?> type, @Nullable TagKey<EntityType<?>> tag) {
   public static FilterEntry mob(EntityType<?> type) {
      return new FilterEntry(type, null);
   }

   public static FilterEntry tag(TagKey<EntityType<?>> tag) {
      return new FilterEntry(null, tag);
   }

   public static TagKey<EntityType<?>> tagKey(ResourceLocation id) {
      return TagKey.create(Registries.ENTITY_TYPE, id);
   }

   public boolean isTag() {
      return this.tag != null;
   }

   public boolean matches(EntityType<?> other) {
      return this.tag != null ? other.is(this.tag) : this.type == other;
   }

   public List<EntityType<?>> members() {
      return this.tag == null
         ? List.<EntityType<?>>of(this.type)
         : BuiltInRegistries.ENTITY_TYPE
            .getTag(this.tag)
            .map(set -> set.stream().<EntityType<?>>map(Holder::value).toList())
            .orElse(List.of());
   }

   public Component displayName() {
      return (Component)(this.tag != null ? Component.literal("#" + this.tag.location()) : this.type.getDescription());
   }

   public String serialize() {
      return this.tag != null ? "#" + this.tag.location() : EntityType.getKey(this.type).toString();
   }

   @Nullable
   public static FilterEntry parse(String text) {
      if (text.startsWith("#")) {
         ResourceLocation id = ResourceLocation.tryParse(text.substring(1));
         return id == null ? null : tag(tagKey(id));
      } else {
         ResourceLocation id = ResourceLocation.tryParse(text);
         return id != null && BuiltInRegistries.ENTITY_TYPE.containsKey(id) ? mob((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(id)) : null;
      }
   }
}
