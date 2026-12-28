package appeng.resourcecells;

import java.util.function.Function;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

/**
 * The single-resource key spaces added on top of items and fluids. Each of them has exactly one key.
 * <p>
 * This class must not reference any class of the optional mods.
 */
public enum ResourceType {
    ENERGY("energy", null, "Energy", "FE", 8000, 4000, 10000, 1_000_000L,
            () -> Items.GLOWSTONE_DUST, () -> Items.REDSTONE_BLOCK, SimpleKey.Energy::new, SimpleKey.Energy.class),
    XP("xp", null, "Experience", "XP", 80, 5, 7, 10_000L,
            () -> Items.EXPERIENCE_BOTTLE, () -> Items.EXPERIENCE_BOTTLE, SimpleKey.Xp::new, SimpleKey.Xp.class),
    SOURCE("source", "ars_nouveau", "Source", "Source", 1000, 250, 1000, 10_000L,
            () -> Items.AMETHYST_SHARD, () -> Items.AMETHYST_SHARD, SimpleKey.Source::new, SimpleKey.Source.class),
    MANA("mana", "botania", "Mana", "Mana", 8000, 2000, 10000, 1_000_000L,
            () -> Items.LAPIS_LAZULI, () -> Items.LAPIS_LAZULI, SimpleKey.Mana::new, SimpleKey.Mana.class),
    BLOOD("blood", "neovitae", "Blood", "LP", 8000, 125, 1000, 10_000L,
            () -> Items.REDSTONE, () -> Items.NETHER_WART, SimpleKey.Blood::new, SimpleKey.Blood.class),
    SOUL("soul", "industrialforegoingsouls", "Soul", "Souls", 10, 10, 100, 1000L,
            () -> Items.ECHO_SHARD, () -> Items.ECHO_SHARD, SimpleKey.Soul::new, SimpleKey.Soul.class);

    private final String id;
    @Nullable
    private final String requiredMod;
    private final String englishName;
    private final long interfaceCapacity;
    private final Supplier<Item> icon;
    private final Supplier<Item> housingMaterial;
    private final SimpleKeyType keyType;

    ResourceType(String id, @Nullable String requiredMod, String englishName, String unit, int amountPerByte,
            int amountPerOperation, int clickAmount, long interfaceCapacity, Supplier<Item> icon,
            Supplier<Item> housingMaterial, Function<ResourceType, SimpleKey> keyFactory,
            Class<? extends SimpleKey> keyClass) {
        this.id = id;
        this.requiredMod = requiredMod;
        this.englishName = englishName;
        this.interfaceCapacity = interfaceCapacity;
        this.icon = icon;
        this.housingMaterial = housingMaterial;
        this.keyType = new SimpleKeyType(this, keyClass, keyFactory, unit, amountPerByte, amountPerOperation,
                clickAmount);
    }

    public String id() {
        return id;
    }

    @Nullable
    public String requiredMod() {
        return requiredMod;
    }

    /**
     * @return True if the mod providing this resource is installed.
     */
    public boolean isModLoaded() {
        return requiredMod == null || ModList.get().isLoaded(requiredMod);
    }

    /**
     * @return True if key type, items and recipes should be registered. Data generation always registers everything.
     */
    public boolean isAvailable() {
        return isModLoaded() || DatagenModLoader.isRunningDataGen();
    }

    public String englishName() {
        return englishName;
    }

    public long interfaceCapacity() {
        return interfaceCapacity;
    }

    /**
     * Item used to draw the resource until it gets its own icon.
     */
    public Item icon() {
        return icon.get();
    }

    public Item housingMaterial() {
        return housingMaterial.get();
    }

    public SimpleKeyType keyType() {
        return keyType;
    }

    public SimpleKey key() {
        return keyType.key();
    }
}
