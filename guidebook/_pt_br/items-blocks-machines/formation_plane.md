---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Plano de Formação
  icon: formation_plane
  position: 210
categories:
- devices
item_ids:
- ae2:formation_plane
---

# O Plano de Formação

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/formation_plane.snbt" />
</GameScene>

O Plano de Formação coloca blocos e solta itens. Funciona de forma parecida com um <ItemLink id="storage_bus" /> só de
inserção, colocando/soltando quando coisas são "armazenadas" nele por [dispositivos](../ae2-mechanics/devices.md) que
inserem no [armazenamento da rede](../ae2-mechanics/import-export-storage.md), como <ItemLink id="import_bus" /> e
<ItemLink id="interface" />.

<GameScene zoom="8" interactive={true}>
  <ImportStructure src="../assets/assemblies/formation_plane_demonstration.snbt" />
  <IsometricCamera yaw="255" pitch="30" />
</GameScene>

Observe que estes são parecidos com os tubos ponto de importação -> ponto de armazenamento e interface -> ponto de
armazenamento das [sub-redes de tubo](../example-setups/pipe-subnet.md).

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/import_storage_pipe.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_storage_pipe.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Este [dispositivo](../ae2-mechanics/devices.md) usa a mesma mecânica dos pontos de armazenamento em coisas como
[sub-redes de tubo](../example-setups/pipe-subnet.md) e pode substituir os pontos de armazenamento nessas montagens, se
você quiser soltar itens ou colocar blocos em vez de transportar itens.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

**LEMBRE-SE DE ATIVAR OS JOGADORES FALSOS NO SEU CHUNK REIVINDICADO**

## Filtro

Por padrão, o plano coloca ou solta qualquer coisa. Os itens inseridos nos espaços de filtro funcionam como uma lista de
permissão, permitindo apenas que esses itens específicos sejam colocados.

Itens e fluidos podem ser arrastados do JEI/REI para os espaços, mesmo que você não tenha nenhum deles.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. Os itens que entrarem na
rede começarão no armazenamento de maior prioridade.

## Confirgurações

*   O plano pode ser configurado para colocar blocos no mundo ou soltar itens

## Melhorias

O plano de formação aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="capacity_card" /> aumenta a quantidade de espaços de filtro
*   <ItemLink id="fuzzy_card" /> permite que o plano filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="inverter_card" /> muda o filtro de lista de permissão para lista de bloqueio

## Receita

<RecipeFor id="formation_plane" />
