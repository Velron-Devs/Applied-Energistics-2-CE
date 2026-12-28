---
navigation:
  parent: example-setups/example-setups-index.md
  title: Estocagem Automática com Interface
  icon: interface
---

# Estocagem Automática com Interface

Alguém pode perguntar: "Como mantenho uma certa quantidade de vários itens em estoque, fabricando mais quando
necessário?"

Uma solução é usar uma <ItemLink id="interface" /> e um <ItemLink id="crafting_card" /> para requisitar automaticamente
novos itens à [fabricação automática](../ae2-mechanics/autocrafting.md) da sua rede. Esta montagem é mais adequada para
manter uma pequena quantidade de uma grande variedade de itens.

Esta montagem de demonstração foi encurtada para não ficar larga demais. O ideal provavelmente é usar 4
<ItemLink id="interface" /> e 4 <ItemLink id="storage_bus" />, para aproveitar todos os 8
[canais](../ae2-mechanics/channels.md) de um [cabo](../items-blocks-machines/cables.md) comum.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_autostocking.snbt" />

<BoxAnnotation color="#dddddd" min="0 0 0" max="2 1 1">
        (1) Interfaces: Configuradas para manter em si os itens desejados. Elas têm Cartões de Fabricação.
        <ItemImage id="crafting_card" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 0" max="2 1.3 1">
        (2) Pontos de Armazenamento: "Modo de Entrada/Saída" definido como "Extrair Apenas".
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* Cada <ItemLink id="interface" /> (1) é configurada para manter em si os itens desejados. Para isso, clique com o item
  desejado nos espaços superiores ou arraste-o do JEI para eles e depois clique no ícone de chave inglesa acima dos
  espaços para definir a quantidade. Cada uma tem um <ItemLink id="crafting_card" />.
* Cada <ItemLink id="storage_bus" /> (2) está configurado com o "Modo de Entrada/Saída" definido como "Extrair Apenas".

## Como funciona

1. Se uma <ItemLink id="interface" /> não conseguir retirar do [armazenamento da
   rede](../ae2-mechanics/import-export-storage.md) o suficiente de um item configurado (e tiver um
   <ItemLink id="crafting_card" />), ela pedirá à [fabricação automática](../ae2-mechanics/autocrafting.md) da rede que
   fabrique mais desse item.
2. O <ItemLink id="storage_bus" /> permite que a rede acesse o conteúdo das interfaces.