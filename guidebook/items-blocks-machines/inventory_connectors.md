---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ME Storage Mod Connectors
  icon: storage_bus
  position: 221
categories:
- devices
item_ids:
- ae2:me_toms_storage_connector
- ae2:me_sophisticated_storage_connector
- ae2:me_sophisticated_backpack_connector
- ae2:me_functional_storage_connector
---

# ME Storage Mod Connectors

One block that puts a whole wall of storage into the network, instead of one <ItemLink id="storage_bus" /> per
inventory. Attach an ME cable to it; it uses one channel. Each connector only exists with its mod installed.

| Connector | What it mounts |
| --- | --- |
| Tom's Storage | Any inventory, linked through other inventories and Tom's trims |
| Sophisticated Storage | Its chests, barrels, shulker boxes and controllers |
| Sophisticated Backpacks | Placed backpacks |
| Functional Storage | Its drawers, controllers and controller access points |

## Finding inventories

The scan starts next to the connector and spreads through the inventories and blocks of its mod, up to 16 blocks away.
A controller brings every storage linked to it, however far the scan itself reached.

A storage is never counted twice: it is mounted by only one connector, and the storages behind a connected controller
are not mounted again on their own. Blocks of an ME network are ignored.

Right-click the connector to see the used slots, inventories and item types. This also rescans, which is useful after
linking a storage or changing blocks without block updates.

The connectors do not tick: they only read an inventory again after it changed. Do not also put a storage bus on the
same storages, as that counts their contents twice.

On Fabric, the connectors work with the unofficial ports of Sophisticated Storage, Sophisticated Backpacks and Functional
Storage.

## Compacting drawers

A compacting drawer, of Storage Drawers or Functional Storage, shows its contents as nuggets, ingots and blocks at once.
Autocrafting knows that they are the same stock, also through a storage bus, and never plans with it twice.

## Recipe

Iron ingots, two ME storage buses, an engineering processor and two of: a Tom's inventory connector, a Sophisticated
Storage controller, a backpack or a Functional Storage controller.

<RecipeFor id="me_toms_storage_connector" />

<RecipeFor id="me_sophisticated_storage_connector" />

<RecipeFor id="me_sophisticated_backpack_connector" />

<RecipeFor id="me_functional_storage_connector" />

## Settings

Range, scan limit, power use, whether only trims connect and a list of blocks to leave out are the `connector` options in
`config/ae2-common.toml`. The block tags `ae2:inventory_connector_trims` and
`ae2:inventory_connector_skip` control what the scan passes through and what it never uses.
