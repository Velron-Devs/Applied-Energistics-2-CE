package appeng.datagen.providers.tags;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;

public final class ConventionTags {
    public static TagKey<DataComponentType<?>> EXPORTED_SETTINGS;

    public static TagKey<Item> CERTUS_QUARTZ;

    public static TagKey<Item> NETHER_QUARTZ;

    public static TagKey<Item> FLUIX_CRYSTAL;

    public static TagKey<Item> INSCRIBER_PRESSES;

    public static TagKey<Biome> METEORITE_OCEAN;
    public static TagKey<Item> WRENCH;

    public static TagKey<Item> NO_RESTOCK;

    public static TagKey<Item> dye(DyeColor color) {
        throw new AssertionError();
    }
}
