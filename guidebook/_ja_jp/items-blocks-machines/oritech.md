---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Oritechの機械
  icon: me_dock
  position: 222
categories:
- devices
item_ids:
- ae2:me_dock
- ae2:me_pattern_provider_addon
- ae2:me_interface_addon
- ae2:me_pattern_core
- ae2:me_interface_core
---

# Oritechの機械

Oritechを導入すると、その機械をMEネットワークに参加させられます。方法は2つあり、ドックの先にアドオンを付けるか、マルチブロックの中に機械コアを入れます。

## MEドックとアドオン

1. <ItemLink id="me_dock" />を機械のアドオン位置に置き、機械を右クリックしてアドオンを検出させます。
2. ドックにMEケーブルをつなぎます。
3. パターンプロバイダーまたはインターフェースのアドオンを、機械のアドオンにつなげるか、ドックに隣接させて置きます。

ドックとそのアドオンすべてで、使うチャンネルは合わせて1つです。アドオン自体にケーブルはつながりません。

<ItemLink id="me_pattern_provider_addon" />は、処理パターンを9つ保持します。材料は機械の入力スロットと入力タンクにだけ入ります。

<ItemLink id="me_interface_addon" />は、設定したアイテムと液体を機械の中に補充し続けます。クラフトカードとファジーカードを使えます。

## ME機械コア

<ItemLink id="me_pattern_core" />と<ItemLink id="me_interface_core" />は機械コアの代わりになり、品質はOritechの最高のコアと同じです。アドオンと同じように働き、ドックは不要です。機械が組み上がったら、コアのどの面にでもケーブルをつなげます。コア1つにつき1チャンネルを使います。右クリックで画面を開きます。

## 成果物

プロバイダーとインターフェースには、機械の成果物をネットワークに戻すボタンがあります。初期設定で有効です。クラフトを完了させるには、プロバイダーでこれを有効にするか、別の方法で成果物を回収する必要があります。

1スタック移動するごとに、機械のエネルギーを少し使います。初期値は20 RFです。AE2の設定の`oritech`で始まる項目の1つです。
