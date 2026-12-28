package appeng.api.integrations.occultism.summoner;

import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public record SummonTarget(boolean soul, ResourceLocation id) {
   public static final StreamCodec<ByteBuf, SummonTarget> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.BOOL, SummonTarget::soul, ResourceLocation.STREAM_CODEC, SummonTarget::id, SummonTarget::new
   );

   public CompoundTag save() {
      CompoundTag tag = new CompoundTag();
      tag.putBoolean("soul", this.soul);
      tag.putString("id", this.id.toString());
      return tag;
   }

   @Nullable
   public static SummonTarget load(CompoundTag tag) {
      ResourceLocation id = ResourceLocation.tryParse(tag.getString("id"));
      return id == null ? null : new SummonTarget(tag.getBoolean("soul"), id);
   }
}
