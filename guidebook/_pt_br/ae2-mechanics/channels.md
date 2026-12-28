---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Canais
  icon: controller
---

# Canais

As [Redes ME](me-network-connections.md) do Applied Energistics 2 precisam de Canais para dar suporte a
[dispositivos](../ae2-mechanics/devices.md) que usam armazenamento em rede ou outros serviços da rede. Pense em canais
como cabos USB para todos os seus dispositivos. Um computador tem um número limitado de portas USB e só aceita uma certa
quantidade de dispositivos conectados. A maioria das máquinas, dos dispositivos de bloco inteiro e dos cabos padrão só
deixa passar até 8 canais. Você pode pensar em dispositivos de bloco inteiro e cabos padrão como um feixe de 8 "fios de
canal". Já os [cabos densos](../items-blocks-machines/cables.md#cabo-denso) suportam até 32 canais. Os únicos outros
dispositivos capazes de transmitir 32 são o <ItemLink id="me_p2p_tunnel" /> e a [Ponte de Rede
Quântica](../items-blocks-machines/quantum_bridge.md). Cada vez que um dispositivo ocupa um canal, imagine que você está
puxando um "fio" usb do feixe, o que obviamente significa que esse "fio" não está mais disponível dali em diante.

<GameScene zoom="7" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_demonstration_1.snbt" />

  <LineAnnotation color="#33ff33" from="1 .4 .7" to="2.4 .4 .7" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .7" to="2.4 .6 .7" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .6" to="2.6 .4 .6" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .6" to="2.6 .6 .6" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .6" to="2.6 .6 .6" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.4 .6 .7" to="2.4 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.4 .4 .7" to="2.4 .4 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .6 .6" to="2.6 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .4 .6" to="2.6 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.1 .6 1.5" to="2.4 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .4 1.5" to="2.9 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.6 .6 1.5" to="2.6 .9 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.4 .1 1.5" to="2.4 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1 .6 .4" to="3.5 .6 .4" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .4" to="3.5 .4 .4" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="3.5 .6 .4" to="3.5 .9 .4" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="3.5 .1 .4" to="3.5 .4 .4" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1 .6 .3" to="1.5 .6 .3" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .3" to="1.5 .4 .3" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1.5 .6 .3" to="1.5 .9 .3" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1.5 .1 .3" to="1.5 .4 .3" alwaysOnTop={true}/>

  <LineAnnotation color="#ff3333" from="3.5 .5 .5" to="5.5 .5 .5" alwaysOnTop={true}>
  Todos os 8 canais do cabo já foram usados, então o Gabinete não recebe nenhum.  
  </LineAnnotation>

  <LineAnnotation color="#993333" from="1 .5 .5" to="1.25 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="1.5 .5 .5" to="1.75 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="2 .5 .5" to="2.25 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="2.5 .5 .5" to="2.75 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="3 .5 .5" to="3.25 .5 .5" alwaysOnTop={true}/>

  <DiamondAnnotation pos="3.6 0.5 0.5" color="#ff0000">
        Todos os 8 canais do cabo já foram usados, então o Gabinete não recebe nenhum.
    </DiamondAnnotation>

  <IsometricCamera yaw="15" pitch="30" />
</GameScene>

Um jeito fácil de ver como os canais estão sendo usados e roteados na sua rede é usar [cabos
inteligentes](../items-blocks-machines/cables.md), que mostram neles os caminhos e o uso dos canais.

Os canais consomem 1⁄128 AE/t por nó que atravessam. Isso significa que, ao adicionar um <ItemLink id="controller" /> a
uma rede com 8 dispositivos e mais de 96 nós, seu consumo de energia pode até diminuir, porque ele muda a forma como os
canais são alocados.

Vale notar: **OS CANAIS NÃO TÊM NADA A VER COM A COR DO CABO**; tudo o que a cor faz é impedir que os cabos se conectem.

## Roteamento de Canais

Ao usar um <ItemLink id="controller" />, os canais são roteados em 3 etapas. Primeiro, eles seguem o caminho mais curto
pelas máquinas adjacentes até o [cabo normal](../items-blocks-machines/cables.md) mais próximo (de vidro, coberto ou
inteligente). Em seguida, seguem o caminho mais curto por esse cabo normal até o [cabo
denso](../items-blocks-machines/cables.md) mais próximo (denso ou denso inteligente). Depois, seguem o caminho mais
curto por esse cabo denso até o <ItemLink id="controller" />. Se o caminho mais curto já estiver lotado, alguns
[dispositivos](devices.md) podem não receber os canais de que precisam; use cabos coloridos, âncoras para cabos e túneis
a seu favor para garantir que os canais sigam o caminho que você quer.

Por exemplo, neste caso alguns gabinetes não recebem canais porque, embora haja capacidade suficiente nos cabos, os
canais tentam seguir o caminho mais curto, sobrecarregando alguns cabos e deixando outros vazios.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_path_length_issue.snbt" />

  <LineAnnotation color="#33ff33" from="3 .5 1.4" to="0.4 0.5 1.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 .5 1.4" to="0.4 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 0.5 3.6" to="1.4 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.4 0.5 3.6" to="1.4 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="3 0.5 3.6" to="1.6 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.6 0.5 3.6" to="1.6 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#ff3333" from="3 .5 1.6" to="0.6 .5 1.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="0.6 .5 1.6" to="0.6 .5 3.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="0.6 .5 3.4" to="1.4 .5 3.4" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#ff3333" from="3 .5 3.4" to="1.6 .5 3.4" alwaysOnTop={true} thickness="0.05"/>

  <BoxAnnotation color="#dddddd" min="1.2 0.2 3.2" max="1.8 0.8 3.8" alwaysOnTop={true} thickness="0.05">
        Mais de 8 canais tentam passar por aqui, então alguns são cortados.
  </BoxAnnotation>

  <IsometricCamera yaw="90" pitch="90" />

</GameScene>

Isso pode ser corrigido restringindo com mais cuidado os caminhos que os canais podem seguir. As redes devem ter formato
de árvore (ou de arbusto). Laços e caminhos de canal ambíguos devem ser minimizados.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_path_length_issue_fix.snbt" />

  <LineAnnotation color="#33ff33" from="3 .5 1.4" to="0.4 0.5 1.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 .5 1.4" to="0.4 0.5 5.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 0.5 5.6" to="1 0.5 5.6" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="3 0.5 3.6" to="1.6 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.6 0.5 3.6" to="1.6 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <IsometricCamera yaw="90" pitch="90" />

</GameScene>

## Redes Ad-Hoc

Uma rede sem <ItemLink id="controller" /> é considerada Ad-Hoc e suporta até 8 dispositivos que usam canais. Quando você
passa de 8 dispositivos, os dispositivos da rede que usam canais são desligados. Você pode remover dispositivos ou
adicionar um <ItemLink id="controller" />.

Ao contrário das redes com controlador, os [cabos inteligentes](../items-blocks-machines/cables.md) em redes ad-hoc
mostram o número de canais em uso na rede inteira, e não o número de canais que passam por aquele cabo específico.

Em redes ad-hoc, cada dispositivo usa 1 canal na rede inteira; isso é muito diferente de como o
<ItemLink id="controller" /> aloca canais com base no caminho mais curto.

## Projeto

Como mencionado em [roteamento de canais](channels.md#roteamento-de-canais), o ideal é projetar sua rede em estrutura de
árvore, com cabos densos saindo do controlador, cabos comuns saindo dos densos e
[dispositivos](../ae2-mechanics/devices.md) em grupos de 8 ou menos nos cabos comuns.

Aqui está um exemplo do que não fazer:

Seguindo os caminhos dos canais,

1. Logo na saída do controlador para a direita, ficamos limitados a 8 canais, porque o gabinete funciona como um cabo
   normal. No entanto, como não estamos utilizando um cabo inteligente aqui, não podemos ver quantos canais estão em
   uso. Restam 8 canais.
2. O gabinete ocupa um canal. Restam 7 canais.
3. 2 canais sobem até os terminais. Restam 5 canais.
4. Seguindo para a direita, a interface ocupa mais um canal. Restam 4 canais.
5. 1 canal sobe até o provedor de padrões. Restam 3 canais.
6. Seguindo para a direita, 1 canal sobe até o ponto de importação. Restam 2 canais.
7. O grupo de provedores de padrões que alimenta os montadores só recebe 2 canais, então 2 dos provedores ficam sem
   canal.

No fim, o erro está em criar um gargalo de canais e não pensar em como eles seriam distribuídos.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/bad_network_structure.snbt" />

<LineAnnotation color="#33ff33" from="6.5 .5 1.5" to="6 .5 1.5" alwaysOnTop={true} thickness="0.4">
  32 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="6 .5 1.5" to="5.5 .5 1.5" alwaysOnTop={true} thickness="0.2">
  8 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="5.5 1.5 1.5" alwaysOnTop={true} thickness="0.1">
  2 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="5.5 .3 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 1.5 1.5" to="5.5 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 2.5 1.5" to="5.5 2.5 1.1" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="4.5 .5 1.5" alwaysOnTop={true} thickness="0.158">
  5 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="4.5 .3 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="4.5 1.5 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="3.5 .5 1.5" alwaysOnTop={true} thickness="0.122">
  3 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 .5 1.5" to="3.5 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 2.5 1.5" to="3.7 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 .5 1.5" to="1.5 .5 1.5" alwaysOnTop={true} thickness="0.1">
  2 canais
</LineAnnotation>

<LineAnnotation color="#33ff33" from="1.5 0.5 1.5" to="1.5 0.3 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="1.5 0.5 1.5" to="0.5 0.5 1.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#33ff33" from="0.5 0.5 1.5" to="0.5 0.5 0.5" alwaysOnTop={true} thickness="0.071">
  1 canal
</LineAnnotation>

<LineAnnotation color="#ff3333" from="0.5 1.5 1.5" to="0.5 1.3 1.5" alwaysOnTop={true} thickness="0.071">
  sem canais
</LineAnnotation>

<LineAnnotation color="#ff3333" from="1.5 1.5 0.5" to="1.5 1.3 0.5" alwaysOnTop={true} thickness="0.071">
  sem canais
</LineAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

---

Aqui está um exemplo de uma boa estrutura:

<GameScene zoom="2.5" interactive={true}>
  <ImportStructure src="../assets/assemblies/treelike_network_structure.snbt" />

    <BoxAnnotation color="#dddddd" min="6.9 0 4.9" max="9.1 4 7.1" thickness="0.05">
        Observe que os provedores de padrões estão em grupos separados de 8.
    </BoxAnnotation>

    <BoxAnnotation color="#dddddd" min="5 4 4" max="8 5 5" thickness="0.05">
        Dois cabos comuns cheios de canais que se juntam significam que você precisa de um cabo denso.
    </BoxAnnotation>

    <BoxAnnotation color="#dddddd" min="5 0 13" max="8 1 14" thickness="0.05">
        Diferentes cores de cabo são usadas para evitar que cabos adjacentes se conectem.
    </BoxAnnotation>


  <IsometricCamera yaw="315" pitch="30" />
</GameScene>

## Modos de canal

O AE2 10.0.0 para Minecraft 1.18 traz novas opções para mudar como os canais do AE2 se comportam no seu mundo. Há uma
nova opção de configuração na seção geral (`channels`) que controla isso, e um novo comando no jogo para operadores
mudarem o modo e a configuração de dentro do jogo. O comando é `/ae2 channelmode <mode>` para mudá-lo e
`/ae2 channelmode` para mostrar o modo atual. Quando o modo é alterado dentro do jogo, todas as redes existentes
reiniciam e passam a usar o novo modo imediatamente.

Isso traz de volta e aprimora a opção que existia no Minecraft 1.12, além de oferecer opções melhores para jogadores que
só querem uma jogabilidade um pouco mais tranquila, sem remover a mecânica por completo.

A tabela a seguir lista os modos disponíveis no arquivo de configuração e no comando.

| Configuração | Descrição |
| ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `default` | O modo padrão, com as capacidades de canal de cabos e redes ad-hoc descritas ao longo deste site |
| `x2` | Todas as capacidades de canal são dobradas (16 em cabo normal, 64 em cabo denso, redes ad-hoc suportam 16 canais) |
| `x3` | Todas as capacidades de canal são triplicadas (24 no cabo normal, 96 no cabo denso, redes ad-hoc suportam 24 canais) |
| `x4` | Todas as capacidades de canal são quadruplicadas (32 em cabo normal, 128 em cabo denso, redes ad-hoc suportam 32 canais) |
| `x5` a `x20` | Todas as capacidades de canal são multiplicadas por esse número (`x10` é 80 no cabo normal, 320 no cabo denso, e redes ad-hoc suportam 80 canais) |
| `infinite` | Todas as restrições de canal são removidas. Os controladores ainda reduzem *significativamente* o consumo de energia das redes. Cabos inteligentes só alternam entre totalmente apagados (nenhum canal passando) e totalmente acesos (1 ou mais canais passando). |