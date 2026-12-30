package appeng.datagen.providers.models;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.block.crafting.PatternProviderBlock;
import appeng.block.crafting.PushDirection;
import appeng.block.tiers.TieredAssemblerBlock;
import appeng.core.AppEng;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;

/**
 * Block states and models of the tiered blocks and parts.
 */
public class TierModels extends AE2BlockStateProvider {
    public TierModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ExtraTiers.ASSEMBLERS.forEach(this::assembler);
        for (var tier : CraftingTier.values()) {
            provider(tier);
            interfaceModels(tier);
        }

        var condenser = external("block/condenser");
        for (var definition : ExtraTiers.CONDENSERS.values()) {
            simpleBlockAndItem(definition, condenser);
        }

        itemModels().getBuilder(ExtraTiers.PATTERN_PACKAGE.id().getPath()).parent(external("item/blank_pattern"));
    }

    private void assembler(CraftingTier tier, appeng.core.definitions.BlockDefinition<TieredAssemblerBlock> block) {
        var name = block.id().getPath();
        var texture = AppEng.makeId("block/tiers/assembler/" + name);
        var base = models().getBuilder("block/" + name)
                .parent(external("block/molecular_assembler"))
                .texture("particle", texture)
                .texture("base", texture);
        var lights = models().getBuilder("block/" + name + "_lights")
                .renderType("translucent")
                .texture("all", AppEng.makeId("block/tiers/assembler/" + name + "_lights"))
                .texture("particle", texture);
        var element = lights.element().from(1.99F, 1.99F, 1.99F).to(14.01F, 14.01F, 14.01F);
        for (var direction : Direction.values()) {
            element.face(direction).texture("#all").uvs(2.6F, 2.6F, 13.4F, 13.4F).emissivity(15, 15).end();
        }
        element.end();

        getMultipartBuilder(block.block())
                .part().modelFile(base).addModel().end()
                .part().modelFile(lights).addModel().condition(TieredAssemblerBlock.POWERED, true).end();
        simpleBlockItem(block.block(), base);
    }

    private void provider(CraftingTier tier) {
        var block = ExtraTiers.PROVIDERS.get(tier);
        var name = block.id().getPath();
        var texture = "block/tiers/provider/" + name;
        var normal = models().cubeAll("block/" + name, AppEng.makeId(texture));
        var side = AppEng.makeId(texture + "_alternate_arrow");
        var oriented = models()
                .cube("block/" + name + "_oriented", AppEng.makeId(texture + "_alternate"),
                        AppEng.makeId(texture + "_alternate_front"), side, side, side, side)
                .texture("particle", AppEng.makeId(texture));
        getVariantBuilder(block.block()).forAllStates(state -> {
            var push = state.getValue(PatternProviderBlock.PUSH_DIRECTION);
            if (push == PushDirection.ALL) {
                return ConfiguredModel.builder().modelFile(normal).build();
            }
            var direction = push.getDirection();
            return ConfiguredModel.builder()
                    .modelFile(oriented)
                    .rotationX(direction == Direction.UP ? 0 : direction == Direction.DOWN ? 180 : 90)
                    .rotationY(direction.getAxis().isHorizontal() ? ((int) direction.toYRot() + 180) % 360 : 0)
                    .build();
        });
        simpleBlockItem(block.block(), normal);

        var front = AppEng.makeId("block/tiers/provider/" + tier.id() + "_part_pattern_provider");
        var back = front.withSuffix("_back");
        models().getBuilder("part/" + tier.id() + "_pattern_provider_base")
                .parent(external("part/pattern_provider_base"))
                .texture("front", front)
                .texture("back", back)
                .texture("particle", back);
        itemModels().getBuilder(ExtraTiers.PROVIDER_PARTS.get(tier).id().getPath())
                .parent(external("item/cable_pattern_provider"))
                .texture("front", front)
                .texture("back", back);
    }

    private void interfaceModels(CraftingTier tier) {
        var block = ExtraTiers.INTERFACES.get(tier);
        var textures = "block/tiers/interface/" + tier.id();
        simpleBlockAndItem(block, models().cubeAll("block/" + block.id().getPath(),
                AppEng.makeId(textures + "_interface")));

        var front = AppEng.makeId(textures + "_part_interface");
        var back = front.withSuffix("_back");
        models().getBuilder("part/" + tier.id() + "_interface_base")
                .parent(external("part/interface_base"))
                .texture("front", front)
                .texture("back", back)
                .texture("particle", back);
        itemModels().getBuilder(ExtraTiers.INTERFACE_PARTS.get(tier).id().getPath())
                .parent(external("item/cable_interface"))
                .texture("front", front)
                .texture("back", back);
    }

    private static ModelFile external(String path) {
        return new ModelFile.UncheckedModelFile(ResourceLocation.fromNamespaceAndPath(AppEng.MOD_ID, path));
    }
}
