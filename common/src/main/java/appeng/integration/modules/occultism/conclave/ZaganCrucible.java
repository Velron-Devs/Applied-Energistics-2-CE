package appeng.integration.modules.occultism.conclave;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.core.AEConfig;
import appeng.integration.modules.occultism.OccultismText;

/**
 * Takes the raw ore that enters the network, before any cell does, and gives twice what it smelts to.
 */
final class ZaganCrucible implements MEStorage {
    private static final TagKey<Item> RAW_MATERIALS = tag("raw_materials");
    private static final TagKey<Item> ORES = tag("ores");

    private final ConclaveThroneBlockEntity throne;
    private final Map<AEItemKey, ItemStack> results = new HashMap<>();

    ZaganCrucible(ConclaveThroneBlockEntity throne) {
        this.throne = throne;
    }

    private static TagKey<Item> tag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    /** As the recipes may change. */
    void forgetResults() {
        results.clear();
    }

    private ItemStack smelt(AEItemKey key) {
        var level = throne.getLevel();
        var stack = key.getReadOnlyStack();
        if (level == null || !stack.is(RAW_MATERIALS) && !stack.is(ORES)) {
            return ItemStack.EMPTY;
        }
        var input = new SingleRecipeInput(key.toStack());
        return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (!(what instanceof AEItemKey item) || !throne.isServing(Demon.ZAGAN)) {
            return 0;
        }
        var result = results.computeIfAbsent(item, this::smelt);
        if (result.isEmpty()) {
            return 0;
        }
        var each = 2L * result.getCount();
        // What it doesn't take goes into the cells as it is
        var room = AEConfig.instance().getConclaveZaganCapacity() - throne.countReturns();
        var accepted = Math.min(amount, Math.max(0, room) / each);
        if (accepted > 0 && mode == Actionable.MODULATE) {
            throne.addReturn(AEItemKey.of(result), accepted * each);
        }
        return accepted;
    }

    @Override
    public Component getDescription() {
        return OccultismText.ConclaveCrucible.text();
    }
}
