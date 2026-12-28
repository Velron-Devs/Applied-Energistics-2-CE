---
navigation:
  parent: example-setups/example-setups-index.md
  title: Gerador de Pedregulho Autorregulado
  icon: minecraft:cobblestone
---

# Gerador de Pedregulho Autorregulado

Automatizar um gerador de pedregulho é simples: basta colocar um <ItemLink id="annihilation_plane" /> virado para um
gerador de pedregulho manual comum do Minecraft. No entanto, fazer isso vai acabar entupindo a sua rede de pedregulho,
então é bom ter algum controle.

Por causa do funcionamento dos planos de aniquilação (eles agem como um <ItemLink id="import_bus" />), não podemos
simplesmente colocar um <ItemLink id="level_emitter" /> voltado para um <ItemLink id="export_bus" /> com um
<ItemLink id="redstone_card" /> (já que não é possível ir direto da importação para a exportação sem um armazenamento no
meio). Precisamos fazer isso de um jeito um pouco mais indireto.

O <ItemLink id="toggle_bus" /> permite conectar e desconectar partes da sua rede com sinais de redstone, mas faz a rede
reiniciar sempre que isso acontece. Há um jeito simples de contornar isso: coloque o ponto interruptor em uma
[sub-rede](../ae2-mechanics/subnetworks.md), para que ele reinicie apenas a sub-rede.

Podemos fazer uma [sub-rede](../ae2-mechanics/subnetworks.md) independente com <ItemLink id="annihilation_plane" /> e
<ItemLink id="storage_bus" /> que envia para uma <ItemLink id="interface" /> na rede principal. O ponto interruptor
conecta e desconecta a sub-rede de uma <ItemLink id="quartz_fiber" />, cortando a energia dos planos.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/regulated_cobble_gen.snbt" />

<BoxAnnotation color="#dddddd" min="3 2 2" max="7 2.3 3">
        (1) Planos de Aniquilação: Não há interface gráfica para configurar, mas podem ser encantados com Eficiência e
        Inquebrável para reduzir o consumo de energia.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 2 2" max="2.3 3 3">
        (2) Ponto de Armazenamento: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 2.3 2" max="2.7 2.7 2.3">
        (3) Ponto Interruptor: é muito importante que o ponto interruptor esteja na sub-rede, e não na rede principal.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 3 2.3" max="2.7 3.3 2.7">
        (4) Emissor de Nível: Configurado com pedregulho e a quantidade desejada, definido como "Emitir quando os níveis
        estiverem abaixo do limite".
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 3" max="2 3 2">
        (5) Interface: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="0 2.5 1.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

<DiamondAnnotation pos="5 1.5 3.5" color="#00ff00">
        Escadas alagadas impedem que a água escorra e transforme a lava em obsidiana.
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O <ItemLink id="annihilation_plane" /> (1) não tem interface gráfica para configurar, mas pode ser encantado com
  Eficiência e Inquebrável para reduzir o consumo de energia.
* O <ItemLink id="storage_bus" /> (2) está na configuração padrão.
* O <ItemLink id="toggle_bus" /> (3) precisa ficar no lado da sub-rede da fibra de quartzo, não na rede principal, senão
  a rede principal vai reiniciar toda vez que ele alternar.
* O <ItemLink id="level_emitter" /> (4) está configurado com o item e a quantidade desejados e definido como "Emitir
  quando os níveis estiverem abaixo do limite".
* A <ItemLink id="interface" /> (5) está na configuração padrão.

## Como funciona

1. O gerador de pedregulho produz um pouco de pedregulho.
2. O <ItemLink id="annihilation_plane" /> quebra o pedregulho.
3. O <ItemLink id="storage_bus" /> armazena o pedregulho na <ItemLink id="interface" />, enviando-o para a rede
   principal.
4. Quando a quantidade de pedregulho na rede principal ultrapassa o valor definido, o <ItemLink id="level_emitter" />
   para de enviar sinal e desliga o <ItemLink id="toggle_bus" />.
5. Isso corta a energia da sub-rede e faz os planos de aniquilação pararem de funcionar.
