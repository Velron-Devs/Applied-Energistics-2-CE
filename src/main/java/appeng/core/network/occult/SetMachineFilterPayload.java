package appeng.core.network.occult;

import appeng.menu.occult.SpiritMachineMenu;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SetMachineFilterPayload(int containerId, int slot, ResourceLocation item) implements CustomPacketPayload {
   public static final Type<SetMachineFilterPayload> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("ae2", "set_machine_filter"));
   public static final StreamCodec<ByteBuf, SetMachineFilterPayload> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.VAR_INT,
      SetMachineFilterPayload::containerId,
      ByteBufCodecs.VAR_INT,
      SetMachineFilterPayload::slot,
      ResourceLocation.STREAM_CODEC,
      SetMachineFilterPayload::item,
      SetMachineFilterPayload::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(SetMachineFilterPayload payload, IPayloadContext context) {
      if (context.player().containerMenu instanceof SpiritMachineMenu menu
         && menu.containerId == payload.containerId()
         && menu.stillValid(context.player())
         && payload.slot() >= 0
         && payload.slot() < 9
         && BuiltInRegistries.ITEM.containsKey(payload.item())) {
         menu.machine().setFilter(payload.slot(), new ItemStack((ItemLike)BuiltInRegistries.ITEM.get(payload.item())));
      }
   }
}
