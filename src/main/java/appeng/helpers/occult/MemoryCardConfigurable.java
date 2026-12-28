package appeng.helpers.occult;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public interface MemoryCardConfigurable {
   String settingsKind();

   void exportSettings(CompoundTag var1, Provider var2);

   void importSettings(CompoundTag var1, Provider var2, Player var3);
}
