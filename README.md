# Applied Energistics 2 Community Edition

**An unofficial fork of [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2). It is not made, endorsed or supported by its team: report problems [here](https://github.com/Velron-Devs/Applied-Energistics-2-CE/issues), not to them.**

It keeps AE2's mod id (`ae2`) and its API (`appeng.api`), so it replaces AE2 instead of being installed next to it. Items that only this edition has are lost if a world goes back to AE2: make a backup first.

## Compared to AE2

| | Applied Energistics 2 (official) | Applied Energistics 2 Community Edition |
|---|---|---|
| Cell sizes | 5 (1k to 256k) | 25 (1k to 256Q), with components, presses and crafting storages |
| Cells without a type limit | No | Yes, in all 25 sizes |
| What cells can store | Items and fluids | Items, fluids, energy, XP and the souls of mobs; on NeoForge also source, mana, blood and souls |
| Full cell alert | No | Yes |
| Channel modes | Default, x2, x3, x4, infinite | Default, x2 to x20, infinite |
| Wireless terminals | Basic and crafting | Also pattern, pattern access, filter, drive and universal |
| Filter terminal and drive terminal | No | Yes |
| Range cards | Normal | Also infinite and dimensional |
| Import and export cards | With an add-on | Included |
| Eating from the network when hungry | No | Yes |
| Dyeing and renaming wireless terminals | No | Yes |
| Matter condenser recipes from data packs | No | Yes |
| Mob drops and liquid experience in the network, without spawning mobs | No | Yes |
| Favorites row in terminals | No | Yes |
| Search history and autocomplete | No | Yes |
| Tag selection when encoding patterns | Limited | In every recipe mode |
| Dark mode | No | Yes |
| Short amounts, factorial and scientific notation | Basic operations only | Yes |
| Stock percentage in crafting confirmation | No | Yes |
| Force a craft with missing ingredients | No | Yes |
| Export the crafting tree as an image | No | Yes |
| ME Replenisher (keeps stock) | No | Yes |
| Certus quartz ores | No | 4 variants |
| Flawless budding quartz recipe | No | Yes |
| Meteorite options (no press cube, certus, budding or crater) | No | Yes, 4 separate options |
| EU energy unit and colored controllers | No | Yes |
| Sky stone variants | No | Yes |
| Sophisticated Storage and Backpacks Remote upgrades | No | On NeoForge |
| Whole walls of Tom's, Sophisticated and Functional Storage through one block | With an add-on | Yes |
| Compacting drawers counted once in autocrafting | With an add-on | Yes |
| Molecular assemblers for the tables of Re:Avaritia and Extended Crafting | With an add-on | On NeoForge |
| Crops and mob materials from Mystical Agriculture without a farm | With an add-on | On NeoForge |
| Recipes for the machines of Create, and patterns from its schematicannon | With add-ons | On NeoForge |
| Machines of Oritech as part of the network | With an add-on | Yes |
| Chemicals of Mekanism in the network, and machines that multiply crystals | With add-ons | On NeoForge |
| Fusion crafting of Draconic Evolution as autocrafting | With an add-on | On NeoForge |
| Lumen of Astral Sorcery in the network, and ME versions of its machines | With an add-on | On NeoForge |
| MEGA interface, pattern provider, molecular assembler and co-processing unit | With an add-on | Yes, and an upgrade that turns placed machines into them |
| Advanced Inscriber and Crystal Growth Chamber | With an add-on | Yes, also in x8 and x16 or MEGA size |
| Wireless transceiver (network without cables) | No | Yes |
| Infinity cells for common materials | With an add-on | Yes |
| Warning when the storage is almost full | With an add-on | Yes |
| Uploading patterns from the terminal to a provider | With an add-on | Yes |
| Machines to enchant, fish and brew (off by default) | No | Yes |
| Bulk cells, ME Cell Dock and Portable Cell Workbench | With an add-on | Yes |
| Network used by Botania, Ars Nouveau and Industrial Foregoing Souls | With add-ons | On NeoForge |
| Loaders | NeoForge | NeoForge and Fabric |
| Recipe viewer | EMI and REI (JEI with an add-on) | EMI, REI and JEI |

Source cells need Ars Nouveau, mana cells Botania Revived, blood cells Neo Vitae, soul cells Industrial Foregoing Souls, and cells for the souls of mobs Occultism.

## Layout

One branch per Minecraft version (`Multi/1.21.1`), on the [MultiLoader NeoFabric template](https://github.com/ArrivedBog593/MultiLoader-NeoFabric-Template).

| Folder | What goes there |
|---|---|
| `common/` | AE2's code and tests, the mod's resources, and what the data generators write (`src/generated`). It only sees plain Minecraft, so using a loader here fails to compile. New code goes here when it can. |
| `neoforge/`, `fabric/` | What each loader needs its own version of. The same class is usually in both, under the same name: a change to one probably has to be made in the other too. NeoForge also has the data generators. |
| `common/src/stubs/` | The classes that each loader has its own version of, with only the members `common/` uses and no code in them, so that it compiles. They are not in the mod's jars. When `common/` needs another member of one of them, add it here too. |
| `guidebook/` | The pages of the in-game guide, shown by [GuideME Community Edition](https://github.com/Velron-Devs/GuideME-Community-Edition), which is inside both jars. |
| `build-logic/` | The Gradle plugins the modules share. |

### Fabric

The Fabric code starts from [AE2: Fabricated](https://github.com/Fatin-Ishraq/ae2-fabricated), by Fatin-Ishraq, at commit [`1d5d638`](https://github.com/Fatin-Ishraq/ae2-fabricated/commit/1d5d638). Its changes to AE2's files are marked with `// FABRIC:`, and its [porting log](https://github.com/Fatin-Ishraq/ae2-fabricated/blob/main/NOTES.md) explains what replaces each NeoForge API.

What NeoForge gives and Fabric does not is made again in `fabric/`:

- The config screen, in `appeng.client.config`. It opens from [Mod Menu](https://modrinth.com/mod/modmenu); without it, the settings are in `config/ae2-client.toml` and `config/ae2-common.toml`.
- Wearing wireless terminals and portable cells, which is Curios on NeoForge: with [Curios Fabric](https://www.curseforge.com/minecraft/mc-mods/curios-refabric), [Trinkets](https://modrinth.com/mod/trinkets) or [Accessories](https://modrinth.com/mod/accessories).
- Telling other mods that something was crafted, a tool broke or Tiny TNT exploded: `appeng.api.events.AEEvents`.
- What NeoForge asks a block and vanilla does not, as mixins: pistons break budding quartz, and redstone dust only connects to the parts that use it.
- Sharing a key: AE2 uses Shift and Ctrl along with sneaking and sprinting.

What it does not have yet, compared to NeoForge:

- Source, mana, blood and soul cells and what comes with them, and the remote upgrades for Sophisticated Storage and Backpacks. Ars Nouveau and Neo Vitae have no Fabric version, and the unofficial Fabric ports of the Sophisticated mods are far behind the NeoForge ones (Core 1.2.9 against 1.5).

What stays different because of the loader:

- Protection mods are not asked before a part or facade is placed: Fabric API has no event for it.
- A glass bottle also attunes a fluid P2P tunnel, as Fabric counts it as a fluid container.

Experience cells exchange experience with the tanks of other mods as a fluid tagged `c:experience`, at 20 mB per point, but only through import and export buses.

Fluids are counted in Fabric's units, 81000 per bucket instead of 1000, so a world cannot move from one loader to the other.

## Building

Gradle runs on Java 25 and compiles for Java 21; it downloads both if they are missing.

- `./gradlew build`: the jars, in `neoforge/build/libs` and `fabric/build/libs`, with the unit tests and the code style check.
- `./gradlew spotlessApply`: fixes the code style.
- `./gradlew :neoforge:runClient`, `:fabric:runClient` (or `runServer`): the game with the mod.
- `./gradlew :neoforge:runGameTestServer`, `:fabric:runGametest`: the game tests.
- `./gradlew :neoforge:runGuide`, `:fabric:runGuide`: the game, straight into the guide. `runGuideexport` instead saves it as a website in `build/guide` of each loader.
- `./gradlew :fabric:runPlaytest`: opens the game, builds a small network and saves screenshots of it.
- `./gradlew :neoforge:runData`: regenerates `common/src/generated`, for both loaders: Fabric's build translates what only NeoForge understands.

## Translations

The files in `common/src/generated/resources/assets/ae2/lang/` are generated: change the classes in `appeng.datagen.providers.localization` instead, and run `./gradlew :neoforge:runData`.

- **Other languages:** one class each, in `languages/`. Leave out what is not translated, and the game shows it in English. `SpanishLanguageProvider` has every Spanish variant: Spain's texts, and what each of the others says differently.
- **English:** the texts are next to what they name (`AEBlocks`, `AEItems`, `GuiText`...); `LocalizationProvider` collects them.
- **Order:** `AE2LanguageOrder` sets the sections and groups of every file. A key without a place there is written at the end, with a warning.

The guide's pages are in `guidebook/`, with a folder per language: `_es_es/`, `_es_mx/`, `_ja_jp/` and `_pt_br/`.

When AE2 updates one of its own translations, merging it reports a conflict, since those JSON files no longer exist here: copy the new texts into the class.

### Adding a language

Polish, for example:

1. Create `languages/PolishLanguageProvider.java`, with the [code of the language](https://minecraft.wiki/w/Language) in lowercase:

   ```java
   package appeng.datagen.providers.localization.languages;

   import net.minecraft.data.PackOutput;

   import appeng.core.AppEng;
   import appeng.datagen.providers.localization.AE2LanguageOrder;
   import appeng.datagen.providers.localization.OrderedLanguageProvider;

   public class PolishLanguageProvider extends OrderedLanguageProvider {
       public PolishLanguageProvider(PackOutput output) {
           super(output, AppEng.MOD_ID, "pl_pl", AE2LanguageOrder.ORDER);
       }

       @Override
       protected void addTranslations() {
           add("gui.ae2.CreativeTab", "Applied Energistics 2");
           add("item.ae2.silicon", "Krzem");
       }
   }
   ```

   The keys are those of the generated `en_us.json`. They can go in any order, since `AE2LanguageOrder` sorts them. Keep the codes inside the texts, such as `%s` or `%1$d`, and do not copy the English text of what is not translated: it would not change when the original does.

2. Register it in `AE2DataGenerators`, under `// Languages other than English`:

   ```java
   pack.addProvider(PolishLanguageProvider::new);
   ```

3. Run `./gradlew spotlessApply :neoforge:runData`, which writes `pl_pl.json`.
4. Commit the class, `AE2DataGenerators` and the generated file.

For a variant of Spanish, add its code to `SpanishLanguageProvider` with a method like `changeForMexico()`, which only lists what differs from Spain: `replace("key", "text");`, and register it in `AE2DataGenerators` like the others.

To translate the guide, copy its pages to `guidebook/_pl_pl/` with the same names and folders. A page that is not there is shown in English.

## Bringing changes from AE2

This repository starts from AE2's `1.21.1` branch at commit [`67d2a9b08`](https://github.com/AppliedEnergistics/Applied-Energistics-2/commit/67d2a9b08), but does not share its Git history, so AE2's changes are cherry-picked instead of merged. Every commit keeps its author, and `-x` notes which one it was.

```
git remote add upstream https://github.com/AppliedEnergistics/Applied-Energistics-2.git
git fetch upstream 1.21.1
git log --oneline 67d2a9b08..upstream/1.21.1
git -c merge.directoryRenames=true cherry-pick -x 67d2a9b08..upstream/1.21.1
```

After that, replace `67d2a9b08` in this section with the last commit brought. To bring only one change, give its commit instead of the range.

Git follows the files that were moved, to `common/` or `neoforge/`, and that option puts the new ones next to them. Two things to check by hand:

- A change to a file in `neoforge/` that `fabric/` has too: make it there as well.
- A new file that uses NeoForge: move it to `neoforge/`, and write its Fabric version.

`./gradlew build` compiles both, so it finds what is in the wrong place. AE2's own build files (`build.gradle`, `buildSrc/`, its workflows) are not used here: keep this repository's when they conflict.

## License

* Applied Energistics 2 API
  - (c) 2013 - 2020 AlgorithmX2 et al
  - [![License](https://img.shields.io/badge/License-MIT-red.svg?style=flat-square)](http://opensource.org/licenses/MIT)
* Applied Energistics 2
  - (c) 2013 - 2020 AlgorithmX2 et al
  - [![License](https://img.shields.io/badge/License-LGPLv3-blue.svg?style=flat-square)](https://raw.githubusercontent.com/AppliedEnergistics/Applied-Energistics-2/rv2/LICENSE)
* Textures and Models
  - (c) 2020, [Ridanisaurus Rid](https://github.com/Ridanisaurus/), (c) 2013 - 2020 AlgorithmX2 et al
  - [![License](https://img.shields.io/badge/License-CC%20BY--NC--SA%203.0-yellow.svg?style=flat-square)](https://creativecommons.org/licenses/by-nc-sa/3.0/)
* Text and Translations
  - [![License](https://img.shields.io/badge/License-No%20Restriction-green.svg?style=flat-square)](https://creativecommons.org/publicdomain/zero/1.0/)
* Additional Sound Licenses
  - Guidebook Click Sound
    - [EminYILDIRIM](https://freesound.org/people/EminYILDIRIM/sounds/536108/) 
    - [![License](https://img.shields.io/badge/License-CC%20BY%204.0-yellow.svg?style=flat-square)](https://creativecommons.org/licenses/by/4.0/)

## Applied Energistics 2 API

The API for Applied Energistics 2. It is open source to discuss changes, improve documentation, and provide better add-on support in general.

### Maven

Versions after 20.0.0 are in [this project's own repository](https://velron-devs.github.io/Applied-Energistics-2-CE/), for both loaders:

```groovy
repositories {
    maven {
        name = 'AE2 Community Edition'
        url = 'https://velron-devs.github.io/Applied-Energistics-2-CE/'
        content { includeGroup 'io.github.velron-devs' }
    }
    maven {
        name = 'GuideME Community Edition' // Shows the guide: the whole mod needs it
        url = 'https://velron-devs.github.io/GuideME-Community-Edition/'
        content { includeGroup 'io.github.velron-devs' }
    }
}

dependencies {
    // NeoForge, only the API to compile against, and the whole mod to run the game:
    compileOnly 'io.github.velron-devs:ae2-neoforge:VERSION:api'
    runtimeOnly 'io.github.velron-devs:ae2-neoforge:VERSION'
    // Fabric, the same, with Loom:
    modCompileOnly 'io.github.velron-devs:ae2-fabric:VERSION:api'
    modLocalRuntime 'io.github.velron-devs:ae2-fabric:VERSION'
}
```

`VERSION` is `<mod_version>+mc<minecraft_version>`: the page of the repository shows the newest one. 20.1.0 and 20.1.1 have no `:api` for Fabric: there, use `modImplementation` with the whole mod.

20.0.0, for NeoForge only, is on [JitPack](https://jitpack.io/#Velron-Devs/Applied-Energistics-2-CE) (`https://jitpack.io`): `com.github.Velron-Devs:Applied-Energistics-2-CE:20.0.0-neoforge-1.21.1:api` is the API, and without `:api` it is the whole mod.

The mod id stays `ae2`, so addons made for AE2 declare the same dependency in `neoforge.mods.toml` or `fabric.mod.json`.

## Credits

The Fabric version starts from [AE2: Fabricated](https://github.com/Fatin-Ishraq/ae2-fabricated) (LGPL-3.0), by Fatin-Ishraq.

What this edition adds uses work from other mods: see [THIRD_PARTY_LICENSES.md](THIRD_PARTY_LICENSES.md).

Thanks to all of our [contributors](https://github.com/AppliedEnergistics/Applied-Energistics-2/graphs/contributors)!
