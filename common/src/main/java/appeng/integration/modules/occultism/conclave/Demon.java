package appeng.integration.modules.occultism.conclave;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;

/**
 * The demons of the Ars Goetia that a Conclave can call, and what each wants.
 */
public enum Demon {
    PAIMON(Rank.KING, ChatFormatting.AQUA, OccultismText.DemonPaimon, OccultismText.DemonPaimonBoon,
            () -> List.of(soul(EntityType.VILLAGER, 32), soul(EntityType.EVOKER, 4), item(Items.NETHER_STAR, 2),
                    essence(2), item(OccultismContent.ANIMA_PROCESSOR, 8)),
            EntityType.VILLAGER, EntityType.WITCH, EntityType.ENDERMAN, EntityType.EVOKER),
    BELIAL(Rank.KING, ChatFormatting.RED, OccultismText.DemonBelial, OccultismText.DemonBelialBoon,
            () -> List.of(soul(EntityType.BLAZE, 32), soul(EntityType.WITHER_SKELETON, 16), item(Items.NETHER_STAR, 2),
                    essence(2), item(OccultismContent.SOLOMONIC_BRASS, 8)),
            EntityType.BLAZE, EntityType.WITHER_SKELETON, EntityType.GHAST, EntityType.MAGMA_CUBE),
    ZAGAN(Rank.KING, ChatFormatting.GREEN, OccultismText.DemonZagan, OccultismText.DemonZaganBoon,
            () -> List.of(soul(EntityType.COW, 32), soul(EntityType.DROWNED, 16), item(Items.NETHER_STAR, 2),
                    essence(2), item(Items.RAW_GOLD_BLOCK, 8), item(Items.RAW_IRON_BLOCK, 8)),
            EntityType.COW, EntityType.DROWNED, EntityType.WITCH, EntityType.ZOMBIFIED_PIGLIN),
    BUNE(Rank.DUKE, ChatFormatting.GOLD, OccultismText.DemonBune, OccultismText.DemonBuneBoon,
            () -> List.of(soul(EntityType.PIGLIN, 32), item(Items.GOLD_BLOCK, 16), item(Items.EMERALD_BLOCK, 8),
                    item(OccultismContent.SOLOMONIC_BRASS, 4)),
            EntityType.PIGLIN, EntityType.ZOMBIFIED_PIGLIN, EntityType.ZOMBIE, EntityType.SKELETON),
    GLASYA_LABOLAS(Rank.PRESIDENT, ChatFormatting.DARK_RED, OccultismText.DemonGlasya, OccultismText.DemonGlasyaBoon,
            () -> List.of(soul(EntityType.PILLAGER, 16), soul(EntityType.VINDICATOR, 4),
                    item(OccultismContent.SOLOMONIC_BRASS, 4), essence(1)),
            EntityType.PILLAGER, EntityType.VINDICATOR, EntityType.SPIDER, EntityType.HOGLIN),
    MARBAS(Rank.PRESIDENT, ChatFormatting.YELLOW, OccultismText.DemonMarbas, OccultismText.DemonMarbasBoon,
            () -> List.of(soul(EntityType.IRON_GOLEM, 8), soul(EntityType.ZOMBIE, 16),
                    item(OccultismContent.SOLOMONIC_BRASS, 4), item(AEItems.ENGINEERING_PROCESSOR, 8), essence(1)),
            EntityType.IRON_GOLEM, EntityType.ZOMBIE, EntityType.HUSK, EntityType.CAVE_SPIDER);

    public enum Rank {
        PRESIDENT(OccultismText.RankPresident),
        DUKE(OccultismText.RankDuke),
        KING(OccultismText.RankKing);

        private final OccultismText text;

        Rank(OccultismText text) {
            this.text = text;
        }

        public boolean isKing() {
            return this == KING;
        }

        public Component getDisplayName() {
            return text.text();
        }
    }

    private final Rank rank;
    private final ChatFormatting color;
    private final OccultismText name;
    private final OccultismText boon;
    private final Supplier<List<GenericStack>> sacrifice;
    private final List<EntityType<?>> theme;

    Demon(Rank rank, ChatFormatting color, OccultismText name, OccultismText boon,
            Supplier<List<GenericStack>> sacrifice, EntityType<?>... theme) {
        this.rank = rank;
        this.color = color;
        this.name = name;
        this.boon = boon;
        this.sacrifice = sacrifice;
        this.theme = List.of(theme);
    }

    private static GenericStack soul(EntityType<?> type, int amount) {
        return new GenericStack(MobSoulKey.of(type), amount);
    }

    private static GenericStack item(ItemLike item, int amount) {
        return new GenericStack(AEItemKey.of(item), amount);
    }

    private static GenericStack essence(int amount) {
        return item(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("occultism", "marid_essence")),
                amount);
    }

    public String getId() {
        return name().toLowerCase(Locale.ROOT);
    }

    public Rank getRank() {
        return rank;
    }

    public Component getDisplayName() {
        return name.text().withStyle(color);
    }

    /** What it does for the network. */
    public Component getBoon() {
        return boon.text();
    }

    /** What it takes to come. */
    public List<GenericStack> getSacrifice() {
        return sacrifice.get();
    }

    /** The mobs whose souls it may want as a tribute. */
    public List<EntityType<?>> getTheme() {
        return theme;
    }

    /** How many souls it takes each time. */
    public int getTribute() {
        return rank.isKing() ? 32 : 8;
    }
}
