---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Matter Condenser
  icon: condenser
  position: 310
categories:
- machines
item_ids:
- ae2:condenser
---

# The Matter Condenser

<BlockImage id="condenser" scale="8" />

The matter condenser can be used as either a trash can or to create <ItemLink id="matter_ball" />s and
[singularities](singularities.md). It can take any item or fluid or etc. a storage cell can store.

## Settings/Recipes

*   In trash can mode, the matter condenser just voids everything that enters it
*   In matter ball mode the condenser makes <ItemLink id="matter_ball" />s out of whatever you put in it.
    This mode requires that you put a storage component in the top slot of the condenser. Matter balls take 256 items or buckets
    each, so a <ItemLink id="cell_component_1k" /> (which provides 8192 bits of capacity) is more than enough.
*   In matter singularity mode the condenser makes [singularities](singularities.md) out of whatever you put in it.
    This mode requires that you put a storage component in the top slot of the condenser. Singularities take 256,000 items or buckets
    each, so a <ItemLink id="cell_component_64k" /> (which provides 524,288 bits of capacity) is more than enough.

Note that in the latter two modes where some resource is produced, the Matter Condenser *can* back up and will
not accept any further input if both the energy and output item buffers are completely filled up.

## Custom Recipes

Data packs can add other outputs. The button next to the output switches between them, and the `>` button lists them all.
A recipe goes into `data/<namespace>/recipe/<name>.json`:

```json
{
  "type": "ae2:condenser",
  "result": {
    "id": "minecraft:nether_star",
    "count": 1
  },
  "required_power": 131072,
  "catalyst": [
    { "item": "minecraft:diamond" },
    { "tag": "c:storage_blocks/gold" }
  ]
}
```

*   `result`: the item it makes, with its count and, if needed, its components.
*   `required_power`: how much matter one result takes, counted in items or buckets.
*   `catalyst` (optional): items or tags. One of them has to be in the top slot, and is not used up. Without it, a storage
    component with room for `required_power` is needed, as for matter balls.

The same recipe with KubeJS, which only exists for NeoForge:

```js
ServerEvents.recipes(event => {
  event.recipes.ae2.condenser("minecraft:nether_star", 131072, ["minecraft:diamond"])
})
```

Matter balls and singularities are the recipes `ae2:condenser/matter_ball` and `ae2:condenser/singularity`, so data packs can
change or remove them too. They have no `required_power`, and use the values of the AE2 config. If the selected recipe is
removed, the condenser accepts nothing until you choose another output.

Every recipe also works in the [condensers from Mk1 to Mk8](tiered_condensers.md).

## Recipe

<RecipeFor id="condenser" />
