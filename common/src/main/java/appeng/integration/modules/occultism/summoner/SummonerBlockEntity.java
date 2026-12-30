package appeng.integration.modules.occultism.summoner;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.crafting.IPatternDetails;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.orientation.BlockOrientation;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.core.AELog;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSouls;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberRituals;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.me.service.CraftingService;

/**
 * Brings mobs into the world: from their soul, or with the rituals of the pentacles that the chambers of its network
 * know.
 */
public class SummonerBlockEntity extends AENetworkedBlockEntity
        implements IUpgradeableObject, IGridTickable, ICraftingProvider {
    public static final int UPGRADE_SLOTS = 2;
    public static final int MAX_COUNT = 64;
    private static final int BASE_LIMIT = 4;
    public static final int MAX_ANCHORS = 16;
    private static final int CELERITY_FACTOR = 4;
    private static final int PATTERN_INTERVAL = 100;
    private static final int KEEP_INTERVAL = 40;
    private static final int RETRY_INTERVAL = 20;
    /** For how long it still offers a soul that is no longer in the network, as a crafting job may have taken it. */
    private static final int MEMORY_TICKS = 6000;
    /** How far mobs of a ritual appear, as some come as a horde. */
    private static final int RITUAL_RADIUS = 8;

    /**
     * @param keep Whether it only makes up for a mob that is gone.
     */
    private record Request(SummonTarget target, int count, @Nullable UUID player, boolean keep) {
        private CompoundTag save() {
            var tag = target.save();
            tag.putInt("count", count);
            if (player != null) {
                tag.putUUID("player", player);
            }
            tag.putBoolean("keep", keep);
            return tag;
        }

        @Nullable
        private static Request load(CompoundTag tag) {
            var target = SummonTarget.load(tag);
            return target == null ? null
                    : new Request(target, Math.max(1, tag.getInt("count")),
                            tag.hasUUID("player") ? tag.getUUID("player") : null, tag.getBoolean("keep"));
        }
    }

    private static final class Running {
        private final SummonTarget target;
        /** What each input of the pattern was paid with. */
        private final List<AEKey> inputs;
        @Nullable
        private final UUID player;
        @Nullable
        private final BlockPos anchor;
        private final int total;
        private int remaining;
        /** A crafting job still has to be told that it got its summon. */
        private boolean reported;

        private Running(SummonTarget target, List<AEKey> inputs, @Nullable UUID player, @Nullable BlockPos anchor,
                int total, int remaining, boolean reported) {
            this.target = target;
            this.inputs = inputs;
            this.player = player;
            this.anchor = anchor;
            this.total = total;
            this.remaining = remaining;
            this.reported = reported;
        }
    }

    private final IUpgradeInventory upgrades;
    private final IActionSource source = IActionSource.ofMachine(this);

    private final Deque<Request> queue = new ArrayDeque<>();
    @Nullable
    private Request last;
    /** The count is how many should be alive. */
    @Nullable
    private Request kept;
    @Nullable
    private Running running;
    private final KeyCounter returns = new KeyCounter();
    private boolean powered;
    @Nullable
    private Component problem;

    private final List<BlockPos> anchors = new ArrayList<>();
    @Nullable
    private BlockPos anchor;

    private List<IPatternDetails> patterns = List.of();
    private final Map<MobSoulKey, Long> offeredSouls = new HashMap<>();
    private int ticksUntilPatterns;
    private int ticksUntilKeep;
    private int ticksUntilRetry;

    public SummonerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .setIdlePowerUsage(4)
                .addService(IGridTickable.class, this)
                .addService(ICraftingProvider.class, this);
        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), UPGRADE_SLOTS, this::saveChanges);
    }

    @Override
    public Set<Direction> getGridConnectableSides(BlockOrientation orientation) {
        return EnumSet.complementOf(EnumSet.of(Direction.UP));
    }

    // Requests

    /** How many requests it queues, and how many mobs it keeps. */
    public int getLimit() {
        return BASE_LIMIT << Ascension.getSeals(this);
    }

    /**
     * @return Whether it was added to the queue. Otherwise, {@link #getProblem()} tells why.
     */
    public boolean request(SummonTarget target, int count, @Nullable UUID player) {
        problem = checkTarget(target);
        if (problem == null && queue.size() >= getLimit()) {
            problem = OccultismText.SummonerProblemQueue.text();
        }
        if (problem != null) {
            return false;
        }
        last = new Request(target, Mth.clamp(count, 1, MAX_COUNT), player, false);
        queue.addLast(last);
        ticksUntilRetry = 0;
        saveChanges();
        wake();
        return true;
    }

    /**
     * Summons another whenever there are fewer than this of its own nearby.
     */
    public boolean keep(SummonTarget target, int count, @Nullable UUID player) {
        problem = checkTarget(target);
        if (problem != null) {
            return false;
        }
        queue.removeIf(Request::keep);
        kept = new Request(target, Mth.clamp(count, 1, getLimit()), player, true);
        ticksUntilKeep = 0;
        saveChanges();
        wake();
        return true;
    }

    /**
     * Forgets all requests, and gives back what the current summon took.
     */
    public void stop() {
        queue.clear();
        kept = null;
        problem = null;
        cancelRunning();
        saveChanges();
        wake();
    }

    private void cancelRunning() {
        if (running != null) {
            running.inputs.forEach(input -> returns.add(input, 1));
            // The crafting job would wait for it forever
            report();
            running = null;
        }
    }

    void setPowered(boolean powered) {
        if (powered != this.powered) {
            this.powered = powered;
            saveChanges();
            if (powered && last != null) {
                request(last.target(), last.count(), last.player());
            }
        }
    }

    /**
     * @return What is wrong with it, or null.
     */
    @Nullable
    private Component checkTarget(SummonTarget target) {
        var pattern = level == null ? null : SummonPattern.of(target, level);
        if (pattern == null) {
            return OccultismText.SummonerProblemUnknown.text();
        }
        var grid = getMainNode().getGrid();
        if (pattern.getRitual() != null
                && (grid == null || !getPentacles(grid).contains(pattern.getRitual().getPentacleId()))) {
            return OccultismText.SummonerProblemPentacle.text();
        }
        if (pattern.getRitual() != null && !canCall(pattern)) {
            return OccultismText.SummonerProblemSeal
                    .text(Ascension.getName(ChamberLine.getSpirit(pattern.getRitual().getPentacleId())));
        }
        return null;
    }

    /** Its own spirit has to be as great as the one of the ritual. */
    private boolean canCall(SummonPattern pattern) {
        return pattern.getRitual() == null
                || Ascension.isAtLeast(this, ChamberLine.getSpirit(pattern.getRitual().getPentacleId()));
    }

    @Nullable
    private Component checkPlace(SummonPattern pattern, @Nullable BlockPos anchor) {
        if (anchor != null && !SummonAnchorBlock.isAt(level, anchor)) {
            return OccultismText.SummonerProblemAnchor.text();
        }
        var type = pattern.getRitual() == null ? pattern.getTarget().getMob()
                : pattern.getRitual().getEntityToSummon();
        return type == null || SummonedMobs.hasRoom(level, type, getPlace(anchor)) ? null
                : OccultismText.SummonerProblemSpace.text();
    }

    private BlockPos getPlace(@Nullable BlockPos anchor) {
        return (anchor == null ? worldPosition : anchor).above();
    }

    private static Set<ResourceLocation> getPentacles(IGrid grid) {
        var pentacles = new HashSet<ResourceLocation>();
        for (var chamber : grid.getMachines(RitualChamberBlockEntity.class)) {
            pentacles.addAll(chamber.getPentacles());
        }
        return pentacles;
    }

    public double getEnergyCost(SummonTarget target) {
        var config = AEConfig.instance();
        var mob = target.getMob();
        if (mob != null) {
            return config.getSummonerEnergyPerSoul()
                    + config.getSummonerEnergyPerHealth() * MobSouls.getMaxHealth(mob);
        }
        var ritual = level == null ? null : target.getRitual(level);
        return config.getSummonerEnergyPerRitual()
                * (ritual == null ? 1 : ChamberLine.getSpirit(ritual.getPentacleId()).getFactor());
    }

    private boolean useEnergy(IGrid grid, SummonTarget target, Actionable mode) {
        var cost = getEnergyCost(target);
        var enough = grid.getEnergyService().extractAEPower(cost, mode, PowerMultiplier.CONFIG) >= cost - 0.01;
        if (!enough) {
            problem = OccultismText.SummonerProblemEnergy.text(Math.round(cost));
        }
        return enough;
    }

    // Patterns

    /**
     * Everything that can be summoned now or with what the network may craft.
     */
    List<SummonPattern> getSummons() {
        var grid = getMainNode().getGrid();
        if (grid == null || level == null) {
            return List.of();
        }
        var found = new ArrayList<SummonPattern>();
        for (var entry : grid.getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof MobSoulKey soul && entry.getLongValue() > 0) {
                addSummon(found, SummonTarget.ofSoul(soul.getEntityType()));
            }
        }
        found.sort((a, b) -> a.getTarget().id().compareTo(b.getTarget().id()));
        var rituals = ChamberRituals.get(level);
        getPentacles(grid).stream().sorted().forEach(pentacle -> rituals.getSummons(pentacle)
                .forEach(summon -> addSummon(found, SummonTarget.ofRitual(summon.id()))));
        return found;
    }

    private void addSummon(List<SummonPattern> found, SummonTarget target) {
        var pattern = SummonPattern.of(target, level);
        if (pattern != null && canCall(pattern)) {
            found.add(pattern);
        }
    }

    private void updatePatterns(ServerLevel level) {
        var now = level.getGameTime();
        var found = new ArrayList<IPatternDetails>();
        for (var pattern : getSummons()) {
            if (pattern.getTarget().getMob() != null) {
                offeredSouls.put(MobSoulKey.of(pattern.getTarget().getMob()), now);
            } else if (!pattern.needsPlayer()) {
                found.add(pattern);
            }
        }
        offeredSouls.values().removeIf(seen -> now - seen > MEMORY_TICKS);
        offeredSouls.keySet().stream()
                .map(soul -> SummonPattern.of(SummonTarget.ofSoul(soul.getEntityType()), level))
                .filter(pattern -> pattern != null).forEach(found::add);
        if (!new HashSet<>(found).equals(new HashSet<>(patterns))) {
            patterns = List.copyOf(found);
            ICraftingProvider.requestUpdate(getMainNode());
        }
    }

    @Override
    public List<IPatternDetails> getAvailablePatterns() {
        return patterns;
    }

    /**
     * What was asked for on its screen goes first.
     */
    @Override
    public boolean isBusy() {
        return running != null || !queue.isEmpty() || !returns.isEmpty();
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
        if (!(details instanceof SummonPattern pattern) || level == null || !getMainNode().isActive() || isBusy()) {
            return false;
        }
        var target = pattern.getTarget();
        problem = checkTarget(target);
        if (problem == null) {
            problem = checkPlace(pattern, getAnchor());
        }
        var grid = getMainNode().getGrid();
        if (problem != null || !useEnergy(grid, target, Actionable.SIMULATE)) {
            return false;
        }
        var inputs = new ArrayList<AEKey>();
        for (var counter : inputHolder) {
            for (var entry : counter) {
                inputs.add(entry.getKey());
            }
        }
        useEnergy(grid, target, Actionable.MODULATE);
        start(pattern, inputs, null, false);
        return true;
    }

    // Summoning

    private void start(SummonPattern pattern, List<AEKey> inputs, @Nullable UUID player, boolean reported) {
        var ticks = getTicks(pattern);
        running = new Running(pattern.getTarget(), inputs, player, getAnchor(), ticks, ticks, reported);
        saveChanges();
        wake();
    }

    public int getTicks(SummonPattern pattern) {
        if (upgrades.isInstalled(OccultismContent.EPIPHANY_CARD)) {
            return 1;
        }
        var config = AEConfig.instance();
        var ticks = pattern.getRitual() == null ? config.getSummonerSoulTicks()
                : pattern.getRitual().getDuration() * 20 * config.getSummonerDurationFactor();
        if (Ascension.isAtLeast(this, ChamberTier.MARID)) {
            ticks /= 2;
        }
        if (upgrades.isInstalled(OccultismContent.CELERITY_CARD)) {
            ticks /= CELERITY_FACTOR;
        }
        return Math.max(1, Mth.ceil(ticks));
    }

    private void startNext() {
        var next = queue.peekFirst();
        var grid = getMainNode().getGrid();
        if (next == null || grid == null) {
            return;
        }
        problem = checkTarget(next.target());
        if (problem == null) {
            var pattern = SummonPattern.of(next.target(), level);
            if (pattern.needsPlayer() && getPlayer(next.player()) == null) {
                problem = OccultismText.SummonerProblemPlayer.text();
            } else {
                problem = checkPlace(pattern, getAnchor());
            }
            if (problem == null) {
                if (!useEnergy(grid, next.target(), Actionable.SIMULATE)) {
                    // It may only take a while
                    ticksUntilRetry = RETRY_INTERVAL;
                    return;
                }
                var inputs = takeInputs(grid, pattern);
                if (inputs != null) {
                    useEnergy(grid, next.target(), Actionable.MODULATE);
                    start(pattern, inputs, next.player(), true);
                }
            }
        }
        queue.removeFirst();
        if (problem == null && next.count() > 1 && !next.keep()) {
            queue.addFirst(new Request(next.target(), next.count() - 1, next.player(), false));
        }
        saveChanges();
    }

    @Nullable
    private List<AEKey> takeInputs(IGrid grid, SummonPattern pattern) {
        var storage = grid.getStorageService().getInventory();
        var found = pattern.findInputs(storage.getAvailableStacks(), level);
        var taken = new ArrayList<AEKey>();
        for (var i = 0; i < found.size(); i++) {
            var key = found.get(i);
            if (key == null || storage.extract(key, 1, Actionable.MODULATE, source) < 1) {
                var wanted = pattern.getInputs()[i].getPossibleInputs()[0].what();
                problem = OccultismText.SummonerProblemInputs.text(wanted.getDisplayName());
                taken.forEach(input -> returns.add(input, 1));
                return null;
            }
            taken.add(key);
        }
        return taken;
    }

    @Nullable
    private ServerPlayer getPlayer(@Nullable UUID id) {
        return id == null || !(level instanceof ServerLevel server) ? null
                : server.getServer().getPlayerList().getPlayer(id);
    }

    private void tickRunning(ServerLevel level, int ticks) {
        report();
        running.remaining -= ticks;
        if (running.remaining > 0) {
            if (level.getGameTime() % 10 == 0) {
                var place = getPlace(running.anchor);
                level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, place.getX() + 0.5, place.getY() + 0.1,
                        place.getZ() + 0.5, 4, 0.35, 0.05, 0.35, 0.01);
            }
            saveChanges();
            return;
        }

        var pattern = SummonPattern.of(running.target, level);
        problem = pattern == null ? OccultismText.SummonerProblemUnknown.text() : checkPlace(pattern, running.anchor);
        if (problem == null) {
            var place = getPlace(running.anchor);
            try {
                if (pattern.getRitual() != null) {
                    summonByRitual(level, pattern, place);
                } else {
                    var mob = SummonedMobs.spawnFromSoul(level, running.target.getMob(), place);
                    if (mob == null) {
                        problem = OccultismText.SummonerProblemFailed.text();
                    } else {
                        SummonedMobs.markOwner(mob, worldPosition);
                        level.sendParticles(ParticleTypes.SOUL, mob.getX(), mob.getY(0.5), mob.getZ(), 12, 0.3, 0.4,
                                0.3, 0.02);
                    }
                }
            } catch (RuntimeException e) {
                AELog.error(e, "Failed to summon " + running.target.id());
                problem = OccultismText.SummonerProblemFailed.text();
            }
            level.playSound(null, place, SoundEvents.EVOKER_CAST_SPELL, SoundSource.BLOCKS, 0.8F, 1.1F);
        }
        if (problem != null) {
            running.inputs.forEach(input -> returns.add(input, 1));
        }
        running = null;
        saveChanges();
    }

    /**
     * Lets the ritual itself finish, as if a golden bowl was below the place.
     */
    private void summonByRitual(ServerLevel level, SummonPattern pattern, BlockPos place) {
        RitualRecipe ritual = pattern.getRitual();
        var around = new AABB(place).inflate(RITUAL_RADIUS);
        var before = new HashSet<Entity>(level.getEntities((Entity) null, around, SummonerBlockEntity::isResult));
        var book = running.inputs.getFirst() instanceof AEItemKey item ? item.toStack() : ItemStack.EMPTY;
        ritual.getRitual().finish(level, place, null, getPlayer(running.player), book);
        for (var entity : level.getEntities((Entity) null, around, SummonerBlockEntity::isResult)) {
            if (before.contains(entity)) {
                continue;
            }
            if (entity instanceof ItemEntity item) {
                // The Book of Calling of the spirit, if there is no player to give it to
                var key = AEItemKey.of(item.getItem());
                if (key != null) {
                    returns.add(key, item.getItem().getCount());
                }
                item.discard();
            } else {
                SummonedMobs.markOwner(entity, worldPosition);
            }
        }
        for (var i = 0; i < pattern.getInputs().length && i < running.inputs.size(); i++) {
            var left = pattern.getInputs()[i].getRemainingKey(running.inputs.get(i));
            if (left != null) {
                returns.add(left, 1);
            }
        }
    }

    private static boolean isResult(Entity entity) {
        return entity instanceof ItemEntity || entity instanceof LivingEntity && !(entity instanceof Player);
    }

    /**
     * Tells the crafting job that it got its summon. Nothing else may take it.
     */
    private void report() {
        var grid = getMainNode().getGrid();
        if (!running.reported && grid != null && grid.getCraftingService() instanceof CraftingService crafting) {
            crafting.insertIntoCpus(new SummonKey(running.target), 1, Actionable.MODULATE);
            running.reported = true;
        }
    }

    // Keeping mobs

    public int countKept() {
        return level == null ? 0
                : level.getEntitiesOfClass(LivingEntity.class,
                        new AABB(getPlace(getAnchor())).inflate(AEConfig.instance().getSummonerKeepRadius()),
                        mob -> mob.isAlive() && SummonedMobs.isOwnedBy(mob, worldPosition)).size();
    }

    private void tickKeep(int ticks) {
        ticksUntilKeep -= ticks;
        if (kept != null && ticksUntilKeep <= 0) {
            ticksUntilKeep = KEEP_INTERVAL;
            if (running == null && queue.isEmpty() && countKept() < kept.count()) {
                queue.addLast(kept);
            }
        }
    }

    // Anchors

    public boolean canUseAnchors() {
        return Ascension.isAtLeast(this, ChamberTier.AFRIT);
    }

    public List<BlockPos> getAnchors() {
        return List.copyOf(anchors);
    }

    @Nullable
    public BlockPos getAnchor() {
        return canUseAnchors() ? anchor : null;
    }

    /**
     * Uses the anchor from now on, or forgets it if it is already used.
     *
     * @return Whether it is used now, or null if there is no room for another.
     */
    @Nullable
    public Boolean toggleAnchor(BlockPos pos) {
        if (pos.equals(anchor)) {
            anchors.remove(pos);
            anchor = null;
            saveChanges();
            return false;
        }
        if (!anchors.contains(pos)) {
            anchors.removeIf(other -> level.isLoaded(other) && !SummonAnchorBlock.isAt(level, other));
            if (anchors.size() >= MAX_ANCHORS) {
                return null;
            }
            anchors.add(pos.immutable());
        }
        anchor = pos.immutable();
        saveChanges();
        return true;
    }

    /**
     * Goes through the anchors, and then back to the place above.
     */
    public void useNextAnchor() {
        anchors.removeIf(other -> level.isLoaded(other) && !SummonAnchorBlock.isAt(level, other));
        var next = anchors.indexOf(anchor) + 1;
        anchor = next < anchors.size() ? anchors.get(next) : null;
        problem = null;
        saveChanges();
    }

    // Ticking

    private void returnToNetwork() {
        var grid = getMainNode().getGrid();
        if (grid == null || returns.isEmpty()) {
            return;
        }
        var network = grid.getStorageService().getInventory();
        for (var key : List.copyOf(returns.keySet())) {
            returns.remove(key, network.insert(key, returns.get(key), Actionable.MODULATE, source));
        }
        returns.removeZeros();
        saveChanges();
    }

    private void wake() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // A chunk that is being unloaded would be loaded again
        if (!(level instanceof ServerLevel server) || !server.isLoaded(worldPosition)) {
            return TickRateModulation.IDLE;
        }
        ticksUntilPatterns -= ticksSinceLastCall;
        if (ticksUntilPatterns <= 0) {
            ticksUntilPatterns = PATTERN_INTERVAL;
            updatePatterns(server);
        }
        if (!getMainNode().isActive()) {
            return TickRateModulation.SLOWER;
        }
        if (running != null) {
            tickRunning(server, ticksSinceLastCall);
        }
        returnToNetwork();
        tickKeep(ticksSinceLastCall);
        ticksUntilRetry -= ticksSinceLastCall;
        if (running == null && ticksUntilRetry <= 0) {
            startNext();
        }
        return running != null || !queue.isEmpty() ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }

    // For the screen

    @Nullable
    public Component getProblem() {
        return problem;
    }

    @Nullable
    public SummonTarget getCurrent() {
        return running == null ? null : running.target;
    }

    public int getProgressPercent() {
        return running == null ? 0 : 100 * (running.total - running.remaining) / running.total;
    }

    /** How many are still to come after the current one. */
    public int getQueued() {
        return queue.stream().filter(request -> !request.keep()).mapToInt(Request::count).sum();
    }

    @Nullable
    public SummonTarget getKeptTarget() {
        return kept == null ? null : kept.target();
    }

    public int getKeptCount() {
        return kept == null ? 0 : kept.count();
    }

    // Data

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(ISegmentedInventory.UPGRADES) ? upgrades : super.getSubInventory(id);
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var upgrade : upgrades) {
            drops.add(upgrade);
        }
        if (running != null) {
            running.inputs.forEach(input -> input.addDrops(1, drops, level, pos));
        }
        for (var entry : returns) {
            entry.getKey().addDrops(entry.getLongValue(), drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
        running = null;
        returns.clear();
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        var requests = new ListTag();
        queue.forEach(request -> requests.add(request.save()));
        data.put("queue", requests);
        if (last != null) {
            data.put("last", last.save());
        }
        if (kept != null) {
            data.put("kept", kept.save());
        }
        if (running != null) {
            var tag = running.target.save();
            var inputs = new ListTag();
            running.inputs.forEach(input -> inputs.add(input.toTagGeneric(registries)));
            tag.put("inputs", inputs);
            if (running.player != null) {
                tag.putUUID("player", running.player);
            }
            if (running.anchor != null) {
                tag.putLong("anchor", running.anchor.asLong());
            }
            tag.putInt("total", running.total);
            tag.putInt("remaining", running.remaining);
            tag.putBoolean("reported", running.reported);
            data.put("running", tag);
        }
        var returned = new ListTag();
        for (var entry : returns) {
            returned.add(GenericStack.writeTag(registries, new GenericStack(entry.getKey(), entry.getLongValue())));
        }
        data.put("returns", returned);
        data.putBoolean("powered", powered);
        data.putLongArray("anchors", anchors.stream().mapToLong(BlockPos::asLong).toArray());
        if (anchor != null) {
            data.putLong("anchor", anchor.asLong());
        }
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        queue.clear();
        for (var tag : data.getList("queue", Tag.TAG_COMPOUND)) {
            var request = Request.load((CompoundTag) tag);
            if (request != null) {
                queue.addLast(request);
            }
        }
        last = data.contains("last") ? Request.load(data.getCompound("last")) : null;
        kept = data.contains("kept") ? Request.load(data.getCompound("kept")) : null;
        returns.clear();
        for (var tag : data.getList("returns", Tag.TAG_COMPOUND)) {
            var stack = GenericStack.readTag(registries, (CompoundTag) tag);
            if (stack != null) {
                returns.add(stack.what(), stack.amount());
            }
        }
        running = null;
        if (data.contains("running")) {
            loadRunning(data.getCompound("running"), registries);
        }
        powered = data.getBoolean("powered");
        anchors.clear();
        for (var pos : data.getLongArray("anchors")) {
            anchors.add(BlockPos.of(pos));
        }
        anchor = data.contains("anchor") ? BlockPos.of(data.getLong("anchor")) : null;
    }

    private void loadRunning(CompoundTag tag, HolderLookup.Provider registries) {
        var inputs = new ArrayList<AEKey>();
        var saved = tag.getList("inputs", Tag.TAG_COMPOUND);
        for (var input : saved) {
            var key = AEKey.fromTagGeneric(registries, (CompoundTag) input);
            if (key != null) {
                inputs.add(key);
            }
        }
        var target = SummonTarget.load(tag);
        if (target == null || inputs.size() != saved.size()) {
            // Something was removed from the game: what is left goes back
            inputs.forEach(input -> returns.add(input, 1));
            return;
        }
        running = new Running(target, inputs, tag.hasUUID("player") ? tag.getUUID("player") : null,
                tag.contains("anchor") ? BlockPos.of(tag.getLong("anchor")) : null, Math.max(1, tag.getInt("total")),
                tag.getInt("remaining"), tag.getBoolean("reported"));
    }
}
