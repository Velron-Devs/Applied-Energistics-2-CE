package appeng.integration.modules.occultism.chamber;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.guisync.PacketWritable;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.slot.AppEngSlot;

public class RitualChamberMenu extends UpgradeableMenu<RitualChamberBlockEntity> {
    public static final MenuType<RitualChamberMenu> TYPE = MenuTypeBuilder
            .create(RitualChamberMenu::new, RitualChamberBlockEntity.class)
            .build("ritual_chamber");

    private static final String ACTION_SHOW = "showLine";
    private static final String ACTION_ADVANCE = "advanceLine";

    public record Material(AEItemKey icon, int required, int missing, boolean chalk) {
    }

    /**
     * What the next level of the line that is shown needs, and the results of the rituals that it brings.
     */
    public record NextLevel(List<Material> materials, List<AEItemKey> results) implements PacketWritable {
        public NextLevel(RegistryFriendlyByteBuf data) {
            this(data.readList(b -> new Material(AEItemKey.fromPacket(data), data.readVarInt(), data.readVarInt(),
                    data.readBoolean())), data.readList(b -> AEItemKey.fromPacket(data)));
        }

        @Override
        public void writeToPacket(RegistryFriendlyByteBuf data) {
            data.writeCollection(materials, (b, material) -> {
                material.icon.writeToPacket(data);
                data.writeVarInt(material.required);
                data.writeVarInt(material.missing);
                data.writeBoolean(material.chalk);
            });
            data.writeCollection(results, (b, result) -> result.writeToPacket(data));
        }
    }

    @GuiSync(20)
    public ChamberLine line = ChamberLine.CRAFT;
    @GuiSync(21)
    public ChamberTier tier = ChamberTier.EMPTY;
    @GuiSync(22)
    public int level;
    @GuiSync(23)
    public NextLevel next = new NextLevel(List.of(), List.of());
    @GuiSync(24)
    public boolean canAdvance;
    @GuiSync(25)
    public int coProcessors;
    @GuiSync(26)
    public int capacity;
    @GuiSync(27)
    public int running;
    @GuiSync(28)
    public int secondsLeft;
    @GuiSync(29)
    public boolean online;
    @GuiSync(30)
    public boolean outOfEnergy;
    @GuiSync(31)
    public boolean evolving;

    public RitualChamberMenu(MenuType<RitualChamberMenu> type, int id, Inventory playerInventory,
            RitualChamberBlockEntity host) {
        super(type, id, playerInventory, host);
        registerClientAction(ACTION_SHOW, ChamberLine.class, this::show);
        registerClientAction(ACTION_ADVANCE, this::advance);
    }

    @Override
    protected void setupConfig() {
        var storage = getHost().getInternalInventory();
        for (var i = 0; i < storage.size(); i++) {
            addSlot(new AppEngSlot(storage, i), SlotSemantics.STORAGE);
        }
    }

    public void show(ChamberLine line) {
        if (isClientSide()) {
            sendClientAction(ACTION_SHOW, line);
        } else if (line != null) {
            this.line = line;
        }
    }

    /**
     * Learns the next level of the line that is shown.
     */
    public void advance() {
        if (isClientSide()) {
            sendClientAction(ACTION_ADVANCE);
        } else {
            getHost().advance(line);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var chamber = getHost();
            tier = chamber.getTier();
            level = chamber.getLevel(line);
            next = getNextLevel();
            canAdvance = chamber.canAdvance(line);
            coProcessors = chamber.getCoProcessors();
            capacity = chamber.getCapacity();
            running = chamber.getRunning();
            secondsLeft = (chamber.getRemainingTicks() + 19) / 20;
            online = chamber.getMainNode().isActive();
            outOfEnergy = chamber.isOutOfEnergy();
            evolving = chamber.isEvolving();
        }
        super.broadcastChanges();
    }

    private NextLevel getNextLevel() {
        var step = getHost().getNext(line);
        if (step == null) {
            return new NextLevel(List.of(), List.of());
        }
        var materials = new ArrayList<Material>();
        for (var part : getHost().getProgress(line)) {
            var material = part.material();
            materials.add(new Material(material.icon(), material.required(), part.missing(), material.chalk()));
        }
        var results = new ArrayList<AEItemKey>();
        for (var pattern : ChamberRituals.get(getHost().getLevel()).getRituals(step.pentacle())) {
            AEKey result = pattern.getPrimaryOutput().what();
            if (result instanceof AEItemKey item && !results.contains(item)) {
                results.add(item);
            }
        }
        for (var summon : ChamberRituals.get(getHost().getLevel()).getSummons(step.pentacle())) {
            results.add(AEItemKey.of(summon.recipe().getResultItem(getHost().getLevel().registryAccess())));
        }
        return new NextLevel(materials, results);
    }
}
