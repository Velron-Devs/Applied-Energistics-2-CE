package appeng.client.gui.me.crafting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexSorting;

import org.joml.Matrix4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;

import appeng.api.client.AEKeyRendering;
import appeng.api.stacks.AmountFormat;
import appeng.core.AELog;
import appeng.core.localization.GuiText;
import appeng.menu.me.crafting.CraftingPlanSummary;
import appeng.menu.me.crafting.CraftingPlanSummaryEntry;

/**
 * Renders the ingredient tree of a crafting plan into a PNG file in the screenshots folder.
 */
public final class CraftingTreeExporter {
    private static final int NODE_WIDTH = 60;
    private static final int NODE_HEIGHT = 56;
    private static final int PADDING = 8;
    // Every ingredient is only expanded once, so this is far more than any realistic plan needs
    private static final int MAX_NODES = 20_000;
    private static final int MAX_IMAGE_SIZE = 32768;
    private static final int MAX_PIXELS = 48_000_000;
    private static final int TILE_SIZE = 2048;

    private static final int LINE_COLOR = 0xFF8B8B8B;
    private static final int TEXT_COLOR = 0xFFFFFFFF;
    private static final int STORED_COLOR = 0xFF555B66;
    private static final int CRAFTED_COLOR = 0xFF2F7D46;
    private static final int MISSING_COLOR = 0xFF9C3030;

    private CraftingTreeExporter() {
    }

    public static void export(CraftingPlanSummary plan) {
        var minecraft = Minecraft.getInstance();
        if (plan.getRootIndex() < 0 || minecraft.player == null) {
            return;
        }

        try {
            var directory = minecraft.gameDirectory.toPath().resolve("screenshots");
            Files.createDirectories(directory);
            var name = "ae2_crafting_tree_"
                    + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss"));
            var path = directory.resolve(name + ".png");
            for (int i = 2; Files.exists(path); i++) {
                path = directory.resolve(name + "_" + i + ".png");
            }
            var file = path;
            render(plan, file);

            var link = Component.literal(file.getFileName().toString())
                    .withStyle(style -> style.withUnderlined(true)
                            .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE,
                                    file.toAbsolutePath().toString())));
            minecraft.player.displayClientMessage(GuiText.CraftExportTreeSaved.text(link), false);
        } catch (Exception e) {
            AELog.warn(e, "Failed to export crafting tree");
            minecraft.player.displayClientMessage(GuiText.CraftExportTreeFailed.text(e.toString()), false);
        }
    }

    private static final class Node {
        final CraftingPlanSummaryEntry entry;
        final long amount;
        final int depth;
        final List<Node> children = new ArrayList<>();
        float x;

        Node(CraftingPlanSummaryEntry entry, long amount, int depth) {
            this.entry = entry;
            this.amount = amount;
            this.depth = depth;
        }
    }

    private static final class Layout {
        final CraftingPlanSummary plan;
        final Set<Integer> expanded = new HashSet<>();
        final List<Node> nodes = new ArrayList<>();
        int leaves;
        int maxDepth;

        Layout(CraftingPlanSummary plan) {
            this.plan = plan;
        }

        Node build(int index, long amount, int depth) {
            var node = new Node(plan.getEntries().get(index), amount, depth);
            nodes.add(node);
            maxDepth = Math.max(maxDepth, depth);

            // Each ingredient is only expanded once, which also protects against recursive patterns
            if (expanded.add(index)) {
                for (var edge : plan.getTreeEdges()) {
                    if (edge.parent() == index && nodes.size() < MAX_NODES) {
                        node.children.add(build(edge.child(), edge.amount(), depth + 1));
                    }
                }
            }

            if (node.children.isEmpty()) {
                node.x = leaves++;
            } else {
                node.x = (node.children.get(0).x + node.children.get(node.children.size() - 1).x) / 2;
            }
            return node;
        }
    }

    private static void render(CraftingPlanSummary plan, Path path) throws IOException {
        var layout = new Layout(plan);
        var root = plan.getEntries().get(plan.getRootIndex());
        layout.build(plan.getRootIndex(), root.getCraftAmount() + root.getMissingAmount(), 0);

        int width = layout.leaves * NODE_WIDTH + PADDING * 2;
        int height = (layout.maxDepth + 1) * NODE_HEIGHT + PADDING * 2;

        // Wide trees are rendered in tiles, so only the memory needed by the image limits its size
        float scale = (float) Math.min(2.0, Math.min(
                Math.sqrt((double) MAX_PIXELS / ((long) width * height)),
                (double) MAX_IMAGE_SIZE / Math.max(width, height)));
        int imageWidth = Math.max(1, (int) (width * scale));
        int imageHeight = Math.max(1, (int) (height * scale));

        int tileSize = Math.min(TILE_SIZE, RenderSystem.maxSupportedTextureSize());
        int tileWidth = Math.min(tileSize, imageWidth);
        int tileHeight = Math.min(tileSize, imageHeight);

        var minecraft = Minecraft.getInstance();
        var target = new TextureTarget(tileWidth, tileHeight, true, Minecraft.ON_OSX);
        var modelView = RenderSystem.getModelViewStack();
        RenderSystem.backupProjectionMatrix();
        modelView.pushMatrix();
        try (var image = new NativeImage(imageWidth, imageHeight, false);
                var tile = new NativeImage(tileWidth, tileHeight, false)) {
            modelView.identity();
            modelView.translate(0, 0, -11000);
            RenderSystem.applyModelViewMatrix();
            Lighting.setupFor3DItems();
            target.setClearColor(0.12f, 0.12f, 0.14f, 1.0f);

            for (int tileY = 0; tileY < imageHeight; tileY += tileHeight) {
                for (int tileX = 0; tileX < imageWidth; tileX += tileWidth) {
                    target.clear(Minecraft.ON_OSX);
                    target.bindWrite(true);

                    // The part of the layout that this tile shows
                    float left = tileX / scale;
                    float top = tileY / scale;
                    float right = (tileX + tileWidth) / scale;
                    float bottom = (tileY + tileHeight) / scale;
                    RenderSystem.setProjectionMatrix(
                            new Matrix4f().setOrtho(left, right, bottom, top, 1000, 21000),
                            VertexSorting.ORTHOGRAPHIC_Z);

                    var graphics = new GuiGraphics(minecraft, minecraft.renderBuffers().bufferSource());
                    for (var node : layout.nodes) {
                        drawConnectors(graphics, node);
                    }
                    for (var node : layout.nodes) {
                        if (centerX(node) + NODE_WIDTH >= left && centerX(node) - NODE_WIDTH <= right
                                && top(node) + NODE_HEIGHT >= top && top(node) <= bottom) {
                            drawNode(graphics, node);
                        }
                    }
                    graphics.flush();

                    RenderSystem.bindTexture(target.getColorTextureId());
                    tile.downloadTexture(0, true);
                    tile.flipY();
                    tile.copyRect(image, 0, 0, tileX, tileY, Math.min(tileWidth, imageWidth - tileX),
                            Math.min(tileHeight, imageHeight - tileY), false, false);
                }
            }

            image.writeToFile(path);
        } finally {
            modelView.popMatrix();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.restoreProjectionMatrix();
            target.destroyBuffers();
            minecraft.getMainRenderTarget().bindWrite(true);
        }
    }

    private static int centerX(Node node) {
        return PADDING + (int) (node.x * NODE_WIDTH) + NODE_WIDTH / 2;
    }

    private static int top(Node node) {
        return PADDING + node.depth * NODE_HEIGHT;
    }

    private static void drawConnectors(GuiGraphics graphics, Node node) {
        if (node.children.isEmpty()) {
            return;
        }

        int x = centerX(node);
        int busY = top(node) + NODE_HEIGHT - 4;
        graphics.fill(x, top(node) + 40, x + 1, busY, LINE_COLOR);
        int left = x;
        int right = x;
        for (var child : node.children) {
            int childX = centerX(child);
            left = Math.min(left, childX);
            right = Math.max(right, childX);
            graphics.fill(childX, busY, childX + 1, top(child), LINE_COLOR);
        }
        graphics.fill(left, busY, right + 1, busY + 1, LINE_COLOR);
    }

    private static void drawNode(GuiGraphics graphics, Node node) {
        var minecraft = Minecraft.getInstance();
        var font = minecraft.font;
        var what = node.entry.getWhat();
        int x = centerX(node);
        int y = top(node);

        int color = node.entry.getMissingAmount() > 0 ? MISSING_COLOR
                : node.entry.getCraftAmount() > 0 ? CRAFTED_COLOR : STORED_COLOR;
        graphics.fill(x - 11, y, x + 11, y + 22, color);
        AEKeyRendering.drawInGui(minecraft, graphics, x - 8, y + 3, what);

        graphics.drawCenteredString(font, what.formatAmount(node.amount, AmountFormat.SLOT), x, y + 24, TEXT_COLOR);

        var name = font.plainSubstrByWidth(AEKeyRendering.getDisplayName(what).getString(), (NODE_WIDTH - 2) * 2);
        var pose = graphics.pose();
        pose.pushPose();
        pose.translate(x, y + 34, 0);
        pose.scale(0.5f, 0.5f, 1);
        graphics.drawCenteredString(font, name, 0, 0, TEXT_COLOR);
        pose.popPose();
    }
}
