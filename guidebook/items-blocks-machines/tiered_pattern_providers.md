---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Tiered Pattern Providers
  icon: dense_pattern_provider
  position: 211
categories:
- devices
item_ids:
- ae2:dense_pattern_provider
- ae2:hyperdense_pattern_provider
- ae2:quantum_pattern_provider
- ae2:interstellar_pattern_provider
- ae2:cable_dense_pattern_provider
- ae2:cable_hyperdense_pattern_provider
- ae2:cable_quantum_pattern_provider
- ae2:cable_interstellar_pattern_provider
- ae2:pattern_package
---

# Tiered Pattern Providers

<Row>
  <BlockImage id="dense_pattern_provider" scale="4" />
  <BlockImage id="hyperdense_pattern_provider" scale="4" />
  <BlockImage id="quantum_pattern_provider" scale="4" />
  <BlockImage id="interstellar_pattern_provider" scale="4" />
</Row>

| Provider     | Patterns |
| ------------ | -------- |
| Dense        | 1,000    |
| Hyperdense   | 2,000    |
| Quantum      | 3,000    |
| Interstellar | 4,000    |

They work like the <ItemLink id="pattern_provider" /> (blocking mode, priority, pattern access terminal, one channel) and
they are also an <ItemLink id="interface" />: the **Interface** tab has 9 configuration slots and takes the
<ItemLink id="fuzzy_card" /> and the <ItemLink id="crafting_card" />. Each one exists as a block and as a cable panel.

## Screen

* The scrollbar goes through all the slots and the label counts the used ones.
* The search box filters by what the patterns produce or use. Right-click it to clear it.
* Shift-click an encoded pattern to send it to the first free slot, even if it is out of view.

## Breaking and memory cards

With more than 36 patterns, they come out in pattern packages of up to 64. Right-click a package to unpack it, or
shift-click it into a provider to load it. The <ItemLink id="memory_card" /> copies the settings, and the patterns too
only if there are 256 or fewer.

<ItemImage id="pattern_package" scale="4" />

## Recipes

<RecipeFor id="dense_pattern_provider" />

<RecipeFor id="hyperdense_pattern_provider" />

<RecipeFor id="quantum_pattern_provider" />

<RecipeFor id="interstellar_pattern_provider" />
