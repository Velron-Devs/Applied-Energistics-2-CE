---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Extra Machines
  icon: molecular_assembler
  position: 313
categories:
- machines
---

# Extra Machines

These machines are **turned off by default**. To add them, set `enableExtraMachines = true` in
`config/ae2-machines-startup.toml` and restart the game. A server and its players need the same value.

They all need a [channel](../ae2-mechanics/channels.md). They pay from a buffer of their own that the network fills,
and that energy from other mods can fill too.

## AE Enchanting Table

Put in an item or a book, choose the enchantments and their levels, and press the arrow. A click adds a level and a right-click
takes one away; with Shift, it is the highest level or none.

*   Each added level costs 8,000 AE. It uses no experience and no lapis lazuli.
*   What the item already has stays, and counts for which enchantments fit together.
*   The buffer holds 256,000 AE. What costs more is paid bit by bit, and the item stays inside until it is done.

## AE Fishing Machine

It catches what a fishing rod can catch, without water and without wearing out the rod.

*   It works every 10 seconds, and each catch costs 8,000 AE. Each <ItemLink id="speed_card" />, up to 4, makes that 1.5 seconds
    shorter and adds one catch.
*   Its buttons limit it to fish, to treasure or to items from mods, and can leave out items that do not stack.
*   With auto-export on, the catches go into the containers next to its enabled sides.

## AE Brewing Machine

Put three equal potions and an ingredient in the upper slots. A batch takes 20 seconds and 16,000 AE, and no blaze powder. Each
<ItemLink id="speed_card" />, up to 4, makes it one second shorter.

*   Three glass bottles without an ingredient are filled with water at once and for free.
*   What is left of an ingredient, such as the bottle of dragon's breath, goes into the network.
*   It has auto-export, like the fishing machine.

## AE Container Protection

It works for the player that placed it, anywhere, while its chunk is loaded. It uses 64 AE per second.

*   **Protect**, on at first, keeps you from breaking containers with more items than the number you choose: 1,024 at first. The
    number can end in k, M, G, T, P or E. Both halves of a double chest count.
*   **Collect** only works while Protect is off. The contents and drops of the containers that you break go into the network. If
    they do not fit, the container does not break.

It does not stop other players, explosions or machines.
