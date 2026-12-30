---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Interface
  icon: interface
  position: 210
categories:
- devices
item_ids:
- ae2:interface
- ae2:cable_interface
- ae2:dense_interface
- ae2:hyperdense_interface
- ae2:quantum_interface
- ae2:interstellar_interface
- ae2:cable_dense_interface
- ae2:cable_hyperdense_interface
- ae2:cable_quantum_interface
- ae2:cable_interstellar_interface
---

# A Interface

<Row gap="20">
<BlockImage id="interface" scale="8" />
<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_interface.snbt" />
</GameScene>
</Row>

As Interfaces funcionam como um pequeno baú e tanque de fluidos que se enche a partir do [armazenamento da
rede](../ae2-mechanics/import-export-storage.md) e se esvazia nele, dependendo do que você configurar para manter em
estoque nos espaços delas. Ele tenta fazer isso em um único tick do jogo, então pode se encher com ou se esvaziar de até
9 pilhas por tick do jogo, o que faz dele um meio rápido de importar ou exportar, se você tiver tubos de item rápidos.

Outra característica útil é que, enquanto a maioria dos tanques de fluido só guarda 1 tipo de fluido, as interfaces
guardam até 9, além de itens. Elas são basicamente baús/tanques de vários fluidos com algumas funções extras, e você
pode impedir essas funções extras mantendo-as desconectadas de qualquer rede. Por isso, são úteis em alguns casos
específicos em que você quer guardar pequenas quantidades de várias coisas diferentes.

## Como uma Interface Funciona Internamente

Como dito antes, uma interface é basicamente um baú/tanque com um <ItemLink id="import_bus" /> super potente e um
<ItemLink id="export_bus" /> acoplados, além de um monte de <ItemLink id="level_emitter" />.

<GameScene zoom="3" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_internals.snbt" />

  <BoxAnnotation color="#dddddd" min="1.3 0.3 1.3" max="9.7 1 1.7">
        Vários emissores de nível para controlar a quantidade de estoque solicitada
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/level_emitter.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 4 1.3" max="9.7 4.7 1.7">
        Vários emissores de nível para controlar a quantidade de estoque solicitada
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/level_emitter.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 1.3 1.3" max="9.7 2 1.7">
        Um monte de pontos de importação super potentes que transferem 1 pilha por tique do jogo
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/import_bus.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 3 1.3" max="9.7 3.7 1.7">
        Um monte de pontos de exportação super potentes que transferem 1 pilha por tique do jogo
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/export_bus.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 1" max="10 3 2">
        9 espaços internos separados
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="15" />
</GameScene>

## Interações Especiais

As Interfaces também têm algumas funções especiais com outros [dispositivos](../ae2-mechanics/devices.md) do AE2:

Um <ItemLink id="storage_bus" /> em uma interface não configurada apresenta todo o [armazenamento da
rede](../ae2-mechanics/import-export-storage.md) dela à rede do ponto de armazenamento, como se a rede da interface
fosse um grande baú em que o ponto de armazenamento foi colocado. Definir um item para ser estocado nos espaços de
filtro da interface desativa isso.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_storage.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Os provedores de padrões têm uma interação especial com interfaces em [sub-redes](../ae2-mechanics/subnetworks.md): se a
interface não estiver configurada, o provedor vai ignorar a interface completamente e enviar direto para o
[armazenamento](../ae2-mechanics/import-export-storage.md) daquela sub-rede, pulando a interface sem enchê-la com lotes
de receitas e, mais importante, sem inserir o próximo lote até que haja espaço no armazenamento.

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        Interface (precisa ser plana, não de bloco inteiro)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        Pontos de Armazenamento
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        Lugares para onde você quer que o provedor de padrões envie (várias máquinas ou várias faces de 1 máquina)
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

## Variantes

As Interfaces vêm em 2 variantes diferentes: normal e plana/[subparte](../ae2-mechanics/cable-subparts.md). Isso afeta
por quais lados os inventários delas podem ser acessados e para quais lados elas fornecem conexão de rede.

*   As interfaces normais permitem que outras coisas insiram, extraiam e acessem o inventário delas por todos os lados
    e, como a maioria das máquinas do AE2, funcionam como um cabo, fornecendo conexão de rede para todos os lados.

*   As interfaces planas são [subpartes de cabo](../ae2-mechanics/cable-subparts.md), então várias podem ser colocadas
    no mesmo cabo, permitindo montagens compactas. Elas permitem que outras coisas insiram, extraiam e acessem o
    inventário delas pela própria face, mas não fornecem conexão de rede nessa face.

As Interfaces podem ser alternadas entre normal e plana em uma grade de fabricação.

## Confirgurações

Os espaços superiores da interface determinam o que ela deve manter em estoque dentro de si. Quando algo é colocado
neles ou arrastado do JEI/REI, aparece uma chave inglesa que permite definir a quantidade.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

Quando você configura um espaço para estocar, ele também impede que máquinas externas insiram qualquer outra coisa nesse
espaço.

## Melhorias

A interface aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="fuzzy_card" /> permite que o ponto filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="crafting_card" /> permite que a interface envie requisições ao seu sistema de [fabricação
    automática](../ae2-mechanics/autocrafting.md) para obter os itens que deseja. Ela puxa os itens do armazenamento, se
    possível, antes de pedir que um novo item seja fabricado.

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. As interfaces com maior
prioridade recebem os itens antes das de menor prioridade,

## Interfaces por Níveis

<Row>
  <BlockImage id="dense_interface" scale="3" />

  <BlockImage id="hyperdense_interface" scale="3" />

  <BlockImage id="quantum_interface" scale="3" />

  <BlockImage id="interstellar_interface" scale="3" />
</Row>

Fazem o mesmo com mais espaços. A tela mostra 18 por vez, e as setas à esquerda trocam a página.

| Interface | Espaços |
| --- | --- |
| Densa | 36 |
| Hiperdensa | 72 |
| Quântica | 108 |
| Interestelar | 144 |

## Receitas

<Recipe id="network/blocks/interfaces_interface" />

<RecipeFor id="cable_interface" />

<Recipe id="tiers/dense_interface" />

<Recipe id="tiers/hyperdense_interface" />

<Recipe id="tiers/quantum_interface" />

<Recipe id="tiers/interstellar_interface" />
