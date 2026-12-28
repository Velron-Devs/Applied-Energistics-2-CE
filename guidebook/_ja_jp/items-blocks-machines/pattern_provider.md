---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: パターンプロバイダー
  icon: pattern_provider
  position: 210
categories:
- devices
item_ids:
- ae2:pattern_provider
- ae2:cable_pattern_provider
- ae2:mega_pattern_provider
- ae2:cable_mega_pattern_provider
---

# パターンプロバイダー

<Row gap="20">
<BlockImage id="pattern_provider" scale="8" />
<BlockImage id="pattern_provider" p:push_direction="up" scale="8" />
<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_pattern_provider.snbt" />
</GameScene>
</Row>

パターンプロバイダーは、[自動クラフト](../ae2-mechanics/autocrafting.md)システムがワールドとやり取りする主な方法です。これらは[パターン](patterns.md)内の材料を隣接するインベントリに送信し、アイテムをそこに挿入してネットワークに挿入することができます。多くの場合、<ItemLink id="import_bus" />を使用してマシンの出力をネットワークに取り込む代わりに、マシンの出力を近くのパターンプロバイダー(多くの場合、材料を送信したプロバイダー)にパイプで戻すことで、チャンネルを節約できます。

注目すべきは、クラフトCPUの[クラフトストレージ](crafting_cpu_multiblock.md#クラフトストレージ)から材料を直接送信するため、実際には材料がインベントリに含まれておらず、そこからパイプ出力できないことです。プロバイダーを別のインベントリ(樽など)に送信し、そこからパイプする必要があります。

また、プロバイダーはすべての材料を一度に送信する必要があり、半分ずつ送信することはできないことにも注意してください。これは活用すると便利です。

パターンプロバイダーは、[サブネット](../ae2-mechanics/subnetworks.md)上のインターフェースと特別なやり取りを行います。インターフェースが変更されていない場合(リクエストスロットに何もない場合)、プロバイダーはインターフェースを完全にスキップしてそのサブネットの[ストレージ](../ae2-mechanics/import-export-storage.md)に直接送信します。インターフェースをスキップしてレシピバッチで埋め込まず、さらに重要な点として、マシンにスペースができるまで次のバッチを挿入しません。これはブロッキングモードで正しく機能し、プロバイダーはインターフェースのスロットではなく、マシンのスロットで原料を監視します。

たとえば、このセットアップでは、製錬する物と燃料の両方がかまど内の対応するスロットに直接押し込まれます。これを使用して、マシンの複数の側面、または複数のマシンにパターンを提供できます。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/furnace_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1)パターンプロバイダー: ケルタスクォーツレンチを使用した方向バリエーションと関連する処理パターンです。

        ![鉄のパターン](../assets/diagrams/furnace_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (2)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="1.3 2 1">
        (3)ストレージバス#1: 石炭にフィルタリングします。
        <ItemImage id="minecraft:coal" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 2 0" max="1 2.3 1">
        (4)ストレージバス #2: 反転カードを使い、石炭をブラックリストに設定しています。
        <Row><ItemImage id="minecraft:coal" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

これは複数のマシンに提供する一般的な例です

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        インターフェース(フルブロックではなく、フラットである必要があります)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        ストレージバス
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        パターンで供給したい場所
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

同一のパターンを持つ複数のパターンプロバイダーがサポートされており、並行して動作します。

パターンプロバイダーは、すべての面に対してバッチをラウンドロビン方式で実行しようとし、接続されているすべてのマシンを並行して使用します。

## バリエーション

パターンプロバイダーには3つのバリエーションがあります:
通常、方向、フラット/[サブパーツ](../ae2-mechanics/cable-subparts.md)。これは、どの特定の側面に材料を送り、どの側面からアイテムを受け取り、どの側にネットワーク接続を提供するかに影響します。

* 通常のパターンプロバイダーは、すべての側面に材料を送くり、すべての側面から入力を受け取り、ほとんどのAE2マシンと同様に、すべての側面に[ネットワーク接続](../ae2-mechanics/me-network-connections.md)を提供するケーブルのように機能します。

* 方向のパターンプロバイダーは、通常のパターンプロバイダーで<ItemLink id="certus_quartz_wrench" />を使用して方向を変更することで作成されます。これらは、選択された側に材料を送信し、すべての側面から入力を受け取るだけで、特に選択された側で[ネットワーク接続](../ae2-mechanics/me-network-connections.md)を提供しません。これにより、サブネットワークを作成する場合に、ネットワークに接続せずにAE2マシンに送信できるようになります。

* フラットのパターンプロバイダーは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)であるため、同じケーブルに複数配置でき、コンパクトなセットアップが可能になります。これらは、方向パターンプロバイダーの選択された側と同様に動作し、パターンを提供し、入力を受け取り、その面では[ネットワーク接続](../ae2-mechanics/me-network-connections.md)を**提供しません**。

パターンプロバイダーは、作成グリッドで通常と平面の間で交換できます。

## 設定

パターンプロバイダーには、さまざまなモードがあります:

*   **ブロッキングモード**では、マシン内にすでに材料が入っている場合、プロバイダーが新しい材料のバッチを送信するのを止めます。
*   **クラフトロック**は、さまざまなレッドストーン条件下で、または前のクラフトの結果がその特定のパターンプロバイダーに挿入されるまで、プロバイダーをロックできます。
*   プロバイダーは<ItemLink id="pattern_access_terminal" />で表示または非表示にできます。

## 優先度

優先度は、GUIの右上にあるレンチをクリックして設定できます。同じアイテムに複数の[パターン](patterns.md)がある場合、ネットワークに優先度の高いパターンの要素がない限り、優先度の高いプロバイダーのパターンが優先度の低いプロバイダーのパターンよりも優先されます。

## よくある誤解

何らかの理由で、人々はこれを続けています。その理由はわかりませんが、役に立つことを願ってここに投稿します。(おそらく人々は、パターンプロバイダーもエクスポートすることを知らずに、<ItemLink id="export_bus" />がネットワークから出る唯一の方法だと考えているため、誤解しています)

これではあなたが望むことは起こりません。[ケーブル](cables.md)で述べたように、ケーブルはアイテムパイプではなく、内部インベントリを持たず、プロバイダーはケーブルに送信しません。

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_1.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        溶鉱炉ではありません
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

プロバイダーには送信する対象がないので、機能できません。ここで行っているのは、ケーブルのように動作して、<ItemLink id="export_bus" />をネットワークに接続するだけです。

プロバイダーは、<ItemLink id="export_bus" />に何をエクスポートするかを指示することもしません。エクスポートバスは、フィルターに入力したすべてのものをエクスポートするだけです。

ここで実際本質的に行ったことは次のとおりです:

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_2.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        溶鉱炉ではありません
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

実際に作成したいのは、パターンプロバイダーがパターンの内容を隣接するマシンにエクスポートできる次のようなものでしょう:

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_3.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        溶鉱炉ではありません
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

## 分子組立機で使用

<ItemLink id="molecular_assembler" />は基本的に他のマシンと同じです。挿入できるインベントリがあり、そのインベントリにあるものに対してアクションを実行し、多くのマシンと同様に、その結​​果を隣接するインベントリに送信します。したがって、他のマシンと同様にプロバイダーで使用する必要がありますが、次の点が1つ追加されます:

組立機は、組立機に直接挿入された<ItemLink id="crafting_pattern" />、<ItemLink id="smithing_table_pattern" />、または<ItemLink id="stonecutting_pattern" />から必要なパターンを取得できます。これは組み立てラインでは便利ですが、クラフトレシピごとに専用の組立機が必要になるのは面倒です。

したがって、パターンプロバイダーは組立機に対して特別な機能を備えており、パターンデータを材料とともに送信できます。この方法では、パターンプロバイダーの隣に組立機を配置するだけで、プロバイダーはすべてのクラフト、鍛冶、石切りのパターンに組立機を使用できます。

これは本当に簡単で、プロバイダーにパターンを入力するだけです:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/assembler_tower.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

*これには8つのプロバイダーがあり、これは単一の組立機、プロバイダー、または高密度以外のケーブルを介してルーティングできるチャンネルの最大数であることに注意してください。*

## MEGA Pattern Provider

<Row>
<BlockImage id="mega_pattern_provider" scale="4" />
<ItemImage id="cable_mega_pattern_provider" scale="4" />
</Row>

<ItemLink id="mega_pattern_provider" />は、2倍のスロットで同じことをします。最大18個のパターンを入れられます。

## レシピ

<RecipeFor id="pattern_provider" />

<RecipeFor id="cable_pattern_provider" />

<Recipe id="network/blocks/mega_pattern_provider" />

<RecipeFor id="cable_mega_pattern_provider" />
