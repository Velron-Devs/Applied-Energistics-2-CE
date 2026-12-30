---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Mob Souls
  icon: mob_soul_storage_cell_1k
  position: 414
categories:
- tools
item_ids:
- ae2:soul_reliquary
- ae2:soul_designator
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
- ae2:mob_soul_storage_cell_1k
- ae2:mob_soul_storage_cell_4k
- ae2:mob_soul_storage_cell_16k
- ae2:mob_soul_storage_cell_64k
- ae2:spirit_quartz
- ae2:spirit_geode
- ae2:small_spirit_quartz_bud
- ae2:medium_spirit_quartz_bud
- ae2:large_spirit_quartz_bud
- ae2:spirit_quartz_cluster
- ae2:chalk_anima
- ae2:chalk_anima_impure
- ae2:anima_alloy_ingot
- ae2:anima_press
- ae2:printed_anima_circuit
- ae2:anima_processor
---

# Mob Souls

With Occultism, the network can store the souls of mobs, each kind apart. They have
nothing to do with the [souls](souls.md) of Industrial Foregoing Souls.

Souls show up in terminals as their mob. Their cells hold 8 souls per byte and up to 63 kinds of mobs. A cell can be
partitioned, and takes an Inverter Card, an Equal Distribution Card and an Overflow Destruction Card.

To filter for a soul, right-click a filter slot with a filled Soul Gem. In a terminal, right-click with it to store the
soul and keep the gem. A [Ritual Chamber](ritual_chamber.md) can put
souls back into gems, if `ritualChamberSoulGems` is on in the config.

<OptionalSection modId="occultism">
  <RecipeFor id="mob_soul_storage_cell_1k" />

  <RecipeFor id="mob_soul_storage_cell_4k" />

  <RecipeFor id="mob_soul_storage_cell_16k" />

  <RecipeFor id="mob_soul_storage_cell_64k" />
</OptionalSection>

## Soul Altar

Takes the souls of the mobs that die around it into the network, whatever kills them. They still drop their items. It
reaches 4 blocks to each side, up and down, and the button on the left of its screen marks that area in the world. It needs a
channel, and can be connected from any side but the top.

Each mob costs 100 AE, and 5 AE more per point of its maximum health. Without that energy, or without room for the soul, the
altar takes nothing. Players, armor stands and bosses give no soul.

It has 2 slots for cards:
- **Range Card**: 2 more blocks in every direction.
- **Amplifier Card**: 1 more soul per mob, for 3 times the energy. With two, 3 souls for 9 times the energy.

The filter takes spawn eggs and filled Soul Gems, and the field above it filters mobs by their tags, as in the
<ItemLink id="export_bus" />. The button on the left switches between harvesting only those mobs and all others. An empty
filter harvests all.

Right-click it with a filled Soul Gem, Trinity Gem or Fragile Soul Gem to store its mob as a soul. Hoppers and pipes can insert
them too, and the empty gem goes to the network. Soul Vials of Ender IO and the Mob Imprisonment Tool of Industrial Foregoing
also work.

Mobs that stay in the area without health for 5 seconds, because of a bug, are removed.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_reliquary" />

  <RecipeFor id="reliquary_card_range" />

  <RecipeFor id="reliquary_card_amplifier" />
</OptionalSection>

## Soul Designator

Sets the filter of a Soul Altar from afar. Sneak + right-click the altar to link it, and then right-click a mob to add it to
the filter, or to remove it.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_designator" />
</OptionalSection>

It also links [Summoning Anchors](summoner.md) to a Summoner.

## Materials

- **Spirit Quartz**: throw <ItemLink id="charged_certus_quartz_crystal" /> into Spiritfire.
- **Spirit Geode**: while spirit fire burns within 3 blocks, Spirit Quartz grows on its free sides, as on budding
  amethyst.
- **Anima Chalk**: throw Impure Anima Chalk into Spiritfire. It draws the glyphs of the Anima Circle, a pentacle in the
  Dictionary of Spirits.
- **Anima Alloy**: a ritual in the Anima Circle with a bound Book of Binding: Djinni, 2 iron ingots and 2 Spirit Quartz, in
  which a common mob is sacrificed. It gives 2.
- **Inscriber Anima Press**: another ritual in the same circle, with a block of iron, 2 Anima Alloy, a Spirit Quartz and 2
  Otherstone. The <ItemLink id="inscriber" /> copies it with a block of iron.

<OptionalSection modId="occultism">
  <RecipeFor id="chalk_anima_impure" />

  <RecipeFor id="printed_anima_circuit" />

  <RecipeFor id="anima_processor" />
</OptionalSection>
