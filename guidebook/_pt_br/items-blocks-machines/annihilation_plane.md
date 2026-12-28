---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Plano de Aniquilação
  icon: annihilation_plane
  position: 210
categories:
- devices
item_ids:
- ae2:annihilation_plane
---

# O Plano de Aniquilação

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/annihilation_plane.snbt" />
</GameScene>

O Plano de Aniquilação quebra blocos e pega itens. Ele funciona de forma parecida com um <ItemLink id="import_bus" />,
colocando as coisas no [armazenamento da rede](../ae2-mechanics/import-export-storage.md). Para que os itens sejam
coletados, eles precisam encostar na face do plano, pois ele não coleta em área.

Planos de aniquilação podem receber qualquer encantamento de picareta. Então, sim, você pode colocar níveis absurdos de
fortuna em alguns e [automatizar o processamento de minérios](../example-setups/ore-fortuner.md), se o seu modpack
permitir. Além disso, o Toque Suave faz o que você imagina, a Eficiência reduz o custo de energia para quebrar um bloco,
e a Inquebrável dá uma chance de não gastar energia nenhuma.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

**LEMBRE-SE DE ATIVAR OS JOGADORES FALSOS NO SEU CHUNK REIVINDICADO**

## Filtro

O plano de aniquilação só quebra um bloco ou pega um item se puder armazenar em sua rede os drops/itens resultantes.
Isso significa que, para filtrar um, *você precisa restringir o que pode ser armazenado na rede dele*, provavelmente
colocando-o em uma [sub-rede](../ae2-mechanics/subnetworks.md). Um <ItemLink id="storage_bus" /> ou uma
[célula](../items-blocks-machines/storage_cells.md) pode ser [particionado](cell_workbench.md) para conseguir isso.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/annihilation_filtering.snbt" />

  <DiamondAnnotation pos="1 0.5 0.5" color="#00ff00">
        Filtrado para tudo o que cair da coisa que você quer quebrar.
  </DiamondAnnotation>

  <DiamondAnnotation pos=".5 0.5 2.5" color="#00ff00">
        Particionado para tudo o que cair da coisa que você quer quebrar.
  </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Vale lembrar que ele filtra *pelos itens que caem*. Por exemplo, se você quiser filtrar a quebra de
<ItemLink id="minecraft:amethyst_cluster" />, precisa de um plano encantado com Toque Suave. Caso contrário, os estágios
de crescimento anteriores não soltam nada e o plano os quebrará de qualquer jeito, já que a rede sempre consegue
armazenar "nada".

## Receita

<RecipeFor id="annihilation_plane" />
