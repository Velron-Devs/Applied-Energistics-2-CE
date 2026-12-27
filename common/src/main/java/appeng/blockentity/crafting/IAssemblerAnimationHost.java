package appeng.blockentity.crafting;

import org.jetbrains.annotations.Nullable;

import appeng.api.implementations.IPowerChannelState;
import appeng.client.render.crafting.AssemblerAnimationStatus;

/**
 * An assembler that shows the item it crafted last.
 */
public interface IAssemblerAnimationHost extends IPowerChannelState {
    void setAnimationStatus(@Nullable AssemblerAnimationStatus status);

    @Nullable
    AssemblerAnimationStatus getAnimationStatus();
}
