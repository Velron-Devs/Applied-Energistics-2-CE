---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ターミナル
  icon: crafting_terminal
  position: 210
categories:
- devices
item_ids:
- ae2:terminal
- ae2:crafting_terminal
- ae2:pattern_encoding_terminal
- ae2:pattern_access_terminal
---

# ターミナル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/terminals.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<ItemLink id="pattern_provider" />、<ItemLink id="import_bus" />、<ItemLink id="storage_bus" />などがAE2ネットワークがワールドとやり取りする主な方法ですが、ターミナルはAE2ネットワークが
*あなた*とやり取りする主な方法です。機能の異なるいくつかのバリエーションがあります。

ターミナルは、取り付けられている[ケーブル](cables.md)の色を継承します。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

## ターミナルの配置

ターミナルは、誰かが最初に配置する[サブパーツ](../ae2-mechanics/cable-subparts.md)になることが多いため、間違ってターミナルを逆向きに配置することがよくあります。何をすべきか、何をすべきでないかの例を以下に示します:

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/terminal_placement.snbt" />
  <IsometricCamera yaw="195" pitch="30" />

  <LineAnnotation color="#ff3333" from="2.5 .5 .5" to="4.5 2.5 .5" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="2.5 2.5 .5" to="4.5 .5 .5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="-.5 2.5 .5" to="1 .5 .5" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1 .5 .5" to="1.5 1 .5" alwaysOnTop={true} thickness="0.05"/>
</GameScene>

ターミナルとエネルギーアクセプターはまだありますが、ターミナルが正しい向きで実際にネットワークに接続され、すべてがより小さなスペースに収まるようになりました。

<a name="terminal-ui"></a>

# ターミナルの検索

検索ボックスでは正規表現を使えるので、例えば「gtceu:.*ore」と入力すると、GregTechのすべての鉱石を検索できます。正規表現の学習は、読者への課題とします。

# ターミナル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

基本的なターミナルで、[ネットワークのストレージ](../ae2-mechanics/import-export-storage.md)の内容を表示およびアクセスしたり、[自動クラフト](../ae2-mechanics/autocrafting.md)設定からリクエストしたりできます。

## UI

基本的なターミナルのUIにはいくつかのセクションがあります

中央のセクションからは、ネットワークのストレージにアクセスできます。物を入れたり取り出したりできます。マウス/キーのショートカットはいくつかあります:

*   左クリックで1スタック、右クリックで半スタックを取り出します。
*   アイテムや流体などが[自動クラフト](../ae2-mechanics/autocrafting.md)可能な場合、「ブロックを選択」(通常は中クリック)に割り当てしたものは何でも、クラフトする量を指定するUIが表示されます。また、`3*64/2`のような数式を入力することや、`=32`と入力して、ストレージ内のアイテム数が32に達するのに必要な数だけアイテムを作成することもできます。
*   Shiftキーを押しつづけると、表示されているアイテムがその場で固定され、数量が変更されたり、新しいアイテムがシステムに入力されたりしても、アイテムが再編成されなくなります。
*   バケツなどの流体容器を持って右クリックすると流体を預け入れ、空の流体容器を持ってターミナル内の流体を左クリックすると流体を取り出します。

左側のセクションには、次の設定ボタンがあります:

*   名前、Mod、数量などのさまざまな属性で並び替え
*   保存済み、クラフト可能、またはその両方を表示します
*   アイテム、流体、またはその両方を表示します
*   並び替え順を変更
*   詳細なターミナル設定ウィンドウを開く
*   ターミナルUIの高さを変更する

右側には<ItemLink id="view_cell" />用のスロットがあります。

中央セクションの右上(ハンマーボタン)をクリックすると、[自動クラフト](../ae2-mechanics/autocrafting.md)のステータスUIが表示され、自動クラフトの進行状況と各[クラフトCPU](crafting_cpu_multiblock.md)の動作を確認できます。

## レシピ

<RecipeFor id="terminal" />

<a name="crafting-terminal-ui"></a>

# クラフトターミナル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/crafting_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

クラフトターミナルは通常のターミナルと似ており、設定やセクションはすべて同じですが、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)から自動的に補充されるクラフトグリッドが追加されています。出力をShiftキーを押しながらクリックするときは注意してください。

できるだけ早くターミナルをクラフトターミナルにアップグレードする必要があります。

## UI

クラフトターミナルは通常のターミナルと同じUIを持ちますが、中央にクラフトグリッドが追加されています。

クラフトグリッドの中身をネットワークストレージまたはインベントリに戻すボタンが、さらに2つあります。

## レシピ

<RecipeFor id="crafting_terminal" />

<a name="pattern-encoding-terminal-ui"></a>

# パターンエンコーディングターミナル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/pattern_encoding_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

パターンエンコーディングターミナルは、通常のターミナルと似ており、設定とセクションはすべて同じですが、[パターン](patterns.md)エンコーディングインターフェースが追加されています。クラフトターミナルのUIに似ていますが、このクラフトグリッドでは実際にはクラフトを行いません。

クラフトターミナルに加えて、これらのいずれかを用意する必要があります。

## UI

パターンエンコーディングターミナルのUIは通常のターミナルと同じですが、[パターン](patterns.md)をエンコードするための画面が追加されています。

パターンエンコーディングインターフェースにはいくつかのセクションがあります:

<ItemLink id="blank_pattern" />を挿入するためのスロットです。

パターンをエンコードするための大きな矢印。

エンコード済みパターン用のスロット。エンコード済みのパターンを編集するには、このスロットに入れてから「エンコード」の矢印をクリックします。

右側の4つのタブで、エンコードするパターンの種類を切り替えます

*   クラフト
*   処理
*   鍛冶台
*   石切台

中央のUIは、エンコードするパターンの種類に応じて変化します:

*   クラフトモードの場合:
    *   レシピを作成するには、材料を左クリックするか、JEI/REIからドラッグします。右クリックして材料を削除します。
    *   代替を有効にすると、どの種類の板材からでも棒をクラフトする、といったことができます。これは絶対に必要な場合にのみ使用してください。
    *   流体の代替により、流体入りバケツの代わりに保存されている流体を使用できます。
    *   JEI/REIレシピ画面からパターンを直接エンコードすることもできます。

*   処理モードの場合:
    * レシピの入力と出力を指定するには、JEI/REI材料を左クリックまたは右クリックするか、ドラッグします。
    * 流体コンテナ(バケツや流体タンクなど)を右クリックすると、バケツやタンクのアイテムの代わりにその流体が材料として設定されます。
    * スタックを保持している場合、左クリックするとスタック全体が配置され、右クリックすると1つのアイテムが配置されます。既存の材料スタックを左クリックするとスタック全体が削除され、右クリックするとスタックが1つ減ります。「ブロック選択」に割り当てたキー/ボタン(通常は中クリック)を使うと、アイテムや流体の数量を正確に指定できます。
    * 出力スロットには、プライマリ出力と、自動クラフトアルゴリズムに知らせたいセカンダリ出力用のスペースがあります。
    * 入力スロットも出力スロットもスクロールするので、最大81種類の材料と26種類の副産物を設定できます。
    * JEI/REIレシピ画面からパターンを直接エンコードすることもできます。

*   鍛冶モードと石切モードのUIは、それぞれ鍛冶台と石切台と同じように使えます。

## レシピ

<RecipeFor id="pattern_encoding_terminal" />

<a name="pattern-access-terminal-ui"></a>

# パターンアクセスターミナル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/pattern_access_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

パターンアクセスターミナルは、次のような問題を解決します:
<ItemLink id="pattern_provider" />と<ItemLink id="molecular_assembler" />が密集したタワーでは、新しいパターンを入れるためにプロバイダーに直接触れることができません。それに、[パターン](patterns.md)を入れるためだけに拠点を横断するのは面倒かもしれません。パターンアクセスターミナルを使うと、ネットワーク上のすべてのパターンプロバイダーにアクセスできます。

## UI

このターミナルは他のすべてのターミナルとは異なるUIを持っています。

ターミナルの高さと表示するパターンプロバイダーの設定があります。

ターミナル内の各行は、特定のパターンプロバイダーに対応します。

ターミナル内のパターンプロバイダーは、接続先のブロック、または(<ItemLink id="name_press" />や金床で)付けた名前ごとに並べ替えられ、グループ化されます。

## レシピ

<RecipeFor id="pattern_access_terminal" />
