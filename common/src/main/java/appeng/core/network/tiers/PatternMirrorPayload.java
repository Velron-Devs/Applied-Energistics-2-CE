package appeng.core.network.tiers;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

import appeng.core.network.ClientboundPacket;
import appeng.core.network.CustomAppEngPayload;
import appeng.menu.tiers.ProviderMenu;

/**
 * Part of a provider's pattern inventory, used by the client to search it.
 */
public record PatternMirrorPayload(int containerId, Int2ObjectMap<ItemStack> patterns) implements ClientboundPacket {
    public static final Type<PatternMirrorPayload> TYPE = CustomAppEngPayload.createType("pattern_mirror");

    public static final StreamCodec<RegistryFriendlyByteBuf, PatternMirrorPayload> STREAM_CODEC = StreamCodec
            .of(PatternMirrorPayload::write, PatternMirrorPayload::read);

    private static void write(RegistryFriendlyByteBuf buffer, PatternMirrorPayload payload) {
        buffer.writeVarInt(payload.containerId);
        buffer.writeVarInt(payload.patterns.size());
        for (var entry : payload.patterns.int2ObjectEntrySet()) {
            buffer.writeVarInt(entry.getIntKey());
            ItemStack.OPTIONAL_STREAM_CODEC.encode(buffer, entry.getValue());
        }
    }

    private static PatternMirrorPayload read(RegistryFriendlyByteBuf buffer) {
        int containerId = buffer.readVarInt();
        int size = buffer.readVarInt();
        var patterns = new Int2ObjectLinkedOpenHashMap<ItemStack>();
        for (int i = 0; i < size; i++) {
            patterns.put(buffer.readVarInt(), ItemStack.OPTIONAL_STREAM_CODEC.decode(buffer));
        }
        return new PatternMirrorPayload(containerId, patterns);
    }

    @Override
    public void handleOnClient(Player player) {
        if (player.containerMenu instanceof ProviderMenu menu && menu.containerId == containerId) {
            menu.receiveMirror(this);
        }
    }

    @Override
    public Type<PatternMirrorPayload> type() {
        return TYPE;
    }
}
