package appeng.datagen.providers.loot;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.core.definitions.machines.MachinesModule;

/** Loot tables with a condition, so they are skipped while the machines are disabled. */
public class MachinesLootTables implements DataProvider {
    private static final List<String> BLOCKS = MachinesModule.BLOCKS.stream()
            .map(block -> block.id().getPath())
            .toList();

    private final PackOutput.PathProvider lootTables;

    public MachinesLootTables(PackOutput output) {
        this.lootTables = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return CompletableFuture.allOf(BLOCKS.stream()
                .map(name -> DataProvider.saveStable(output, lootTable(name),
                        lootTables.json(AppEng.makeId("blocks/" + name))))
                .toArray(CompletableFuture[]::new));
    }

    private static JsonObject lootTable(String name) {
        var entry = new JsonObject();
        entry.addProperty("type", "minecraft:item");
        entry.addProperty("name", AppEng.makeId(name).toString());
        var entries = new JsonArray();
        entries.add(entry);

        var explosion = new JsonObject();
        explosion.addProperty("condition", "minecraft:survives_explosion");
        var poolConditions = new JsonArray();
        poolConditions.add(explosion);

        var pool = new JsonObject();
        pool.addProperty("rolls", 1);
        pool.add("entries", entries);
        pool.add("conditions", poolConditions);
        var pools = new JsonArray();
        pools.add(pool);

        var condition = new JsonObject();
        condition.addProperty("type", "neoforge:item_exists");
        condition.addProperty("item", AppEng.makeId(name).toString());
        var conditions = new JsonArray();
        conditions.add(condition);

        var table = new JsonObject();
        table.add("neoforge:conditions", conditions);
        table.addProperty("type", "minecraft:block");
        table.add("pools", pools);
        table.addProperty("random_sequence", AppEng.makeId("blocks/" + name).toString());
        return table;
    }

    @Override
    public String getName() {
        return "Extra machine loot tables";
    }
}
