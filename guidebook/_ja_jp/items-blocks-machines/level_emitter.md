---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: レベルエミッター
  icon: level_emitter
  position: 220
categories:
- devices
item_ids:
- ae2:level_emitter
- ae2:energy_level_emitter
---

# レベルエミッター

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/level_emitter.snbt" />
</GameScene>

レベルエミッターは、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)内のアイテムの量に応じてレッドストーン信号を発します。

ネットワークに保存されている[エネルギー](../ae2-mechanics/energy.md)に応じてレッドストーン信号を発するバージョンもあります。

アイテムや流体は、実際にそのアイテムを持っていなくても、JEI/REIからスロットにドラッグできます。

流体コンテナ(バケツや流体タンクなど)を右クリックすると、バケツやタンクのアイテムではなく、その流体がフィルターとして設定されます。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

他の[デバイス](../ae2-mechanics/devices.md)とは異なり、レベルエミッターには[チャンネル](../ae2-mechanics/channels.md)は必要ありません。

## 設定

*   レベルエミッターは、「以上/等しい」または「以下」モードに設定できます。
*   <ItemLink id="crafting_card" />を挿入すると、「アイテムの作成中にレッドストーンを放出する」または「アイテムを作成するためにレッドストーンを放出する」に設定できます。

## アップグレード

レベルエミッターは次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="fuzzy_card" />はエミッターがダメージレベルでフィルタリングしたり、アイテムNBTを無視したりできるようにします
*   <ItemLink id="crafting_card" />はクラフト機能を有効にします

## クラフト機能

<ItemLink id="crafting_card" />が挿入されると、エミッターはクラフトモードに切り替わります。

これにより、次の2つのオプションが有効になります:

最初のオプション「アイテムの作成中にレッドストーンを放出する」では、[自動作成](../ae2-mechanics/autocrafting.md)が<ItemLink id="pattern_provider" />を通じて特定のアイテムを作成している間、エミッターがレッドストーン信号を放出します。これは、実際に使用されているときにのみ、電力を大量に消費する特定の自動化設定をオンにするのに便利です。

2番目のオプション「レッドストーンを放出してアイテムを作成する」は、出力が保証されるのではなく、出力を作成する可能性があるだけの無限農場や自動化設定などの特定の使用例に非常に役立ちます。この設定は、エミッターのフィルタースロットにあるアイテムに対して、[自動クラフト](../ae2-mechanics/autocrafting.md)が使用する仮想[パターン](patterns.md)を作成します。(正しく機能させるには、同じアイテムの実際のパターンが<ItemLink id="pattern_provider" />に**存在してはなりません**)

この「パターン」は、材料を定義したり、気にしたりしません。そこには「このレベルエミッターからレッドストーンを放出すると、MEシステムは近い将来または遠い将来のある時点でこのアイテムを受け取ります」とだけ書かれています。これは通常、材料を必要としない無限生産の農場のオン/オフを切り替えたり、(標準の自動クラフトでは扱えない)[再帰レシピを処理するシステム](../example-setups/recursive-crafting-setup.md)を起動したりするために使います。例えば、丸石を複製するマシンがある場合の「丸石1個
= 丸石2個」のようなレシピです。

## レシピ

<RecipeFor id="level_emitter" />

<RecipeFor id="energy_level_emitter" />
