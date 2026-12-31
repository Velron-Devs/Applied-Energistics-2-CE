package appeng.integration.modules.mekanism.occultism;

import java.util.function.Consumer;

import io.netty.buffer.Unpooled;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public final class OccultismMenuData {
    private OccultismMenuData() {
    }

    public static byte[] write(ServerPlayer player, Consumer<RegistryFriendlyByteBuf> data) {
        var buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), player.registryAccess());
        try {
            data.accept(buffer);
            var bytes = new byte[buffer.readableBytes()];
            buffer.readBytes(bytes);
            return bytes;
        } finally {
            buffer.release();
        }
    }
}
