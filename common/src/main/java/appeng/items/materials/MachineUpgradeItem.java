package appeng.items.materials;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import appeng.api.implementations.blockentities.ICraftingMachine;
import appeng.api.parts.IPartItem;
import appeng.api.parts.PartHelper;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.grid.AENetworkedInvBlockEntity;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.SkyStoneVariants;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.core.localization.GuiText;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.items.AEBaseItem;
import appeng.parts.AEBasePart;

/**
 * Turns a machine that is already placed into its Dense version, which keeps the content and the settings.
 */
public class MachineUpgradeItem extends AEBaseItem {
    @Nullable
    private static Map<Item, Item> blocks;
    @Nullable
    private static Map<Item, Item> parts;

    public MachineUpgradeItem(Properties properties) {
        super(properties);
    }

    private static Map<Item, Item> getBlocks() {
        if (blocks == null) {
            var map = new LinkedHashMap<Item, Item>();
            map.put(AEBlocks.PATTERN_PROVIDER.asItem(), ExtraTiers.PROVIDERS.get(CraftingTier.DENSE).asItem());
            map.put(AEBlocks.INTERFACE.asItem(), ExtraTiers.INTERFACES.get(CraftingTier.DENSE).asItem());
            map.put(AEBlocks.MOLECULAR_ASSEMBLER.asItem(), ExtraTiers.ASSEMBLERS.get(CraftingTier.DENSE).asItem());
            map.put(AEBlocks.CRYSTAL_GROWTH_CHAMBER.asItem(),
                    ExtraTiers.GROWTH_CHAMBERS.get(CraftingTier.DENSE).asItem());
            blocks = map;
        }
        return blocks;
    }

    private static Map<Item, Item> getParts() {
        if (parts == null) {
            parts = Map.of(
                    AEParts.PATTERN_PROVIDER.asItem(), ExtraTiers.PROVIDER_PARTS.get(CraftingTier.DENSE).asItem(),
                    AEParts.INTERFACE.asItem(), ExtraTiers.INTERFACE_PARTS.get(CraftingTier.DENSE).asItem());
        }
        return parts;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.PASS;
        }
        var blockEntity = level.getBlockEntity(context.getClickedPos());
        if (blockEntity instanceof CableBusBlockEntity cableBus) {
            return upgradePart(context, level, cableBus);
        } else if (blockEntity != null) {
            return upgradeBlock(context, level, blockEntity);
        }
        return InteractionResult.PASS;
    }

    private static InteractionResult upgradeBlock(UseOnContext context, ServerLevel level, BlockEntity old) {
        var pos = context.getClickedPos();
        var oldState = level.getBlockState(pos);
        var target = getBlocks().get(SkyStoneVariants.getBase(oldState.getBlock()));
        if (!(target instanceof BlockItem blockItem) || !(blockItem.getBlock() instanceof EntityBlock entityBlock)) {
            return InteractionResult.PASS;
        }

        // The jobs of an assembler are not kept
        if (old instanceof ICraftingMachine && old instanceof AENetworkedInvBlockEntity inventory
                && !inventory.getInternalInventory().isEmpty()) {
            if (context.getPlayer() != null) {
                context.getPlayer().displayClientMessage(
                        GuiText.UpgradeEmptyFirst.text().withStyle(ChatFormatting.RED), true);
            }
            return InteractionResult.FAIL;
        }

        var state = blockItem.getBlock().getStateForPlacement(new BlockPlaceContext(context));
        if (state == null) {
            return InteractionResult.PASS;
        }
        for (var property : oldState.getProperties()) {
            state = copyProperty(oldState, state, property);
        }
        var replacement = entityBlock.newBlockEntity(pos, state);
        if (replacement == null) {
            return InteractionResult.PASS;
        }

        replace(level, pos, old, replacement, state);
        context.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }

    /**
     * Removes the old block entity before its block, which would drop the content otherwise.
     */
    private static void replace(ServerLevel level, BlockPos pos, BlockEntity old, BlockEntity replacement,
            BlockState state) {
        var content = old.saveWithFullMetadata(level.registryAccess());
        level.removeBlockEntity(pos);
        level.removeBlock(pos, false);
        level.setBlockAndUpdate(pos, state);
        level.setBlockEntity(replacement);
        replacement.loadWithComponents(content, level.registryAccess());
        if (replacement instanceof AEBaseBlockEntity aeBlockEntity) {
            aeBlockEntity.markForUpdate();
        }
        replacement.setChanged();
    }

    private static InteractionResult upgradePart(UseOnContext context, ServerLevel level, CableBusBlockEntity host) {
        var pos = context.getClickedPos();
        var part = host.getCableBus()
                .selectPartLocal(context.getClickLocation().subtract(pos.getX(), pos.getY(), pos.getZ())).part;
        if (!(part instanceof AEBasePart oldPart)
                || !(getParts().get(SkyStoneVariants.getBase(oldPart.getPartItem())) instanceof IPartItem<?> target)) {
            return InteractionResult.PASS;
        }

        var content = new CompoundTag();
        oldPart.writeToNBT(content, level.registryAccess());
        var replacement = PartHelper.setPart(level, pos, oldPart.getSide(), context.getPlayer(), target);
        if (replacement == null) {
            return InteractionResult.PASS;
        }
        replacement.readFromNBT(content, level.registryAccess());
        if (replacement instanceof PatternProviderLogicHost provider) {
            provider.getLogic().updatePatterns();
        }
        host.markForSave();
        context.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }

    private static <T extends Comparable<T>> BlockState copyProperty(BlockState from, BlockState to,
            Property<T> property) {
        return to.trySetValue(property, from.getValue(property));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
        lines.add(GuiText.UpgradeHint.text().withStyle(ChatFormatting.GRAY));
        lines.add(GuiText.UpgradeTitle.text().withStyle(ChatFormatting.GRAY));
        for (var from : getBlocks().keySet()) {
            lines.add(Component.literal(" ").append(from.getDescription()).withStyle(ChatFormatting.GRAY));
        }
    }
}
