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
package appeng.hooks;

import com.mojang.blaze3d.systems.RenderSystem;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AmountFormat;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.me.common.StackSizeRenderer;
import appeng.core.AppEng;
import appeng.crafting.pattern.EncodedPatternItem;
import appeng.items.storage.infinity.InfinityCellItem;

public final class GuiGraphicsHooks {
    private static final ResourceLocation HALO = AppEng.makeId("textures/gui/infinity_halo.png");
    private static final int HALO_TEXTURE_SIZE = 32;
    private static final int HALO_MARGIN = 4;

    // Prevents recursion in the hook below
    private static final ThreadLocal<ItemStack> OVERRIDING_FOR = new ThreadLocal<>();

    private GuiGraphicsHooks() {
    }

    /**
     * This hook will exchange the rendered item model for encoded patterns to the item being crafted by them if shift
     * is held.
     */
    public static boolean onRenderGuiItem(GuiGraphics guiGraphics, @Nullable LivingEntity livingEntity,
            @Nullable Level level, ItemStack stack, int x, int y, int seed, int z) {
        var minecraft = Minecraft.getInstance();

        if (stack.getItem() instanceof EncodedPatternItem encodedPattern) {
            if (OVERRIDING_FOR.get() == stack) {
                return false; // Don't allow recursive model replacements
            }

            boolean shiftHeld = Screen.hasShiftDown();
            if (shiftHeld && level != null) {
                var output = encodedPattern.getOutput(stack);
                // If output would be identical to stack, we'd infinitely loop
                if (!output.isEmpty() && output != stack) {
                    renderInstead(guiGraphics, livingEntity, level, output, x, y, seed, z);
                    return true;
                }
            }
        }

        var unwrapped = GenericStack.unwrapItemStack(stack);
        if (unwrapped != null) {
            AEKeyRendering.drawInGui(
                    minecraft,
                    guiGraphics,
                    x,
                    y, unwrapped.what());

            if (unwrapped.amount() > 0) {
                String amtText = unwrapped.what().formatAmount(unwrapped.amount(), AmountFormat.SLOT);
                StackSizeRenderer.renderSizeLabel(guiGraphics, minecraft.font, x, y, amtText, false);
            }

            return true;
        }

        if (stack.getItem() instanceof InfinityCellItem) {
            renderHalo(guiGraphics, x, y, z);
        }

        return false;
    }

    /**
     * A dark glow behind the item, larger than its slot. It stays behind the items of the slots around it.
     */
    private static void renderHalo(GuiGraphics guiGraphics, int x, int y, int z) {
        var pose = guiGraphics.pose();
        pose.pushPose();
        // Items are drawn at 150
        pose.translate(x - HALO_MARGIN, y - HALO_MARGIN, 100 + z);
        float scale = (16 + 2 * HALO_MARGIN) / (float) HALO_TEXTURE_SIZE;
        pose.scale(scale, scale, 1);
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        guiGraphics.blit(HALO, 0, 0, 0, 0, HALO_TEXTURE_SIZE, HALO_TEXTURE_SIZE, HALO_TEXTURE_SIZE, HALO_TEXTURE_SIZE);
        RenderSystem.depthMask(true);
        RenderSystem.disableDepthTest();
        RenderSystem.disableBlend();
        pose.popPose();
    }

    private static void renderInstead(GuiGraphics guiGraphics, @Nullable LivingEntity livingEntity,
            @Nullable Level level, ItemStack stack, int x, int y, int seed, int z) {
        OVERRIDING_FOR.set(stack);
        try {
            guiGraphics.renderItem(livingEntity, level, stack, x, y, seed, z);
        } finally {
            OVERRIDING_FOR.remove();
        }
    }
}
