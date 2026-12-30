package appeng.integration.modules.occultism.infusion;

import com.mojang.serialization.Codec;

import org.jetbrains.annotations.Nullable;

import io.netty.buffer.ByteBuf;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

import appeng.integration.modules.occultism.OccultismText;

/**
 * What a ritual can add to a piece of gear of any mod. Each piece only takes one.
 * <p>
 * The mixins ask for it on every item, so nothing here may need Occultism.
 */
public enum RitualInfusion implements StringRepresentable {
    THIRD_EYE_HELM("third_eye_helm", 0xB58CF0, false, OccultismText.InfusionThirdEyeHelm,
            OccultismText.InfusionThirdEyeHelmHint),
    ETHEREAL_BOOTS("ethereal_boots", 0xE6DDF2, false, OccultismText.InfusionEtherealBoots,
            OccultismText.InfusionEtherealBootsHint),
    BOUND_TOOL("bound_tool", 0x37C6D0, true, OccultismText.InfusionBoundTool, OccultismText.InfusionBoundToolHint),
    ANIMA_BOW("anima_bow", 0x37C6D0, true, OccultismText.InfusionAnimaBow, OccultismText.InfusionAnimaBowHint),
    REAPING_BLADE("reaping_blade", 0xD8344E, true, OccultismText.InfusionReapingBlade,
            OccultismText.InfusionReapingBladeHint),
    SMELTING_TOOL("smelting_tool", 0xFF8A3D, false, OccultismText.InfusionSmeltingTool,
            OccultismText.InfusionSmeltingToolHint),
    SOUL_AEGIS("soul_aegis", 0x8EF4E2, true, OccultismText.InfusionSoulAegis, OccultismText.InfusionSoulAegisHint),
    GATHERING_GREAVES("gathering_greaves", 0x5A7CFF, true, OccultismText.InfusionGatheringGreaves,
            OccultismText.InfusionGatheringGreavesHint);

    public static final Codec<RitualInfusion> CODEC = StringRepresentable.fromEnum(RitualInfusion::values);
    public static final StreamCodec<ByteBuf, RitualInfusion> STREAM_CODEC = ByteBufCodecs.VAR_INT
            .map(index -> values()[index], RitualInfusion::ordinal);

    // Only registered with Occultism. Without it, no item has them.
    public static final DataComponentType<RitualInfusion> COMPONENT = DataComponentType.<RitualInfusion>builder()
            .persistent(CODEC).networkSynchronized(STREAM_CODEC).build();
    /** The machine whose network it uses. */
    public static final DataComponentType<GlobalPos> LINK = DataComponentType.<GlobalPos>builder()
            .persistent(GlobalPos.CODEC).networkSynchronized(GlobalPos.STREAM_CODEC).build();
    /** The game time from which a Soul Aegis can save its owner again. */
    public static final DataComponentType<Long> READY_AT = DataComponentType.<Long>builder()
            .persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG).build();

    private final String id;
    private final int color;
    private final boolean needsLink;
    private final OccultismText name;
    private final OccultismText hint;

    RitualInfusion(String id, int color, boolean needsLink, OccultismText name, OccultismText hint) {
        this.id = id;
        this.color = color;
        this.needsLink = needsLink;
        this.name = name;
        this.hint = hint;
    }

    @Nullable
    public static RitualInfusion get(ItemStack stack) {
        return stack.get(COMPONENT);
    }

    public boolean isOn(ItemStack stack) {
        return get(stack) == this;
    }

    public ItemStack applyTo(ItemStack stack) {
        var infused = stack.copyWithCount(1);
        infused.set(COMPONENT, this);
        infused.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return infused;
    }

    @Override
    public String getSerializedName() {
        return id;
    }

    public int getColor() {
        return color;
    }

    public boolean needsLink() {
        return needsLink;
    }

    public OccultismText getName() {
        return name;
    }

    public OccultismText getHint() {
        return hint;
    }
}
