---
navigation:
  parent: example-setups/example-setups-index.md
  title: Aplicador Automático de Fortuna em Minérios
  icon: minecraft:raw_iron
---

# Automação de Fortuna em Minérios

O <ItemLink id="annihilation_plane" /> pode ser encantado com qualquer encantamento de picareta, inclusive Fortuna,
então um uso óbvio é colocar Fortuna em alguns e fazer o <ItemLink id="formation_plane" /> e o
<ItemLink id="annihilation_plane" /> colocarem e quebrarem minérios rapidamente.

Observe que, como o <ItemLink id="import_bus" /> "pega embalo", a montagem começa devagar e atinge a velocidade máxima
em alguns segundos.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/ore_fortuner.snbt" />

  <BoxAnnotation color="#dddddd" min="2.7 0 2" max="3 1 3">
        (1) Ponto de Importação: Tem alguns Cartões de Aceleração dentro.
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 2" max="2 1 2.3">
        (2) Planos de Formação: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 0.7" max="2 1 1">
        (3) Planos de Aniquilação: Sem interface gráfica para configurar, mas encantados com Fortuna.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 0 0" max="3 1 1">
        (4) Ponto de Armazenamento: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="3.5 0.5 2.5" color="#00ff00">
        Entrada
    </DiamondAnnotation>

<DiamondAnnotation pos="3.5 0.5 0.5" color="#00ff00">
        Saída
    </DiamondAnnotation>

<DiamondAnnotation pos="4 0.5 1.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

*   O <ItemLink id="import_bus" /> (1) tem algumas unidades de <ItemLink id="speed_card" /> dentro. Quanto mais planos
    de formação houver no conjunto, mais são necessários, pois eles fazem o ponto de importação puxar mais itens de uma
    vez.
*   O <ItemLink id="formation_plane" /> (2) está na configuração padrão.
*   O <ItemLink id="annihilation_plane" /> (3) não tem interface gráfica e não pode ser configurado, mas está encantado
    com Fortuna.
*   O <ItemLink id="storage_bus" /> (4) está na configuração padrão.

## Como funciona

1.  O <ItemLink id="import_bus" /> na sub-rede verde importa blocos do primeiro barril para o [armazenamento da
    rede](../ae2-mechanics/import-export-storage.md)
2.  O único armazenamento na sub-rede verde é o <ItemLink id="formation_plane" />, que coloca os blocos.
3.  O <ItemLink id="annihilation_plane" /> na sub-rede laranja quebra os blocos, aplicando Fortuna a eles.
4.  O <ItemLink id="storage_bus" /> na sub-rede laranja guarda o que resulta da quebra no segundo barril.
