---
navigation:
  parent: example-setups/example-setups-index.md
  title: 再帰的なクラフト
  icon: minecraft:netherite_upgrade_smithing_template
---

# 再帰的なクラフトのセットアップ

[自動クラフト](../ae2-mechanics/autocrafting.md)に記載されているように、自動クラフト計画アルゴリズムは、主な出力が入力の1つであるレシピを処理できません。たとえば、<ItemLink id="minecraft:netherite_upgrade_smithing_template" />の複製を処理できません。

1つの解決策は、<ItemLink id="level_emitter" />の機能を使用して[パターン](../items-blocks-machines/patterns.md)を装うことです。

これは、クラフトを継続的に実行する小さなセットアップをオンにするために使用されます。この場合、<ItemLink id="minecraft:netherite_upgrade_smithing_template" />を複製する設定を見ていきます。

<RecipeFor id="minecraft:netherite_upgrade_smithing_template" />

***

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/recursive_recipe_setup.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1)インターフェース: 必要な追加材料(ダイヤモンドとネザーラック)をストックするように設定します。
        <Row><ItemImage id="minecraft:diamond" scale="2" /> <ItemImage id="minecraft:netherrack" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 1 0.3" max="2.7 1.3 0.7">
        (2)レベルエミッター: 「ネザライト鍛冶型」で構成され、「アイテムを作成するためにレッドストーンを放出」に設定されています。
        <Row><ItemImage id="minecraft:netherite_upgrade_smithing_template" scale="2" /> <ItemImage id="crafting_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 0 0" max="2.3 1 1">
        インポートバス #1: インターフェースが保管しているアイテムにフィルタリングされます。レッドストーンカードが入っています。レッドストーンモードを「信号でアクティブ」に設定しました。
        <Row>
        <ItemImage id="minecraft:diamond" scale="2" />
        <ItemImage id="minecraft:netherrack" scale="2" />
        <ItemImage id="redstone_card" scale="2" />
        </Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 1" max="4 1.3 2">
        (4)ストレージバス #1: 他のストレージバスよりも高い優先度に設定します。非常に重要です。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 0 1" max="4 1 2">
        (5)分子組立機: 鍛冶型を複製するためのパターンが含まれています。

        ![パターン](../assets/diagrams/smithing_template_pattern_small.png)

        また、これを最初に構築するときに、手動で1つの鍛冶型が既に挿入されています。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        (6)インポートバス #2: デフォルトの設定で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 1" max="2 1 1.3">
        (7)ストレージバス #2: 「ネザライトの鍛冶型」にフィルタリングされます。他のストレージバスよりも低い優先度に設定します。
        <ItemImage id="minecraft:netherite_upgrade_smithing_template" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="0 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="15" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="interface" /> (1)は、追加で必要な材料であるダイヤモンドとネザーラックをストックするように設定されています。
* <ItemLink id="level_emitter" /> (2)は「ネザライトの鍛冶型」で構成され、「アイテムを作成するためにレッドストーンを放出する」に設定されています。
* 最初の<ItemLink id="import_bus" />
  (3)は、インターフェースがストックしているアイテムにフィルタリングされます。レッドストーンカードが入っています。レッドストーンモードは「信号でアクティブ」に設定されています。
* 最初の<ItemLink id="storage_bus" />
  (4)は、2番目のストレージバスよりも*高い*[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)に設定されています。
* <ItemLink id="molecular_assembler" /> (5)には、鍛冶型を複製するためのパターンがあり、1つの鍛冶型がすでに手動で挿入されています。

  ![パターン](../assets/diagrams/smithing_template_pattern.png)

* 2番目の<ItemLink id="import_bus" /> (6)はデフォルトの設定です。
* 2番目の<ItemLink id="storage_bus" />
  (7)は、「ネザライトの鍛冶型」にフィルタリングされます。最初のストレージバスよりも*低い*[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)を持ちます。

## 仕組み

1. <ItemLink id="level_emitter" />は、挿入された<ItemLink id="crafting_card" />と「アイテムをクラフトするためにレッドストーンを放出する」に設定されているために、[パターン](../items-blocks-machines/patterns.md)であるかのように動作します。したがって、「ネザライトの鍛冶型」は、[自動クラフト](../ae2-mechanics/autocrafting.md)に有効なものとして[ターミナル](../items-blocks-machines/terminals.md)に表示されます。
2. プレイヤーまたはシステム自体からそのアイテムをクラフトするリクエストを受信すると、レベルエミッターがオンになります。
3. 最初の<ItemLink id="import_bus" />はレベルエミッターによってアクティブ化され、<ItemLink id="interface" />に保管されている材料を取り出します。
4. ネットワーク上でこれらの材料を保存できる唯一の<ItemLink id="storage_bus" />は、組立機上のものです。
5. <ItemLink id="molecular_assembler" />は材料(すでに1つの鍛冶パターンが含まれています)を受け取り、クラフトを実行して2つの鍛冶パターンを生成します。
6. 2番目の<ItemLink id="import_bus" />は、鍛冶パターンを1つ抽出します。
7. 最初のストレージバスの優先度が高いため、その鍛造パターンは組立機に戻ります。
8. 2番目の<ItemLink id="import_bus" />は、鍛冶パターンを1つ抽出します。
9. 組立機は別の鍛冶パターンを受信できないため、2番目の鍛冶パターンは優先順位の低いストレージバスに送信され、インターフェースに挿入されます。
10. <ItemLink id="interface" />は、鍛冶パターンをストックするように設定されていないため、それをネットワークに挿入します。