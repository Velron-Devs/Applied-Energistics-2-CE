---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ワールドのオプション
  icon: certus_quartz_ore
  position: 418
categories:
- tools
---

# 色付きコントローラー

<ItemLink id="controller" />に染料または染料塗布器を使うと、色を付けられます。

# 隕石

共通設定では、金型のチェスト、ケルタスブロック、芽生えたケルタス、クレーターのない隕石を生成できます。それぞれに個別のオプションがあります。

# チャンネル

チャンネルモードは、`x2`から`x20`まで、または無制限に設定できます。[チャンネル](../ae2-mechanics/channels.md)を参照してください。

# エネルギーの単位

<ItemLink id="network_tool" />の画面など、エネルギーを表示する画面のサイドバーにあるボタンで、AE、FE、EUを切り替えます。変わるのは表示だけです。1
EUの価値は、共通設定の`energyUnit`オプションで決まります。

# その他のオプション

| オプション | 設定 | 効果 |
| --- | --- | --- |
| `typelessCellTypeLimit` | 共通 | [タイプレスセル](typeless_and_large_cells.md)にタイプの上限を設ける。0は無制限 |
| `notifyFullStorageCells` | 共通 | セルがいっぱいになったときのメッセージ |
| `storageWarningThreshold` | 共通 | ターミナルが[警告](storage_warnings.md)するストレージの空きの割合 |
| `storageWarnings` | クライアント | その警告をオフにする |
| `notifyMissingCraftingIngredients` | 共通 | マシンのジョブの材料が足りないときのメッセージ |
| `spawnFlawlessOnly` | 共通 | 隕石の芽生えたケルタスをすべて完璧なものにする |
| `chatMessageForFinishedCraftingJobs` | クライアント | リクエストしたジョブが完了したときのメッセージ |
| `showPlacementPreview` | クライアント | パーツや外装を設置する前の[プレビュー](../ae2-mechanics/cable-subparts.md) |
