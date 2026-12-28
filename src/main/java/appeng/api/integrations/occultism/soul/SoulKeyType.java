package appeng.api.integrations.occultism.soul;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.MapCodec;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public final class SoulKeyType extends AEKeyType {
   public static final SoulKeyType INSTANCE = new SoulKeyType();

   private SoulKeyType() {
      super(ResourceLocation.fromNamespaceAndPath("ae2", "soul"), SoulKey.class, Component.translatable("key_type.ae2.soul"));
   }

   public MapCodec<? extends AEKey> codec() {
      return SoulKey.MAP_CODEC;
   }

   public AEKey readFromPacket(RegistryFriendlyByteBuf buf) {
      return SoulKey.readFromPacket(buf);
   }

   public int getAmountPerByte() {
      return 8;
   }

   public Stream<TagKey<?>> getTagNames() {
      return BuiltInRegistries.ENTITY_TYPE.getTagNames().map(tag -> (TagKey<?>)tag);
   }
}
