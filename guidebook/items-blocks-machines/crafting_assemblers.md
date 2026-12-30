---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Assemblers for Other Mods
  icon: molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:assembler_sculk_table
- ae2:assembler_nether_table
- ae2:assembler_end_table
- ae2:assembler_extreme_table
- ae2:assembler_neutron_compressor
- ae2:assembler_basic_table
- ae2:assembler_advanced_table
- ae2:assembler_elite_table
- ae2:assembler_ultimate_table
- ae2:assembler_ender_crafter
- ae2:assembler_flux_crafter
- ae2:assembler_quantum_compressor
- ae2:assembler_combination_crafter
---

# Assemblers for Other Mods

With Re:Avaritia or Extended Crafting installed, their tables and compressors get a molecular assembler version that
takes up a single block and autocrafts from patterns. On Fabric there
are only those of Extended Crafting, with its unofficial port.

| Re:Avaritia | Extended Crafting |
| --- | --- |
| Sculk, Nether, End and Extreme tables | Basic, Advanced, Elite and Ultimate tables |
| Neutron compressor | Ender crafter and flux crafter |
| | Quantum compressor and combination crafter |

Each one is made from the original block, a <ItemLink id="molecular_assembler" />, a <ItemLink id="formation_core" />
and an <ItemLink id="annihilation_core" />.

## Use

1. Place a <ItemLink id="pattern_provider" /> next to the assembler and connect both to the network.
2. Encode a **processing pattern** with all the ingredients (in any order) and the result. The machine checks that the
   recipe really exists, otherwise it does not accept the job.
3. Request the craft from a terminal.

The amounts must be exactly those of one craft. For compressors, put the whole amount of material in the pattern. The
"+" button of the recipe viewer in the pattern encoding terminal already does this, and leaves the catalyst out.

It runs one job at a time. Recipes that cost energy take it from the network (2 FE are 1 AE). The ender crafter needs no
alternators and the combination crafter needs no pedestals.

**Quantum compressor:** put the catalyst in its top slot. It is not consumed and is not part of the pattern.

Breaking the block drops what it was holding.

## Upgrades

These assemblers support the following [upgrades](upgrade_cards.md):

*   <ItemLink id="speed_card" />
