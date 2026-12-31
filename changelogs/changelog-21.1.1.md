## 21.1.1

The first version of Applied Energistics 2 Community Edition, for NeoForge and Fabric. It has everything in Applied Energistics 2
19.2.20, with the fixes made after it for Minecraft 1.21.1, and the following.

A world cannot be moved from one loader to the other: fluids are counted in different units.

### Both loaders

- Storage sizes from 1M to 256Q, with their processors, presses, components and crafting storages. Every cell, component, crafting
  storage and terminal has its own texture.
- Cells without a type limit in every size, next to the normal ones. `/ae2 typelesscell recover` gives operators a lost one back,
  with its content.
- Energy and experience cells. Both resources are in the item lists of JEI, EMI and REI, and can be dragged into filters.
  Right-clicking a filter with an empty container of a resource works too. Cells for a single resource do not show types.
- Bulk cells hold any amount of one item. With a Compression Card they convert between nuggets, ingots and blocks, and with a
  Decompression Module on the network autocrafting does too.
- ME Cell Dock, a drive for one cell on the side of a cable, and Portable Cell Workbench.
- Superdense Energy Cell and Greater Energy Card.
- Advanced Inscriber, Crystal Growth Chamber and Universal Inscriber Press.
- The Dense Upgrade turns placed machines into Dense ones, keeping their contents.
- Wireless universal terminal, and the wireless features of AE2WTLib. Infinite and dimensional range cards for the Wireless Access
  Point, import and export cards, and a drive terminal.
- Terminals have a row of favorites, recent searches, search autocomplete, better sorting and craft tags.
- Channel modes from x5 to x20.
- Sky stone variants of blocks and cable parts.
- Certus quartz ore, and more config options for meteorites.
- Dark mode, with its own button.
- New guide pages, and the tools always have the same order in the creative tabs.
- Storage cells and their parts are together in the creative tab, sorted by what they store, by kind and by size.
- Item, fluid, energy and experience cells have a housing for each unit: k, M, B, T and Q. Each is crafted from the one before
  it, and costs more: from Sky Stone for M to Nether Stars for Q. The recipe for a whole cell around a component is only left for
  1k to 256k. Existing cells keep working.
- Experience cells and their housings are made with Bottles o' Enchanting instead of emeralds.
- To upgrade a cell to the next unit, such as from 256k to 1M, add the new housing. The old one is given back.
- Super, Hyper and Ultra versions of the dense cable (100, 180 and 400 channels) and of the smart cable (16, 32 and 64), in all
  colors. ME P2P tunnels and quantum bridges still carry 32.
- Dense, Hyperdense, Quantum and Interstellar Molecular Assemblers, which run 10, 40, 70 and 200 jobs at once.
- Dense, Hyperdense, Quantum and Interstellar Pattern Providers, as blocks and on cables, for 1000, 2000, 3000 and 4000 patterns.
  They can be searched, and are an interface at the same time. When broken, many patterns come out in packages.
- Dense, Hyperdense, Quantum and Interstellar Interfaces, as blocks and on cables, with 36, 72, 108 and 144 slots in pages of 18.
- Dense, Hyperdense, Quantum and Interstellar Crafting Co-Processing Units, which count as 10, 40, 70 and 200 co-processors.
- Dense, Hyperdense, Quantum and Interstellar Crystal Growth Chambers, with 6, 12, 18 and 24 rows in pages of 6.
- Matter Condensers from Mk1 to Mk8, where each item counts as 2 up to 256.
- Data packs, and KubeJS on NeoForge, can add outputs to the Matter Condenser. A new button lists all of them.
- ME Spawner: puts the drops of a mob into the network without spawning it, from a spawn egg or a Monster Disk with up to 256 mobs.
  It uses `spawnerEnergyCost` per mob (100000 AE) every 10 seconds. The Spawner Controller filters the drops of all spawners, and the
  Experience Liquefier turns Experience Crystals into liquid experience.
- NeoForge: with Apotheosis, a weapon with a rarity in the ME Spawner also gives a gem and a material of its level per cycle.
- Inscribers x8 and x64, and Advanced Inscribers x8 and x64: they do up to 8 or 64 operations at once, for the time and energy of one.
- All inscribers can lock their presses, so that automation does not take them out. The presses start unlocked in the normal ones and
  locked in the advanced ones.
- Extra machines, off by default: AE Enchanting Table, AE Fishing Machine, AE Brewing Machine and AE Container Protection.
  Turn them on with `enableExtraMachines` in `config/ae2-machines-startup.toml`, on the server and on its players.
- Infinity cells for 39 materials, such as water, lava, cobblestone, sand and dyes: they supply it without limit, and destroy what is
  put in of it. Their power use is `infinityCellPowerDrain` in the config. They look like the cell of InfinityCell, with the
  colors of their material.
- Terminals warn when they are opened and at most 10% of the storage of the network is free. Each player
  chooses which resources to be warned about, or none. The percentage is `storageWarningThreshold` in the config.
- ME Wireless Transceiver: joins parts of a network without cables, also between dimensions. One sender and any number of receivers
  with the same frequency name act like a dense cable. Names are private to each player, and the memory card copies them.
- Pattern encoding terminals can upload the pattern to a provider of the network. After encoding a recipe from JEI, REI or EMI the
  list is already searched for its category, and with a single match the pattern is uploaded without asking.
- Pattern encoding terminals refill blank patterns by the stack, and have a button to turn a pattern back into a blank one. All of
  this can be turned off in the new Pattern Settings tab of the terminal settings.
- Feeding Card for wireless terminals: when you are hungry, you eat from the network. It never uses food with effects.
- Wireless terminals can be dyed like leather armor, which also colors their screens, and renamed from the wireless settings.
- Press F over an item of JEI, REI or EMI to search for it in the open terminal.
- The memory card copies the patterns and settings of pattern providers and interfaces on cables, also between a block and a cable.
- The guide is complete in Japanese and Brazilian Portuguese. Part of it was machine translated and then reviewed.
- The settings screen of terminals is wider, so that longer texts fit.
- Updated the translations with those of Applied Energistics 2, mostly Hungarian, Traditional Chinese and Korean, and fixed texts that
  did not show their numbers.
- Fixed portable cells and the memory card not being dyeable: only their color could be washed off.
- With Occultism, the network stores the souls of mobs, each kind apart, in cells from 1k to 64k. The Soul Altar harvests those of the
  mobs that die around it, with a filter by mob or by tags, and cards for more range and more souls. The Soul Designator sets that
  filter by clicking mobs. Their energy use and range are the `soulAltar` options in the config. On Fabric it
  works with the unofficial port of Occultism.
- With Occultism, the Ritual Chamber does its rituals through autocrafting, with the co-processors of the crafting CPUs and with mob souls
  as sacrifices. It is raised with the materials of each pentacle, gives the loot of possessed mobs, turns items in spirit fire and repairs
  miner lamps. Two cards make it faster or instant. Its options are the `ritualChamber` ones in the config.
- With Occultism, the Summoner brings mobs into the world: from their soul, without loot, or with the rituals that a Ritual Chamber has learnt.
  It can be ordered from terminals, repeat its last request with redstone, or keep a number of mobs alive, above it or above a Summoning
  Anchor. The Soul Emitter gives a signal by the souls in the network, and the Ritual Terminal shows all chambers and summoners. Their
  options are the `summoner` ones in the config, and `ritualChamberSoulGems` lets the chamber fill Soul Gems.
- With Occultism, rituals add one of eight infusions to gear of any mod. Tools send what they mine to the network or smelt it, blades send souls,
  bows shoot the arrows of the network, and armor collects items, softens falls, shows the Otherworld or saves its owner with souls. The Ritual
  Chamber learns two more anima circles and crafts Solomonic Brass. The options are the `infusionAegis` ones in the config.
- With Occultism, four machines have a tame spirit do its job for the network, much faster: the Spirit Mill, Furnace, Crystallizer and Trader. Right-click
  the spirit with one to catch it. They pass on what they make to each other. The Lamp Warden swaps the lamps of Dimensional Mineshafts before
  they break and has them repaired. Their options are the `spiritMachine` and `lampWarden` ones in the config.
- With Occultism, Ascension Seals raise the Soul Altar, the Summoner and the Lamp Warden from a Foliot to a Djinni, an Afrit and a Marid.
  Each step gives them more range, larger limits, greater rituals or new abilities.
- With Occultism, the Conclave calls one of six demons, which serves the network for a sacrifice and a tribute of souls: Paimon crafts any recipe of
  the crafting table without patterns, Belial gives infinite channels, Zagan doubles ores, Bune has a vault without limits, Glasya-Labolas
  improves the Soul Altars, and Marbas makes the machines next to Pattern Providers faster. The options are the `conclave` ones in the config.
- With Occultism, Ethereal ME Cables, normal and dense, that can only be seen and touched with the Third Eye.
- With Occultism, the Spirit Geode grows Spirit Quartz while spirit fire burns near it.
- With Occultism, JEI, EMI and REI show the levels of the Ritual Chamber, with what each one needs and unlocks. The plus button of a summoning
  ritual asks an open Summoner for it, in JEI and EMI. Jade, WTHIT and The One Probe show what the machines are doing.
- With Occultism, a chapter in its Dictionary of Spirits and 15 advancements lead through all of this.
- Fixed wireless restock wasting arrows of the network when the bow uses arrows that are not in the inventory, such as those of a quiver.
- The guide uses GuideME Community Edition 22.0.1, which is inside the jar: GuideME does not have to be installed.
- ME connectors for Tom's Storage, Sophisticated Storage, Sophisticated Backpacks and Functional Storage: one block mounts all the
  inventories of that mod around it, up to 16 blocks away and with a single channel. Each needs its mod, and its options are the
  `connector` ones in the config.
- The remote upgrades for Sophisticated Storage and Sophisticated Backpacks work on Fabric too, with the unofficial ports of those mods, and
  are translated to Mexican Spanish, Japanese and Brazilian Portuguese.
- Classic textures: a resource pack, off by default, with the look AE2 had in Minecraft 1.20.1. Turn it on in the resource pack screen
  or with the `classicTextures` client option.
- Autocrafting counts what is in a compacting drawer, of Storage Drawers or Functional Storage, only once. Before, it could plan with the
  same iron as nuggets, ingots and blocks, and then get stuck.
- Fabric: storage buses on drawers and other blocks that announce each change no longer lose their contents for a moment.
- Fabric: with the unofficial port of Functional Storage, compacting drawers no longer lose their items when a network, or anything else,
  checks whether all of them can be taken out.
- With Oritech, an ME Dock joins its machines to the network, with addons that are a pattern provider or an interface, all with one
  channel. Two machine cores do the same inside larger machines. They return the results by themselves, and their options are the
  `oritech` ones in the config.
- With Extended Crafting, and Re:Avaritia on NeoForge, molecular assemblers for their tables, crafters and compressors: a single block
  next to a pattern provider, without pedestals or alternators. The "+" button of recipe viewers puts the whole amount of a
  compressor in the pattern. On Fabric it works with the unofficial port of Extended Crafting.
- With Mystical Agriculture, the Crop Assembly Chamber harvests crops from a seed that is not used up, and the Biomaterial Synthesis
  Chamber does the same with spawn eggs, Monster Disks, saplings and mushrooms. On Fabric it works with the unofficial port of
  Mystical Agriculture.
- Fixed Jade showing nothing of AE2 with Botania on NeoForge, or with an addon that registers its own kind of blocks.
- Fixed a crash with Jade when the block that you look at is replaced by another one.
- Terminals and import buses without a saved choice of types, such as those in structures, show and take all of them, not only items.

### NeoForge

- With Botania, mana in the network: mana cells, also portable and creative, a Fluix Mana Pool, a mana P2P tunnel, and crafting with its
  blocks from pattern providers. Corporea can request items from the network.
- With Ars Nouveau, source in the network: source cells, also portable, ME Source Jar, Source Acceptor, and P2P tunnels for source and
  spells. Spells, machines and golems can use the network.
- With Industrial Foregoing Souls, soul cells, Soul Collector, Soul Broadcast and Soul Card.
- With Neo Vitae, blood cells. Its tanks and orbs are filled and emptied in terminals.
- With Occultism, mobs made from a soul no longer drop what other mods add, such as the essence of Mystical Agriculture.
- With Create, 81 recipes make processors, cards, cells, cables and more in its machines. One more, with Create Crafts & Additions,
  charges the meteorite compass.
- With Create, the schematicannon writes the materials of a schematic into a processing pattern, from a pattern in place of the book.
  Its options are the `schematicannon` ones in the config.
- With Mekanism or Modern Mekanism, the network handles chemicals: normal, typeless and portable cells from 1k to 256Q, buses, interfaces,
  a P2P tunnel, and access to the QIO with a storage bus. The Mekanistic Pattern Provider inserts each input through the face of the machine
  that you choose. If Applied Mekanistics is installed, all of this is left to it.
- With Mekanism, the Crystal Multiplier grows crystals from seeds that are not used up, the Crystal Processing Machine makes printed circuits
  without presses, and the Crystal Crafting Machine crafts without power. The first two have four tiers.
- With Draconic Evolution, the ME Draconic Pattern Provider does fusion crafting through autocrafting.
- With Astral Sorcery, the network stores lumen in cells from 1k to 256k and makes it in ME Lumen Arrays. There are ME versions of the
  chalice, the tree beacon, the infuser, the crystallizer and the celestial gateway, and pattern providers craft on altars. A chisel, a
  transmutation chamber, a starlight tunnel, a wand that builds structures, an attunement altar and acceleration cards complete it.
- Infinity cells for Kivi, with XyCraft World, and Ancient Stone, with Allthemodium.
- Source, mana, blood and soul cells have a housing for each unit: k, M, B, T and Q. Each is made from the one before it, in
  the machines of its mod: the Enchanting Apparatus, the Terrestrial Agglomeration Plate, the altar of Neo Vitae and the
  Dissolution Chamber. Existing cells keep working.
- Mana cells and their first housing are made with manasteel instead of lapis lazuli, those of source with source gems instead of
  amethyst, and those of blood with Tabula Rasa instead of nether wart.
- Fixed mana mirrors giving the mana of their pool twice in terminals.
- Fixed a storage bus on a Fluix Mana Pool or ME Source Jar of its own network showing twice the mana or source.
- Comparators next to a Fluix Mana Pool follow the mana in the network.
- The Fluix Mana Pool is shown for mana infusion in JEI, EMI and REI, and Jade shows the state of its network.
- With Applied Botanics installed, connecting Botania to interfaces and corporea is left to it.

### Fabric

- Everything NeoForge has, except what is listed for NeoForge above.
- Config screen, opened from Mod Menu.
- Wireless terminals and portable cells can be worn with Curios Fabric, Trinkets or Accessories.

### For addon developers

- Both loaders have an API jar, with the classifier `api`, at https://velron-devs.github.io/Maven/.

### For worlds of the versions before this one

- The MEGA interface, pattern provider, molecular assembler, co-processing unit and crystal growth chamber were removed. Those in a
  world, on cables and in inventories become the Dense ones and keep their contents and settings. The MEGA Upgrade is now the Dense
  Upgrade, and turns placed machines into Dense ones.
- The MEGA Advanced Inscriber was removed. Those in a world become Advanced Inscribers x8 and keep their cards and settings. What does
  not fit goes to the next player who opens the inscriber.
