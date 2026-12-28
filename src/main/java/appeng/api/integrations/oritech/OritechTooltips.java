/*
 * Ported from Applied Oritech (https://github.com/beipuo/Applied-Oritech) by Jiu_Qianqi (beipuo).
 * MIT License, see META-INF/licenses/AppliedOritech.txt.
 */

package appeng.api.integrations.oritech;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.api.integrations.igtooltip.ClientRegistration;
import appeng.api.integrations.igtooltip.CommonRegistration;
import appeng.api.integrations.igtooltip.TooltipBuilder;
import appeng.api.integrations.igtooltip.TooltipContext;
import appeng.api.integrations.igtooltip.providers.BodyProvider;
import appeng.api.integrations.igtooltip.providers.ServerDataProvider;
import appeng.block.oritech.MECoreBlock;
import appeng.block.oritech.OritechAddonBlock;
import appeng.block.oritech.MEPatternProviderAddonBlock;
import appeng.blockentity.oritech.MECoreBlockEntity;
import appeng.blockentity.oritech.MEPatternCoreBlockEntity;
import appeng.blockentity.oritech.MEPatternProviderAddonBlockEntity;
import appeng.blockentity.oritech.OritechAddonBlockEntity;
import appeng.core.AppEng;
import appeng.core.localization.OritechText;
import appeng.helpers.AutoReturnHost;
import appeng.integration.modules.igtooltip.blocks.GridNodeStateDataProvider;
import appeng.integration.modules.igtooltip.blocks.PatternProviderDataProvider;

/** Tooltips of the ME blocks for Oritech machines, which are no subclasses of AE2's block entities. */
public final class OritechTooltips {
    private OritechTooltips() {
    }

    public static void registerCommon(CommonRegistration registration) {
        registration.addBlockEntityData(AppEng.makeId("oritech_addon_node"), OritechAddonBlockEntity.class,
                new GridNodeStateDataProvider());
        registration.addBlockEntityData(AppEng.makeId("oritech_core_node"), MECoreBlockEntity.class,
                new GridNodeStateDataProvider());
        registration.addBlockEntityData(AppEng.makeId("oritech_addon_status"), OritechAddonBlockEntity.class,
                new Status());
        registration.addBlockEntityData(AppEng.makeId("oritech_core_status"), MECoreBlockEntity.class,
                new Status());
        registration.addBlockEntityData(AppEng.makeId("oritech_addon_provider"),
                MEPatternProviderAddonBlockEntity.class, new PatternProviderDataProvider());
        registration.addBlockEntityData(AppEng.makeId("oritech_core_provider"), MEPatternCoreBlockEntity.class,
                new PatternProviderDataProvider());
    }

    public static void registerClient(ClientRegistration registration) {
        registration.addBlockEntityBody(OritechAddonBlockEntity.class, OritechAddonBlock.class,
                AppEng.makeId("oritech_addon_node"), new GridNodeStateDataProvider());
        registration.addBlockEntityBody(MECoreBlockEntity.class, MECoreBlock.class,
                AppEng.makeId("oritech_core_node"), new GridNodeStateDataProvider());
        registration.addBlockEntityBody(OritechAddonBlockEntity.class, OritechAddonBlock.class,
                AppEng.makeId("oritech_addon_status"), new Status());
        registration.addBlockEntityBody(MECoreBlockEntity.class, MECoreBlock.class,
                AppEng.makeId("oritech_core_status"), new Status());
        registration.addBlockEntityBody(MEPatternProviderAddonBlockEntity.class, MEPatternProviderAddonBlock.class,
                AppEng.makeId("oritech_addon_provider"), new PatternProviderDataProvider());
        registration.addBlockEntityBody(MEPatternCoreBlockEntity.class, MECoreBlock.class,
                AppEng.makeId("oritech_core_provider"), new PatternProviderDataProvider());
    }

    /** The auto return setting, and for cores the machine they belong to. */
    private static final class Status implements BodyProvider<BlockEntity>, ServerDataProvider<BlockEntity> {
        private static final String AUTO_RETURN = "oritechAutoReturn";
        private static final String MACHINE_POS = "oritechMachinePos";

        @Override
        public void provideServerData(Player player, BlockEntity host, CompoundTag data) {
            if (host instanceof AutoReturnHost autoReturn) {
                data.putBoolean(AUTO_RETURN, autoReturn.isAutoReturn());
            }
            if (host instanceof MECoreBlockEntity core && core.controllerPos() != null) {
                data.putLong(MACHINE_POS, core.controllerPos().asLong());
            }
        }

        @Override
        public void buildTooltip(BlockEntity host, TooltipContext context, TooltipBuilder tooltip) {
            var data = context.serverData();
            if (data.contains(AUTO_RETURN)) {
                var state = data.getBoolean(AUTO_RETURN) ? OritechText.On : OritechText.Off;
                tooltip.addLine(OritechText.AutoReturnState.text(state.text()));
            }
            if (host instanceof MECoreBlockEntity && data.contains(MACHINE_POS) && host.getLevel() != null) {
                var pos = BlockPos.of(data.getLong(MACHINE_POS));
                Component name = host.getLevel().getBlockState(pos).getBlock().getName();
                tooltip.addLine(OritechText.CoreMachine.text(name, pos.getX(), pos.getY(), pos.getZ()));
            }
        }
    }
}
