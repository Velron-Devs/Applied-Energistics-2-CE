---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ME Spawner
  icon: me_spawner
  position: 312
categories:
- machines
item_ids:
- ae2:me_spawner
- ae2:spawner_controller
- ae2:experience_liquefier
- ae2:experience_crystal
- ae2:experience_crystal_block
- ae2:experience_conversion_card
- ae2:experience_differentiation_card
- ae2:probability_card
- ae2:looting_card
- ae2:compressed_looting_card
- ae2:ultimate_looting_card
- ae2:spawner_cell_1k
- ae2:spawner_cell_4k
- ae2:spawner_cell_16k
- ae2:spawner_cell_64k
- ae2:spawner_cell_256k
- ae2:monster_disk_1k
- ae2:monster_disk_4k
- ae2:monster_disk_16k
- ae2:monster_disk_64k
- ae2:monster_disk_256k
---

# ME Spawner

<Row>
  <BlockImage id="me_spawner" scale="4" />
  <BlockImage id="spawner_controller" scale="4" />
  <BlockImage id="experience_liquefier" scale="4" />
</Row>

The <ItemLink id="me_spawner" /> produces the drops of a mob without spawning it. Put a spawn egg or a
<ItemLink id="monster_disk_1k" /> in the first slot. A sword or tool in the second slot is used to "kill" the mob, so its
enchantments apply, and drops that need a player are possible. It does not wear out.
With Apotheosis, a weapon with a rarity also adds a gem and a crafting material of its level per cycle, sometimes better ones.

*   It works every 10 seconds. Each <ItemLink id="speed_card" /> halves that, up to 4 cards.
*   Each mob costs 100,000 AE per cycle (`spawnerEnergyCost` in the config). It needs a
    [channel](../ae2-mechanics/channels.md) and has its own buffer of 2,000,000 AE for energy from outside of the network.
*   Products go into the network, or only into the containers next to its enabled sides. Whatever does not fit is destroyed.
*   Tick accelerators do not make it work more often. They only build up a multiplier, up to 64x.
*   <ItemLink id="probability_card" />: everything in the loot table drops at its highest amount, and other items found in
    normal rolls are remembered.
*   <ItemLink id="looting_card" /> (x2), <ItemLink id="compressed_looting_card" /> (x6) and
    <ItemLink id="ultimate_looting_card" /> (x9): up to 3 of each, but only the 3 best multiply each other.
*   Some mobs give extra drops: sheep give wool, wardens echo shards, withers nether stars, and the ender dragon its egg.

## Spawner Controller

One <ItemLink id="spawner_controller" /> per network handles everything that the spawners send into the network. If there
are several, only one works.

*   With no marked items everything passes. With marks, only the marked items pass and the rest is destroyed.
*   <ItemLink id="inverter_card" /> turns the marks into a list of what is destroyed.
*   <ItemLink id="experience_conversion_card" /> turns every destroyed item into an <ItemLink id="experience_crystal" />.
*   Looting cards in the controller multiply the products again.
*   <ItemLink id="capacity_card" /> unlocks all 7 rows of marks.

## Monster Disks

Sneak and right-click a mob to add it to a disk. Sneak and right-click the air to copy your kill statistics onto it, and
right-click the air to look at it. A mob works in the spawner once its kills are above 1000 divided by its max health.
Crafting a disk with a spawn egg adds that mob, ready to work. Disks hold 1, 4, 16, 64 or 256 mobs.

## Experience

An <ItemLink id="experience_crystal" /> gives 3 to 11 experience points when used (the whole stack while sneaking) and
turns into a Bottle o' Enchanting when crafted with a glass bottle. The <ItemLink id="experience_crystal_block" /> gives
one level.

The <ItemLink id="experience_liquefier" /> turns 9 crystals or 1 crystal block into 1 bucket of liquid experience, for
10,000 AE per cycle. A cycle takes 10 seconds and converts all crystals inside, and each speed card divides that time by 4.
Crystals can be piped in from any side. The fluid goes into the network or to the enabled sides, and stays in the tank
while there is no room. With an <ItemLink id="experience_differentiation_card" /> it can produce the liquid experience of
other mods.

## Recipes

<Row>
  <RecipeFor id="me_spawner" />
  <RecipeFor id="spawner_controller" />
  <RecipeFor id="experience_liquefier" />
</Row>

<Row>
  <RecipeFor id="experience_conversion_card" />
  <RecipeFor id="experience_differentiation_card" />
  <RecipeFor id="probability_card" />
</Row>

<Row>
  <RecipeFor id="looting_card" />
  <RecipeFor id="compressed_looting_card" />
  <RecipeFor id="ultimate_looting_card" />
</Row>

<Row>
  <RecipeFor id="spawner_cell_1k" />
  <RecipeFor id="spawner_cell_4k" />
  <RecipeFor id="monster_disk_1k" />
</Row>

<Row>
  <RecipeFor id="experience_crystal_block" />
</Row>
