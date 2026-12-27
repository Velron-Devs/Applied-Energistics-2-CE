---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Bulk Cells
  icon: bulk_item_cell
  position: 412
categories:
- tools
item_ids:
- ae2:bulk_item_cell
- ae2:bulk_cell_component
- ae2:compression_card
- ae2:decompression_module
---

# Bulk Cells

<ItemImage id="bulk_item_cell" scale="4" />

A bulk cell holds any amount of a single item. It has to be partitioned for that item in a
<ItemLink id="cell_workbench" /> before it accepts anything. If the partition is changed later, what is in the cell can
only be taken out.

<RecipeFor id="bulk_cell_component" />

<RecipeFor id="bulk_item_cell" />

## Compression

<ItemImage id="compression_card" scale="4" />

With a <ItemLink id="compression_card" />, the cell takes every form that the item can be crafted into and back, such as
nuggets, ingots and blocks. You can take out any of them, no matter which one you put in.

The network sees as many of the largest form as possible, and the rest as smaller ones. The button with the item in the
<ItemLink id="cell_workbench" /> picks a smaller form instead.

<RecipeFor id="compression_card" />

## Autocrafting

<ItemImage id="decompression_module" scale="4" />

A <ItemLink id="decompression_module" /> on any cable of the network lets autocrafting convert between the forms in all
bulk cells with a compression card. No patterns or assemblers are needed. Click it to set the priority.

<RecipeFor id="decompression_module" />
