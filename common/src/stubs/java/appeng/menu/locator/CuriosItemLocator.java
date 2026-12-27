package appeng.menu.locator;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

record CuriosItemLocator(int curioSlot, BlockHitResult hitResult) implements ItemMenuHostLocator {
    public ItemStack locateItem(Player player) {
        throw new AssertionError();
    }

    public void writeToPacket(FriendlyByteBuf buf) {
    }

    public static CuriosItemLocator readFromPacket(FriendlyByteBuf buf) {
        throw new AssertionError();
    }

    public String toString() {
        throw new AssertionError();
    }
}
