package appeng.crafting.pattern;

import java.util.List;

import com.mojang.serialization.Codec;

import org.jetbrains.annotations.Nullable;

import io.netty.buffer.ByteBuf;

import net.minecraft.core.Direction;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import appeng.platform.LoaderInfo;

/**
 * Face of the target machine through which each input of a processing pattern is inserted by the Mekanistic Pattern
 * Provider. The list is indexed like the sparse inputs of the pattern; {@link #NONE} means no preference, which is the
 * face looking at the provider.
 */
public record PatternFaces(List<Integer> faces) {

    private static final String MEKANISM = "mekanism";
    /** The original addon, which has its own provider for this. */
    private static final String APPLIED_MEKANISTICS = "appmek";

    public static final int NONE = -1;

    public static final Codec<PatternFaces> CODEC = Codec.INT.listOf().xmap(PatternFaces::new, PatternFaces::faces);

    public static final StreamCodec<ByteBuf, PatternFaces> STREAM_CODEC = ByteBufCodecs.INT
            .apply(ByteBufCodecs.list()).map(PatternFaces::new, PatternFaces::faces);

    public PatternFaces {
        faces = List.copyOf(faces);
    }

    /** Whether the provider that uses the faces exists. */
    public static boolean isAvailable() {
        return LoaderInfo.isModLoaded(MEKANISM) && !LoaderInfo.isModLoaded(APPLIED_MEKANISTICS);
    }

    public boolean isEmpty() {
        return faces.stream().allMatch(face -> face == NONE);
    }

    /**
     * @return The face of the sparse input at the given index, or null for no preference.
     */
    @Nullable
    public Direction get(int sparseIndex) {
        if (sparseIndex < 0 || sparseIndex >= faces.size()) {
            return null;
        }
        return direction(faces.get(sparseIndex));
    }

    public static boolean isValid(int face) {
        return face >= NONE && face < 6;
    }

    @Nullable
    public static Direction direction(int face) {
        return face >= 0 && face < 6 ? Direction.from3DDataValue(face) : null;
    }

    public static int toValue(@Nullable Direction direction) {
        return direction == null ? NONE : direction.get3DDataValue();
    }

    /** Next face in the cycle none, down, up, north, south, west, east (or backwards). */
    public static int cycle(int face, boolean backwards) {
        return (face + 1 + (backwards ? 6 : 1)) % 7 - 1;
    }
}
