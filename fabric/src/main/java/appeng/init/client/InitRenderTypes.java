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

import java.util.HashSet;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import appeng.block.spawner.ExperienceFluid;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.SkyStoneVariants;
import appeng.core.definitions.spawner.ExperienceFluids;
import appeng.core.definitions.tiers.ExtraTiers;

/**
 * Initializes which layers specific blocks render in.
 */
@Environment(EnvType.CLIENT)
public final class InitRenderTypes {

    /**
     * List of blocks that should render in the cutout layer.
     */
    private static final BlockDefinition<?>[] CUTOUT_BLOCKS = {
            AEBlocks.CRAFTING_MONITOR,
            AEBlocks.CONTROLLER,
            AEBlocks.MOLECULAR_ASSEMBLER,
            AEBlocks.QUARTZ_GLASS,
            AEBlocks.QUARTZ_VIBRANT_GLASS,
            AEBlocks.QUARTZ_FIXTURE,
            AEBlocks.LIGHT_DETECTOR,
            AEBlocks.WIRELESS_ACCESS_POINT,
            AEBlocks.PAINT,
            AEBlocks.QUANTUM_RING,
            AEBlocks.QUANTUM_LINK,
            AEBlocks.ME_CHEST,
            AEBlocks.DRIVE,
            AEBlocks.CRAFTING_UNIT,
            AEBlocks.CRAFTING_ACCELERATOR,
            AEBlocks.CRAFTING_STORAGE_1K,
            AEBlocks.CRAFTING_STORAGE_4K,
            AEBlocks.CRAFTING_STORAGE_16K,
            AEBlocks.CRAFTING_STORAGE_64K,
            AEBlocks.CRAFTING_STORAGE_256K,
            AEBlocks.SPATIAL_PYLON,
            AEBlocks.SKY_STONE_TANK,
            AEBlocks.SMALL_QUARTZ_BUD,
            AEBlocks.MEDIUM_QUARTZ_BUD,
            AEBlocks.LARGE_QUARTZ_BUD,
            AEBlocks.QUARTZ_CLUSTER,
            AEBlocks.MYSTERIOUS_CUBE,
            AEBlocks.NOT_SO_MYSTERIOUS_CUBE,
            AEBlocks.CRYSTAL_RESONANCE_GENERATOR,
    };

    private InitRenderTypes() {
    }

    public static void init() {
        var cutout = new HashSet<Item>();
        for (var definition : CUTOUT_BLOCKS) {
            BlockRenderLayerMap.INSTANCE.putBlock(definition.block(), RenderType.cutout());
            cutout.add(definition.asItem());
        }
        // The sky stone variants look like the blocks they are made from
        for (var variant : SkyStoneVariants.getVariants()) {
            if (cutout.contains(variant.base().asItem()) && variant.skyStone().asItem() instanceof BlockItem item) {
                BlockRenderLayerMap.INSTANCE.putBlock(item.getBlock(), RenderType.cutout());
            }
        }

        // The lights of these are translucent
        for (var definition : AEBlocks.TIERED_CRAFTING_ACCELERATORS.values()) {
            BlockRenderLayerMap.INSTANCE.putBlock(definition.block(), RenderType.cutout());
        }
        for (var definition : ExtraTiers.ASSEMBLERS.values()) {
            BlockRenderLayerMap.INSTANCE.putBlock(definition.block(), RenderType.translucent());
        }

        // The vanilla water textures, tinted green
        FluidRenderHandlerRegistry.INSTANCE.register(ExperienceFluids.SOURCE.get(), ExperienceFluids.FLOWING.get(),
                SimpleFluidRenderHandler.coloredWater(ExperienceFluid.COLOR));
        BlockRenderLayerMap.INSTANCE.putFluids(RenderType.translucent(), ExperienceFluids.SOURCE.get(),
                ExperienceFluids.FLOWING.get());

        // Only the default: its model emits each quad for its own layer (see IDynamicBakedModel)
        BlockRenderLayerMap.INSTANCE.putBlock(AEBlocks.CABLE_BUS.block(), RenderType.cutout());
    }

}
