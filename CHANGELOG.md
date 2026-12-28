# Changelog

## 21.1.0 (Minecraft 1.21.1, NeoForge)

First release of Applied Energistics CE.

- Added Botania support: a Fluix Mana Pool, a mana P2P tunnel, portable mana cells, mana bursts and sparks on ME Interfaces, mana items in terminals and Corporea requests from the network, available while Botania is installed.
- Added storage warnings: opening a terminal warns you when the network is running out of bytes or types, and you can choose which resource types are checked.
- Added custom Matter Condenser recipes through data packs or KubeJS, with a list in the condenser to pick the output.
- Added pattern copying from cable pattern providers with the memory card.
- Added dyeing and renaming for wireless terminals.
- Added Occultism automation: ritual chambers, souls on the ME network, spirit machines and the Conclave.
- Added the Feeding Card: wireless terminals feed you from the network when you are hungry.
- Added automatic blank pattern restocking and a button to turn a pattern back into a blank one.
- Added pattern uploading: send an encoded pattern straight to a pattern provider from the pattern encoding terminal, and press F over a JEI, REI or EMI item to search for it in the terminal.
- Added processing patterns from the Create Schematicannon: feed it a blank or encoded pattern instead of a book to get the materials of the schematic.
- Added Mekanism support: chemicals on the ME network with their own storage cells, buses, terminals, P2P tunnel and a pattern provider that picks the insertion face of each input.
- Added Create recipes for processors, cards, storage components, cells, cables, terminals and more, available while Create is installed.
- Added ME connectors for Tom's Storage, Sophisticated Storage, Sophisticated Backpacks and Functional Storage: one cable-connected block mounts all their inventories as network storage, without ticking.
- Added Oritech support: an ME dock, pattern provider and interface addons, and ME machine cores connect Oritech machines to the network for autocrafting and stocking.
- Added Draconic Evolution support: the ME Draconic Pattern Provider, as a block or cable panel, autocrafts fusion crafting recipes.
- Added optional extra machines, disabled by default: AE enchanting table, fishing machine, brewing machine, container protection and x8/x64 inscribers. Enable them with enableExtraMachines in config/ae2-machines-startup.toml.
- Added compacting drawer awareness to autocrafting: the nuggets, ingots and blocks of a Storage Drawers or Functional Storage compacting drawer count as one shared stock, so jobs are planned with what is really there.
- Added Astral Sorcery support: lumen storage cells and buses on the ME network, ME versions of its lumen, liquid starlight and crafting devices, an ME resonating wand, a celestial gateway with spatial cells, a starlight P2P tunnel and aberrant crystal processors.
- Added the ME Wireless Transceiver: join parts of your network without cables with one sender and any number of receivers on a private, named frequency.
- Added JEI pattern encoding for Extended Crafting compressor recipes: the pattern gets the full amount of material and leaves the catalyst out.
- Added tiers of Molecular Assemblers, Pattern Providers and Matter Condensers.
- Added molecular assemblers for the crafting tables and compressors of Re:Avaritia and Extended Crafting, available while those mods are installed.
- Added Super, Hyper and Ultra Dense Cables (100, 180 and 400 channels) and Super, Hyper and Ultra Smart Cables (16, 32 and 64 channels).
- Added infinite material storage cells, crafted with storage components sized by material.
- Added the ME Spawner, the Spawner Controller and the Experience Liquefier.
- Added crystal multiplier, processing and crafting machines, available while Mekanism is installed.
- Added crop assembly and biomaterial synthesis chambers, available while Mystical Agriculture is installed.
- Added the Soul Card, which speeds up machines with souls from the network, available while Industrial Foregoing Souls is installed.
- Added storage tiers from 1M up to 256Q, with their processors, presses, components and crafting storages.
- Added typeless storage cells next to the original typed ones.
- Added energy, experience, fluid, mana, source and blood cells.
- Added infinite and dimensional range cards for the Wireless Access Point.
- Added the wireless universal terminal and wireless features from AE2WTLib.
- Added import and export cards.
- Added the drive terminal and a full-storage alert.
- Added a favorites row, recent searches, search autocomplete, improved sorting and craft tags.
- Added channel modes from x5 to x20.
- Added sky stone variants of blocks and cable parts.
- Added certus quartz ore and new meteorite config options.
- Added dark mode with its own button.
- Added updated translations and new GuideME pages.
