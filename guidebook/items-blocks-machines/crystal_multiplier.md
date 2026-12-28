---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Crystal Multiplier
  icon: certus_quartz_crystal
  position: 318
categories:
- machines
item_ids:
- ae2:crystal_multiplier
- ae2:crystal_multiplier_advanced
- ae2:crystal_multiplier_elite
- ae2:crystal_multiplier_ultimate
- ae2:crystal_processing_machine
- ae2:crystal_processing_machine_advanced
- ae2:crystal_processing_machine_elite
- ae2:crystal_processing_machine_ultimate
- ae2:crystal_crafting_machine
---

# Crystal Multiplier

With Mekanism installed, three machines are added. Their recipes use Mekanism materials, and the Mekanism tier
installers upgrade a placed multiplier or processing machine to the next tier without losing its contents.

## Crystal Multiplier

Put certus quartz, charged certus quartz or fluix crystals into its seed slots. They are never used up. Every 16
crystals make one lane, and every lane adds 2 crystals to each batch, up to 64 lanes. All seed slots take the same kind
of crystal.

| Tier | Speed | Seed slots | Output slots |
| --- | --- | --- | --- |
| Basic | 1x | 1 | 3 |
| Advanced | 2x | 2 | 6 |
| Elite | 4x | 4 | 9 |
| Ultimate | 8x | 8 | 12 |

A higher tier also uses more power per tick. Each <ItemLink id="speed_card" /> adds lanes (10 times as many with four),
and each <ItemLink id="energy_card" /> lowers the power use (one tenth with four).

## Crystal Processing Machine

Turns one item into another in 3, 5, 7 or 9 independent columns. It makes the printed circuits and silicon of the
<ItemLink id="inscriber" /> without a press. Each acceleration card halves the time and doubles the power per tick, and
energy cards lower the power use.

## Crystal Crafting Machine

Crafts the recipe in its 3x3 grid without power, taking one item from every used cell. The buttons on the left lock the
recipe, pull missing ingredients from adjacent inventories, and limit how many items each cell holds (1, 4, 16 or 64).
The result goes into an inventory on its right side, seen from the front.

## Power and output

The multiplier and the processing machine draw power from the network or from FE cables. Products go into the ME
network; the button on the left pushes them into adjacent inventories instead, which also happens without a network.
What fits nowhere stays in the output slots and the machine stops when they are full. A redstone card adds redstone
control.

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
