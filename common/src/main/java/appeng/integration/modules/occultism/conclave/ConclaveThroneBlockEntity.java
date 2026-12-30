package appeng.integration.modules.occultism.conclave;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.me.service.PathingService;
import appeng.util.SettingsFrom;

/**
 * Calls the demon of its sigil in exchange for a sacrifice, and keeps it with a tribute of souls. Meanwhile, the demon
 * serves the whole network. Takes no channel, as Belial could not give any to a network that lacks one for its throne.
 */
public class ConclaveThroneBlockEntity extends AENetworkedBlockEntity
        implements IGridTickable, ICraftingProvider, IStorageProvider {
    /** Each time, the demon makes itself heard. Its model moves along. */
    public static final int CALL_INTERVAL = 240;
    private static final int CHECK_INTERVAL = 20;
    /** Until the storage of a network that just came online is there. */
    private static final int GRACE_TICKS = 100;
    private static final int MAX_WAITING_KEYS = 64;
    /** So that the patterns that players encode go first. */
    private static final int PATTERN_PRIORITY = -1000;

    private final IActionSource source = IActionSource.ofMachine(this);
    private final MarbasWorkshop workshop = new MarbasWorkshop();
    private final ZaganCrucible crucible = new ZaganCrucible(this);
    private final KeyCounter returns = new KeyCounter();

    private ItemStack sigil = ItemStack.EMPTY;
    @Nullable
    private Demon pact;
    private long pactSince;
    /** In game time. */
    private long nextTribute;
    @Nullable
    private EntityType<?> whim;
    /** Of Bune. It stays with the throne, even without a pact. */
    @Nullable
    private UUID vault;
    /** Why the last pact ended. */
    @Nullable
    private Component ending;

    private List<IPatternDetails> patterns = List.of();
    private boolean wasServing;
    private int ticksUntilCheck;

    /**
     * @param stored How much of it the network has
     */
    public record Requirement(GenericStack stack, long stored) {
        public boolean isMet() {
            return stored >= stack.amount();
        }
    }

    public ConclaveThroneBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setIdlePowerUsage(8)
                .addService(IGridTickable.class, this)
                .addService(ICraftingProvider.class, this)
                .addService(IStorageProvider.class, this);
    }

    // Sigil

    public ItemStack getSigil() {
        return sigil;
    }

    public void setSigil(ItemStack sigil) {
        this.sigil = sigil;
        ending = null;
        saveChanges();
        markForUpdate();
    }

    @Nullable
    public Demon getSigilDemon() {
        return sigil.getItem() instanceof SigilItem item ? item.getDemon() : null;
    }

    /**
     * Without it, the demon leaves.
     */
    public ItemStack takeSigil() {
        var taken = sigil;
        setSigil(ItemStack.EMPTY);
        endPact(OccultismText.ConclaveEndedSigil.text());
        return taken;
    }

    // Pact

    @Nullable
    public Demon getPact() {
        return pact;
    }

    /**
     * Whether that demon is here, and its power reaches the network.
     */
    boolean isServing(Demon demon) {
        return pact == demon && getMainNode().isActive();
    }

    public static boolean isServing(@Nullable IGrid grid, Demon demon) {
        if (grid != null) {
            for (var throne : grid.getMachines(ConclaveThroneBlockEntity.class)) {
                if (throne.isServing(demon)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Why another pact is in the way of that demon. When networks are joined, the oldest pacts stay.
     */
    @Nullable
    private Component findRival(IGrid grid, Demon demon) {
        var sameRank = 0;
        for (var throne : grid.getMachines(ConclaveThroneBlockEntity.class)) {
            if (throne == this || throne.pact == null || pact != null && !throne.isOlderThan(this)) {
                continue;
            }
            if (throne.pact == demon) {
                return OccultismText.ConclaveProblemDuplicate.text(demon.getDisplayName());
            }
            if (throne.pact.getRank().isKing() == demon.getRank().isKing()) {
                sameRank++;
            }
        }
        var config = AEConfig.instance();
        if (demon.getRank().isKing()) {
            return sameRank < config.getConclaveMaxKings() ? null : OccultismText.ConclaveProblemKings.text();
        }
        return sameRank < config.getConclaveMaxLesser() ? null : OccultismText.ConclaveProblemLesser.text();
    }

    private boolean isOlderThan(ConclaveThroneBlockEntity other) {
        return pactSince < other.pactSince
                || pactSince == other.pactSince && worldPosition.compareTo(other.worldPosition) < 0;
    }

    public List<Requirement> getRequirements() {
        var demon = getSigilDemon();
        if (demon == null) {
            return List.of();
        }
        var grid = getMainNode().getGrid();
        var stored = grid == null ? new KeyCounter() : grid.getStorageService().getCachedInventory();
        return demon.getSacrifice().stream().map(stack -> new Requirement(stack, stored.get(stack.what()))).toList();
    }

    /**
     * @return Why the demon of the sigil can't be called, or null.
     */
    @Nullable
    public Component findProblem() {
        var demon = getSigilDemon();
        var grid = getMainNode().getGrid();
        if (demon == null || level == null) {
            return OccultismText.ConclaveNoSigil.text();
        }
        if (grid == null || !getMainNode().isActive()) {
            return OccultismText.AltarOffline.text();
        }
        var problem = ConclaveAltar.of(demon).findProblem(level, worldPosition);
        if (problem == null) {
            problem = findRival(grid, demon);
        }
        if (problem == null && !getRequirements().stream().allMatch(Requirement::isMet)) {
            problem = OccultismText.ConclaveProblemSacrifice.text();
        }
        return problem;
    }

    /**
     * Takes the sacrifice from the network.
     */
    public boolean summon() {
        var demon = getSigilDemon();
        var grid = getMainNode().getGrid();
        ending = null;
        if (pact != null || !(level instanceof ServerLevel server) || demon == null || grid == null
                || findProblem() != null) {
            return false;
        }
        var network = grid.getStorageService().getInventory();
        var taken = new ArrayList<GenericStack>();
        for (var stack : demon.getSacrifice()) {
            var amount = network.extract(stack.what(), stack.amount(), Actionable.MODULATE, source);
            taken.add(new GenericStack(stack.what(), amount));
            if (amount < stack.amount()) {
                taken.forEach(part -> addReturn(part.what(), part.amount()));
                return false;
            }
        }
        startPact(server, demon);
        server.playSound(null, worldPosition,
                demon.getRank().isKing() ? SoundEvents.WITHER_SPAWN : SoundEvents.EVOKER_PREPARE_SUMMON,
                SoundSource.BLOCKS, 0.8F, 0.8F);
        server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, worldPosition.getX() + 0.5, worldPosition.getY() + 1.5,
                worldPosition.getZ() + 0.5, 80, 0.8, 0.8, 0.8, 0.05);
        return true;
    }

    private void startPact(ServerLevel server, Demon demon) {
        pact = demon;
        pactSince = server.getGameTime();
        ending = null;
        startCycle(server);
        if (demon == Demon.BUNE && vault == null) {
            vault = UUID.randomUUID();
        }
        onPactChanged();
    }

    public void dismiss() {
        endPact(null);
    }

    private void endPact(@Nullable Component reason) {
        if (pact == null) {
            return;
        }
        pact = null;
        whim = null;
        ending = reason;
        workshop.stop();
        onPactChanged();
        if (level instanceof ServerLevel server) {
            server.playSound(null, worldPosition, SoundEvents.EVOKER_CAST_SPELL, SoundSource.BLOCKS, 0.8F, 0.5F);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, worldPosition.getX() + 0.5, worldPosition.getY() + 1.5,
                    worldPosition.getZ() + 0.5, 30, 0.5, 0.5, 0.5, 0.02);
        }
    }

    @Nullable
    public Component getEnding() {
        return ending;
    }

    private void onPactChanged() {
        saveChanges();
        markForUpdate();
        updateServices();
        wake();
    }

    private void updateServices() {
        wasServing = pact != null && getMainNode().isActive();
        patterns = level != null && isServing(Demon.PAIMON) ? PaimonPattern.getAll(level) : List.of();
        ICraftingProvider.requestUpdate(getMainNode());
        IStorageProvider.requestUpdate(getMainNode());
        grantChannels();
    }

    @Override
    public void onMainNodeStateChanged(IGridNodeListener.State reason) {
        super.onMainNodeStateChanged(reason);
        // Belial's channels, before the network gives out the few that it would have
        grantChannels();
        wake();
    }

    // Tribute

    /** The soul that the demon wants the next time. */
    @Nullable
    public EntityType<?> getWhim() {
        return whim;
    }

    public int getTicksUntilTribute() {
        return pact == null || level == null ? 0 : (int) Math.max(0, nextTribute - level.getGameTime());
    }

    private void startCycle(ServerLevel server) {
        var theme = Objects.requireNonNull(pact).getTheme();
        whim = theme.get(server.getRandom().nextInt(theme.size()));
        nextTribute = server.getGameTime() + AEConfig.instance().getConclaveTributeInterval();
        crucible.forgetResults();
        saveChanges();
    }

    /**
     * Takes the souls of its whim, or twice as many others of its theme.
     */
    void collectTribute(ServerLevel server) {
        var demon = Objects.requireNonNull(pact);
        var grid = Objects.requireNonNull(getMainNode().getGrid());
        var tribute = demon.getTribute();
        if (takeSouls(grid, tribute, type -> type == whim)
                || takeSouls(grid, 2 * tribute, demon.getTheme()::contains)) {
            startCycle(server);
        } else {
            endPact(OccultismText.ConclaveEndedTribute.text(demon.getDisplayName(), tribute,
                    whim == null ? "?" : whim.getDescription(), 2 * tribute));
        }
    }

    private boolean takeSouls(IGrid grid, long amount, Predicate<EntityType<?>> wanted) {
        var network = grid.getStorageService().getInventory();
        var plan = new ArrayList<GenericStack>();
        var left = amount;
        for (var entry : grid.getStorageService().getCachedInventory()) {
            if (left > 0 && entry.getKey() instanceof MobSoulKey soul && wanted.test(soul.getEntityType())) {
                var available = network.extract(soul, left, Actionable.SIMULATE, source);
                if (available > 0) {
                    plan.add(new GenericStack(soul, available));
                    left -= available;
                }
            }
        }
        if (left > 0) {
            return false;
        }
        for (var stack : plan) {
            network.extract(stack.what(), stack.amount(), Actionable.MODULATE, source);
        }
        return true;
    }

    // What it gives to the network

    void addReturn(AEKey what, long amount) {
        if (amount > 0) {
            returns.add(what, amount);
            saveChanges();
            wake();
        }
    }

    long countReturns() {
        var total = 0L;
        for (var entry : returns) {
            total += entry.getLongValue();
        }
        return total;
    }

    private void returnToNetwork(IGrid grid) {
        if (returns.isEmpty()) {
            return;
        }
        var network = grid.getStorageService().getInventory();
        for (var key : List.copyOf(returns.keySet())) {
            returns.remove(key, network.insert(key, returns.get(key), Actionable.MODULATE, source));
        }
        returns.removeZeros();
        saveChanges();
    }

    @Override
    public List<IPatternDetails> getAvailablePatterns() {
        return patterns;
    }

    @Override
    public int getPatternPriority() {
        return PATTERN_PRIORITY;
    }

    @Override
    public boolean isBusy() {
        return !isServing(Demon.PAIMON) || returns.size() >= MAX_WAITING_KEYS;
    }

    /**
     * The crafting job only expects the result after this, so it goes into the network a tick later.
     */
    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
        if (isBusy() || level == null || !(details instanceof PaimonPattern pattern)) {
            return false;
        }
        var made = pattern.craft(inputHolder, level);
        if (made == null) {
            return false;
        }
        made.forEach(stack -> addReturn(AEItemKey.of(stack), stack.getCount()));
        return true;
    }

    @Override
    public void mountInventories(IStorageMounts mounts) {
        if (isServing(Demon.BUNE) && getVault() != null) {
            mounts.mount(getVault());
        }
        if (isServing(Demon.ZAGAN)) {
            mounts.mount(crucible, Integer.MAX_VALUE);
        }
    }

    @Nullable
    public BuneVault getVault() {
        return vault != null && level instanceof ServerLevel server ? BuneVault.get(server.getServer(), vault) : null;
    }

    public int getSpedUpMachines() {
        return workshop.getSpedUp();
    }

    /**
     * Has to be repeated, so a network never keeps them without the demon.
     */
    private void grantChannels() {
        var grid = getMainNode().getGrid();
        if (pact == Demon.BELIAL && grid != null && getMainNode().isPowered()
                && grid.getPathingService() instanceof PathingService pathing) {
            pathing.grantInfiniteChannels(2 * CHECK_INTERVAL);
        }
    }

    // Ticking

    private void wake() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, CHECK_INTERVAL, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // A chunk that is being unloaded would be loaded again
        if (!(level instanceof ServerLevel server) || !server.isLoaded(worldPosition)) {
            return TickRateModulation.IDLE;
        }
        var grid = node.getGrid();
        if (getMainNode().isActive()) {
            returnToNetwork(grid);
        }
        if (pact == null) {
            return returns.isEmpty() ? TickRateModulation.IDLE : TickRateModulation.URGENT;
        }

        ticksUntilCheck -= ticksSinceLastCall;
        if (ticksUntilCheck <= 0) {
            ticksUntilCheck = CHECK_INTERVAL;
            check(server, grid);
        }
        if (server.getGameTime() % CALL_INTERVAL < ticksSinceLastCall && pact != null) {
            makeHeard(server);
        }
        if (isServing(Demon.MARBAS)) {
            workshop.tick(grid, server);
        } else {
            workshop.stop();
        }
        if (pact != null && getMainNode().isActive() && server.getGameTime() >= nextTribute) {
            collectTribute(server);
        }
        return TickRateModulation.URGENT;
    }

    private void check(ServerLevel server, IGrid grid) {
        var demon = Objects.requireNonNull(pact);
        if (ConclaveAltar.of(demon).findProblem(server, worldPosition) != null) {
            endPact(OccultismText.ConclaveEndedAltar.text());
            return;
        }
        var rival = findRival(grid, demon);
        if (rival != null) {
            endPact(rival);
            return;
        }
        var serving = getMainNode().isActive();
        var patternsChanged = isServing(Demon.PAIMON) && patterns != PaimonPattern.getAll(server);
        if (serving && !wasServing) {
            nextTribute = Math.max(nextTribute, server.getGameTime() + GRACE_TICKS);
        }
        if (serving != wasServing || patternsChanged) {
            updateServices();
        } else {
            grantChannels();
        }
        server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, worldPosition.getX() + 0.5, worldPosition.getY() + 1.6,
                worldPosition.getZ() + 0.5, 3, 0.3, 0.3, 0.3, 0.01);
    }

    private void makeHeard(ServerLevel server) {
        switch (Objects.requireNonNull(pact)) {
            case PAIMON -> {
                play(server, SoundEvents.RAVAGER_ROAR, 0.7F, 0.8F);
                play(server, SoundEvents.CAMEL_AMBIENT, 1.0F, 0.7F);
            }
            case BELIAL -> {
                play(server, SoundEvents.FIRECHARGE_USE, 0.8F, 0.7F);
                play(server, SoundEvents.BLAZE_AMBIENT, 0.6F, 0.6F);
            }
            case BUNE -> play(server, SoundEvents.ENDER_DRAGON_GROWL, 0.35F, 1.3F);
            case GLASYA_LABOLAS -> play(server, SoundEvents.WOLF_HOWL, 1.0F, 0.6F);
            case MARBAS -> {
                play(server, SoundEvents.POLAR_BEAR_WARNING, 1.0F, 0.5F);
                play(server, SoundEvents.ANVIL_USE, 0.4F, 0.7F);
            }
            case ZAGAN -> {
                play(server, SoundEvents.RAVAGER_AMBIENT, 0.8F, 0.6F);
                play(server, SoundEvents.ARMOR_EQUIP_GOLD.value(), 1.0F, 0.8F);
            }
        }
    }

    private void play(ServerLevel server, SoundEvent sound, float volume, float pitch) {
        server.playSound(null, worldPosition, sound, SoundSource.HOSTILE, volume, pitch);
    }

    // Data

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        drops.add(sigil);
        for (var entry : returns) {
            entry.getKey().addDrops(entry.getLongValue(), drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        sigil = ItemStack.EMPTY;
        returns.clear();
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.DISMANTLE_ITEM && vault != null) {
            builder.set(OccultismContent.BUNE_VAULT, vault);
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap settings, @Nullable Player player) {
        super.importSettings(mode, settings, player);
        var stored = settings.get(OccultismContent.BUNE_VAULT);
        if (mode == SettingsFrom.DISMANTLE_ITEM && stored != null) {
            vault = stored;
            saveChanges();
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        if (!sigil.isEmpty()) {
            data.put("sigil", sigil.save(registries));
        }
        if (pact != null) {
            data.putString("pact", pact.getId());
            data.putLong("pactSince", pactSince);
            data.putLong("nextTribute", nextTribute);
        }
        if (whim != null) {
            data.putString("whim", EntityType.getKey(whim).toString());
        }
        if (vault != null) {
            data.putUUID("vault", vault);
        }
        var returned = new ListTag();
        for (var entry : returns) {
            returned.add(GenericStack.writeTag(registries, new GenericStack(entry.getKey(), entry.getLongValue())));
        }
        data.put("returns", returned);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        sigil = ItemStack.parseOptional(registries, data.getCompound("sigil"));
        pact = null;
        for (var demon : Demon.values()) {
            if (demon.getId().equals(data.getString("pact"))) {
                pact = demon;
            }
        }
        pactSince = data.getLong("pactSince");
        nextTribute = data.getLong("nextTribute");
        whim = data.contains("whim") ? EntityType.byString(data.getString("whim")).orElse(null) : null;
        vault = data.hasUUID("vault") ? data.getUUID("vault") : null;
        returns.clear();
        for (var tag : data.getList("returns", Tag.TAG_COMPOUND)) {
            var stack = GenericStack.readTag(registries, (CompoundTag) tag);
            if (stack != null) {
                returns.add(stack.what(), stack.amount());
            }
        }
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        ItemStack.OPTIONAL_STREAM_CODEC.encode(data, sigil);
        data.writeVarInt(pact == null ? 0 : pact.ordinal() + 1);
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        super.readFromStream(data);
        sigil = ItemStack.OPTIONAL_STREAM_CODEC.decode(data);
        var demon = data.readVarInt();
        pact = demon == 0 ? null : Demon.values()[demon - 1];
        return true;
    }
}
