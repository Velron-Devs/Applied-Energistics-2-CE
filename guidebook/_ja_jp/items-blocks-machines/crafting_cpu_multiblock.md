---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: CPUマルチブロックのクラフト(ストレージ、並列プロセッサ、モニター、ユニット)
  icon: 1k_crafting_storage
  position: 210
categories:
- devices
item_ids:
- ae2:1k_crafting_storage
- ae2:4k_crafting_storage
- ae2:16k_crafting_storage
- ae2:64k_crafting_storage
- ae2:256k_crafting_storage
- ae2:crafting_accelerator
- ae2:dense_crafting_accelerator
- ae2:hyperdense_crafting_accelerator
- ae2:quantum_crafting_accelerator
- ae2:interstellar_crafting_accelerator
- ae2:crafting_monitor
- ae2:crafting_unit
---

# クラフトCPU

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/crafting_cpus.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<Row>
  <BlockImage id="1k_crafting_storage" scale="4" />

  <BlockImage id="crafting_accelerator" scale="4" />

  <BlockImage id="crafting_monitor" scale="4" />

  <BlockImage id="crafting_unit" scale="4" />
</Row>

クラフトCPUはクラフトリクエスト/ジョブを管理します。複数のステップを含むクラフトジョブの実行中に中間材料を保管し、ジョブの規模や完了速度にある程度影響します。詳細については、[自動クラフト](../ae2-mechanics/autocrafting.md)を参照してください。

各クラフトCPUは1つのリクエストまたはジョブを処理するため、計算プロセッサと256個の滑らかな石の両方を一度にリクエストする場合は、2つのCPUマルチブロックが必要です。

プレイヤーからのリクエスト、自動化(エクスポートバスとインターフェース)からのリクエスト、またはその両方を処理するように設定できます。

右クリックすると、クラフトステータスUIが表示され、CPUが処理しているクラフトジョブの進行状況を確認できます。

## 設定

*   CPUは、プレイヤーからのリクエストのみ、自動化(<ItemLink id="crafting_card" />を入れた<ItemLink id="export_bus" />など)からのリクエストのみ、またはその両方を受け付けるように設定できます。

## 構築

クラフトCPUは複数のブロックで構成されており、隙間のない完全な直方体でなければなりません。それらはいくつかのコンポーネントで構成されています。

各CPUには少なくとも1つのクラフトストレージブロックが含まれている必要があります(実際、実行可能な最小のCPUは1kクラフトストレージ1つだけです)。

# クラフトユニット

<BlockImage id="crafting_unit" scale="4" />

(オプション)クラフトユニットは、他のコンポーネントが足りない場合に、CPU内のスペースを埋めて直方体にするためのものです。他のコンポーネントの基本材料でもあります。

<RecipeFor id="crafting_unit" />

# クラフトストレージ

<Row>
  <BlockImage id="1k_crafting_storage" scale="4" />

  <BlockImage id="4k_crafting_storage" scale="4" />

  <BlockImage id="16k_crafting_storage" scale="4" />

  <BlockImage id="64k_crafting_storage" scale="4" />

  <BlockImage id="256k_crafting_storage" scale="4" />
</Row>

(必須)クラフトストレージは、すべての標準セルサイズ(1k、4k、16k、64k、256k)で利用できます。これらはクラフトに関係する材料と中間材料を保管するため、CPUがより多くの材料を使ったクラフト作業を処理するには、より大きなストレージまたはより多くのストレージが必要になります。

<Column>
  <Row>
    <RecipeFor id="1k_crafting_storage" />

    <RecipeFor id="4k_crafting_storage" />

    <RecipeFor id="16k_crafting_storage" />
  </Row>

  <Row>
    <RecipeFor id="64k_crafting_storage" />

    <RecipeFor id="256k_crafting_storage" />
  </Row>
</Column>

# 並列クラフトユニット

<BlockImage id="crafting_accelerator" scale="4" />

(オプション)並列クラフトプロセッサを使用すると、CPUの動作が高速化され、システムが<ItemLink id="pattern_provider" />から材料バッチをより頻繁に送信できるようになります。これにより、処理速度が速いマシンに追いつくことができます。この例としては、パターンプロバイダーが<ItemLink id="molecular_assembler" />に囲まれている場合、単一の組立機が処理できるよりも速く材料を送信できるため、周囲の組立機の間で材料のバッチを分散できます。

複雑なレシピの中には、本棚を作るために板と本を同時に作るなど、並行して実行できる複数のステップがあるものもあります。クラフトステータス画面(CPUを右クリックするか、[ターミナル](terminals.md)のハンマーアイコンで表示)では、これらの手順はすべて「スケジュール済み」として表示されます。追加の並列プロセッサごとに、これらのステップを1つ以上並列に実行できます(したがって、「クラフト」として表示されます)。ただし、これはそれほど重要ではありません。なぜなら、通常、レシピには並列に実行できる可能性のあるステップよりも、純粋に挿入速度のために並列プロセッサが多くなるからです。

<RecipeFor id="crafting_accelerator" />

段階別の並列クラフトユニットは、1つのブロックで何個分もの働きをします:

<Row>
  <BlockImage id="dense_crafting_accelerator" scale="3" />

  <BlockImage id="hyperdense_crafting_accelerator" scale="3" />

  <BlockImage id="quantum_crafting_accelerator" scale="3" />

  <BlockImage id="interstellar_crafting_accelerator" scale="3" />
</Row>

| ユニット | 並列クラフトユニット換算 |
| --- | --- |
| 濃縮 | 10 |
| 超濃縮 | 40 |
| 量子 | 70 |
| 星間 | 200 |

<RecipeFor id="dense_crafting_accelerator" />

<RecipeFor id="hyperdense_crafting_accelerator" />

<RecipeFor id="quantum_crafting_accelerator" />

<RecipeFor id="interstellar_crafting_accelerator" />

# クラフトモニター

<BlockImage id="crafting_monitor" scale="4" />

(オプション)クラフトモニターには、CPUが現在処理しているジョブが表示されます。<ItemLink id="color_applicator" />を使用して画面に色を付けることができます。

<RecipeFor id="crafting_monitor" />
