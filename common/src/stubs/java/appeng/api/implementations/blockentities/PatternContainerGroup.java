package appeng.api.implementations.blockentities;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;

public record PatternContainerGroup(AEItemKey icon, Component name, List<Component> tooltip) {

    public void writeToPacket(RegistryFriendlyByteBuf buffer) {
    }

    public static PatternContainerGroup readFromPacket(RegistryFriendlyByteBuf buffer) {
        throw new AssertionError();
    }

    @Nullable
    public static PatternContainerGroup fromMachine(Level level, BlockPos pos, Direction side) {
        throw new AssertionError();
    }
}
