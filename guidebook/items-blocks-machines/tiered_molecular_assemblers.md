---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Tiered Molecular Assemblers
  icon: dense_molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:dense_molecular_assembler
- ae2:hyperdense_molecular_assembler
- ae2:quantum_molecular_assembler
- ae2:interstellar_molecular_assembler
---

# Tiered Molecular Assemblers

<Row>
  <BlockImage id="dense_molecular_assembler" scale="4" />
  <BlockImage id="hyperdense_molecular_assembler" scale="4" />
  <BlockImage id="quantum_molecular_assembler" scale="4" />
  <BlockImage id="interstellar_molecular_assembler" scale="4" />
</Row>

Like the <ItemLink id="molecular_assembler" />, but each block runs many crafting jobs at once.

| Assembler    | Jobs at once |
| ------------ | ------------ |
| Dense        | 10           |
| Hyperdense   | 40           |
| Quantum      | 70           |
| Interstellar | 200          |

It needs network power and a <ItemLink id="pattern_provider" /> (of any kind) next to it, which sends the pattern and the
ingredients. The result goes back to the side they came from. A pattern cannot be inserted by hand.

It takes up to 5 <ItemLink id="speed_card" />, with the same speed and power cost per job as the basic assembler. The
screen shows one job at a time: change it with the arrows or the mouse wheel (10 at a time with Shift), and use the
third button to jump to the next busy job. Breaking it drops the ingredients and results it was holding.

## Recipes

Each tier is crafted from the previous one; the dense one from the basic assembler.

<RecipeFor id="dense_molecular_assembler" />

<RecipeFor id="hyperdense_molecular_assembler" />

<RecipeFor id="quantum_molecular_assembler" />

<RecipeFor id="interstellar_molecular_assembler" />
