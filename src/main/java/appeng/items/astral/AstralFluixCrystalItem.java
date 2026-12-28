package appeng.items.astral;

import javax.annotation.Nonnull;

import appeng.core.AppEng;
import appeng.core.definitions.astral.AstralContent;
import hellfirepvp.astralsorcery.common.component.CrystalAttributesComponent;
import hellfirepvp.astralsorcery.common.entity.item.ItemEntityCrystal;
import hellfirepvp.astralsorcery.common.item.crystal.RockCrystalItem;
import hellfirepvp.astralsorcery.common.util.data.ColorWrapper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

public final class AstralFluixCrystalItem extends RockCrystalItem {
    public static final ColorWrapper COLOR = ColorWrapper.opaque(0x7CC8FF);
    public static final CrystalAttributesComponent DEFAULT_ATTRIBUTES = CrystalAttributesComponent.empty(6, 14);

    public AstralFluixCrystalItem() {
        super(DEFAULT_ATTRIBUTES);
    }

    @Override
    public ColorWrapper getItemEntityColor(ItemStack stack) {
        return COLOR;
    }

    @SubscribeEvent
    public static void restoreDroppedColor(EntityJoinLevelEvent event) {
        // The upstream entity syncs its color but does not save it to NBT.
        if (!event.getLevel().isClientSide()
                && event.getEntity() instanceof ItemEntityCrystal crystal
                && crystal.getItem().is(AstralContent.ASTRAL_FLUIX_CRYSTAL)) {
            crystal.setColor(COLOR);
        }
    }

    @Override
    @Nonnull
    public RockCrystalItem getCrystalSplitItem() {
        return this;
    }

    @Override
    public Item getAttunedItem() {
        // Also retain the material if a datapack makes this crystal eligible for attunement.
        return this;
    }
}
