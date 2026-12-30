---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Crystal Machines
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

# Crystal Machines

With Mekanism installed, there are three more machines for crystals. They are built from Mekanism materials. The tier installers of
Mekanism raise a placed multiplier or processing machine to the next tier, and it keeps its contents.

## Crystal Multiplier

Put certus quartz, charged certus quartz or fluix crystals into the seed slots of the <ItemLink id="crystal_multiplier" />. They are
never used up. Every 16 crystals make a lane, and every lane adds 2 crystals to each batch, up to 64 lanes. All seed slots take the
same kind of crystal.

| Tier | Speed | Seed slots | Output slots |
| --- | --- | --- | --- |
| Basic | 1x | 1 | 3 |
| Advanced | 2x | 2 | 6 |
| Elite | 4x | 4 | 9 |
| Ultimate | 8x | 8 | 12 |

A higher tier also uses more power per tick. Each <ItemLink id="speed_card" /> adds lanes, 10 times as many with four of them, and
each <ItemLink id="energy_card" /> lowers the power use, to one tenth with four.

## Crystal Processing Machine

The <ItemLink id="crystal_processing_machine" /> has 3, 5, 7 or 9 columns, each on its own. It makes the printed circuits and the
printed silicon of the <ItemLink id="inscriber" /> without presses. Each acceleration card halves the time and doubles the power per
tick. Energy cards lower the power use.

## Crystal Crafting Machine

The <ItemLink id="crystal_crafting_machine" /> crafts the recipe in its 3x3 grid without power. The buttons on its left lock the
recipe, take missing ingredients from adjacent inventories and limit how many items each slot holds: 1, 4, 16 or 64. The result goes
into the inventory on its right side, seen from the front.

## Power and output

The multiplier and the processing machine take power from the network or from FE cables. Their products go into the ME network. A
button on the left sends them into adjacent inventories instead, which also happens without a network. When the output slots are
full, the machine stops. A <ItemLink id="redstone_card" /> lets redstone control it.

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
