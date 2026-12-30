---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ストレージMod用のMEコネクター
  icon: storage_bus
  position: 221
categories:
- devices
item_ids:
- ae2:me_toms_storage_connector
- ae2:me_sophisticated_storage_connector
- ae2:me_sophisticated_backpack_connector
- ae2:me_functional_storage_connector
---

# ストレージMod用のMEコネクター

インベントリごとに<ItemLink id="storage_bus" />を置く代わりに、1ブロックで壁一面のストレージをネットワークに加えます。MEケーブルをつなぐと、チャンネルを1つ使います。各コネクターは、対応するModが導入されている場合にのみ存在します。

| コネクター | マウントするもの |
| --- | --- |
| Tom's Storage | あらゆるインベントリ。ほかのインベントリやTom'sのトリムを通じてつながる |
| Sophisticated Storage | チェスト、樽、シュルカーボックス、コントローラー |
| Sophisticated Backpacks | 設置されたバックパック |
| Functional Storage | 引き出し、コントローラー、コントローラーのアクセスポイント |

## インベントリの検出

検出はコネクターの隣から始まり、そのModのインベントリとブロックを通じて、最大16ブロック先まで広がります。コントローラーは、検出がどこまで届いたかに関係なく、リンクされたすべてのストレージを加えます。

同じストレージが2回数えられることはありません。1つのコネクターだけがマウントし、接続されたコントローラーの先にあるストレージが個別にマウントされることもありません。MEネットワークのブロックは無視されます。

コネクターを右クリックすると、使用スロット、インベントリ、アイテムの種類の数が表示されます。同時に再検出も行うので、ストレージをリンクした後や、ブロック更新なしでブロックを変えた後に便利です。

コネクターは毎ティック動作せず、変化があったインベントリだけを読み直します。同じストレージにストレージバスも付けると、中身が2回数えられるので避けてください。

Fabricでは、Sophisticated Storage、Sophisticated Backpacks、Functional Storageの非公式移植版で動作します。

## 圧縮引き出し

Storage DrawersやFunctional Storageの圧縮引き出しは、中身を塊、インゴット、ブロックとして同時に表示します。自動クラフトはそれらが同じ在庫であることを把握しており、ストレージバス経由でも、2回分として計画することはありません。

## レシピ

鉄インゴット、MEストレージバス2つ、エンジニアリングプロセッサ、そして次のいずれかを2つ: Tom'sのインベントリコネクター、Sophisticated Storageのコントローラー、バックパック、Functional Storageのコントローラー。

<RecipeFor id="me_toms_storage_connector" />

<RecipeFor id="me_sophisticated_storage_connector" />

<RecipeFor id="me_sophisticated_backpack_connector" />

<RecipeFor id="me_functional_storage_connector" />

## 設定

範囲、検出の上限、消費電力、トリムだけでつなぐかどうか、除外するブロックの一覧は、`config/ae2-common.toml`の`connector`の項目です。ブロックタグ`ae2:inventory_connector_trims`と`ae2:inventory_connector_skip`で、検出が通り抜けるブロックと決して使わないブロックを決めます。
