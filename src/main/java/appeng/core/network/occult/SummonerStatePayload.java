package appeng.core.network.occult;

import appeng.menu.occult.SummonerMenu;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import appeng.api.integrations.occultism.summoner.SummonerEntry;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SummonerStatePayload(
   int containerId,
   List<SummonerEntry> entries,
   Optional<SummonTarget> current,
   Optional<Component> problem,
   Optional<SummonTarget> keepTarget,
   Optional<BlockPos> selectedAnchor,
   List<BlockPos> anchors
) implements CustomPacketPayload {
   public static final Type<SummonerStatePayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "summoner_state"));
   private static final StreamCodec<ByteBuf, List<SummonerEntry>> ENTRIES = SummonerEntry.STREAM_CODEC.apply(ByteBufCodecs.list());
   private static final StreamCodec<ByteBuf, Optional<SummonTarget>> TARGET = ByteBufCodecs.optional(SummonTarget.STREAM_CODEC);
   private static final StreamCodec<RegistryFriendlyByteBuf, Optional<Component>> PROBLEM = ByteBufCodecs.optional(ComponentSerialization.STREAM_CODEC);
   private static final StreamCodec<ByteBuf, Optional<BlockPos>> ANCHOR = ByteBufCodecs.optional(BlockPos.STREAM_CODEC);
   private static final StreamCodec<ByteBuf, List<BlockPos>> ANCHORS = BlockPos.STREAM_CODEC.apply(ByteBufCodecs.list());
   public static final StreamCodec<RegistryFriendlyByteBuf, SummonerStatePayload> STREAM_CODEC = StreamCodec.of(
      (buf, payload) -> {
         ByteBufCodecs.VAR_INT.encode(buf, payload.containerId());
         ENTRIES.encode(buf, payload.entries());
         TARGET.encode(buf, payload.current());
         PROBLEM.encode(buf, payload.problem());
         TARGET.encode(buf, payload.keepTarget());
         ANCHOR.encode(buf, payload.selectedAnchor());
         ANCHORS.encode(buf, payload.anchors());
      },
      buf -> new SummonerStatePayload(
         (Integer)ByteBufCodecs.VAR_INT.decode(buf),
         (List<SummonerEntry>)ENTRIES.decode(buf),
         (Optional<SummonTarget>)TARGET.decode(buf),
         (Optional<Component>)PROBLEM.decode(buf),
         (Optional<SummonTarget>)TARGET.decode(buf),
         (Optional<BlockPos>)ANCHOR.decode(buf),
         (List<BlockPos>)ANCHORS.decode(buf)
      )
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(SummonerStatePayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof SummonerMenu menu && menu.containerId == payload.containerId()) {
         menu.applyState(payload);
      }
   }
}
