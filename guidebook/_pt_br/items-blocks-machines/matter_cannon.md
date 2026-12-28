---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Canhão de Matéria
  icon: matter_cannon
  position: 410
categories:
- tools
item_ids:
- ae2:matter_cannon
---

# O Canhão de Matéria

<ItemImage id="matter_cannon" scale="4" />

O canhão de matéria é um canhão eletromagnético portátil que dispara itens pequenos como projéteis, por exemplo
<ItemLink id="matter_ball" /> e pepitas de metal. O dano depende do item disparado: itens "mais pesados", como pepitas
de ouro (10 de dano), causam mais dano do que itens leves, como bolas de matéria (2 de dano). Ele consome uma energia
base de 1600 AE por disparo.

Quando a opção de configuração "matterCannonBlockDamage" está como true, o canhão quebra blocos dependendo da dureza
deles e do dano da munição.

Sua energia pode ser recarregada em um <ItemLink id="charger" />.

Os canhões de matéria funcionam como [células de armazenamento](storage_cells.md), e o compartimento de munição deles é
preenchido com mais facilidade colocando o canhão no espaço de célula de armazenamento de um <ItemLink id="chest" />

## Melhorias

Os canhões de matéria aceitam as seguintes [melhorias](upgrade_cards.md), inseridas por meio de uma
<ItemLink id="cell_workbench" />:

*   <ItemLink id="fuzzy_card" /> permite que a célula seja particionada por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="inverter_card" /> muda o filtro de lista de permissão para lista de bloqueio
*   <ItemLink id="speed_card" /> aumenta a energia usada em cada disparo, fazendo com que ele tenha mais potência.
*   <ItemLink id="void_card" /> destrói os itens inseridos se a célula estiver cheia. Não se esqueça de particionar
    isto!
*   <ItemLink id="energy_card" /> para aumentar a capacidade da bateria

## Receita

<RecipeFor id="matter_cannon" />
