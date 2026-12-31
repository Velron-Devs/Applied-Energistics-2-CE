package appeng.integration.modules.mekanism;

import java.util.Objects;
import java.util.stream.Stream;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.tags.TagKey;

import mekanism.api.MekanismAPI;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;
import appeng.core.localization.ChemicalText;

/**
 * Chemicals behave like fluids: same units, transfer speed and bytes.
 */
public final class ChemicalKeyType extends AEKeyType {

    public static final AEKeyType TYPE = new ChemicalKeyType();

    /**
     * Mekanism counts chemicals in thousandths of a bucket on both loaders, unlike fluids, which are droplets on
     * Fabric.
     */
    static final int BUCKET = 1000;

    private ChemicalKeyType() {
        super(AppEng.makeId("chemical"), ChemicalKey.class, ChemicalText.Chemicals.text());
    }

    @Override
    public MapCodec<? extends AEKey> codec() {
        return ChemicalKey.MAP_CODEC;
    }

    @Override
    public int getAmountPerOperation() {
        return BUCKET / 8;
    }

    @Override
    public int getAmountPerByte() {
        return 8 * BUCKET;
    }

    @Override
    public ChemicalKey readFromPacket(RegistryFriendlyByteBuf input) {
        Objects.requireNonNull(input);
        return ChemicalKey.fromPacket(input);
    }

    @Override
    public AEKey loadKeyFromTag(HolderLookup.Provider registries, CompoundTag tag) {
        return ChemicalKey.fromTag(registries, tag);
    }

    @Override
    public int getAmountPerUnit() {
        return BUCKET;
    }

    @Override
    public Stream<TagKey<?>> getTagNames() {
        return MekanismAPI.CHEMICAL_REGISTRY.getTagNames().map(t -> t);
    }

    @Override
    public String getUnitSymbol() {
        return "B";
    }
}
