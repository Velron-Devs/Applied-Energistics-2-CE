package appeng.integration.modules.occultism.viewers;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.client.SummonerScreen;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.integration.modules.occultism.summoner.SummonerMenu;

/**
 * The plus button of a recipe viewer, on a summoning ritual with a Summoner open.
 */
final class SummonRequest {
    private static final int MAX_TRANSFER = 10;

    private SummonRequest() {
    }

    /**
     * Null if it can be asked for.
     */
    @Nullable
    static OccultismText getProblem(SummonerMenu menu, ResourceLocation recipe) {
        var entry = menu.getEntry(SummonTarget.ofRitual(recipe));
        if (entry == null) {
            return OccultismText.ViewerNotListed;
        }
        return entry.missing() != 0 ? OccultismText.ViewerNotReady : null;
    }

    static void send(SummonerMenu menu, ResourceLocation recipe, boolean many) {
        var target = SummonTarget.ofRitual(recipe);
        menu.summon(target, many ? MAX_TRANSFER : 1, false);
        if (Minecraft.getInstance().screen instanceof SummonerScreen screen) {
            screen.select(target);
        }
    }
}
