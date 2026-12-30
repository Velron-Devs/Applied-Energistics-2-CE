package appeng.helpers.astral;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

/** User configuration only; never include inventories, tanks, ownership or work in progress. */
public interface MemoryCardSettings {
    MachineUpgrades upgrades();

    default boolean canUseMemoryCard(Player player) {
        return true;
    }

    default CompoundTag exportMemoryCardSettings() {
        return new CompoundTag();
    }

    default void importMemoryCardSettings(CompoundTag settings) {
    }
}
