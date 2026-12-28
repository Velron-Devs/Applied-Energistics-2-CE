package appeng.core.network.occult;

import appeng.api.stacks.GenericStack;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.menu.occult.ConclaveMenu;
import java.util.List;
import java.util.Optional;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ConclaveStatePayload(
   int containerId, List<ConclaveThroneBlockEntity.Requirement> requirements, Optional<Component> problem, int tributeSeconds, List<Component> status
) implements CustomPacketPayload {
   private static final StreamCodec<RegistryFriendlyByteBuf, ConclaveThroneBlockEntity.Requirement> REQUIREMENT = StreamCodec.composite(
      GenericStack.STREAM_CODEC,
      ConclaveThroneBlockEntity.Requirement::need,
      ByteBufCodecs.VAR_LONG,
      ConclaveThroneBlockEntity.Requirement::have,
      ConclaveThroneBlockEntity.Requirement::new
   );
   public static final Type<ConclaveStatePayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "conclave_state"));
   public static final StreamCodec<RegistryFriendlyByteBuf, ConclaveStatePayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      ConclaveStatePayload::containerId,
      REQUIREMENT.apply(ByteBufCodecs.list()),
      ConclaveStatePayload::requirements,
      ComponentSerialization.OPTIONAL_STREAM_CODEC,
      ConclaveStatePayload::problem,
      ByteBufCodecs.VAR_INT,
      ConclaveStatePayload::tributeSeconds,
      ComponentSerialization.STREAM_CODEC.apply(ByteBufCodecs.list()),
      ConclaveStatePayload::status,
      ConclaveStatePayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(ConclaveStatePayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof ConclaveMenu menu && menu.containerId == payload.containerId()) {
         menu.applyState(payload);
      }
   }
}
