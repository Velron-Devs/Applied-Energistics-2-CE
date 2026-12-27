package appeng.core.definitions;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import appeng.api.parts.IPart;
import appeng.api.parts.IPartItem;
import appeng.api.parts.PartModels;
import appeng.api.upgrades.Upgrades;
import appeng.core.AppEng;
import appeng.items.materials.MaterialItem;
import appeng.items.parts.PartItem;
import appeng.items.parts.PartModelsHelper;
import appeng.parts.p2p.ManaP2PTunnelPart;
import appeng.parts.p2p.SourceP2PTunnelPart;
import appeng.parts.p2p.SpellP2PTunnelPart;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.compat.CreativeManaCellItem;
import appeng.resourcecells.compat.FluixManaPoolBlock;
import appeng.resourcecells.compat.FluixManaPoolBlockEntity;
import appeng.resourcecells.compat.MESourceJarBlock;
import appeng.resourcecells.compat.MESourceJarBlockEntity;
import appeng.resourcecells.compat.SourceAcceptorBlock;
import appeng.resourcecells.compat.SourceAcceptorBlockEntity;
import appeng.resourcecells.compat.SourceAcceptorPart;
import appeng.resourcecells.compat.soul.BroadcastConnectToolItem;
import appeng.resourcecells.compat.soul.SoulBroadcastBlock;
import appeng.resourcecells.compat.soul.SoulBroadcastBlockEntity;
import appeng.resourcecells.compat.soul.SoulBroadcastMenu;
import appeng.resourcecells.compat.soul.SoulCardItem;
import appeng.resourcecells.compat.soul.SoulCollectorBlock;
import appeng.resourcecells.compat.soul.SoulCollectorBlockEntity;
import appeng.resourcecells.compat.soul.SoulCollectorMenu;

/**
 * Blocks, parts and items for the resources of other mods, besides the cells. They are null if the mod is missing. Data
 * generation does not see them, so their models, recipes, tags and translations are written by hand.
 */
public final class ResourceContent {
    private static final boolean MANA = ResourceType.MANA.isModLoaded();
    private static final boolean SOURCE = ResourceType.SOURCE.isModLoaded();
    private static final boolean SOUL = ResourceType.SOUL.isModLoaded();

    @Nullable
    public static final BlockDefinition<?> FLUIX_MANA_POOL = MANA ? Mana.pool() : null;
    @Nullable
    public static final ItemDefinition<?> CREATIVE_MANA_CELL = MANA ? Mana.creativeCell() : null;
    @Nullable
    public static final ItemDefinition<? extends PartItem<?>> MANA_P2P_TUNNEL = MANA ? Mana.tunnel() : null;

    @Nullable
    public static final BlockDefinition<?> ME_SOURCE_JAR = SOURCE ? Source.JAR : null;
    @Nullable
    public static final BlockDefinition<?> SOURCE_ACCEPTOR = SOURCE ? Source.ACCEPTOR : null;
    @Nullable
    public static final ItemDefinition<? extends PartItem<?>> CABLE_SOURCE_ACCEPTOR = SOURCE ? Source.acceptorPart()
            : null;
    @Nullable
    public static final ItemDefinition<? extends PartItem<?>> SOURCE_P2P_TUNNEL = SOURCE ? Source.tunnel() : null;
    @Nullable
    public static final ItemDefinition<? extends PartItem<?>> SPELL_P2P_TUNNEL = SOURCE ? Source.spellTunnel() : null;

    @Nullable
    public static final BlockDefinition<?> SOUL_COLLECTOR = SOUL ? Soul.COLLECTOR : null;
    @Nullable
    public static final BlockDefinition<?> SOUL_BROADCAST = SOUL ? Soul.BROADCAST : null;

    private ResourceContent() {
    }

    /**
     * Forces everything to be registered.
     */
    public static void init() {
    }

    private static <T extends IPart> ItemDefinition<PartItem<T>> part(String name, String id, Class<T> partClass,
            Function<IPartItem<T>, T> factory) {
        PartModels.registerModels(PartModelsHelper.createModels(partClass));
        return AEItems.item(name, AppEng.makeId(id), props -> new PartItem<>(props, partClass, factory));
    }

    /**
     * Only load this class if Botania Revived is installed.
     */
    public static final class Mana {
        public static final Supplier<BlockEntityType<FluixManaPoolBlockEntity>> FLUIX_MANA_POOL_ENTITY = AEBlockEntities.DR
                .register("fluix_mana_pool", () -> BlockEntityType.Builder
                        .of(FluixManaPoolBlockEntity::new, FLUIX_MANA_POOL.block()).build(null));

        static BlockDefinition<?> pool() {
            return AEBlocks.block("Fluix Mana Pool", AppEng.makeId("fluix_mana_pool"),
                    () -> new FluixManaPoolBlock(BlockBehaviour.Properties.of().strength(2, 10)
                            .mapColor(MapColor.COLOR_PURPLE).sound(SoundType.STONE).requiresCorrectToolForDrops()));
        }

        static ItemDefinition<?> creativeCell() {
            return AEItems.item("Creative ME Mana Cell", AppEng.makeId("creative_mana_storage_cell"),
                    CreativeManaCellItem::new);
        }

        static ItemDefinition<? extends PartItem<?>> tunnel() {
            return part("Mana P2P Tunnel", "mana_p2p_tunnel", ManaP2PTunnelPart.class, ManaP2PTunnelPart::new);
        }
    }

    /**
     * Only load this class if Ars Nouveau is installed.
     */
    public static final class Source {
        static final BlockDefinition<MESourceJarBlock> JAR = AEBlocks.block("ME Source Jar",
                AppEng.makeId("me_source_jar"), MESourceJarBlock::new);
        static final BlockDefinition<SourceAcceptorBlock> ACCEPTOR = AEBlocks.block("Source Acceptor",
                AppEng.makeId("source_acceptor"), SourceAcceptorBlock::new);

        public static final DeferredBlockEntityType<MESourceJarBlockEntity> ME_SOURCE_JAR_ENTITY = AEBlockEntities
                .create("me_source_jar", MESourceJarBlockEntity.class, MESourceJarBlockEntity::new, JAR);
        public static final DeferredBlockEntityType<SourceAcceptorBlockEntity> SOURCE_ACCEPTOR_ENTITY = AEBlockEntities
                .create("source_acceptor", SourceAcceptorBlockEntity.class, SourceAcceptorBlockEntity::new, ACCEPTOR);

        static ItemDefinition<? extends PartItem<?>> acceptorPart() {
            return part("Source Acceptor", "cable_source_acceptor", SourceAcceptorPart.class, SourceAcceptorPart::new);
        }

        static ItemDefinition<? extends PartItem<?>> tunnel() {
            return part("Source P2P Tunnel", "source_p2p_tunnel", SourceP2PTunnelPart.class, SourceP2PTunnelPart::new);
        }

        static ItemDefinition<? extends PartItem<?>> spellTunnel() {
            return part("Spell P2P Tunnel", "spell_p2p_tunnel", SpellP2PTunnelPart.class, SpellP2PTunnelPart::new);
        }
    }

    /**
     * Only load this class if Industrial Foregoing Souls is installed.
     */
    public static final class Soul {
        public static final BlockDefinition<SoulCollectorBlock> COLLECTOR = AEBlocks.block("Soul Collector",
                AppEng.makeId("soul_collector"), SoulCollectorBlock::new);
        public static final BlockDefinition<SoulBroadcastBlock> BROADCAST = AEBlocks.block("Soul Broadcast",
                AppEng.makeId("soul_broadcast"), SoulBroadcastBlock::new);

        public static final DeferredBlockEntityType<SoulCollectorBlockEntity> COLLECTOR_ENTITY = AEBlockEntities
                .create("soul_collector", SoulCollectorBlockEntity.class, SoulCollectorBlockEntity::new, COLLECTOR);
        public static final DeferredBlockEntityType<SoulBroadcastBlockEntity> BROADCAST_ENTITY = AEBlockEntities
                .create("soul_broadcast", SoulBroadcastBlockEntity.class, SoulBroadcastBlockEntity::new, BROADCAST);

        public static final ItemDefinition<Item> RANGE_CARD = AEItems.item("Range Card", AppEng.makeId("range_card"),
                Upgrades::createUpgradeCardItem);
        public static final ItemDefinition<SoulCardItem> SOUL_CARD = AEItems.item("Soul Card",
                AppEng.makeId("soul_card"), SoulCardItem::new);
        public static final ItemDefinition<BroadcastConnectToolItem> CONNECT_TOOL = AEItems.item(
                "Broadcast Connect Tool", AppEng.makeId("broadcast_connect_tool"), BroadcastConnectToolItem::new);
        public static final ItemDefinition<MaterialItem> ENDER_STAR = AEItems.item("Ender Star",
                AppEng.makeId("ender_star"), MaterialItem::new);

        static {
            // Registers the menus
            Objects.requireNonNull(SoulCollectorMenu.TYPE);
            Objects.requireNonNull(SoulBroadcastMenu.TYPE);
        }
    }
}
