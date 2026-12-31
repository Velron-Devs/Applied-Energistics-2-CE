---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Mekanism Chemicals
  icon: pattern_provider
  position: 213
categories:
- devices
item_ids:
- ae2:chemical_cell_housing
- ae2:chemical_cell_housing_m
- ae2:chemical_cell_housing_b
- ae2:chemical_cell_housing_t
- ae2:chemical_cell_housing_q
- ae2:chemical_storage_cell_1k
- ae2:typeless_chemical_storage_cell_1k
- ae2:portable_chemical_cell_1k
- ae2:chemical_storage_cell_4k
- ae2:typeless_chemical_storage_cell_4k
- ae2:portable_chemical_cell_4k
- ae2:chemical_storage_cell_16k
- ae2:typeless_chemical_storage_cell_16k
- ae2:portable_chemical_cell_16k
- ae2:chemical_storage_cell_64k
- ae2:typeless_chemical_storage_cell_64k
- ae2:portable_chemical_cell_64k
- ae2:chemical_storage_cell_256k
- ae2:typeless_chemical_storage_cell_256k
- ae2:portable_chemical_cell_256k
- ae2:chemical_storage_cell_1m
- ae2:typeless_chemical_storage_cell_1m
- ae2:portable_chemical_cell_1m
- ae2:chemical_storage_cell_4m
- ae2:typeless_chemical_storage_cell_4m
- ae2:portable_chemical_cell_4m
- ae2:chemical_storage_cell_16m
- ae2:typeless_chemical_storage_cell_16m
- ae2:portable_chemical_cell_16m
- ae2:chemical_storage_cell_64m
- ae2:typeless_chemical_storage_cell_64m
- ae2:portable_chemical_cell_64m
- ae2:chemical_storage_cell_256m
- ae2:typeless_chemical_storage_cell_256m
- ae2:portable_chemical_cell_256m
- ae2:chemical_storage_cell_1b
- ae2:typeless_chemical_storage_cell_1b
- ae2:portable_chemical_cell_1b
- ae2:chemical_storage_cell_4b
- ae2:typeless_chemical_storage_cell_4b
- ae2:portable_chemical_cell_4b
- ae2:chemical_storage_cell_16b
- ae2:typeless_chemical_storage_cell_16b
- ae2:portable_chemical_cell_16b
- ae2:chemical_storage_cell_64b
- ae2:typeless_chemical_storage_cell_64b
- ae2:portable_chemical_cell_64b
- ae2:chemical_storage_cell_256b
- ae2:typeless_chemical_storage_cell_256b
- ae2:portable_chemical_cell_256b
- ae2:chemical_storage_cell_1t
- ae2:typeless_chemical_storage_cell_1t
- ae2:portable_chemical_cell_1t
- ae2:chemical_storage_cell_4t
- ae2:typeless_chemical_storage_cell_4t
- ae2:portable_chemical_cell_4t
- ae2:chemical_storage_cell_16t
- ae2:typeless_chemical_storage_cell_16t
- ae2:portable_chemical_cell_16t
- ae2:chemical_storage_cell_64t
- ae2:typeless_chemical_storage_cell_64t
- ae2:portable_chemical_cell_64t
- ae2:chemical_storage_cell_256t
- ae2:typeless_chemical_storage_cell_256t
- ae2:portable_chemical_cell_256t
- ae2:chemical_storage_cell_1q
- ae2:typeless_chemical_storage_cell_1q
- ae2:portable_chemical_cell_1q
- ae2:chemical_storage_cell_4q
- ae2:typeless_chemical_storage_cell_4q
- ae2:portable_chemical_cell_4q
- ae2:chemical_storage_cell_16q
- ae2:typeless_chemical_storage_cell_16q
- ae2:portable_chemical_cell_16q
- ae2:chemical_storage_cell_64q
- ae2:typeless_chemical_storage_cell_64q
- ae2:portable_chemical_cell_64q
- ae2:chemical_storage_cell_256q
- ae2:typeless_chemical_storage_cell_256q
- ae2:portable_chemical_cell_256q
- ae2:chemical_p2p_tunnel
- ae2:mekanistic_pattern_provider
- ae2:cable_mekanistic_pattern_provider
---

# Mekanism Chemicals

With Mekanism or Modern Mekanism installed, or Mekanism Fabricated on Fabric, the ME network handles chemicals like items and
fluids. If Applied Mekanistics is installed, it takes care of all of this instead.

## Storing and moving

* Chemicals are stored in chemical storage cells, normal, typeless or portable. The housing for the k cells is crafted with
  osmium. Those for the M, B, T and Q cells are each made from the one before it, in the Combiner of Mekanism.
* Terminals list the chemicals of the network. Click one with a chemical tank to fill the tank, or click with a filled tank to
  empty it into the network.
* Import, export and storage buses, interfaces, pattern providers and level emitters work with chemicals too.
* The <ItemLink id="chemical_p2p_tunnel" /> carries chemicals. Attune a P2P tunnel to it with a chemical tank.
* A storage bus on the front of a QIO Dashboard gives access to the items of its frequency.

Cells and the <ItemLink id="condenser" /> do not accept radioactive chemicals.

## Mekanistic Pattern Provider

The <ItemLink id="mekanistic_pattern_provider" /> inserts each input of a processing pattern through its own face of the machine,
for machines that only take an input from a certain side. It comes as a block and as a panel.

1. In the pattern encoding terminal, open the tab with the radiation symbol.
2. With an empty cursor, left or right-click an input to choose the face that it goes into.
3. Encode the pattern and put it into the provider.

Inputs without a chosen face go in through the one that touches the provider.
