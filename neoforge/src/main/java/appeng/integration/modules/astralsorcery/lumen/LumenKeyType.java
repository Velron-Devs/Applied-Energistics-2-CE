package appeng.integration.modules.astralsorcery.lumen;

import com.mojang.serialization.MapCodec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import hellfirepvp.astralsorcery.common.lumen.LumenStack;

import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;

public final class LumenKeyType extends AEKeyType {
    public static final LumenKeyType INSTANCE = new LumenKeyType();

    private LumenKeyType() {
        super(ResourceLocation.fromNamespaceAndPath(AppEng.MOD_ID, "lumen"), LumenKey.class,
                Component.translatable("keytype.ae2.astral.lumen"));
    }

    @Override
    public MapCodec<LumenKey> codec() {
        return LumenKey.MAP_CODEC;
    }

    @Override
    public LumenKey readFromPacket(RegistryFriendlyByteBuf input) {
        return LumenKey.fromPacket(input);
    }

    @Override
    public int getAmountPerByte() {
        return LumenStack.FLASK_VALUE / 100;
    }

    @Override
    public int getAmountPerOperation() {
        return LumenStack.FLASK_VALUE;
    }

    @Override
    public String getUnitSymbol() {
        return "Lm";
    }
}
