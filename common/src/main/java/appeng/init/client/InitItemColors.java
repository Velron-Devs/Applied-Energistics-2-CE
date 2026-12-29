/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.init.client;

import net.minecraft.Util;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import appeng.api.util.AEColor;
import appeng.client.render.StaticItemColor;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.items.misc.PaintBallItem;
import appeng.items.parts.ColoredPartItem;
import appeng.items.parts.PartItem;
import appeng.items.storage.BasicStorageCell;
import appeng.items.storage.StorageTier;
import appeng.items.tools.MemoryCardItem;
import appeng.items.tools.powered.ColorApplicatorItem;
import appeng.items.tools.powered.PortableCellItem;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.resourcecells.ResourceType;
import appeng.wireless.TerminalColor;

public final class InitItemColors {
    private InitItemColors() {
    }

    @FunctionalInterface
    public interface ItemColorRegistrar {
        void register(ItemColor itemColor, ItemLike... items);
    }

    public static void register(ItemColorRegistrar registrar) {
        // Automatically make all registered itemcolors create opaque colors
        init((itemColor, items) -> registrar.register(makeOpaque(itemColor), items));
        // These are transparent without a color
        for (var definition : AEItems.getItems()) {
            if (definition.asItem() instanceof WirelessTerminalItem) {
                registrar.register(TerminalColor::getItemColor, definition);
            }
        }
    }

    private static void init(ItemColorRegistrar registrar) {
        // I checked, the ME chest doesn't keep its color in item form
        registrar.register(new StaticItemColor(AEColor.TRANSPARENT), AEBlocks.ME_CHEST.asItem(),
                AEBlocks.SKY_STONE_ME_CHEST.asItem());

        registrar.register(MemoryCardItem::getTintColor, AEItems.MEMORY_CARD);

        registrar.register(InitItemColors::getColorApplicatorColor, AEItems.COLOR_APPLICATOR);
        registrar.register(BasicStorageCell::getColor, AEItems.BULK_ITEM_CELL);

        registrar.register(PortableCellItem::getColor, AEItems.PORTABLE_ITEM_CELL1K, AEItems.PORTABLE_FLUID_CELL1K,
                AEItems.PORTABLE_ITEM_CELL4K, AEItems.PORTABLE_FLUID_CELL4K,
                AEItems.PORTABLE_ITEM_CELL16K, AEItems.PORTABLE_FLUID_CELL16K,
                AEItems.PORTABLE_ITEM_CELL64K, AEItems.PORTABLE_FLUID_CELL64K,
                AEItems.PORTABLE_ITEM_CELL256K, AEItems.PORTABLE_FLUID_CELL256K);

        registrar.register(BasicStorageCell::getColor, AEItems.ITEM_CELL_1K, AEItems.FLUID_CELL_1K,
                AEItems.ITEM_CELL_4K, AEItems.FLUID_CELL_4K,
                AEItems.ITEM_CELL_16K, AEItems.FLUID_CELL_16K,
                AEItems.ITEM_CELL_64K, AEItems.FLUID_CELL_64K,
                AEItems.ITEM_CELL_256K, AEItems.FLUID_CELL_256K,
                AEItems.TYPELESS_ITEM_CELL_1K,
                AEItems.TYPELESS_ITEM_CELL_4K,
                AEItems.TYPELESS_ITEM_CELL_16K,
                AEItems.TYPELESS_ITEM_CELL_64K,
                AEItems.TYPELESS_ITEM_CELL_256K,
                AEItems.TYPELESS_FLUID_CELL_1K,
                AEItems.TYPELESS_FLUID_CELL_4K,
                AEItems.TYPELESS_FLUID_CELL_16K,
                AEItems.TYPELESS_FLUID_CELL_64K,
                AEItems.TYPELESS_FLUID_CELL_256K);

        for (var tier : AEItems.HIGH_TIERS) {
            registrar.register(PortableCellItem::getColor, tier.portableItemCell(), tier.portableFluidCell());
            registrar.register(BasicStorageCell::getColor, tier.itemCell(), tier.fluidCell(), tier.typelessItemCell(),
                    tier.typelessFluidCell());
        }

        for (var cell : ResourceCells.CELLS) {
            registrar.register(withGaiaHousing(cell.resource(), cell.tier(), BasicStorageCell::getColor), cell.cell());
        }
        for (var portable : ResourceCells.PORTABLES) {
            registrar.register(withGaiaHousing(portable.resource(), portable.tier(), PortableCellItem::getColor),
                    portable.cell());
        }
        for (var tier : ResourceCells.TIERS) {
            if (hasGaiaHousing(ResourceType.MANA, tier) && !ResourceCells.housings(ResourceType.MANA).isEmpty()) {
                registrar.register(InitItemColors::getGaiaColor, ResourceCells.housing(ResourceType.MANA, tier));
            }
        }

        // Automatically register colors for certain items we register
        for (ItemDefinition<?> definition : AEItems.getItems()) {
            Item item = definition.asItem();
            if (item instanceof PartItem) {
                AEColor color = AEColor.TRANSPARENT;
                if (item instanceof ColoredPartItem) {
                    color = ((ColoredPartItem<?>) item).getColor();
                }
                registrar.register(new StaticItemColor(color), item);
            } else if (item instanceof PaintBallItem) {
                registerPaintBall(registrar, (PaintBallItem) item);
            }
        }
    }

    private static boolean hasGaiaHousing(ResourceType resource, StorageTier tier) {
        return resource == ResourceType.MANA && (tier.unit().equals("t") || tier.unit().equals("q"));
    }

    private static ItemColor withGaiaHousing(ResourceType resource, StorageTier tier, ItemColor itemColor) {
        if (!hasGaiaHousing(resource, tier)) {
            return itemColor;
        }
        return (stack, tintIndex) -> tintIndex == 0 ? getGaiaColor(stack, tintIndex)
                : itemColor.getColor(stack, tintIndex);
    }

    /**
     * Botania draws Gaia Spirits and their ingots in gray, and colors them with a hue that goes around once every 180
     * ticks.
     */
    private static int getGaiaColor(ItemStack stack, int tintIndex) {
        return tintIndex == 0 ? Mth.hsvToRgb(Util.getMillis() % 9000 / 9000f, 0.25f, 1) : -1;
    }

    /**
     * We use a white base item icon for paint balls. This applies the correct color to it.
     */
    private static void registerPaintBall(ItemColorRegistrar registrar, PaintBallItem item) {
        AEColor color = item.getColor();
        final int colorValue = item.isLumen() ? color.mediumVariant : color.mediumVariant;
        final int r = colorValue >> 16 & 0xff;
        final int g = colorValue >> 8 & 0xff;
        final int b = colorValue & 0xff;

        int renderColor;
        if (item.isLumen()) {
            final float fail = 0.7f;
            final int full = (int) (255 * 0.3);
            renderColor = (int) (full + r * fail) << 16 | (int) (full + g * fail) << 8 | (int) (full + b * fail)
                    | 0xff << 24;
        } else {
            renderColor = r << 16 | g << 8 | b | 0xff << 24;
        }

        registrar.register((is, tintIndex) -> renderColor, item);
    }

    private static int getColorApplicatorColor(ItemStack itemStack, int idx) {
        if (idx == 0) {
            return -1;
        }

        final AEColor col = ((ColorApplicatorItem) itemStack.getItem()).getActiveColor(itemStack);

        if (col == null) {
            return -1;
        }

        return switch (idx) {
            case 1 -> col.blackVariant;
            case 2 -> col.mediumVariant;
            case 3 -> col.whiteVariant;
            default -> -1;
        };
    }

    private static ItemColor makeOpaque(ItemColor itemColor) {
        return (stack, tintIndex) -> FastColor.ARGB32.opaque(itemColor.getColor(stack, tintIndex));
    }
}
