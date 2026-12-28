/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.menu.me.crafting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.google.common.collect.ImmutableList;
import com.google.common.math.LongMath;

import net.minecraft.network.RegistryFriendlyByteBuf;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.crafting.compacting.PoolCollector;
import appeng.crafting.compacting.PoolSnapshot;

/**
 * A crafting plan intended to be sent to the client.
 */
public class CraftingPlanSummary {

    /**
     * @see ICraftingPlan#bytes()
     */
    private final long usedBytes;

    /**
     * @see ICraftingPlan#simulation()
     */
    private final boolean simulation;

    private final List<CraftingPlanSummaryEntry> entries;

    /**
     * Index of the final output in {@link #entries}, or -1.
     */
    private final int rootIndex;

    private final List<TreeEdge> treeEdges;

    /**
     * An ingredient relation of the plan. Both indices refer to {@link #getEntries()}.
     */
    public record TreeEdge(int parent, int child, long amount) {
    }

    public CraftingPlanSummary(long usedBytes, boolean simulation, List<CraftingPlanSummaryEntry> entries) {
        this(usedBytes, simulation, entries, -1, List.of());
    }

    public CraftingPlanSummary(long usedBytes, boolean simulation, List<CraftingPlanSummaryEntry> entries,
            int rootIndex, List<TreeEdge> treeEdges) {
        this.rootIndex = rootIndex;
        this.treeEdges = treeEdges;
        this.usedBytes = usedBytes;
        this.simulation = simulation;
        this.entries = entries;
    }

    public long getUsedBytes() {
        return usedBytes;
    }

    public boolean isSimulation() {
        return simulation;
    }

    public List<CraftingPlanSummaryEntry> getEntries() {
        return entries;
    }

    public int getRootIndex() {
        return rootIndex;
    }

    public List<TreeEdge> getTreeEdges() {
        return treeEdges;
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarLong(usedBytes);
        buffer.writeBoolean(simulation);
        buffer.writeVarInt(entries.size());
        for (CraftingPlanSummaryEntry entry : entries) {
            entry.write(buffer);
        }
        buffer.writeVarInt(rootIndex + 1);
        buffer.writeVarInt(treeEdges.size());
        for (var edge : treeEdges) {
            buffer.writeVarInt(edge.parent());
            buffer.writeVarInt(edge.child());
            buffer.writeVarLong(edge.amount());
        }
    }

    public static CraftingPlanSummary read(RegistryFriendlyByteBuf buffer) {

        long bytesUsed = buffer.readVarLong();
        boolean simulation = buffer.readBoolean();
        int entryCount = buffer.readVarInt();
        ImmutableList.Builder<CraftingPlanSummaryEntry> entries = ImmutableList.builder();
        for (int i = 0; i < entryCount; i++) {
            entries.add(CraftingPlanSummaryEntry.read(buffer));
        }

        int rootIndex = buffer.readVarInt() - 1;
        int edgeCount = buffer.readVarInt();
        ImmutableList.Builder<TreeEdge> edges = ImmutableList.builder();
        for (int i = 0; i < edgeCount; i++) {
            edges.add(new TreeEdge(buffer.readVarInt(), buffer.readVarInt(), buffer.readVarLong()));
        }

        return new CraftingPlanSummary(bytesUsed, simulation, entries.build(), rootIndex, edges.build());
    }

    private static class KeyStats {
        public long stored;
        public long crafting;
    }

    /**
     * Creates a plan summary from the given planning result.
     *
     * @param grid         The grid used to determine the amount of items already stored.
     * @param actionSource The action source used to determine the amount of items already stored.
     */
    public static CraftingPlanSummary fromJob(IGrid grid, IActionSource actionSource, ICraftingPlan job) {
        var plan = new HashMap<AEKey, KeyStats>() {
            private KeyStats mapping(AEKey key) {
                Objects.requireNonNull(key, "Key may not be null");

                return computeIfAbsent(key, k -> new KeyStats());
            }
        };

        for (var used : job.usedItems()) {
            plan.mapping(used.getKey()).stored += used.getLongValue();
        }
        for (var missing : job.missingItems()) {
            plan.mapping(missing.getKey()).stored += missing.getLongValue();
        }
        for (var emitted : job.emittedItems()) {
            var entry = plan.mapping(emitted.getKey());
            entry.stored += emitted.getLongValue();
            entry.crafting += emitted.getLongValue();
        }
        for (var entry : job.patternTimes().entrySet()) {
            for (var out : entry.getKey().getOutputs()) {
                plan.mapping(out.what()).crafting += out.amount() * entry.getValue();
            }
        }

        var entries = new ArrayList<CraftingPlanSummaryEntry>();

        var storage = grid.getStorageService().getInventory();
        var crafting = grid.getCraftingService();
        var pools = job.simulation() ? PoolCollector.collect(storage) : PoolSnapshot.EMPTY;

        for (var out : plan.entrySet()) {
            long missingAmount;
            long storedAmount;
            if (job.simulation() && !crafting.canEmitFor(out.getKey())) {
                storedAmount = storage.extract(out.getKey(), out.getValue().stored, Actionable.SIMULATE, actionSource);
                // Checking item by item would count a compacting drawer's stock once per tier
                if (pools.contains(out.getKey())) {
                    long missing = job.missingItems().get(out.getKey());
                    storedAmount = Math.min(storedAmount, Math.max(0, out.getValue().stored - missing));
                }
                missingAmount = out.getValue().stored - storedAmount;
            } else {
                storedAmount = out.getValue().stored;
                missingAmount = 0;
            }
            long craftAmount = out.getValue().crafting;

            // Emitted items are not taken from storage, so there's no share of the stored amount to show
            long networkAmount = job.emittedItems().get(out.getKey()) > 0 ? 0
                    : grid.getStorageService().getCachedInventory().get(out.getKey());

            entries.add(new CraftingPlanSummaryEntry(
                    out.getKey(),
                    missingAmount,
                    storedAmount,
                    craftAmount,
                    networkAmount));

        }

        Collections.sort(entries);

        var indices = new HashMap<AEKey, Integer>();
        for (int i = 0; i < entries.size(); i++) {
            indices.put(entries.get(i).getWhat(), i);
        }
        var finalOutput = job.finalOutput().what();

        return new CraftingPlanSummary(job.bytes(), job.simulation(), List.copyOf(entries),
                indices.getOrDefault(finalOutput, -1), buildTreeEdges(job, indices, finalOutput));

    }

    private static List<TreeEdge> buildTreeEdges(ICraftingPlan job, Map<AEKey, Integer> indices, AEKey finalOutput) {
        var edges = new LinkedHashMap<Long, TreeEdge>();

        for (var task : job.patternTimes().entrySet()) {
            var pattern = task.getKey();

            var parentKey = pattern.getPrimaryOutput().what();
            for (var out : pattern.getOutputs()) {
                if (out.what().equals(finalOutput)) {
                    parentKey = finalOutput;
                }
            }
            var parent = indices.get(parentKey);
            if (parent == null) {
                continue;
            }

            for (var input : pattern.getInputs()) {
                for (var possible : input.getPossibleInputs()) {
                    var child = indices.get(possible.what());
                    if (child != null) {
                        long amount = LongMath.saturatedMultiply(
                                LongMath.saturatedMultiply(possible.amount(), input.getMultiplier()),
                                task.getValue());
                        long id = ((long) parent << 32) | child;
                        edges.merge(id, new TreeEdge(parent, child, amount),
                                (a, b) -> new TreeEdge(a.parent(), a.child(),
                                        LongMath.saturatedAdd(a.amount(), b.amount())));
                        break;
                    }
                }
            }
        }

        return List.copyOf(edges.values());
    }

}
