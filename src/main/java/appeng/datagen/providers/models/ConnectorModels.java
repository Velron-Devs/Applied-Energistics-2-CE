package appeng.datagen.providers.models;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.core.AppEng;
import appeng.core.definitions.connector.ConnectorModule;

public class ConnectorModels extends AE2BlockStateProvider {
    public ConnectorModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ConnectorModule.blocks().forEach((type, block) -> {
            var model = models().cubeAll("block/" + type.id(), AppEng.makeId("block/connector/" + type.id()));
            simpleBlockAndItem(block, model);
        });
    }

    @Override
    public String getName() {
        return "Inventory connector block states";
    }
}
