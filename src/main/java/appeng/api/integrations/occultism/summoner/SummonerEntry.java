package appeng.api.integrations.occultism.summoner;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record SummonerEntry(SummonTarget target, long count, int missingMask, int power) {
   public static final StreamCodec<ByteBuf, SummonerEntry> STREAM_CODEC = StreamCodec.composite(
      SummonTarget.STREAM_CODEC,
      SummonerEntry::target,
      ByteBufCodecs.VAR_LONG,
      SummonerEntry::count,
      ByteBufCodecs.VAR_INT,
      SummonerEntry::missingMask,
      ByteBufCodecs.VAR_INT,
      SummonerEntry::power,
      SummonerEntry::new
   );

   public boolean ready() {
      return this.target.soul() ? this.count > 0L : this.missingMask == 0;
   }
}
