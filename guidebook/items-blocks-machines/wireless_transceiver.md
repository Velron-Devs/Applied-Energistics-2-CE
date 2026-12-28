---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Wireless Transceiver
  icon: wireless_transceiver
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:wireless_transceiver
---

# The ME Wireless Transceiver

<ItemImage id="wireless_transceiver" scale="4" />

Wireless transceivers join parts of one [network](../ae2-mechanics/me-network-connections.md) without cables. One
transceiver is the **sender** and any number of others are **receivers**. Together they act like
[dense cable](cables.md#dense-cable).

## Linking

1. Place a transceiver on each side and connect them with cables.
2. Open the first one, type a frequency name, press Set and switch it to sender mode.
3. Open the others, type the same name and leave them as receivers.

A [memory card](memory_card.md) is faster: sneak and use it on the sender to save the frequency, then use it on each
receiver.

Frequencies belong to the player who placed the transceiver. Other players cannot open your transceivers, and a
frequency of the same name placed by someone else is a different one. Each frequency has a single sender.

## Channels and power

All receivers of a frequency share the channels of the sender, which carries as many as a
[dense cable](cables.md#dense-cable) with the current channel mode. Transceivers do not use a channel themselves. As
with cables, do not connect two different controllers this way.

Each transceiver draws power, and a receiver linked to another dimension draws more. Both values, and linking across
dimensions, can be changed in the config.

## Chunk loading

A link only exists while both ends are loaded. Transceivers do not load chunks, use a
[spatial anchor](spatial_anchor.md) for that.

## Recipe

<RecipeFor id="wireless_transceiver" />
