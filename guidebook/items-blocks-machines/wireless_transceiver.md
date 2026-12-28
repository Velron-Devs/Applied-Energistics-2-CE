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

<BlockImage id="wireless_transceiver" scale="4" />

Wireless transceivers join parts of one [network](../ae2-mechanics/me-network-connections.md) without cables. One of them is the
**sender**, and any number of others are **receivers**. Together they act like a [dense cable](cables.md#dense-cable).

## Linking

1. Place a transceiver on each side and connect it to the network with cables.
2. Open the first one, type a frequency name, press *Set* and switch it to sender mode.
3. Open the others, type the same name and leave them as receivers.

A <ItemLink id="memory_card" /> is faster: shift-right-click the sender to copy the frequency, then right-click each receiver.

Frequencies belong to the player who placed the transceiver. Other players cannot open your transceivers, and the same name used
by someone else is another frequency. Each frequency has a single sender: a second one shows a warning and is not used.

## Channels and Power

All receivers of a frequency share the channels of the sender, which are as many as a dense cable has. Transceivers use no channel
themselves. As with cables, do not join two controllers this way.

Each transceiver uses power, and a receiver uses more if its sender is in another dimension. The common config has the options
`wirelessTransceiverPowerDrain`, `wirelessTransceiverCrossDimensionDrain` and `wirelessTransceiverCrossDimension`, which
allows links between dimensions or not.

## Chunk Loading

The link only exists while both ends are loaded. Transceivers do not load chunks: use a <ItemLink id="spatial_anchor" /> for that.

## Recipe

<RecipeFor id="wireless_transceiver" />
