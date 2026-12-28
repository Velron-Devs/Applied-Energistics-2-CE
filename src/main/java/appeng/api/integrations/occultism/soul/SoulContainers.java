package appeng.api.integrations.occultism.soul;

import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class SoulContainers {
   private static final List<SoulContainers.Container> CONTAINERS = List.of(
      new SoulContainers.Container(rl("occultism", "soul_gem"), rl("minecraft", "entity_data"), true),
      new SoulContainers.Container(rl("occultism", "trinity_gem"), rl("minecraft", "entity_data"), true),
      new SoulContainers.Container(rl("occultism", "fragile_soul_gem"), rl("minecraft", "entity_data"), false),
      new SoulContainers.Container(rl("enderio", "soul_vial"), rl("enderio", "soul"), true),
      new SoulContainers.Container(rl("industrialforegoing", "mob_imprisonment_tool"), rl("industrialforegoing", "mob_imprisonment"), true)
   );

   private SoulContainers() {
   }

   public static Optional<EntityType<?>> storedEntity(ItemStack stack) {
      SoulContainers.Container container = containerFor(stack);
      if (container == null) {
         return Optional.empty();
      }

      DataComponentType<?> type = (DataComponentType<?>)BuiltInRegistries.DATA_COMPONENT_TYPE.get(container.component());
      if (type == null) {
         return Optional.empty();
      }

      TypedDataComponent<?> value = stack.getComponents().getTyped(type);
      return value == null
         ? Optional.empty()
         : value.encodeValue(NbtOps.INSTANCE)
            .result()
            .flatMap(SoulContainers::entityIdIn)
            .<EntityType<?>>flatMap(BuiltInRegistries.ENTITY_TYPE::getOptional)
            .filter(entity -> !SoulReliquaryBlockEntity.isAlwaysSpared((EntityType<?>)entity));
   }

   public static Optional<SoulContainers.Extraction> extract(ItemStack stack) {
      SoulContainers.Container container = containerFor(stack);
      return storedEntity(stack).map(entity -> {
         ItemStack empty = ItemStack.EMPTY;
         if (container.reusable()) {
            empty = stack.copyWithCount(1);
            empty.remove((DataComponentType)BuiltInRegistries.DATA_COMPONENT_TYPE.get(container.component()));
         }

         return new SoulContainers.Extraction(SoulKey.of((EntityType<?>)entity), empty);
      });
   }

   @Nullable
   private static SoulContainers.Container containerFor(ItemStack stack) {
      ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
      return CONTAINERS.stream().filter(c -> c.item().equals(id)).findFirst().orElse(null);
   }

   public static Optional<ResourceLocation> entityIdIn(Tag tag) {
      if (tag instanceof CompoundTag compound) {
         for (String field : List.of("id", "entity")) {
            if (compound.contains(field, 8)) {
               ResourceLocation id = ResourceLocation.tryParse(compound.getString(field));
               if (id != null && BuiltInRegistries.ENTITY_TYPE.containsKey(id)) {
                  return Optional.of(id);
               }
            }
         }

         for (String key : compound.getAllKeys()) {
            Optional<ResourceLocation> nested = entityIdIn(compound.get(key));
            if (nested.isPresent()) {
               return nested;
            }
         }
      }

      return Optional.empty();
   }

   private static ResourceLocation rl(String namespace, String path) {
      return ResourceLocation.fromNamespaceAndPath(namespace, path);
   }

   private record Container(ResourceLocation item, ResourceLocation component, boolean reusable) {
   }

   public record Extraction(SoulKey soul, ItemStack emptyContainer) {
   }
}
