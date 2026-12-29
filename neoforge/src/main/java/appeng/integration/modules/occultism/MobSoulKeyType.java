package appeng.integration.modules.occultism;

import java.util.stream.Stream;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.tags.TagKey;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;

/**
 * Not to be confused with the souls of Industrial Foregoing Souls, which are all alike.
 */
public final class MobSoulKeyType extends AEKeyType {
    public static final MobSoulKeyType INSTANCE = new MobSoulKeyType();

    private MobSoulKeyType() {
        super(AppEng.makeId("mob_soul"), MobSoulKey.class, OccultismText.MobSouls.text());
    }

    @Override
    public MapCodec<? extends AEKey> codec() {
        return MobSoulKey.MAP_CODEC;
    }

    @Override
    public AEKey readFromPacket(RegistryFriendlyByteBuf input) {
        return MobSoulKey.of(BuiltInRegistries.ENTITY_TYPE.byId(input.readVarInt()));
    }

    @Override
    public int getAmountPerByte() {
        return 8;
    }

    @Override
    public Stream<TagKey<?>> getTagNames() {
        return BuiltInRegistries.ENTITY_TYPE.getTagNames().map(tag -> tag);
    }
}
