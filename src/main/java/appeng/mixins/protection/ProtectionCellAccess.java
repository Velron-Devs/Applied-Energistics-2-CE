package appeng.mixins.protection;

import appeng.me.cells.BasicCellInventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BasicCellInventory.class)
public interface ProtectionCellAccess {
    @Accessor("i") ItemStack ae2$cellItem();
    @Accessor("hasVoidUpgrade") boolean ae2$voidsOverflow();
}
