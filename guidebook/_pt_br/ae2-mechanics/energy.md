---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Energia
  icon: energy_cell
---

# Energia

Sua rede precisa de energia para funcionar. As redes têm uma reserva de energia da qual os
[dispositivos](../ae2-mechanics/devices.md) puxam diretamente e que a <ItemLink id="vibration_chamber" />, o
<ItemLink id="energy_acceptor" /> (e o <ItemLink id="controller" />) abastecem. Você pode ver as estatísticas de energia
de uma rede clicando com o botão direito em qualquer parte dela com uma <ItemLink id="network_tool" /> ou clicando com o
botão direito no controlador da rede, se houver um. Como o armazenamento e a distribuição valem para a rede inteira, não
há limite de taxa de transferência de energia: os dispositivos podem puxar quantidades arbitrariamente altas e os
aceitadores de energia podem receber a uma velocidade praticamente ilimitada, limitada só pelo seu armazenamento de
energia.

## Recebimento de Energia

<Row>
  <BlockImage id="energy_acceptor" scale="4" />

  <GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/blocks/cable_energy_acceptor.snbt" />
  </GameScene>

  <BlockImage id="controller" p:state="online" scale="4" />

  <BlockImage id="vibration_chamber" p:active="true" scale="4" />
  
  <BlockImage id="crystal_resonance_generator" scale="4" />
</Row>

O AE2 não usa internamente a Forge Energy (no Forge) nem a TechReborn Energy (no Fabric). Em vez disso, ele as converte
para sua própria unidade, a AE. Esta conversão é unidirecional. A energia pode ser convertida pelo
<ItemLink id="energy_acceptor" /> e pelo <ItemLink id="controller" />, embora seja melhor usar as faces do controlador
para ter mais [canais](../ae2-mechanics/channels.md). Ela também pode ser gerada por <ItemLink id="vibration_chamber" />
ou passivamente com um <ItemLink id="crystal_resonance_generator" />, mas o AE2 foi feito para ser usado com outros mods
de tecnologia que geram energia melhor.

Por tudo isso, ao planejar a infraestrutura de distribuição de energia da sua base, é melhor pensar em uma rede AE2 como
uma única e grande máquina multibloco.

As proporções de conversão da Forge Energy e da Techreborn Energy são

*   2 FE = 1 AE (Forge)
*   1 E = 2 AE (Fabric)

## Armazenamento de energia

<Row>
  <BlockImage id="energy_cell" scale="4" p:fullness="4" />

  <BlockImage id="dense_energy_cell" scale="4" p:fullness="4" />

  <BlockImage id="creative_energy_cell" scale="4" />
</Row>

Por motivos relativamente óbvios, uma rede não pode receber nem consumir em um tick do jogo mais energia do que consegue
armazenar. Se uma rede só consegue armazenar 800 AE, quando os [dispositivos](../ae2-mechanics/devices.md) dela pedirem
energia, só poderão usar até 800 AE (supondo que o armazenamento esteja cheio), e um aceitador de energia só conseguirá
inserir até 800 AE na rede (supondo que o armazenamento esteja vazio).

Essa é uma causa comum de comportamento estranho: alguém monta uma rede pequena só com um aceitador de energia, um
gabinete, um terminal e alguns dispositivos e tenta despejar um monte de itens do inventário na rede. Inserir todo esse
pedregulho de uma vez, em um único tick do jogo, exige mais energia do que a rede tem armazenada. Com isso, nem todo o
pedregulho é inserido, e a rede fica sem energia e reinicia.

**Isso pode ser resolvido através da adição de células de energia.**

As redes têm um buffer de energia embutido de 25 AE por cabo, máquina ou peça.

O <ItemLink id="controller" /> tem um pequeno armazenamento interno de energia, de 8.000 AE

A <ItemLink id="energy_cell" /> pode armazenar 200k AE, e apenas uma deve bastar para a maioria dos casos, aguentando
com facilidade os picos de energia do uso normal da rede.

A <ItemLink id="dense_energy_cell" /> pode armazenar 1.6M AE e serve para quando você quer manter uma rede com energia
armazenada ou suportar o enorme consumo instantâneo de energia de grandes montagens de [armazenamento
espacial](spatial-io.md).

A <ItemLink id="creative_energy_cell" /> é um item do modo criativo para testes, que fornece PODEEEER ILIMITADO ou sei
lá o quê.
