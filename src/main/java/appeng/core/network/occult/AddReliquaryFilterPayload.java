package appeng.core.network.occult;

import appeng.menu.occult.SoulReliquaryMenu;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record AddReliquaryFilterPayload(int containerId, ResourceLocation entity) implements CustomPacketPayload {
   public static final Type<AddReliquaryFilterPayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "add_reliquary_filter"));
   public static final StreamCodec<ByteBuf, AddReliquaryFilterPayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      AddReliquaryFilterPayload::containerId,
      ResourceLocation.STREAM_CODEC,
      AddReliquaryFilterPayload::entity,
      AddReliquaryFilterPayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(AddReliquaryFilterPayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof SoulReliquaryMenu menu
         && menu.containerId == payload.containerId()
         && menu.stillValid(context.player())
         && BuiltInRegistries.ENTITY_TYPE.containsKey(payload.entity())) {
         SoulReliquaryMenu.addAndReport(menu.reliquary(), (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(payload.entity()), context.player());
      }
   }
}
