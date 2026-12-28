/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.core.definitions.soul;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

import appeng.api.ids.AEItemIds;
import appeng.api.integrations.industrialforegoingsouls.SoulDistributor;
import appeng.api.networking.GridServices;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ItemDefinition;
import appeng.me.service.soul.SoulAccelerationLocks;
import appeng.me.service.soul.SoulService;
import appeng.parts.AEBasePart;
import appeng.parts.crafting.PatternProviderPart;

/**
 * The Soul Card: accelerates the block in front of a cable part with Industrial Foregoing Souls stored in the network.
 * Needs Soulplied Energistics. Without it the card does not exist, except during data generation. Classes of the other
 * mods may only be used once {@link #isLoaded()} returned true.
 */
public final class SoulCardModule {
    @Nullable
    private static ItemDefinition<Item> card;

    private SoulCardModule() {
    }

    public static boolean isLoaded() {
        var mods = ModList.get();
        return mods.isLoaded("soulplied_energistics") && mods.isLoaded("industrialforegoingsouls");
    }

    /** Null if the card is not registered. */
    @Nullable
    public static ItemDefinition<Item> card() {
        return card;
    }

    public static void init() {
        if (!DatagenModLoader.isRunningDataGen() && !isLoaded()) {
            return;
        }

        card = AEItems.item("Soul Card", AEItemIds.SOUL_CARD, Upgrades::createUpgradeCardItem);

        if (isLoaded()) {
            GridServices.register(SoulService.class, SoulService.class);
            NeoForge.EVENT_BUS.addListener((ServerStoppingEvent event) -> SoulAccelerationLocks.clear());
            NeoForge.EVENT_BUS.addListener((ChunkEvent.Unload event) -> {
                if (event.getLevel() instanceof Level level && !level.isClientSide()) {
                    SoulAccelerationLocks.clearChunk(level, event.getChunk().getPos());
                }
            });
        }
    }

    public static void initUpgrades() {
        if (card != null) {
            Upgrades.add(card, AEParts.INTERFACE, 1);
            Upgrades.add(card, AEParts.PATTERN_PROVIDER, 1);
            Upgrades.add(card, AEParts.EXPORT_BUS, 1);
            Upgrades.add(card, AEParts.IMPORT_BUS, 1);
        }
    }

    /** Creates the soul card logic of a part, or null if the part does not take the card. */
    @Nullable
    public static SoulDistributor createDistributor(AEBasePart part) {
        if (card == null || !isLoaded()
                || Upgrades.getMaxInstallable(card, part.getPartItem().asItem()) <= 0) {
            return null;
        }

        // Pattern providers have no upgrade slots of their own
        var distributor = new SoulDistributor(part, part instanceof PatternProviderPart);
        part.getMainNode().addService(SoulDistributor.class, distributor);
        return distributor;
    }
}
