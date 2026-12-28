---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminais de Gabinetes e de Filtros
  icon: drive_terminal
  position: 211
categories:
- devices
item_ids:
- ae2:drive_terminal
- ae2:filter_terminal
---

# Terminais de Gabinetes e de Filtros

Os dois são [subpartes de cabo](../ae2-mechanics/cable-subparts.md) que gerenciam outros dispositivos da rede a partir
de um só lugar, e os dois usam um [canal](../ae2-mechanics/channels.md). Eles também existem como [terminais sem
fio](wireless_terminals.md).

## ME Drive Terminal

<ItemImage id="drive_terminal" scale="4" />

Lista cada <ItemLink id="drive" /> da rede com seu nome, posição, prioridade e células. As células podem ser retiradas,
colocadas e trocadas sem ir até o gabinete. Use shift + clique em uma célula do seu inventário para colocá-la no
primeiro espaço livre. O campo de pesquisa procura por nomes de gabinetes, posições e nomes de células.

<RecipeFor id="drive_terminal" />

## ME Filter Terminal

<ItemImage id="filter_terminal" scale="4" />

Lista os filtros de todos os <ItemLink id="storage_bus" />, <ItemLink id="import_bus" />, <ItemLink id="export_bus" /> e
<ItemLink id="formation_plane" /> da rede, junto com o bloco para o qual cada um aponta.

* Clique em um espaço de filtro segurando algo para filtrar por isso; clique com o botão direito com um recipiente cheio
  para filtrar pelo conteúdo dele
* Clique com a mão vazia ou use shift + clique para limpar um espaço
* Clique na estrela para manter um dispositivo no topo da lista

<RecipeFor id="filter_terminal" />
