package appeng.core.network.occult;

import appeng.menu.occult.RitualTerminalMenu;
import appeng.helpers.occult.RitualTerminalEntry;
import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record RitualTerminalStatePayload(int containerId, List<RitualTerminalEntry> entries) implements CustomPacketPayload {
   public static final Type<RitualTerminalStatePayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "ritual_terminal_state"));
   public static final StreamCodec<RegistryFriendlyByteBuf, RitualTerminalStatePayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      RitualTerminalStatePayload::containerId,
      RitualTerminalEntry.STREAM_CODEC.apply(ByteBufCodecs.list()),
      RitualTerminalStatePayload::entries,
      RitualTerminalStatePayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(RitualTerminalStatePayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof RitualTerminalMenu menu && menu.containerId == payload.containerId()) {
         menu.applyState(payload.entries());
      }
   }
}
