---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Range Cards
  icon: dimensional_card
  position: 414
categories:
- tools
item_ids:
- ae2:infinite_range_card
- ae2:dimensional_card
---

# Range Cards

<Row>
  <ItemImage id="infinite_range_card" scale="4" />

  <ItemImage id="dimensional_card" scale="4" />
</Row>

These cards go into their own slot of a <ItemLink id="wireless_access_point" />. An access point takes **one** of them,
and it counts for every wireless terminal that connects through it.

| Card in the access point | Range |
| --- | --- |
| None | Normal range, increased by wireless boosters |
| <ItemLink id="infinite_range_card" /> | Unlimited, in the same dimension |
| <ItemLink id="dimensional_card" /> | Unlimited, in any dimension |

# Chunk Loading

While an access point holds one of these cards, it keeps itself and the chunks of its network loaded, up to 128 chunks
per access point. A larger network is only loaded in part. Parts that are only reached through a quantum bridge or P2P
tunnel whose other end is unloaded may stay unloaded. The server config can turn this off or change the limit.

<RecipeFor id="infinite_range_card" />

<RecipeFor id="dimensional_card" />
