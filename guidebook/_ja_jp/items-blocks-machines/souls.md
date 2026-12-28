---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 魂
  icon: soul_storage_cell_1k
  position: 413
categories:
- tools
item_ids:
- ae2:soul_collector
- ae2:soul_broadcast
- ae2:broadcast_connect_tool
- ae2:range_card
- ae2:soul_card
- ae2:ender_star
---

# 魂

Industrial Foregoing Soulsがあると、ネットワークに魂を保存し、マシンの加速に使えます。NeoForge版にのみあります。

魂はターミナルに表示され、<ItemLink id="import_bus" />、<ItemLink id="export_bus" />、<ItemLink id="storage_bus" />、<ItemLink id="interface" />で移動できます。専用の[セル](resource_cells.md)には1バイトあたり10個の魂が入ります。魂をフィルターに設定するには、Soul
Cell Housingでフィルタースロットをクリックします。

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_cell_housing" />

  <RecipeFor id="soul_storage_cell_1k" />
</OptionalSection>

## Soul Collector

同じチャンクにあるすべてのSoul Laser Baseの魂を、パイプなしでネットワークに移します。Range Card
1枚ごとに周囲のチャンクが1周分加わり、1枚で3×3チャンク、2枚で5×5チャンクになります。読み込まれているチャンクにしか届かず、チャンネルが必要です。

Soul Laser Baseの上に置いた<ItemLink id="import_bus" />は、その魂も取り出します。魂にフィルタリングしないと、レンズまで取り出すことがあります。

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_collector" />

  <RecipeFor id="range_card" />
</OptionalSection>

## Soul Broadcast

リンクしたすべてのマシンを、Soul Surge 1個分の魂で6個分加速します。消費は各マシンにつき15秒ごとに魂1個です。マシンは水平方向に8ブロックまで離れていてもよく、Range Card
1枚につき16ブロック伸びます(最大40)。同じディメンションなら高さは問いません。チャンネルが必要です。

マシンはBroadcast Connect Toolでリンクします:
- Soul Broadcastを右クリックすると選択し、もう一度右クリックすると選択を解除します。
- マシンを右クリックすると、リンクまたはリンク解除します。
- 空中に向かってスニーク+右クリックすると、選択を解除します。

手に持っている間、選択したSoul Broadcastは緑、そのマシンは黄色、他のもののマシンは赤で強調表示されます。Soul Broadcastの画面にはそのマシンの一覧があり、クリックすると強調表示されます。

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_broadcast" />

  <RecipeFor id="broadcast_connect_tool" />

  <RecipeFor id="ender_star" />
</OptionalSection>

## Soul Card

<ItemLink id="import_bus" />、<ItemLink id="export_bus" />、<ItemLink id="cable_interface" />、<ItemLink id="cable_pattern_provider" />の前にあるブロックを加速するアップグレードです。ブロックの<ItemLink id="pattern_provider" />に入れると、プロバイダーが送り込むすべてのマシンを加速します。

速度はSoul Surge 1個分から6個分までです。カードを持って右クリックすると上がり、スニーク+右クリックすると下がります。各マシンは15秒ごとに同じ数の魂を消費します。

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_card" />
</OptionalSection>

## 知っておくと便利なこと

- 1つのマシンを同時に加速できるのは、Soul Broadcast、Soul Card、Soul Surgeのうち1つだけです。
- 火のついていないかまどのように、停止していることが分かるマシンは魂を消費しません。
- <ItemLink id="molecular_assembler" />や<ItemLink id="inscriber" />など、このModのマシンも加速され、動作している間だけ魂を消費します。
- タグ`c:tick_acceleration_disallowed`を持つブロックは加速されません。
