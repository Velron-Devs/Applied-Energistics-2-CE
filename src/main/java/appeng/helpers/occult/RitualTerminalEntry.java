package appeng.helpers.occult;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record RitualTerminalEntry(BlockPos pos, Component machine, Component status, int progress, boolean canCancel, Optional<Component> problem) {
   public static final StreamCodec<RegistryFriendlyByteBuf, RitualTerminalEntry> STREAM_CODEC = StreamCodec.composite(
      BlockPos.STREAM_CODEC,
      RitualTerminalEntry::pos,
      ComponentSerialization.STREAM_CODEC,
      RitualTerminalEntry::machine,
      ComponentSerialization.STREAM_CODEC,
      RitualTerminalEntry::status,
      ByteBufCodecs.VAR_INT,
      RitualTerminalEntry::progress,
      ByteBufCodecs.BOOL,
      RitualTerminalEntry::canCancel,
      ByteBufCodecs.optional(ComponentSerialization.STREAM_CODEC),
      RitualTerminalEntry::problem,
      RitualTerminalEntry::new
   );
}
