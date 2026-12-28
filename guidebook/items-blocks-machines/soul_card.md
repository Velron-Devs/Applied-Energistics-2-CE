---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Soul Card
  icon: soul_card
  position: 414
categories:
- tools
item_ids:
- ae2:soul_card
---

# Soul Card

<ItemImage id="soul_card" scale="4" />

With Soulplied Energistics installed, the Soul Card makes a machine accelerate the block it faces with the Souls stored
in your network, without any Soul Surge.

It is crafted in the Dissolution Chamber of Industrial Foregoing from an <ItemLink id="advanced_card" />, a
<ItemLink id="fluix_crystal" />, six Soul Surges and pink slime.

## Use

It goes into the upgrade slot of the **cable** versions of these devices, one card each:

* <ItemLink id="cable_interface" />
* <ItemLink id="cable_pattern_provider" />
* <ItemLink id="export_bus" />
* <ItemLink id="import_bus" />

While the card is installed, a button in the side bar of the device picks the speed, from 1x to 6x (right-click goes
back). Its tooltip also tells why nothing is being accelerated. Higher speeds use more souls.

Each block can only be accelerated by one card at a time, and Soul Surges leave that block alone. This can be turned off
in the config (`soulAccelerationLock`). AE2 machines are never accelerated.
