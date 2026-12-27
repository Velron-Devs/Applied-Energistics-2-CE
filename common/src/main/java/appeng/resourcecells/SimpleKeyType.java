package appeng.resourcecells;

import java.util.function.Function;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.AppEng;

/**
 * A key space containing exactly one key.
 */
public final class SimpleKeyType extends AEKeyType {
    private final ResourceType resource;
    private final SimpleKey key;
    private final MapCodec<SimpleKey> codec;
    private final String unit;
    private final int amountPerByte;
    private final int amountPerOperation;
    private final int clickAmount;

    SimpleKeyType(ResourceType resource, Class<? extends SimpleKey> keyClass,
            Function<ResourceType, SimpleKey> keyFactory, String unit, int amountPerByte, int amountPerOperation,
            int clickAmount) {
        super(AppEng.makeId(resource.id()), keyClass, ResourceText.of(resource).text());
        this.resource = resource;
        this.key = keyFactory.apply(resource);
        this.codec = MapCodec.unit(this.key);
        this.unit = unit;
        this.amountPerByte = amountPerByte;
        this.amountPerOperation = amountPerOperation;
        this.clickAmount = clickAmount;
    }

    /**
     * @return How much of a key is moved by a single click in a terminal. Falls back to one unit for other key types.
     */
    public static long clickAmount(AEKey what) {
        return what.getType() instanceof SimpleKeyType type ? type.clickAmount : what.getAmountPerUnit();
    }

    public ResourceType resource() {
        return resource;
    }

    public SimpleKey key() {
        return key;
    }

    public int clickAmount() {
        return clickAmount;
    }

    @Override
    public MapCodec<? extends AEKey> codec() {
        return codec;
    }

    @Override
    public AEKey readFromPacket(RegistryFriendlyByteBuf input) {
        return key;
    }

    @Override
    public AEKey loadKeyFromTag(HolderLookup.Provider registries, CompoundTag tag) {
        return key;
    }

    @Override
    public int getAmountPerByte() {
        return amountPerByte;
    }

    @Override
    public int getAmountPerOperation() {
        return amountPerOperation;
    }

    @Override
    public String getUnitSymbol() {
        return unit;
    }
}
