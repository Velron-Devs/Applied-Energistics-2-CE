package appeng.integration.modules.occultism.summoner;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;
import appeng.integration.modules.occultism.OccultismText;

public final class SummonKeyType extends AEKeyType {
    public static final SummonKeyType INSTANCE = new SummonKeyType();

    private SummonKeyType() {
        super(AppEng.makeId("summon_request"), SummonKey.class, OccultismText.Summons.text());
    }

    @Override
    public MapCodec<? extends AEKey> codec() {
        return SummonKey.MAP_CODEC;
    }

    @Override
    public AEKey readFromPacket(RegistryFriendlyByteBuf input) {
        return new SummonKey(SummonTarget.STREAM_CODEC.decode(input));
    }
}
