/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.helpers;

import java.util.function.BiConsumer;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

import appeng.api.ids.AEComponents;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.ISubMenu;
import appeng.menu.locator.ItemMenuHostLocator;
import appeng.parts.encoding.PatternEncodingLogic;

public class WirelessPatternEncodingTerminalMenuHost<T extends WirelessTerminalItem>
        extends WirelessTerminalMenuHost<T> implements IPatternTerminalMenuHost, IPatternTerminalLogicHost {
    private final PatternEncodingLogic logic = new PatternEncodingLogic(this);

    public WirelessPatternEncodingTerminalMenuHost(T item, Player player, ItemMenuHostLocator locator,
            BiConsumer<Player, ISubMenu> returnToMainMenu) {
        super(item, player, locator, returnToMainMenu);
        var data = getItemStack().getOrDefault(AEComponents.WIRELESS_PATTERN_LOGIC, CustomData.EMPTY);
        if (!data.isEmpty()) {
            logic.readFromNBT(data.copyTag(), player.registryAccess());
        }
    }

    @Override
    public PatternEncodingLogic getLogic() {
        return logic;
    }

    @Override
    public Level getLevel() {
        return getPlayer().level();
    }

    @Override
    public void markForSave() {
        if (isClientSide()) {
            return;
        }
        var tag = new CompoundTag();
        logic.writeToNBT(tag, getPlayer().registryAccess());
        getItemStack().set(AEComponents.WIRELESS_PATTERN_LOGIC, CustomData.of(tag));
    }
}
