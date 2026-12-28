---
navigation:
  parent: example-setups/example-setups-index.md
  title: チャージャーの自動化
  icon: charger
---

# チャージャーの自動化

これは<ItemLink id="pattern_provider" />を使用するため、[自動クラフト](../ae2-mechanics/autocrafting.md)のセットアップに統合されることを意図していることに注意してください。<ItemLink id="charger" />単体で自動化したいだけの場合は、ホッパーやチェストなどを使用します。

<ItemLink id="charger" />の自動化はかなり簡単です。<ItemLink id="pattern_provider" />が材料をチャージャーに送信し、次に[パイプサブネット](pipe-subnet.md)または他のアイテムパイプが結果をプロバイダーに送信します。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/charger_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1)パターンプロバイダー：関連する処理パターンを含むデフォルト構成です。チャージャーにも電力を供給します。

        ![チャージャーパターン](../assets/diagrams/charger_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 0" max="1 1.3 1">
        (2)インポートバス: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (3)ストレージバス: デフォルトの設定で。
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="pattern_provider" />
  (1)は、関連する<ItemLink id="processing_pattern" />とともにデフォルト設定になっています。また、これは[ケーブル](../items-blocks-machines/cables.md)のように動作するため、<ItemLink id="charger" />に[エネルギー](../ae2-mechanics/energy.md)も提供します。
  
    ![チャージャーパターン](../assets/diagrams/charger_pattern.png)

* <ItemLink id="import_bus" /> (2)はデフォルトの設定です。
* <ItemLink id="storage_bus" /> (3)はデフォルトの設定です。

## 仕組み

1. <ItemLink id="pattern_provider" />は、材料を<ItemLink id="charger" />に送信します。
2. チャージャーが充電機能を実行します。
3. 緑色のサブネット上の<ItemLink id="import_bus" />は、チャージャーから結果を取り出し、それを[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に保存しようとします。
4. 緑のサブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、結果のアイテムをパターンプロバイダーに保存し、メインネットワークに返します。
