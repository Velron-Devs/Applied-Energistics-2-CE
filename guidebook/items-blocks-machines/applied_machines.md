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

These machines are **disabled by default**. To enable them, set `enableExtraMachines = true` in
`config/ae2-machines-startup.toml` and restart the game. Servers and their players need the same value.

All network machines need one channel. Those with a private buffer also accept FE from cables.

## AE Enchanting Table

Insert an item or a book, pick enchantments and levels, then confirm. Each added level costs 8,000 AE; no experience or
lapis is used. Existing enchantments are kept. The buffer holds 256,000 AE and larger jobs pay over several refills.

## AE Fishing Machine

Insert a fishing rod, which takes no damage. A cycle takes 200 ticks and each catch costs 8,000 AE. No water is needed.
Each of up to four speed cards removes 30 ticks and adds one catch. The buttons limit catches to fish, treasure or
modded items, and can block unstackable items. Catches can be exported automatically to chosen sides.

## AE Brewing Machine

Put three identical potions and one ingredient in the top slots. A batch takes 20 seconds and 16,000 AE; up to four
speed cards remove one second each. No blaze powder fuel is needed. Three glass bottles without an ingredient are
filled with water for free.

## AE Container Protection

Works for the player who placed it while its chunk is loaded. It uses 64 AE per second.

- **Protect** (on by default) stops you from breaking containers holding more items than the threshold.
- **AE** with Protect off moves the contents and drops of containers you break into basic storage cells of the network.
  If they do not all fit, the container is not broken.

The threshold accepts the suffixes k, m, g, t and e.

## Parallel Inscribers

The Inscriber x8 and x64 work like the <ItemLink id="inscriber" />, but finish up to 8 or 64 operations at once for the
time and energy of one. A batch is limited by what fits in the output slot. They take the same speed cards.
