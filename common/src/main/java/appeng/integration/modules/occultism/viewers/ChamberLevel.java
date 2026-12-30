package appeng.integration.modules.occultism.viewers;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEItemKey;
import appeng.core.AppEng;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberMaterial;
import appeng.integration.modules.occultism.chamber.ChamberRituals;
import appeng.integration.modules.occultism.chamber.ChamberTier;

/**
 * For the recipe viewers: what a Ritual Chamber needs to learn a pentacle, and what it can do then.
 *
 * @param rituals What the chamber makes
 * @param summons Items that stand for what a Summoner can call
 */
public record ChamberLevel(ChamberLine line, int index, List<ChamberMaterial> materials, List<ItemStack> rituals,
        List<ItemStack> summons) {

    public static final ResourceLocation ID = AppEng.makeId("chamber_levels");

    public static final int COLUMNS = 9;
    public static final int WIDTH = COLUMNS * 18;
    public static final int HEIGHT = 126;
    public static final int MAX_MATERIALS = 2 * COLUMNS;
    public static final int MATERIALS_Y = 22;
    public static final int TITLE_COLOR = 0x6B2FA0;
    public static final int TEXT_COLOR = 0x505050;

    /**
     * @param hint Goes below its tooltip
     */
    public record Entry(ItemStack stack, int x, int y, boolean input, Component hint) {
    }

    // Few pentacles need a second row of materials, which leaves one less for the results
    private int getMaterialRows() {
        return materials.size() > COLUMNS ? 2 : 1;
    }

    private int getMaxResults() {
        return (5 - getMaterialRows()) * COLUMNS;
    }

    public int getResultsLabelY() {
        return MATERIALS_Y + getMaterialRows() * 18 + 3;
    }

    public static List<ChamberLevel> getAll(Level level) {
        var rituals = ChamberRituals.get(level);
        var result = new ArrayList<ChamberLevel>();
        for (var line : ChamberLine.values()) {
            for (var i = 0; i < line.getLevels().size(); i++) {
                var pentacle = line.getLevels().get(i).pentacle();
                var materials = rituals.getMaterials(pentacle, level);
                if (materials.isEmpty()) {
                    continue;
                }
                var made = new ArrayList<ItemStack>();
                for (var ritual : rituals.getRituals(pentacle)) {
                    var output = ritual.getPrimaryOutput();
                    if (output.what() instanceof AEItemKey item) {
                        made.add(item.toStack((int) output.amount()));
                    }
                }
                var summons = new ArrayList<ItemStack>();
                for (var summon : rituals.getSummons(pentacle)) {
                    var shown = summon.recipe().getResultItem(level.registryAccess());
                    if (!shown.isEmpty()) {
                        summons.add(shown.copy());
                    }
                }
                result.add(new ChamberLevel(line, i, materials, made, summons));
            }
        }
        return result;
    }

    public ResourceLocation getId() {
        return AppEng.makeId("/chamber_levels/" + line.getLevels().get(index).pentacle().getPath());
    }

    public List<Entry> getEntries() {
        var entries = new ArrayList<Entry>();
        for (var i = 0; i < Math.min(materials.size(), MAX_MATERIALS); i++) {
            var material = materials.get(i);
            entries.add(new Entry(material.icon().toStack(Math.min(material.required(), 99)), i % COLUMNS * 18,
                    MATERIALS_Y + i / COLUMNS * 18, true,
                    material.chalk() ? OccultismText.ViewerGlyphs.text(material.required())
                            : OccultismText.ViewerItems.text(material.required())));
        }
        for (var i = 0; i < Math.min(getResultCount(), getMaxResults()); i++) {
            var made = i < rituals.size();
            entries.add(new Entry(made ? rituals.get(i) : summons.get(i - rituals.size()), i % COLUMNS * 18,
                    getResultsLabelY() + 11 + i / COLUMNS * 18, false,
                    made ? OccultismText.ViewerAtChamber.text() : OccultismText.ViewerAtSummoner.text()));
        }
        return entries;
    }

    private int getResultCount() {
        return rituals.size() + summons.size();
    }

    public Component getTitle(Font font) {
        var level = line.getLevels().get(index);
        var title = OccultismText.ViewerTitle.text(line.getDisplayName(), index + 1, line.getLevels().size(),
                level.getDisplayName());
        return Component.literal(font.plainSubstrByWidth(title.getString(), WIDTH));
    }

    public Component getRequirement() {
        var tier = line.getLevels().get(index).minTier();
        return tier == ChamberTier.EMPTY ? OccultismText.ViewerAnyChamber.text()
                : OccultismText.ViewerMinTier.text(tier.getDisplayName());
    }

    public Component getResultsLabel() {
        var count = getResultCount();
        if (count == 0) {
            return OccultismText.ViewerNoRituals.text();
        }
        return count > getMaxResults() ? OccultismText.ViewerRitualsMore.text(count, count - getMaxResults())
                : OccultismText.ViewerRituals.text(count);
    }
}
