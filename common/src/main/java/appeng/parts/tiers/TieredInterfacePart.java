package appeng.parts.tiers;

import java.util.EnumMap;
import java.util.Map;

import net.minecraft.world.entity.player.Player;

import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.parts.PartModels;
import appeng.core.AppEng;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.helpers.InterfaceLogic;
import appeng.items.tiers.TieredInterfacePartItem;
import appeng.menu.ISubMenu;
import appeng.menu.MenuOpener;
import appeng.menu.implementations.InterfaceMenu;
import appeng.menu.locator.MenuHostLocator;
import appeng.parts.PartModel;
import appeng.parts.misc.InterfacePart;

/**
 * The cable version of a tiered interface.
 */
public class TieredInterfacePart extends InterfacePart {
    private record Models(IPartModel off, IPartModel on, IPartModel hasChannel) {
    }

    private static final Map<CraftingTier, Models> TIER_MODELS = new EnumMap<>(CraftingTier.class);

    public TieredInterfacePart(IPartItem<?> partItem) {
        super(partItem);
    }

    public static void registerModels(CraftingTier tier) {
        var base = AppEng.makeId("part/" + tier.id() + "_interface_base");
        var off = AppEng.makeId("part/interface_off");
        var on = AppEng.makeId("part/interface_on");
        var channel = AppEng.makeId("part/interface_has_channel");
        PartModels.registerModels(base, off, on, channel);
        TIER_MODELS.put(tier, new Models(new PartModel(base, off), new PartModel(base, on),
                new PartModel(base, channel)));
    }

    private CraftingTier tier() {
        return ((TieredInterfacePartItem) getPartItem()).tier();
    }

    @Override
    protected InterfaceLogic createLogic() {
        return new InterfaceLogic(getMainNode(), this, getPartItem().asItem(), tier().interfaceSlots());
    }

    @Override
    public void openMenu(Player player, MenuHostLocator locator) {
        MenuOpener.open(InterfaceMenu.TIERED_TYPE, player, locator);
    }

    @Override
    public void returnToMainMenu(Player player, ISubMenu subMenu) {
        MenuOpener.returnTo(InterfaceMenu.TIERED_TYPE, player, subMenu.getLocator());
    }

    @Override
    public IPartModel getStaticModels() {
        var models = TIER_MODELS.get(tier());
        if (isActive() && isPowered()) {
            return models.hasChannel();
        }
        return isPowered() ? models.on() : models.off();
    }
}
