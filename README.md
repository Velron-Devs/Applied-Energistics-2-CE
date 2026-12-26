# Applied Energistics 2 Community Edition

**An unofficial fork of [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2). It is not made, endorsed or supported by its team: report problems [here](https://github.com/Velron-Devs/Applied-Energistics-2-CE/issues), not to them.**

It keeps AE2's mod id (`ae2`) and its API (`appeng.api`), so it replaces AE2 instead of being installed next to it. Items that only this edition has are lost if a world goes back to AE2: make a backup first.

## Compared to AE2

| | Applied Energistics 2 (official) | Applied Energistics 2 Community Edition |
|---|---|---|
| Cell sizes | 5 (1k to 256k) | 25 (1k to 256Q), with components, presses and crafting storages |
| Cells without a type limit | No | Yes, in all 25 sizes |
| What cells can store | Items and fluids | Items, fluids, energy and XP; on NeoForge also source, mana and blood |
| Full cell alert | No | Yes |
| Channel modes | Default, x2, x3, x4, infinite | Default, x2 to x20, infinite |
| Wireless terminals | Basic and crafting | Also pattern, pattern access, filter, drive and universal |
| Filter terminal and drive terminal | No | Yes |
| Range cards | Normal | Also infinite and dimensional |
| Import and export cards | With an add-on | Included |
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
| Loaders | NeoForge | NeoForge and Fabric |
| Recipe viewer | EMI and REI (JEI with an add-on) | EMI, REI and JEI |

Source cells need Ars Nouveau, mana cells Botania Revived and blood cells Neo Vitae.

## Layout

One branch per Minecraft version (`NeoFabric/1.21.1`), on the [MultiLoader NeoFabric template](https://github.com/ArrivedBog593/MultiLoader-NeoFabric-Template).

| Folder | What goes there |
|---|---|
| `common/` | Code that only needs Minecraft, and the mod's resources. It has no loader on its classpath, so using one fails to compile. New code goes here when it can. |
| `shared/` | AE2's code and tests, and what the data generators write, that are the same on both loaders, but depend on classes that are not. Each loader compiles it, instead of `common/`. It shrinks as code moves to `common/`. |
| `neoforge/`, `fabric/` | What each loader needs its own version of. The same class is usually in both, under the same name: a change to one probably has to be made in the other too. NeoForge also has the data generators. |
| `guidebook/` | The pages of the in-game guide, shown by GuideME: the [official one](https://github.com/AppliedEnergistics/GuideME) on NeoForge, and [its Community Edition](https://github.com/Velron-Devs/GuideME-Community-Edition) on Fabric. |
| `build-logic/` | The Gradle plugins the modules share. |

### Fabric

The Fabric code starts from [AE2: Fabricated](https://github.com/Fatin-Ishraq/ae2-fabricated), by Fatin-Ishraq, at commit [`1d5d638`](https://github.com/Fatin-Ishraq/ae2-fabricated/commit/1d5d638). Its changes to AE2's files are marked with `// FABRIC:`, and its [porting log](https://github.com/Fatin-Ishraq/ae2-fabricated/blob/main/NOTES.md) explains what replaces each NeoForge API.

What it does not have yet, compared to NeoForge:

- A config screen: the settings are in `config/ae2-client.toml` and `config/ae2-common.toml`.
- Curios and The One Probe, which have no Fabric version. Wireless terminals have to be in the inventory.
- Source, mana and blood cells, and the remote upgrades for Sophisticated Storage and Backpacks: they are written for the NeoForge versions of those mods.

Experience cells exchange experience with the tanks of other mods as a fluid tagged `c:experience`, at 20 mB per point, but only through import and export buses.

Fluids are counted in Fabric's units, 81000 per bucket instead of 1000, so a world cannot move from one loader to the other.

## Building

Gradle runs on Java 25 and compiles for Java 21; it downloads both if they are missing.

Fabric needs GuideME Community Edition, which is not in a Maven repository yet: clone [its repository](https://github.com/Velron-Devs/GuideME-Community-Edition) and run `./gradlew :fabric:publishToMavenLocal` in it once.

- `./gradlew build`: the jars, in `neoforge/build/libs` and `fabric/build/libs`, with the unit tests and the code style check.
- `./gradlew spotlessApply`: fixes the code style.
- `./gradlew :neoforge:runClient`, `:fabric:runClient` (or `runServer`): the game with the mod.
- `./gradlew :neoforge:runGameTestServer`, `:fabric:runGametest`: the game tests.
- `./gradlew :neoforge:runGuide`, `:fabric:runGuide`: the game, straight into the guide. `runGuideexport` instead saves it as a website in `build/guide` of each loader.
- `./gradlew :fabric:runPlaytest`: opens the game, builds a small network and saves screenshots of it.
- `./gradlew :neoforge:runData`: regenerates `shared/src/generated`, for both loaders: Fabric's build translates what only NeoForge understands.

## Translations

The files in `shared/src/generated/resources/assets/ae2/lang/` are generated: change the classes in `appeng.datagen.providers.localization` instead, and run `./gradlew :neoforge:runData`.

- **Other languages:** one class each, in `languages/`. Leave out what is not translated, and the game shows it in English. `SpanishLanguageProvider` has every Spanish variant: Spain's texts, and what each of the others says differently.
- **English:** the texts are next to what they name (`AEBlocks`, `AEItems`, `GuiText`...); `LocalizationProvider` collects them.
- **Order:** `AE2LanguageOrder` sets the sections and groups of every file. A key without a place there is written at the end, with a warning.

The guide's pages are in `guidebook/`, with a folder per language (`_es_es/`).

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

Git follows the files that were moved, to `common/`, `shared/` or `neoforge/`, and that option puts the new ones next to them. Two things to check by hand:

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

AE2 is available on [Maven Central](https://central.sonatype.com/artifact/org.appliedenergistics/appliedenergistics2).

You can use the following snippet as example on how to add a repository to your gradle build file.

    repositories {
        mavenCentral()
    }


We are also available on Github Packages, which you can also use in your builds. Use of Github Packages
[requires special setup](https://docs.github.com/en/packages/using-github-packages-with-your-projects-ecosystem/configuring-gradle-for-use-with-github-packages#authenticating-to-github-packages) to authenticate with your personal access token.

When compiling against the AE2 API you can use gradle dependencies, just add

    dependencies {
        compileOnly "org.appliedenergistics:appliedenergistics2:VERSION:api"
    }

or add the `compileOnly` line to your existing dependencies block to your build.gradle.

Replace `VERSION` with the desired one. With 1.15+ we switched to using [semver](https://semver.org/). 
It is highly recommended following its specification and further considering an upper bound for the dependency version.
A change of the `MAJOR` version will be an API break and can lead to various crashes. Better to inform a player about the addon not supporting the new version until it could be tested or updated.

An example string would be `org.appliedenergistics:appliedenergistics2:12.9.5:api` for the API only or `org.appliedenergistics:appliedenergistics2:12.9.5` for the whole mod.

## Credits

The Fabric version starts from [AE2: Fabricated](https://github.com/Fatin-Ishraq/ae2-fabricated) (LGPL-3.0), by Fatin-Ishraq.

What this edition adds uses work from other mods: see [THIRD_PARTY_LICENSES.md](THIRD_PARTY_LICENSES.md).

Thanks to all of our [contributors](https://github.com/AppliedEnergistics/Applied-Energistics-2/graphs/contributors)!
