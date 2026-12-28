---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Células de Energia
  icon: energy_cell
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:energy_cell
- ae2:dense_energy_cell
- ae2:mega_energy_cell
- ae2:creative_energy_cell
---

# Células de Energia

<Row gap="20">
  <BlockImage id="energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="dense_energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="mega_energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="creative_energy_cell" scale="8" />
</Row>

As células de energia dão a uma rede mais armazenamento de [energia](../ae2-mechanics/energy.md). Uma certa reserva de
energia ajuda a amortecer os picos de consumo quando grandes quantidades de itens são inseridas ou extraídas, e um
armazenamento de energia maior permite que a rede funcione enquanto não há geração de energia (como à noite, com painéis
solares) ou aguente o enorme consumo instantâneo de energia do [armazenamento espacial](../ae2-mechanics/spatial-io.md).

## Barras de preenchimento

<Row>
<BlockImage id="energy_cell" scale="4" p:fullness="0" />
<BlockImage id="energy_cell" scale="4" p:fullness="1" />
<BlockImage id="energy_cell" scale="4" p:fullness="2" />
<BlockImage id="energy_cell" scale="4" p:fullness="3" />
<BlockImage id="energy_cell" scale="4" p:fullness="4" />
</Row>

As barras na lateral de uma célula indicam quanta energia ela tem.

*   0 quando estiver abaixo de 25% de carga
*   1 quando estiver entre 25% e 50% de carga
*   2 quando estiver entre 50% e 75% de carga
*   3 quando estiver entre 75% e 99% de carga
*   4 quando estiver acima de 99% de carga

## Tipos de Célula

*   A <ItemLink id="energy_cell" /> pode armazenar 200k AE, e apenas uma deve bastar para a maioria dos casos,
    aguentando com facilidade os picos de energia do uso normal da rede.
*   A <ItemLink id="dense_energy_cell" /> pode armazenar 1.6M AE e serve para quando você quer manter uma rede com
    energia armazenada ou suportar o enorme consumo instantâneo de energia de grandes montagens de [armazenamento
    espacial](../ae2-mechanics/spatial-io.md).
*   A <ItemLink id="mega_energy_cell" /> pode armazenar 12.8M AE, tanto quanto 8 células densas.
*   A <ItemLink id="creative_energy_cell" /> é um item do modo criativo para testes, que fornece PODEEEER ILIMITADO ou
    sei lá o quê.

## Receitas

<Row>
  <RecipeFor id="energy_cell" />

  <RecipeFor id="dense_energy_cell" />

  <RecipeFor id="mega_energy_cell" />
</Row>
