---
navigation:
  parent: example-setups/example-setups-index.md
  title: 水への投入の自動化
  icon: fluix_crystal
---

# 水への投入レシピの自動化

これは<ItemLink id="pattern_provider" />を使用するため、[自動クラフト](../ae2-mechanics/autocrafting.md)のセットアップに統合されることを意図していることに注意してください。

一部のレシピでは、アイテムを水に投げ込む必要(ただし、同様の設定を使用してアイテムを他の場所に投げ込むこともできます)があります。これは、<ItemLink id="formation_plane" />、<ItemLink id="annihilation_plane" />、およびいくつかのサポートインフラストラクチャ(基本的には2つの変更された[パイプサブネット](pipe-subnet.md))を使用して自動化できます。

このセットアップは、[チャージャーの自動化](charger-automation.md)と組み合わせて使用​​し、<ItemLink id="charged_certus_quartz_crystal" />を提供することを目的としています。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/throw_in_water.snbt" />

<BoxAnnotation color="#dddddd" min="2 0 1" max="3 1 2">
        (1)パターンプロバイダー: 関連する処理パターンを含むデフォルト構成です。

        ![フルーシュパターン](../assets/diagrams/fluix_pattern_small.png)
        ![傷ついた芽生えたパターン](../assets/diagrams/flawed_budding_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1.7 0 1" max="2 1 2">
        (2)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 .7 1" max="2 1 2">
        (3)形成プレーン: 入力をアイテムとしてドロップするように設定します。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 2 1" max="2 2.3 2">
        (4)消滅プレーン: 設定するためのGUIはありません。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 1 1" max="3 1.3 2">
        (5)ストレージバス: パターンの出力にフィルタリング
        <Row><ItemImage id="fluix_crystal" scale="2" /><BlockImage id="flawless_budding_quartz" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="3.9 0.5 1.5" color="#00ff00">
        メインネットワークとチャージャーの自動化へ
        <GameScene zoom="3" background="transparent">
          <ImportStructure src="../assets/assemblies/charger_automation.snbt" />
          <IsometricCamera yaw="195" pitch="30" />
        </GameScene>
    </DiamondAnnotation>

  <IsometricCamera yaw="180" pitch="0" />
</GameScene>

## 設定とパターン

* <ItemLink id="pattern_provider" /> (1)はデフォルト設定になっており、関連する<ItemLink id="processing_pattern" />
  * <ItemLink id="fluix_crystal" />については、JEI/REIのデフォルトのレシピで問題ありません:

    ![フルーシュパターン](../assets/diagrams/fluix_pattern.png)

  * <ItemLink id="flawed_budding_quartz" />の場合、おそらく<ItemLink id="quartz_block" />から直接作成するのが最善です。これにより、1つのレシピの入力が別のレシピの出力になり、ストレージバスがフィルタリングできなくなるという問題が回避されます。

    ![傷ついた芽生えたパターン](../assets/diagrams/flawed_budding_pattern.png)

* <ItemLink id="interface" /> (2)はデフォルトの設定です。
* <ItemLink id="formation_plane" /> (3)は入力をアイテムとしてドロップするように設定されています。
* <ItemLink id="annihilation_plane" /> (4)にはGUIがないため、設定できません。
* <ItemLink id="storage_bus" /> (5)はパターンの出力にフィルタリングされます。

## 仕組み

1.  <ItemLink id="pattern_provider" />は、緑色のサブネット上の<ItemLink id="interface" />に材料を送信します。
2.  インターフェース(デフォルトでは何も保存しないように設定)は、そのコンテンツを[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に送信しようとします
3.  緑色のサブネット上の唯一のストレージは<ItemLink id="formation_plane" />で、受け取ったアイテムを水中に落とします。
4.  橙色のサブネット上の<ItemLink id="annihilation_plane" />は、ドロップされたばかりのアイテムを拾おうとしますが、パターンプロバイダー(橙色のサブネット上の唯一のストレージ)の上にある<ItemLink id="storage_bus" />が、可能なクラフトの結果のみを受け入れるようにフィルタリングされているため、拾うことができません。
5.  アイテムはワールド内で変換されます。
6.  ストレージバスにアイテムを保管できるようになったため、消滅プレーンは前方のアイテムを拾うことができるようになりました。
7.  ストレージバスは結果のアイテムをパターンプロバイダーに保存し、ネットワークに返します。
