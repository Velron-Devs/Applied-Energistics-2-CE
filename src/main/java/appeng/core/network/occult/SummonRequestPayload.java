package appeng.core.network.occult;

import appeng.blockentity.occult.SummonerBlockEntity;
import appeng.menu.occult.SummonerMenu;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SummonRequestPayload(int containerId, SummonTarget target, int count, boolean keep) implements CustomPacketPayload {
   public static final Type<SummonRequestPayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "summon_request"));
   public static final StreamCodec<ByteBuf, SummonRequestPayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      SummonRequestPayload::containerId,
      SummonTarget.STREAM_CODEC,
      SummonRequestPayload::target,
      ByteBufCodecs.VAR_INT,
      SummonRequestPayload::count,
      ByteBufCodecs.BOOL,
      SummonRequestPayload::keep,
      SummonRequestPayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(SummonRequestPayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof SummonerMenu menu && menu.containerId == payload.containerId() && menu.stillValid(context.player())) {
         SummonerBlockEntity summoner = menu.summoner();
         if (payload.keep()) {
            if (summoner.setKeep(payload.target(), payload.count(), context.player())) {
               context.player()
                  .displayClientMessage(
                     Component.translatable("message.ae2.summoner.keep_set", new Object[]{summoner.displayName(payload.target()), summoner.keepCount()})
                        .withStyle(ChatFormatting.LIGHT_PURPLE),
                     true
                  );
            } else if (summoner.lastProblem() != null) {
               context.player().displayClientMessage(summoner.lastProblem().copy().withStyle(ChatFormatting.RED), true);
            }

            menu.refreshSoon();
         } else {
            if (summoner.request(payload.target(), payload.count(), context.player())) {
               context.player()
                  .displayClientMessage(
                     Component.translatable("message.ae2.summoner.queued_request", new Object[]{summoner.displayName(payload.target()), payload.count()})
                        .withStyle(ChatFormatting.LIGHT_PURPLE),
                     true
                  );
            } else if (summoner.lastProblem() != null) {
               context.player().displayClientMessage(summoner.lastProblem().copy().withStyle(ChatFormatting.RED), true);
            }

            menu.refreshSoon();
         }
      }
   }
}
