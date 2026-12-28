package appeng.datagen.providers.models;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.machines.MachinesModule;

public class MachinesModels extends AE2BlockStateProvider {
    public MachinesModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        machine(MachinesModule.fishingMachine());
        machine(MachinesModule.brewingMachine());
        machine(MachinesModule.containerProtection());
        enchantingTable();

        var inscriber = models().getExistingFile(AppEng.makeId("inscriber"));
        for (var block : new BlockDefinition<?>[] { MachinesModule.inscriber8(), MachinesModule.inscriber64() }) {
            multiVariantGenerator(block,
                    Variant.variant().with(VariantProperties.MODEL, inscriber.getLocation()))
                    .with(createFacingSpinDispatch());
            simpleBlockItem(block.block(), inscriber);
        }
    }

    /** A full cube with the generic AE2 machine sides and its own front. */
    private void machine(BlockDefinition<?> block) {
        var name = block.id().getPath();
        var front = AppEng.makeId("block/machines/" + name);
        var model = models().cube("block/" + name,
                AppEng.makeId("block/generics/bottom"),
                AppEng.makeId("block/generics/top"),
                front,
                AppEng.makeId("block/generics/back"),
                AppEng.makeId("block/generics/side"),
                AppEng.makeId("block/generics/side"))
                .texture("particle", front);
        horizontalBlock(block.block(), model);
        simpleBlockItem(block.block(), model);
    }

    private void enchantingTable() {
        var block = MachinesModule.enchantingTable();
        var model = models().getBuilder("block/" + block.id().getPath())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("block/block")))
                .texture("atlas", AppEng.makeId("block/machines/ae_enchanting_table"))
                .texture("particle", AppEng.makeId("block/generics/side"));
        model.element().from(0, 0, 0).to(16, 12, 16)
                .face(Direction.DOWN).uvs(4, 8, 8, 12).texture("#atlas").cullface(Direction.DOWN).end()
                .face(Direction.UP).uvs(4, 0, 8, 4).texture("#atlas").end()
                .face(Direction.NORTH).uvs(4, 5, 8, 8).texture("#atlas").cullface(Direction.NORTH).end()
                .face(Direction.SOUTH).uvs(12, 5, 16, 8).texture("#atlas").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0, 5, 4, 8).texture("#atlas").cullface(Direction.WEST).end()
                .face(Direction.EAST).uvs(8, 5, 12, 8).texture("#atlas").cullface(Direction.EAST).end()
                .end();
        horizontalBlock(block.block(), model);
        simpleBlockItem(block.block(), model);
    }

    @Override
    public String getName() {
        return "Extra machine block states";
    }
}
