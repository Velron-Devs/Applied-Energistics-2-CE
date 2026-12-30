---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: コンクラーベ
  icon: conclave_throne
  position: 420
categories:
- tools
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_zagan
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
---

# コンクラーベ

コンクラーベはゴエティアの悪魔を呼び出します。悪魔は、生贄と定期的な[モブの魂](mob_souls.md)の貢ぎ物と引き換えに、ネットワーク全体に仕えます。

## 祭壇

中央に<ItemLink id="conclave_throne" />を置き、側面か上面からネットワークに接続します。エネルギーは必要ですが、チャンネルは不要です。床は玉座の1ブロック下に<ItemLink id="conclave_stone" />で作り、柱は<ItemLink id="conclave_pillar" />を積んで上にろうそく（色は自由）を置きます。
- **公爵と総裁**：5×5の床と、四隅に高さ2の柱。
- **王**：7×7の床と、四隅と各辺の中央に高さ3の柱。

<OptionalSection modId="occultism">
  <RecipeFor id="conclave_stone" />

  <RecipeFor id="conclave_pillar" />

  <RecipeFor id="conclave_throne" />
</OptionalSection>

## 契約

印を持って玉座を右クリックし、悪魔を選びます。画面には、ネットワークに必要な生贄と足りないものが表示されます。

悪魔は1分ごとに魂を8個、王なら32個取ります。毎回モブを1種類選び、画面に表示します。その魂がなければ、好む他のモブの魂を2倍取ります。それも足りなければ去ります。祭壇が壊れたときや印を取ったときも去ります。もう一度呼ぶには、生贄がすべて必要です。

ネットワークには王1人と、公爵か総裁2人まで同時に呼べます。同じ悪魔は1人だけです。ネットワークにエネルギーがない間、契約は止まります。

| 悪魔 | 力 |
|---|---|
| <ItemLink id="sigil_paimon" /> | 王。作業台のどのレシピもパターンなしで注文できます。自分のパターンが優先されます。何種類かのアイテムを使えるレシピでは、足りない分は最初の種類（オークの板材など）だけで作られます |
| <ItemLink id="sigil_belial" /> | 王。ネットワークのチャンネルが無限になります |
| <ItemLink id="sigil_zagan" /> | 王。ネットワークに入る原石と鉱石が精錬され、2倍になります |
| <ItemLink id="sigil_bune" /> | 公爵。セルなしで何でもいくらでも入る宝物庫です。悪魔がいる間だけ使えます。玉座を壊しても中身は残ります |
| <ItemLink id="sigil_glasya_labolas" /> | 総裁。魂の祭壇の範囲が4ブロック広がり、魂が2倍になり、エネルギーを使いません |
| <ItemLink id="sigil_marbas" /> | 総裁。パターンプロバイダーに隣接する機械が2倍速で動きます。スポナーなど、ブロックタグ`ae2:marbas_ignores`のものは除きます |

<OptionalSection modId="occultism">
  <RecipeFor id="sigil_paimon" />

  <RecipeFor id="sigil_belial" />

  <RecipeFor id="sigil_zagan" />

  <RecipeFor id="sigil_bune" />

  <RecipeFor id="sigil_glasya_labolas" />

  <RecipeFor id="sigil_marbas" />
</OptionalSection>
