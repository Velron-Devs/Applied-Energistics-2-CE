package appeng.helpers.astral;

import javax.annotation.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import appeng.api.ids.AEComponents;
import appeng.api.implementations.items.IMemoryCard;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.core.AppEng;
import appeng.items.tools.MemoryCardItem;
import appeng.util.InteractionUtil;

/** Shared memory-card data for AE2 parts, AE2 blocks and standalone machines. */
public final class MachineMemoryCard {
    private static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(
            Registries.DATA_COMPONENT_TYPE, AppEng.MOD_ID);
    private static final DeferredHolder<DataComponentType<?>, DataComponentType<CustomData>> SETTINGS = COMPONENTS
            .registerComponentType("machine_settings", builder -> builder.persistent(CustomData.CODEC)
                    .networkSynchronized(ByteBufCodecs.COMPOUND_TAG.map(CustomData::of, CustomData::copyTag)));

    private MachineMemoryCard() {
    }

    public static void registerComponents(IEventBus bus) {
        COMPONENTS.register(bus);
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        var stack = event.getItemStack();
        if (!(stack.getItem() instanceof IMemoryCard))
            return;
        var settings = stack.get(SETTINGS);
        if (settings == null)
            return;
        int mask = MachineUpgrades.layoutMask(settings.copyTag());
        if (mask < 0)
            return;
        int count = Integer.bitCount(mask);
        event.getToolTip().add(count == 0
                ? Component.translatable("tooltip.ae2.astral.acceleration.clear").withStyle(ChatFormatting.GOLD)
                : Component
                        .translatable("tooltip.ae2.astral.acceleration.layout", count, MachineUpgrades.SLOTS,
                                1 << count)
                        .withStyle(ChatFormatting.AQUA));
    }

    // Keep the layout separate from AE2's cross-machine upgrade list and from dismantle data.
    public static void exportUpgrades(DataComponentMap.Builder output, MachineUpgrades upgrades) {
        var settings = new CompoundTag();
        upgrades.saveLayout(settings);
        output.set(SETTINGS.get(), CustomData.of(settings));
    }

    public static void importUpgrades(DataComponentMap input, MachineUpgrades upgrades, @Nullable Player player) {
        var settings = input.get(SETTINGS.get());
        if (settings != null && player != null)
            upgrades.applyLayout(settings.copyTag(), player);
    }

    public static ItemInteractionResult use(ItemStack stack, Level level, BlockPos pos, Player player) {
        if (!(stack.getItem() instanceof IMemoryCard card)
                || !(level.getBlockEntity(pos) instanceof MemoryCardSettings machine))
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (player.isSpectator())
            return ItemInteractionResult.FAIL;
        if (!level.isClientSide()) {
            if (!machine.canUseMemoryCard(player))
                return ItemInteractionResult.FAIL;
            var source = level.getBlockState(pos).getBlock().getName();
            if (InteractionUtil.isInAlternateUseMode(player)) {
                MemoryCardItem.clearCard(stack);
                stack.set(AEComponents.EXPORTED_SETTINGS_SOURCE, source);
                var settings = machine.exportMemoryCardSettings();
                machine.upgrades().saveLayout(settings);
                stack.set(SETTINGS, CustomData.of(settings));
                card.notifyUser(player, MemoryCardMessages.SETTINGS_SAVED);
            } else {
                var settings = stack.get(SETTINGS);
                if (source.equals(stack.get(AEComponents.EXPORTED_SETTINGS_SOURCE)) && settings != null) {
                    var tag = settings.copyTag();
                    machine.importMemoryCardSettings(tag);
                    machine.upgrades().applyLayout(tag, player);
                    card.notifyUser(player, MemoryCardMessages.SETTINGS_LOADED);
                } else {
                    card.notifyUser(player, MemoryCardMessages.INVALID_MACHINE);
                }
            }
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }
}
