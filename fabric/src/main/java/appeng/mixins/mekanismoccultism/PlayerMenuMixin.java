package appeng.mixins.mekanismoccultism;

import java.util.OptionalInt;
import java.util.function.Consumer;

import com.klikli_dev.occultism.fabric.common.extensions.IPlayerExtension;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;

import mekanism.fabric.menu.ExtendedMenus;

import appeng.integration.modules.mekanism.occultism.AttachedData;
import appeng.integration.modules.mekanism.occultism.OccultismMenuData;

/**
 * See {@link AttachedData}. Each mod sends the data of its menus in its own way, so the caller decides.
 */
@Mixin(value = Player.class, priority = 500)
public abstract class PlayerMenuMixin {
    @Unique
    private static final StackWalker AE2_CALLER = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);

    public OptionalInt openMenu(MenuProvider provider, Consumer<RegistryFriendlyByteBuf> data) {
        var player = (Player) (Object) this;
        if (!AE2_CALLER.getCallerClass().getName().startsWith("com.klikli_dev.")) {
            return ExtendedMenus.openMenu(player, provider, data);
        }
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return OptionalInt.empty();
        }
        return serverPlayer.openMenu(new IPlayerExtension.ExtraDataProvider(provider,
                OccultismMenuData.write(serverPlayer, data)));
    }
}
