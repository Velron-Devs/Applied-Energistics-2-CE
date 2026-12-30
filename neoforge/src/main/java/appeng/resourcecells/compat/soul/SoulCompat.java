package appeng.resourcecells.compat.soul;

import com.buuz135.industrialforegoingsouls.capabilities.ISoulHandler;
import com.buuz135.industrialforegoingsouls.capabilities.SoulCapabilities;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import appeng.api.AECapabilities;
import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.networking.GridServices;
import appeng.api.upgrades.Upgrades;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.ResourceContent;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.core.localization.GuiText;
import appeng.resourcecells.ResourceContainerStrategy;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;

/**
 * Only load this class if Industrial Foregoing Souls is installed.
 */
public final class SoulCompat {
    static final int RANGE_CARD_SLOTS = 2;

    private SoulCompat() {
    }

    public static void registerGridService() {
        GridServices.register(SoulCardService.class, SoulCardService.class);
    }

    public static void init() {
        SingleResourceStrategy.register(ResourceType.SOUL, SoulCapabilities.BLOCK, SoulFacade::new);
        ContainerItemStrategy.register(ResourceType.SOUL.keyType(), SimpleKey.Soul.class,
                new ResourceContainerStrategy<>(ResourceType.SOUL));

        Upgrades.add(ResourceContent.Soul.RANGE_CARD, ResourceContent.Soul.COLLECTOR, RANGE_CARD_SLOTS);
        Upgrades.add(ResourceContent.Soul.RANGE_CARD, ResourceContent.Soul.BROADCAST, RANGE_CARD_SLOTS);

        var ioBuses = GuiText.IOBuses.getTranslationKey();
        addSoulCard(AEParts.IMPORT_BUS, ioBuses);
        addSoulCard(AEParts.EXPORT_BUS, ioBuses);
        addSoulCard(AEParts.INTERFACE, GuiText.Interface.getTranslationKey());
        var providers = AEBlocks.PATTERN_PROVIDER.asItem().getDescriptionId();
        addSoulCard(AEParts.PATTERN_PROVIDER, providers);
        addSoulCard(AEBlocks.PATTERN_PROVIDER, providers);
        for (var tier : CraftingTier.values()) {
            addSoulCard(ExtraTiers.INTERFACE_PARTS.get(tier), GuiText.Interface.getTranslationKey());
            addSoulCard(ExtraTiers.PROVIDER_PARTS.get(tier), providers);
            addSoulCard(ExtraTiers.PROVIDERS.get(tier), providers);
        }
    }

    private static void addSoulCard(ItemLike machine, String group) {
        Upgrades.add(ResourceContent.Soul.SOUL_CARD, machine, 1, group);
    }

    /**
     * Lets the machines and pipes of Industrial Foregoing Souls use a block with an interface or pattern provider.
     */
    public static void registerGenericInvAdapter(RegisterCapabilitiesEvent event, Block block) {
        event.registerBlock(SoulCapabilities.BLOCK, (level, pos, state, blockEntity, side) -> {
            var inventory = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity, side);
            return inventory != null ? new GenericStackSouls(inventory) : null;
        }, block);
    }

    private static class SoulFacade extends SingleResourceFacade {
        private final ISoulHandler souls;

        SoulFacade(ISoulHandler souls) {
            super(ResourceType.SOUL);
            this.souls = souls;
        }

        @Override
        protected long getStored() {
            long stored = 0;
            for (int tank = 0; tank < souls.getSoulTanks(); tank++) {
                stored += souls.getSoulInTank(tank);
            }
            return stored;
        }

        @Override
        protected boolean canExtractAny() {
            return true;
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            return souls.fill(amount, action(simulate));
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            return souls.drain(amount, action(simulate));
        }

        private static ISoulHandler.Action action(boolean simulate) {
            return simulate ? ISoulHandler.Action.SIMULATE : ISoulHandler.Action.EXECUTE;
        }
    }
}
