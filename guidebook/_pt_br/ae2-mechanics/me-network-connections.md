---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Conexões de Rede
  icon: fluix_glass_cable
---

# Conexões de Rede

## O que significa "rede"?

Uma "Rede" é um grupo de [dispositivos](../ae2-mechanics/devices.md) ligados por blocos que podem transmitir
[canais](../ae2-mechanics/channels.md), como [cabos](../items-blocks-machines/cables.md) ou máquinas de bloco inteiro e
[dispositivos](../ae2-mechanics/devices.md). (<ItemLink id="charger" />, <ItemLink id="interface" />,
<ItemLink id="drive" />, etc.) Tecnicamente, um único cabo é uma rede, na verdade.

## Um Parêntese Sobre o Posicionamento de Dispositivos

Para [dispositivos](../ae2-mechanics/devices.md) que têm alguma função de rede específica (como uma
<ItemLink id="interface" /> colocando e retirando do [armazenamento da rede](../ae2-mechanics/import-export-storage.md),
um <ItemLink id="level_emitter" /> lendo o conteúdo do armazenamento da rede, um <ItemLink id="drive" /> sendo
armazenamento da rede etc.) a posição física do dispositivo não importa.

Novamente, **a posição física do dispositivo não importa**. Tudo o que importa é que o dispositivo esteja conectado à
rede (e, claro, a qual rede ele está conectado).

## Conexões de Rede

Um jeito fácil de descobrir o que está conectado em uma rede é usar uma <ItemLink id="network_tool" />. Ela mostra todos
os componentes da rede; então, se você vir coisas que não deveriam estar lá ou não vir coisas que deveriam, há um
problema.

Por exemplo, estas são 2 redes separadas.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/2_networks_1.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1 2 2">
        Rede 1
  </BoxAnnotation>

<BoxAnnotation color="#5CA7CD" min="2 0 0" max="3 2 2">
        Rede 2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Estas também são 2 redes separadas, porque a <ItemLink id="quartz_fiber" /> compartilha
[energia](../ae2-mechanics/energy.md) sem fornecer uma conexão de rede.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/2_networks_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1 2 2">
        Rede 1
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="1.3 0 0" max="3 2 2">
        Rede 2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

No entanto, isto é apenas 1 rede, e não 2 separadas. A [ponte quântica](../items-blocks-machines/quantum_bridge.md)
funciona como um [cabo denso](../items-blocks-machines/cables.md#cabo-denso) sem fio, então as duas pontas estão na
mesma rede.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/actually_1_network.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="7 3 3">
        Tudo é 1 rede
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Isto também é apenas 1 rede, pois a cor do [cabo](../items-blocks-machines/cables.md) não tem nada a ver com as conexões
de rede, exceto pelo fato de que cabos de cores diferentes não se conectam entre si. Todas as cores se conectam aos
cabos fluix (ou "sem cor").

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/actually_1_network_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="4 2 2">
        Tudo é 1 rede
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Conexões no Contexto de Sub-redes

As [sub-redes](../ae2-mechanics/subnetworks.md) aproveitam as conexões de rede (e especificamente o fato de **NÃO**
estar conectado) para restringir a quais outros dispositivos os [dispositivos](../ae2-mechanics/devices.md) têm acesso.

No fundo, uma sub-rede é só uma rede separada.

Por exemplo, veja o [Aplicador Automático de Fortuna em Minérios](../example-setups/ore-fortuner.md). Aqui há 3 redes
separadas, cada uma com um propósito específico na montagem.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/ore_fortuner.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 2" max="3 1 3">
        Rede 1: funciona como uma sub-rede de tubo e restringe a que o ponto de importação tem acesso, para que ele
        "armazene" os blocos de minério por meio dos planos de formação.
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="0 0 0" max="3 1 1">
        Rede 2: funciona como outra sub-rede de tubo e restringe a que os planos de aniquilação têm acesso, para que
        guardem os minérios multiplicados pela Fortuna no barril, e não na sua rede principal. Também significa que elas
        não gastam nenhum canal da rede principal.
  </BoxAnnotation>

  <BoxAnnotation color="#82CD5C" min="2 0 1" max="4 1 2">
        Rede 3: A rede principal, com todo o seu armazenamento e fabricação. Está aqui só para fornecer energia, e
        especificamente *não* está conectado às 2 sub-redes.
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Conexões no Contexto de P2P

Uma variante do [Túnel P2P](../items-blocks-machines/p2p_tunnels.md) transporta [Canais](channels.md) em vez de itens,
fluidos ou sinal de redstone, e por algum motivo isso confunde as pessoas. A rede em que o túnel está montado não tem
nada a ver com a rede que o túnel está transportando. Elas *podem* ser a mesma rede, mas não precisam ser, e geralmente
não são.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_channels_network_connection.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1.98 2 1">
        Rede 1: A rede que está sendo transportada (geralmente a sua rede principal)
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="2.02 0 0" max="3.98 1 1">
        Rede 2: A rede que opera os túneis P2P ME (geralmente *não* é a sua rede principal)
  </BoxAnnotation>

  <BoxAnnotation color="#915dcd" min="4.02 0 0" max="6 1 1">
        Rede 1: A rede que está sendo transportada (geralmente a sua rede principal)
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Conexões Menos Intuitivas

Neste caso, é apenas 1 rede, porque o <ItemLink id="pattern_provider" />, sendo um dispositivo de bloco inteiro, age
como um cabo, e o <ItemLink id="inscriber" /> faz o mesmo. Assim, a conexão de rede passa pelo provedor e pelo
inscritor.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_network_connection_1.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="4 2 2">
        Tudo é 1 rede
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Para evitar isso (útil em muitas montagens de fabricação automática que envolvem
[sub-redes](../ae2-mechanics/subnetworks.md)), você pode clicar com o botão direito no provedor com uma
<ItemLink id="certus_quartz_wrench" /> para torná-lo direcional; nesse caso, ele não passará canais por um dos lados.

<Row gap="40">
<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_network_connection_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1.98 2 2">
        Rede 1
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="2.02 0 0" max="4 2 2">
        Rede 2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_directional_connection.snbt" />

  <BoxAnnotation color="#ee3333" min="1 .3 .3" max="1.3 .7 .7">
        Observe como o cabo não se conecta
  </BoxAnnotation>

  <IsometricCamera yaw="255" pitch="30" />
</GameScene>
</Row>

Outras partes que não oferecem conexões de rede direcionais são a maioria dos
[dispositivos](../ae2-mechanics/devices.md) de [subparte](../ae2-mechanics/cable-subparts.md), como
<ItemLink id="import_bus" />, <ItemLink id="storage_bus" /> e <ItemLink id="cable_interface" />.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/subpart_no_connection.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>