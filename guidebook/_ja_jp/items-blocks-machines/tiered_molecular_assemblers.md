---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 段階別の分子組立機
  icon: dense_molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:dense_molecular_assembler
- ae2:hyperdense_molecular_assembler
- ae2:quantum_molecular_assembler
- ae2:interstellar_molecular_assembler
---

# 段階別の分子組立機

<Row>
  <BlockImage id="dense_molecular_assembler" scale="4" />
  <BlockImage id="hyperdense_molecular_assembler" scale="4" />
  <BlockImage id="quantum_molecular_assembler" scale="4" />
  <BlockImage id="interstellar_molecular_assembler" scale="4" />
</Row>

<ItemLink id="molecular_assembler" />と同じですが、1つのブロックで多くのクラフトジョブを同時に行います。

| 分子組立機 | 同時に行うジョブ |
| ------------ | ------------ |
| Dense        | 10           |
| Hyperdense   | 40           |
| Quantum      | 70           |
| Interstellar | 200          |

ネットワークの電力と、パターンと材料を送る<ItemLink id="pattern_provider" />(種類は問いません)が隣に必要です。完成品は材料が来た面に戻ります。
パターンを手で入れることはできません。

<ItemLink id="speed_card" />を5枚まで入れられ、ジョブごとの速度と消費電力は通常の分子組立機と同じです。画面にはジョブが1つずつ表示されます。
矢印またはマウスホイールで切り替え(Shiftを押すと10ずつ)、3つ目のボタンで次の動作中のジョブに移動します。壊すと、中の材料と完成品をドロップします。

## レシピ

各段階は1つ前の段階からクラフトします。Denseは通常の分子組立機からクラフトします。

<RecipeFor id="dense_molecular_assembler" />

<RecipeFor id="hyperdense_molecular_assembler" />

<RecipeFor id="quantum_molecular_assembler" />

<RecipeFor id="interstellar_molecular_assembler" />
