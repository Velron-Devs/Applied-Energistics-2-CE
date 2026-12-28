package appeng.core.network.occult;

import appeng.menu.occult.SoulReliquaryMenu;
import appeng.api.integrations.occultism.soul.FilterEntry;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record AddReliquaryTagPayload(int containerId, ResourceLocation tag) implements CustomPacketPayload {
   public static final Type<AddReliquaryTagPayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "add_reliquary_tag"));
   public static final StreamCodec<ByteBuf, AddReliquaryTagPayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT, AddReliquaryTagPayload::containerId, ResourceLocation.STREAM_CODEC, AddReliquaryTagPayload::tag, AddReliquaryTagPayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(AddReliquaryTagPayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof SoulReliquaryMenu menu && menu.containerId == payload.containerId() && menu.stillValid(context.player())) {
         SoulReliquaryMenu.addTagAndReport(menu.reliquary(), FilterEntry.tagKey(payload.tag()), context.player());
      }
   }
}
