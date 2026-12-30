package appeng.integration.modules.occultism.ascension;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;

import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberTier;

/**
 * The spirit that a machine is bound to. It starts with a foliot, and each seal binds the next one to it.
 */
public final class Ascension {
    public static final EnumProperty<ChamberTier> PROPERTY = EnumProperty.create("ascension", ChamberTier.class,
            tier -> tier != ChamberTier.EMPTY);

    private Ascension() {
    }

    public static ChamberTier of(BlockState state) {
        return state.hasProperty(PROPERTY) ? state.getValue(PROPERTY) : ChamberTier.FOLIOT;
    }

    public static boolean isAtLeast(BlockEntity machine, ChamberTier tier) {
        return of(machine.getBlockState()).compareTo(tier) >= 0;
    }

    /** How many seals it was given. */
    public static int getSeals(BlockEntity machine) {
        return of(machine.getBlockState()).ordinal() - ChamberTier.FOLIOT.ordinal();
    }

    /**
     * @return Null if it has no seals.
     */
    @Nullable
    public static ChamberTier of(ItemStack stack) {
        var properties = stack.get(DataComponents.BLOCK_STATE);
        var tier = properties == null ? null : properties.get(PROPERTY);
        return tier == ChamberTier.FOLIOT ? null : tier;
    }

    public static MutableComponent getName(ChamberTier tier) {
        return tier.getDisplayName().copy().withStyle(switch (tier) {
            case EMPTY, FOLIOT -> ChatFormatting.GRAY;
            case DJINNI -> ChatFormatting.GREEN;
            case AFRIT -> ChatFormatting.LIGHT_PURPLE;
            case MARID -> ChatFormatting.AQUA;
        });
    }

    /**
     * For the top of its screen.
     */
    public static Component getTitle(BlockEntity machine) {
        var state = machine.getBlockState();
        var name = state.getBlock().getName();
        return getSeals(machine) == 0 ? name : OccultismText.AscensionTitle.text(name, of(state).getDisplayName());
    }
}
