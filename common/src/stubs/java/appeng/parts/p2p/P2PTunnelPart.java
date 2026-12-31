package appeng.parts.p2p;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.stacks.AEKeyType;
import appeng.api.util.AECableType;
import appeng.parts.AEBasePart;
import appeng.util.SettingsFrom;

public abstract class P2PTunnelPart<T extends P2PTunnelPart<T>> extends AEBasePart {
    public P2PTunnelPart(IPartItem<?> partItem) {
        super(partItem);
    }

    protected float getPowerDrainPerTick() {
        throw new AssertionError();
    }

    @Nullable
    public T getInput() {
        throw new AssertionError();
    }

    public List<T> getOutputs() {
        throw new AssertionError();
    }

    public void getBoxes(IPartCollisionHelper bch) {
    }

    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    public boolean readFromStream(RegistryFriendlyByteBuf data) {
        throw new AssertionError();
    }

    public void writeToStream(RegistryFriendlyByteBuf data) {
    }

    public float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
    }

    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder) {
    }

    public void onTunnelConfigChange() {
    }

    public void onTunnelNetworkChange() {
    }

    public short getFrequency() {
        throw new AssertionError();
    }

    public void setFrequency(short freq) {
    }

    public boolean isOutput() {
        throw new AssertionError();
    }

    void setOutput(boolean output) {
    }

    protected void deductTransportCost(long amountTransported, AEKeyType typeTransported) {
    }
}
