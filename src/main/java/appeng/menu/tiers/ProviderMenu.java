package appeng.menu.tiers;

import java.util.Arrays;

import appeng.api.config.LockCraftingMode;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.inventories.InternalInventory;
import appeng.core.network.tiers.PatternMirrorPayload;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.tiers.PatternViewInventory;
import appeng.helpers.tiers.ProviderHost;
import appeng.items.tiers.PatternPackageItem;
import appeng.menu.AEBaseMenu;
import appeng.menu.MenuOpener;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.RestrictedInputSlot;
import appeng.util.inv.AppEngInternalInventory;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.network.PacketDistributor;

public class ProviderMenu extends AEBaseMenu {
    public static final int COLUMNS = 9;
    public static final int ROWS = 4;
    public static final int VIEW_SIZE = COLUMNS * ROWS;
    private static final int MIRROR_BATCH = 256;

    private static final String ACTION_VIEW = "view";
    private static final String ACTION_MIRROR = "mirror";
    private static final String ACTION_OPEN_INTERFACE = "openInterface";

    public static final MenuType<ProviderMenu> TYPE = MenuTypeBuilder
            .create(ProviderMenu::new, ProviderHost.class)
            .build("tiered_pattern_provider");

    private final ProviderHost host;
    private final PatternProviderLogic logic;
    private final int[] view = new int[VIEW_SIZE];
    private final ItemStack[] mirror;
    private boolean mirroring;
    private int mirrorVersion;

    @GuiSync(2)
    public YesNo blockingMode = YesNo.NO;
    @GuiSync(3)
    public YesNo showInAccessTerminal = YesNo.YES;
    @GuiSync(4)
    public LockCraftingMode lockCraftingMode = LockCraftingMode.NONE;
    @GuiSync(5)
    public LockCraftingMode craftingLockedReason = LockCraftingMode.NONE;
    @GuiSync(6)
    public int usedPatterns;

    public ProviderMenu(int id, Inventory playerInventory, ProviderHost host) {
        super(TYPE, id, playerInventory, host);
        this.host = host;
        this.logic = host.getLogic();
        createPlayerInventorySlots(playerInventory);

        mirror = new ItemStack[logic.getPatternInv().size()];
        Arrays.fill(mirror, ItemStack.EMPTY);
        for (int i = 0; i < VIEW_SIZE; i++) {
            view[i] = i;
        }

        InternalInventory backing = isClientSide()
                ? new AppEngInternalInventory(VIEW_SIZE)
                : logic.getPatternInv();
        var patterns = new PatternViewInventory(backing, view, !isClientSide());
        for (int i = 0; i < VIEW_SIZE; i++) {
            addSlot(new RestrictedInputSlot(RestrictedInputSlot.PlacableItemType.PROVIDER_PATTERN, patterns, i),
                    SlotSemantics.ENCODED_PATTERN);
        }

        var returnInv = logic.getReturnInv().createMenuWrapper();
        for (int i = 0; i < Math.min(COLUMNS, returnInv.size()); i++) {
            addSlot(new AppEngSlot(returnInv, i), SlotSemantics.STORAGE);
        }

        registerClientAction(ACTION_VIEW, int[].class, this::setView);
        registerClientAction(ACTION_MIRROR, this::startMirror);
        registerClientAction(ACTION_OPEN_INTERFACE, this::openInterface);
    }

    public ProviderHost getHost() {
        return host;
    }

    public int getPatternSlotCount() {
        return mirror.length;
    }

    public void setView(int[] indices) {
        if (indices == null || indices.length != VIEW_SIZE || Arrays.equals(indices, view)) {
            return;
        }
        var used = new IntOpenHashSet();
        for (int i = 0; i < VIEW_SIZE; i++) {
            int index = indices[i];
            view[i] = index >= 0 && index < mirror.length && used.add(index) ? index : -1;
        }
        if (isClientSide()) {
            sendClientAction(ACTION_VIEW, indices);
        }
    }

    public void startMirror() {
        if (mirroring) {
            return;
        }
        mirroring = true;
        if (isClientSide()) {
            sendClientAction(ACTION_MIRROR);
        }
    }

    public void openInterface() {
        if (isClientSide()) {
            sendClientAction(ACTION_OPEN_INTERFACE);
        } else {
            MenuOpener.open(ProviderInterfaceMenu.TYPE, getPlayer(), getLocator());
        }
    }

    public ItemStack getMirroredPattern(int index) {
        return mirror[index];
    }

    public int getMirrorVersion() {
        return mirrorVersion;
    }

    public void receiveMirror(PatternMirrorPayload payload) {
        for (var entry : payload.patterns().int2ObjectEntrySet()) {
            if (entry.getIntKey() >= 0 && entry.getIntKey() < mirror.length) {
                mirror[entry.getIntKey()] = entry.getValue();
            }
        }
        mirrorVersion++;
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var settings = logic.getConfigManager();
            blockingMode = settings.getSetting(Settings.BLOCKING_MODE);
            showInAccessTerminal = settings.getSetting(Settings.PATTERN_ACCESS_TERMINAL);
            lockCraftingMode = settings.getSetting(Settings.LOCK_CRAFTING_MODE);
            craftingLockedReason = logic.getCraftingLockedReason();

            var patterns = logic.getPatternInv();
            var changes = new Int2ObjectLinkedOpenHashMap<ItemStack>();
            int used = 0;
            for (int i = 0; i < mirror.length; i++) {
                var stack = patterns.getStackInSlot(i);
                if (!stack.isEmpty()) {
                    used++;
                }
                if (mirroring && stack != mirror[i] && changes.size() < MIRROR_BATCH) {
                    mirror[i] = stack;
                    changes.put(i, stack.copy());
                }
            }
            usedPatterns = used;
            if (!changes.isEmpty() && getPlayer() instanceof ServerPlayer player) {
                PacketDistributor.sendToPlayer(player, new PatternMirrorPayload(containerId, changes));
            }
        }
        super.broadcastChanges();
    }

    @Override
    protected int transferStackToMenu(ItemStack input) {
        if (!PatternDetailsHelper.isEncodedPattern(input)) {
            return 0;
        }
        int count = input.getCount();
        return count - logic.getPatternInv().addItems(input).getCount();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        var slot = slots.get(index);
        var stack = slot.getItem();
        if (isClientSide() || !isPlayerSideSlot(slot)
                || !(stack.getItem() instanceof PatternPackageItem) || !slot.mayPickup(player)) {
            return super.quickMoveStack(player, index);
        }
        var left = PatternPackageItem.contents(stack).nonEmptyStream()
                .map(pattern -> logic.getPatternInv().addItems(pattern.copy()))
                .filter(pattern -> !pattern.isEmpty())
                .toList();
        if (left.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            var rest = stack.copy();
            rest.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(left));
            slot.set(rest);
        }
        return ItemStack.EMPTY;
    }
}
