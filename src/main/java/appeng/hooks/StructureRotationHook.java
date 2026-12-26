package appeng.hooks;

import java.util.ArrayList;
import java.util.List;

import io.netty.buffer.Unpooled;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec3;

import appeng.api.orientation.BlockOrientation;
import appeng.api.orientation.RelativeSide;
import appeng.block.AEBaseBlock;
import appeng.block.networking.CableBusBlock;
import appeng.block.paint.PaintSplotchesBlock;
import appeng.helpers.Splotch;

/**
 * Block states are rotated/mirrored by vanilla when a structure is placed, but any direction stored in block entity NBT
 * is not. This rewrites the NBT of AE2 block entities to match.
 */
public final class StructureRotationHook {
    private StructureRotationHook() {
    }

    public static List<StructureTemplate.StructureBlockInfo> transform(
            List<StructureTemplate.StructureBlockInfo> infos, Mirror mirror, Rotation rotation) {
        if (mirror == Mirror.NONE && rotation == Rotation.NONE) {
            return infos;
        }

        var result = new ArrayList<StructureTemplate.StructureBlockInfo>(infos.size());
        for (var info : infos) {
            var nbt = info.nbt();
            var block = info.state().getBlock();
            if (nbt != null && block instanceof AEBaseBlock) {
                // Never modify the tag in place, it may be the one stored in the template
                var copy = nbt.copy();
                if (block instanceof CableBusBlock) {
                    transformCableBus(copy, mirror, rotation);
                } else if (block instanceof PaintSplotchesBlock) {
                    transformSplotches(copy, mirror, rotation);
                }
                // Used by the molecular assembler
                if (copy.contains("pushDirection", Tag.TAG_INT)) {
                    var side = Direction.values()[copy.getInt("pushDirection")];
                    copy.putInt("pushDirection", transform(side, mirror, rotation).ordinal());
                }
                info = new StructureTemplate.StructureBlockInfo(info.pos(), info.state(), copy);
            }
            result.add(info);
        }
        return result;
    }

    private static Direction transform(Direction side, Mirror mirror, Rotation rotation) {
        return rotation.rotate(mirror.mirror(side));
    }

    private static String facadeKey(Direction side) {
        var name = side.getSerializedName();
        return "facade" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    private static String channelsKey(Direction side) {
        var name = side.getSerializedName();
        return "channels" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    private static void transformCableBus(CompoundTag data, Mirror mirror, Rotation rotation) {
        var original = data.copy();
        for (var side : Direction.values()) {
            data.remove(side.getSerializedName());
            data.remove(facadeKey(side));
        }

        for (var side : Direction.values()) {
            var target = transform(side, mirror, rotation);

            var part = original.get(side.getSerializedName());
            if (part instanceof CompoundTag partData) {
                if (partData.contains("spin", Tag.TAG_BYTE)) {
                    var top = BlockOrientation.get(side, partData.getByte("spin") & 3).getSide(RelativeSide.TOP);
                    var spin = BlockOrientation.get(target, transform(top, mirror, rotation)).getSpin();
                    partData.putByte("spin", (byte) spin);
                }
                data.put(target.getSerializedName(), partData);
            }

            var facade = original.get(facadeKey(side));
            if (facade != null) {
                var state = BlockState.CODEC.parse(NbtOps.INSTANCE, facade)
                        .result()
                        .flatMap(s -> BlockState.CODEC
                                .encodeStart(NbtOps.INSTANCE, s.mirror(mirror).rotate(rotation))
                                .result());
                data.put(facadeKey(target), state.orElse(facade));
            }
        }

        // Visual state of the cable (only present for structures saved with it)
        var visual = data.getCompound("cable").getCompound("visual");
        if (visual.contains("connections", Tag.TAG_LIST)) {
            var connections = new ListTag();
            for (var entry : visual.getList("connections", Tag.TAG_STRING)) {
                var side = Direction.byName(entry.getAsString());
                if (side != null) {
                    connections.add(StringTag.valueOf(transform(side, mirror, rotation).getSerializedName()));
                }
            }
            visual.put("connections", connections);
        }
        var originalVisual = visual.copy();
        for (var side : Direction.values()) {
            if (originalVisual.contains(channelsKey(side))) {
                visual.putInt(channelsKey(transform(side, mirror, rotation)),
                        originalVisual.getInt(channelsKey(side)));
            }
        }
    }

    private static void transformSplotches(CompoundTag data, Mirror mirror, Rotation rotation) {
        if (!data.contains("dots", Tag.TAG_BYTE_ARRAY)) {
            return;
        }

        var in = new FriendlyByteBuf(Unpooled.wrappedBuffer(data.getByteArray("dots")));
        var out = new FriendlyByteBuf(Unpooled.buffer());
        var count = in.readByte();
        out.writeByte(count);
        for (int i = 0; i < count; i++) {
            var splotch = new Splotch(in);

            // Reconstruct the position on the face, relative to the block center
            double a = splotch.x() - 0.5;
            double b = splotch.y() - 0.5;
            var pos = switch (splotch.getSide().getAxis()) {
                case Z -> new Vec3(a, b, 0);
                case Y -> new Vec3(a, 0, b);
                case X -> new Vec3(0, a, b);
            };

            if (mirror == Mirror.LEFT_RIGHT) {
                pos = new Vec3(pos.x, pos.y, -pos.z);
            } else if (mirror == Mirror.FRONT_BACK) {
                pos = new Vec3(-pos.x, pos.y, pos.z);
            }
            pos = switch (rotation) {
                case NONE -> pos;
                case CLOCKWISE_90 -> new Vec3(-pos.z, pos.y, pos.x);
                case CLOCKWISE_180 -> new Vec3(-pos.x, pos.y, -pos.z);
                case COUNTERCLOCKWISE_90 -> new Vec3(pos.z, pos.y, -pos.x);
            };

            // The small offset compensates for the truncation when re-encoding
            var offset = 0.5 + 0.5 / 15;
            new Splotch(splotch.getColor(), splotch.isLumen(), transform(splotch.getSide(), mirror, rotation),
                    new Vec3(clamp(pos.x + offset), clamp(pos.y + offset), clamp(pos.z + offset)))
                    .writeToStream(out);
        }

        var bytes = new byte[out.readableBytes()];
        out.readBytes(bytes);
        data.putByteArray("dots", bytes);
    }

    private static double clamp(double v) {
        return Math.max(0, Math.min(1, v));
    }
}
