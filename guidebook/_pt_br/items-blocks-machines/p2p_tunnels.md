---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Túneis P2P
  icon: me_p2p_tunnel
  position: 210
categories:
- devices
item_ids:
- ae2:me_p2p_tunnel
- ae2:redstone_p2p_tunnel
- ae2:item_p2p_tunnel
- ae2:fluid_p2p_tunnel
- ae2:fe_p2p_tunnel
- ae2:light_p2p_tunnel
- ae2:mana_p2p_tunnel
- ae2:source_p2p_tunnel
- ae2:spell_p2p_tunnel
---

# Túneis Ponto a Ponto

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_tunnels.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Os túneis P2P são uma forma de mover coisas como itens, fluidos, sinais de redstone, energia, luz e
[canais](../ae2-mechanics/channels.md) através de uma rede sem que elas interajam diretamente com a rede. Há muitas
variantes de túnel P2P, mas cada uma transporta apenas o seu tipo específico de coisa. Eles funcionam basicamente como
portais que conectam diretamente duas faces de blocos à distância. Eles não são bidirecionais: há entradas e saídas
definidas.

![Portal](../assets/assemblies/p2p_portal.png)

Por exemplo, o funil voltado para o P2P de itens vai agir como se estivesse conectado diretamente ao barril, e os itens
vão fluir.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_hopper_barrel.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

No entanto, dois barris próximos um do outro não transferirão itens entre si.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_barrel_barrel.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Também existem outras variantes, como o P2P de Redstone.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_redstone.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

E o P2P ME, que move canais.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_channels.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Tipos de Túnel P2P e Sintonização

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_tunnels.snbt" />
  <IsometricCamera yaw="180" pitch="90" />
</GameScene>

Existem muitos tipos de túneis P2P. Apenas o túnel P2P ME pode ser fabricado diretamente; os outros são feitos clicando
com o botão direito em outros túneis P2P com certos itens:
- Os túneis P2P ME são selecionados clicando com o botão direito com qualquer
  [cabo](../items-blocks-machines/cables.md).
- Os túneis P2P de redstone são selecionados clicando com o botão direito com vários componentes de redstone.
- Os túneis P2P de itens são selecionados clicando com o botão direito com um baú ou funil.
- Os túneis P2P de fluidos são selecionados clicando com o botão direito com um balde ou frasco.
- Os túneis P2P de energia são selecionados clicando com o botão direito com quase qualquer item que contenha energia.
- Os túneis P2P de luz são selecionados clicando com o botão direito com uma tocha ou pedra luminosa
- Os túneis P2P de mana são selecionados clicando com o botão direito com uma pétala, se o Botania Revived estiver
  instalado.
- Os túneis P2P de source e de feitiços são selecionados clicando com o botão direito com uma source gem ou um livro de
  feitiços, se o Ars Nouveau estiver instalado.

Alguns tipos de túnel têm peculiaridades. Por exemplo, os canais dos túneis P2P ME não podem passar por outros túneis
P2P ME, e os túneis P2P de energia cobram indiretamente uma taxa de 2.5% sobre o FE que passa por eles, aumentando o
consumo de [energia](../ae2-mechanics/energy.md) deles.

A entrada de um túnel P2P de mana também retira a mana da piscina à frente dela, já que as piscinas não a empurram para
fora. Um feitiço que atinge a entrada de um túnel P2P de feitiços continua voando a partir de uma das saídas.

## A Forma mais Usada de P2P

O uso mais comum dos túneis P2P é usar um túnel P2P ME para compactar a densidade do transporte de
[canais](../ae2-mechanics/channels.md). Em vez de um feixe de cabos densos, um único cabo denso pode ser usado para
transportar muitos canais.

Neste exemplo, 8 entradas P2P ME pegam 256 canais (8*32) do <ItemLink id="controller" /> da rede principal, e 8 saídas
P2P ME os entregam em outro lugar. Observe como cada entrada ou saída de túnel P2P usa 1 canal. Assim, podemos passar
muitos canais por um cabo fino. E, como nossos túneis P2P estão em uma [sub-rede](../ae2-mechanics/subnetworks.md)
dedicada, não estamos nem gastando canais da rede principal para fazer isso! Observe também que, embora os túneis P2P
possam ser colocados diretamente contra um controlador, um [cabo denso
inteligente](../items-blocks-machines/cables.md#cabo-inteligente) pode ser colocado entre eles para visualizar os canais
com mais facilidade.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/p2p_compact_channels.snbt" />

  <BoxAnnotation color="#dddddd" min="1.3 1.3 6.3" max="2 2.7 6.7">
        A fibra de quartzo compartilha energia entre a rede principal e a sub-rede P2P.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4.1 0 5.7" max="5 2.3 6.4">
        Você pode colocar a entrada do túnel diretamente em um controlador ou ligá-la a ele com cabos.
  </BoxAnnotation>

  <IsometricCamera yaw="225" pitch="30" />
</GameScene>

Para outro exemplo (incluindo o uso com [Pontes Quânticas](quantum_bridge.md)), veja este diagrama feito no MS Paint que
não tenho a menor paciência de retocar:

![P2P e pontes quânticas](../assets/diagrams/p2p_quantum_network.png)

## Aninhamento

No entanto, isso não pode ser utilizado para enviar canais infinitos através de um único cabo. O canal de um túnel P2P
ME não passa por outro túnel P2P ME, então você não pode aninhá-los recursivamente. Observe como a camada externa de
túneis P2P ME nos cabos vermelhos está offline. Observe que isso se aplica apenas aos túneis P2P ME; outros tipos de
túnel P2P podem passar por um túnel P2P ME, como mostram os túneis P2P de Redstone funcionando normalmente.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_nesting.snbt" />
  <IsometricCamera yaw="225" pitch="30" />
</GameScene>

## Vinculação

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_linking_frequency.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

As pontas de uma conexão de túnel P2P podem ser vinculadas usando um <ItemLink id="memory_card" />. A frequência será
exibida como uma matriz de cores 2x2 na parte de trás do túnel.
- Shift + clique direito para gerar uma nova frequência de vínculo P2P.
- Clique com o botão direito para colar as configurações, os cartões de melhoria ou a frequência de ligação.

O túnel em que você usar shift + clique direito será a entrada, e o túnel em que usar o clique direito será a saída.
Você pode ter várias saídas, mas, com túneis P2P ME, os canais que passam pela entrada são divididos entre as saídas,
então não dá para duplicar canais.

## Receita

<RecipeFor id="me_p2p_tunnel" />