---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Provedor de Padrões
  icon: pattern_provider
  position: 210
categories:
- devices
item_ids:
- ae2:pattern_provider
- ae2:cable_pattern_provider
- ae2:mega_pattern_provider
- ae2:cable_mega_pattern_provider
---

# O Provedor de Padrões

<Row gap="20">
<BlockImage id="pattern_provider" scale="8" />
<BlockImage id="pattern_provider" p:push_direction="up" scale="8" />
<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_pattern_provider.snbt" />
</GameScene>
</Row>

Os provedores de padrões são a principal forma pela qual seu sistema de [fabricação
automática](../ae2-mechanics/autocrafting.md) interage com o mundo. Eles enviam os ingredientes dos seus
[padrões](patterns.md) para inventários adjacentes, e itens podem ser inseridos neles para entrar na rede. Muitas vezes
é possível economizar um canal levando por tubos o resultado de uma máquina de volta a um provedor de padrões próximo
(muitas vezes o mesmo que enviou os ingredientes) em vez de usar um <ItemLink id="import_bus" /> para puxar o resultado
da máquina para a rede.

Vale notar que, como ele envia os ingredientes diretamente do [armazenamento de
fabricação](crafting_cpu_multiblock.md#armazenamento-de-fabricação) de uma CPU de fabricação, ele na verdade nunca tem
os ingredientes no próprio inventário, então você não pode retirá-los dele por tubos. Você precisa fazer o provedor
enviar para outro inventário (como um barril) e então puxar de lá com um tubo.

Vale notar também que o provedor precisa enviar TODOS os ingredientes de uma vez; ele não consegue enviar meio lote. Dá
para tirar proveito disso.

Os provedores de padrões têm uma interação especial com interfaces em [sub-redes](../ae2-mechanics/subnetworks.md): se a
interface não foi modificada (nada nos espaços de requisição), o provedor ignora a interface por completo e envia direto
para o [armazenamento](../ae2-mechanics/import-export-storage.md) daquela sub-rede, pulando a interface sem enchê-la com
lotes de receitas e, mais importante, sem inserir o próximo lote até haver espaço na máquina. Isso funciona corretamente
com o modo de bloqueio: o provedor monitora os espaços da máquina em busca de ingredientes, em vez dos espaços da
interface.

Por exemplo, esta montagem envia tanto o item a ser fundido quanto o combustível direto para os espaços correspondentes
da fornalha. Você pode usar isso para que um provedor de padrões abasteça vários lados de uma máquina ou várias
máquinas.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/furnace_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1) Provedor de Padrões: A variante direcional, obtida com uma chave de quartzo certus, com os padrões de
        processamento relevantes.

        ![Padrão de ferro](../assets/diagrams/furnace_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (2) Interface: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="1.3 2 1">
        (3) Ponto de Armazenamento #1: Filtrado para carvão.
        <ItemImage id="minecraft:coal" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 2 0" max="1 2.3 1">
        (4) Ponto de Armazenamento #2: Filtrado para bloquear carvão, usando um cartão inversor.
        <Row><ItemImage id="minecraft:coal" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Esta é uma ilustração geral de como abastecer várias máquinas

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        Interface (precisa ser plana, não de bloco inteiro)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        Pontos de Armazenamento
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        Lugares que você quer abastecer com o provedor de padrões
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

Vários provedores de padrões com padrões idênticos são permitidos e funcionam em paralelo.

Os provedores de padrões tentam distribuir seus lotes em rodízio entre todas as faces, usando assim em paralelo todas as
máquinas conectadas.

## Variantes

Os Provedores de Padrões vêm em 3 variantes: normal, direcional e plana/[subparte](../ae2-mechanics/cable-subparts.md).
Isso afeta para quais lados específicos eles enviam ingredientes, de quais recebem itens e a quais fornecem conexão de
rede.

* Os provedores de padrões normais enviam ingredientes para todos os lados, recebem entradas de todos os lados e, como a
  maioria das máquinas do AE2, agem como um cabo, fornecendo [conexões de
  rede](../ae2-mechanics/me-network-connections.md) a todos os lados.

* Provedores de padrões direcionais são feitos usando uma <ItemLink id="certus_quartz_wrench" /> em um provedor de
  padrões normal para mudar a direção dele. Eles só enviam ingredientes para o lado selecionado, recebem entradas de
  todos os lados e, especificamente, não fornecem [conexão de rede](../ae2-mechanics/me-network-connections.md) no lado
  selecionado. Isso permite que eles enviem para máquinas do AE2 sem conectar as redes, caso você queira criar uma
  sub-rede.

* Os provedores de padrões planos são [subpartes de cabo](../ae2-mechanics/cable-subparts.md), por isso vários podem ser
  colocados no mesmo cabo, permitindo montagens compactas. Eles funcionam como o lado selecionado de um provedor de
  padrões direcional: fornecem padrões, recebem entradas e **não** fornecem [conexão de
  rede](../ae2-mechanics/me-network-connections.md) em sua face.

Provedores de padrões podem ser alternados entre normal e plano em uma grade de fabricação.

## Confirgurações

Provedores de padrões possuem uma variedade de modos:

*   **Modo de Bloqueio** impede que o provedor envie um novo lote de ingredientes se já houver ingredientes na máquina.
*   **Travar processamento** pode travar o provedor sob várias condições de redstone, ou até que o resultado da
    fabricação anterior seja inserido naquele provedor de padrões específico.
*   O provedor pode ser mostrado ou oculto no <ItemLink id="pattern_access_terminal" />.

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. No caso de vários
[padrões](patterns.md) para o mesmo item, os padrões em provedores de maior prioridade serão usados em vez dos padrões
em provedores de menor prioridade, a menos que a rede não tenha os ingredientes do padrão de maior prioridade.

## Um equívoco comum

Por algum motivo as pessoas continuam fazendo isso, não entendo por quê, mas estou colocando isto aqui na esperança de
ajudar. (Talvez as pessoas se enganem, achando que um <ItemLink id="export_bus" /> é a única forma de as coisas saírem
da rede, sem saber que os provedores de padrões também exportam coisas)

Isso não fará o que você quer que faça. Como explicado em [cabos](cables.md), cabos não são tubos de itens. Eles não têm
inventário interno, e os provedores não enviam nada para eles.

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_1.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        Não é um alto-forno
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

Como o provedor não tem para onde enviar nada, ele não conseguirá funcionar. Tudo o que ele está fazendo aqui é agir
como um cabo, conectando o <ItemLink id="export_bus" /> à rede.

O provedor também não vai, de alguma forma, dizer ao <ItemLink id="export_bus" /> o que exportar; o ponto de exportação
simplesmente exportará tudo o que você colocar no filtro dele.

O que fizemos essencialmente aqui é isto:

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_2.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        Não é um alto-forno
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

Provavelmente o que você queria mesmo fazer é isto, em que o provedor de padrões pode exportar o conteúdo dos seus
padrões para a máquina adjacente:

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/assemblies/provider_misconception_3.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 3" max="2 1 4">
        Não é um alto-forno
  </BoxAnnotation>

  <IsometricCamera yaw="95" pitch="5" />
</GameScene>

## Uso com Montadores Moleculares

O <ItemLink id="molecular_assembler" /> é basicamente como qualquer outra máquina. Ele tem um inventário no qual se
podem inserir itens, depois executa uma ação sobre o que está nesse inventário e então, como muitas máquinas, envia o
resultado para um inventário adjacente. Assim, eles devem ser usados com provedores como qualquer outra máquina, com uma
adição:

Os montadores podem pegar o padrão desejado de um <ItemLink id="crafting_pattern" />,
<ItemLink id="smithing_table_pattern" /> ou <ItemLink id="stonecutting_pattern" /> inserido diretamente no montador.
Isso é útil em uma linha de montagem, mas seria irritante precisar de um montador dedicado para cada receita de
fabricação.

Por isso, os provedores de padrões têm uma funcionalidade especial com os montadores: eles podem enviar os dados do
padrão junto com os ingredientes. Assim, basta colocar um montador ao lado de um provedor de padrões, e o provedor
poderá usar o montador para todos os seus padrões de fabricação, ferraria e alvenaria.

É simples assim, basta colocar os padrões nos provedores:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/assembler_tower.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

*Observe que aqui há exatamente 8 provedores, o número máximo de canais que podem passar por um único montador, provedor
ou cabo não denso.*

## MEGA Pattern Provider

<Row>
<BlockImage id="mega_pattern_provider" scale="4" />
<ItemImage id="cable_mega_pattern_provider" scale="4" />
</Row>

O <ItemLink id="mega_pattern_provider" /> faz o mesmo com o dobro de espaços: guarda até 18 padrões.

## Receitas

<RecipeFor id="pattern_provider" />

<RecipeFor id="cable_pattern_provider" />

<Recipe id="network/blocks/mega_pattern_provider" />

<RecipeFor id="cable_mega_pattern_provider" />
