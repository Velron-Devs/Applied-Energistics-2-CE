package appeng.integration.modules.occultism.client;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;

import appeng.api.client.AEKeyRendering;
import appeng.core.AEConfig;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSoulKeyType;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.SpiritGeodeBlock;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.infusion.RitualInfusion;
import appeng.integration.modules.occultism.summoner.SummonKey;
import appeng.integration.modules.occultism.summoner.SummonKeyType;
import appeng.items.storage.BasicStorageCell;

/**
 * Only load this class if the integration is active.
 */
public final class OccultismClient {
    private OccultismClient() {
    }

    /** The LED of the cell. Without an alpha of its own, the item would be invisible. */
    public static int getCellColor(ItemStack stack, int tintIndex) {
        return FastColor.ARGB32.opaque(BasicStorageCell.getColor(stack, tintIndex));
    }

    public static void addTooltip(ItemStack stack, List<Component> lines) {
        var tier = Ascension.of(stack);
        if (tier != null) {
            lines.add(Math.min(1, lines.size()), OccultismText.AscensionTier.text(Ascension.getName(tier))
                    .withStyle(ChatFormatting.GRAY));
        }
        if (stack.has(OccultismContent.BUNE_VAULT)) {
            lines.add(OccultismText.ConclaveKeepsVault.text().withStyle(ChatFormatting.GOLD));
        }
        if (stack.is(OccultismContent.SPIRIT_GEODE.asItem())) {
            lines.add(OccultismText.GeodeHint.text(SpiritGeodeBlock.FIRE_RADIUS).withStyle(ChatFormatting.GRAY));
        }
        var infusion = RitualInfusion.get(stack);
        if (infusion == null) {
            return;
        }
        var added = new ArrayList<Component>();
        added.add(infusion.getName().text().withColor(infusion.getColor()));
        added.add(infusion.getHint().text(AEConfig.instance().getInfusionAegisSouls())
                .withStyle(ChatFormatting.GRAY));
        var link = stack.get(RitualInfusion.LINK);
        if (link != null) {
            var pos = link.pos();
            added.add(OccultismText.InfusionTarget.text(pos.getX(), pos.getY(), pos.getZ())
                    .withStyle(ChatFormatting.DARK_AQUA));
        } else if (infusion.needsLink()) {
            added.add(OccultismText.InfusionNotLinked.text().withStyle(ChatFormatting.RED));
        }
        var level = Minecraft.getInstance().level;
        var rest = level == null ? 0 : stack.getOrDefault(RitualInfusion.READY_AT, 0L) - level.getGameTime();
        if (rest > 0) {
            added.add(OccultismText.InfusionResting.text(rest / 20 + 1).withStyle(ChatFormatting.GOLD));
        }
        lines.addAll(Math.min(1, lines.size()), added);
    }

    public static void registerKeyRendering() {
        AEKeyRendering.register(MobSoulKeyType.INSTANCE, MobSoulKey.class, new MobSoulRenderHandler());
        AEKeyRendering.register(SummonKeyType.INSTANCE, SummonKey.class, new SummonRenderHandler());
    }
}
