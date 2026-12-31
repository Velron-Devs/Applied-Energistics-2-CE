package appeng.integration.modules.mekanism;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import mekanism.api.Action;
import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.attribute.ChemicalAttributeValidator;
import mekanism.api.radiation.IRadiationManager;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.core.AELog;

public final class ChemicalKey extends AEKey {

    public static final MapCodec<ChemicalKey> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Chemical.HOLDER_CODEC.fieldOf("id").forGetter(key -> key.getStack().getChemicalHolder()))
            .apply(instance, chemical -> ChemicalKey.of(new ChemicalStack(chemical, 1))));
    public static final Codec<ChemicalKey> CODEC = MAP_CODEC.codec();

    private final ChemicalStack stack;

    private ChemicalKey(ChemicalStack stack) {
        this.stack = stack;
    }

    @Nullable
    public static ChemicalKey of(ChemicalStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        // Not a copy of the stack: on Fabric it can refer to its chemical in a way that cannot be saved
        return of(stack.getChemical());
    }

    @Nullable
    public static ChemicalKey of(Chemical chemical) {
        var stack = new ChemicalStack(MekanismAPI.CHEMICAL_REGISTRY.wrapAsHolder(chemical), 1);
        return stack.isEmpty() ? null : new ChemicalKey(stack);
    }

    public ChemicalStack getStack() {
        return stack;
    }

    static Action action(Actionable mode) {
        return mode.isSimulate() ? Action.SIMULATE : Action.EXECUTE;
    }

    public ChemicalStack withAmount(long amount) {
        return stack.copyWithAmount(amount);
    }

    @Override
    public AEKeyType getType() {
        return ChemicalKeyType.TYPE;
    }

    @Override
    public AEKey dropSecondary() {
        return this;
    }

    /**
     * Radioactive chemicals must not get into storage cells, and must not be voided.
     */
    @Override
    public boolean isHazardous() {
        return !ChemicalAttributeValidator.DEFAULT.process(stack);
    }

    @Nullable
    public static ChemicalKey fromTag(HolderLookup.Provider registries, CompoundTag tag) {
        var ops = registries.createSerializationContext(NbtOps.INSTANCE);

        try {
            return CODEC.decode(ops, tag).getOrThrow().getFirst();
        } catch (Exception e) {
            AELog.debug("Tried to load an invalid chemical key from NBT: %s", tag, e);
            return null;
        }
    }

    @Override
    public CompoundTag toTag(HolderLookup.Provider registries) {
        var ops = registries.createSerializationContext(NbtOps.INSTANCE);
        return (CompoundTag) CODEC.encodeStart(ops, this).getOrThrow();
    }

    @Override
    public Object getPrimaryKey() {
        return stack.getChemical();
    }

    @Override
    public ResourceLocation getId() {
        return stack.getChemicalHolder().unwrapKey().orElseThrow().location();
    }

    @Override
    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
        IRadiationManager.INSTANCE.dumpRadiation(level, pos, withAmount(amount));
    }

    @Override
    protected Component computeDisplayName() {
        return stack.getChemical().getTextComponent();
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean isTagged(TagKey<?> tag) {
        // This will just return false for tags of other registries
        return stack.is((TagKey<Chemical>) tag);
    }

    @Override
    public <T> @Nullable T get(DataComponentType<T> type) {
        return null;
    }

    @Override
    public boolean hasComponents() {
        return false;
    }

    @Override
    public void writeToPacket(RegistryFriendlyByteBuf data) {
        ChemicalStack.STREAM_CODEC.encode(data, stack);
    }

    public static ChemicalKey fromPacket(RegistryFriendlyByteBuf data) {
        return new ChemicalKey(ChemicalStack.STREAM_CODEC.decode(data));
    }

    @Override
    public boolean equals(Object o) {
        return this == o || o instanceof ChemicalKey that && stack.getChemical() == that.stack.getChemical();
    }

    @Override
    public int hashCode() {
        return stack.getChemical().hashCode();
    }

    @Override
    public String toString() {
        return "ChemicalKey{" + stack.getChemical() + '}';
    }
}
