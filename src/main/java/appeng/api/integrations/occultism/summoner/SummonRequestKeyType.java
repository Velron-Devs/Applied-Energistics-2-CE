package appeng.api.integrations.occultism.summoner;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public final class SummonRequestKeyType extends AEKeyType {
   public static final SummonRequestKeyType INSTANCE = new SummonRequestKeyType();

   private SummonRequestKeyType() {
      super(
         ResourceLocation.fromNamespaceAndPath("ae2", "summon_request"),
         SummonRequestKey.class,
         Component.translatable("key_type.ae2.summon_request")
      );
   }

   public MapCodec<? extends AEKey> codec() {
      return SummonRequestKey.MAP_CODEC;
   }

   public AEKey readFromPacket(RegistryFriendlyByteBuf buf) {
      return SummonRequestKey.readFromPacket(buf);
   }

   public int getAmountPerByte() {
      return 8;
   }
}
