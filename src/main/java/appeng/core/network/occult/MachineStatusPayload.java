package appeng.core.network.occult;

import appeng.menu.occult.MachineStatusMenu;

import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MachineStatusPayload(int containerId, List<Component> lines) implements CustomPacketPayload {
   public static final Type<MachineStatusPayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "machine_status"));
   public static final StreamCodec<RegistryFriendlyByteBuf, MachineStatusPayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      MachineStatusPayload::containerId,
      ComponentSerialization.STREAM_CODEC.apply(ByteBufCodecs.list()),
      MachineStatusPayload::lines,
      MachineStatusPayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(MachineStatusPayload payload, IPayloadContext context) {
      context.enqueueWork(() -> {
         if (context.player().containerMenu instanceof MachineStatusMenu menu && menu.containerId == payload.containerId()) {
            menu.setLines(payload.lines());
         }
      });
   }
}
