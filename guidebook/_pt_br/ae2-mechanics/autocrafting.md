---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Fabricação automática
  icon: pattern_provider
---

# Fabricação automática

### A Mais Importante

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/autocraft_setup_greebles.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

A fabricação automática é uma das principais funções do AE2. Em vez de ter que fabricar manualmente a quantidade certa
de cada subingrediente e ficar labutando como um *plebeu*, você pode pedir ao seu sistema ME que faça isso por você. Ou
fabricar itens automaticamente e exportá-los para algum lugar. Ou manter automaticamente certas quantidades de itens em
estoque por meio de um engenhoso comportamento emergente. Também funciona com fluidos e, se você tiver certos
complementos para outros tipos de materiais de mods, como os gases do Mekanism, com esses materiais também. É muito bom.

É um assunto bem complexo, então aperte os cintos e vamos lá.

Uma montagem de fabricação automática tem 3 coisas:
- Aquilo que envia a requisição de fabricação
- A CPU de fabricação
- O <ItemLink id="pattern_provider" />.

Aqui está o que acontece:

1.  Algo cria uma requisição de fabricação. Pode ser você no terminal clicando em algo que pode ser fabricado
    automaticamente, ou um ponto de exportação ou uma interface com cartão de fabricação solicitando um dos itens que
    estão configurados para exportar ou estocar.

*   (**IMPORTANTE:** use a tecla que você definiu para "escolher bloco" (geralmente o botão do meio do mouse) para
    requisitar a fabricação de algo que você já tem em estoque; isso pode entrar em conflito com mods de organização de
    inventário),

2.  O sistema ME calcula os ingredientes necessários e as etapas de fabricação prévias para atender à requisição e os
    armazena na CPU de fabricação selecionada

3.  O <ItemLink id="pattern_provider" /> com o [padrão](../items-blocks-machines/patterns.md) correspondente envia os
    ingredientes especificados no padrão para qualquer inventário adjacente. No caso de uma receita de bancada de
    trabalho (um "padrão de fabricação"), será um <ItemLink id="molecular_assembler" />. No caso de uma receita que não
    é de bancada (um "padrão de processamento"), será outro bloco, máquina ou uma montagem elaborada controlada por
    redstone.

4.  O resultado da fabricação volta ao sistema de alguma forma, seja por um ponto de importação, por uma interface ou
    sendo enviado de volta a um provedor de padrões. **Observe que precisa ocorrer um evento de "item entrando no
    sistema"; você não pode simplesmente canalizar o resultado para um baú com um <ItemLink id="storage_bus" /> nele.**

5.  Se essa fabricação for um pré-requisito para outra fabricação da requisição, os itens ficam guardados naquela CPU de
    fabricação e depois são usados nessa fabricação.

## Receitas Recursivas

<ItemImage id="minecraft:netherite_upgrade_smithing_template" scale="4" />

Uma coisa com que o algoritmo de fabricação automática *não* consegue lidar são receitas recursivas. Por exemplo,
receitas de duplicação como "1 pó de redstone = 2 pó de redstone", ao jogar redstone em uma Poça de Mana do Botania.
Outro exemplo seriam os moldes de ferraria do Minecraft vanilla. No entanto, há [uma maneira de lidar com estas
receitas.](../example-setups/recursive-crafting-setup.md)

# Padrões

<ItemImage id="crafting_pattern" scale="4" />

Os padrões são feitos em um <ItemLink id="pattern_encoding_terminal" /> a partir de padrões em branco.

Existem vários tipos diferentes de padrão para coisas diferentes:

*   O <ItemLink id="crafting_pattern" /> codifica receitas feitas em uma bancada de trabalho. Ele pode ser colocado
    diretamente em um <ItemLink id="molecular_assembler" /> para fazê-lo fabricar o resultado sempre que receber os
    ingredientes, mas seu uso principal é em um <ItemLink id="pattern_provider" /> ao lado de um montador molecular. Os
    provedores de padrões têm um comportamento especial neste caso e enviam o padrão correspondente junto com os
    ingredientes para os montadores adjacentes. Como os montadores ejetam automaticamente o resultado das fabricações
    nos inventários adjacentes, um montador em um provedor de padrões é tudo o que você precisa para automatizar padrões
    de fabricação.

***

*   O <ItemLink id="smithing_table_pattern" /> é muito parecido com o padrão de fabricação, mas codifica receitas de
    bancada de ferraria. Ele também é automatizado por um provedor de padrões e um montador molecular, e funciona
    exatamente da mesma forma. Na verdade, padrões de fabricação, ferraria e alvenaria podem ser usados na mesma
    montagem.

***

*   O <ItemLink id="stonecutting_pattern" /> é muito parecido com o padrão de fabricação, mas codifica receitas de
    cortador de pedras. Ele também é automatizado por um provedor de padrões e um montador molecular, e funciona
    exatamente da mesma forma. Na verdade, padrões de fabricação, ferraria e alvenaria podem ser usados na mesma
    montagem.

***

*   É do <ItemLink id="processing_pattern" /> que vem grande parte da flexibilidade da fabricação automática. Ele é o
    tipo mais genérico, dizendo apenas "se um provedor de padrões enviar estes ingredientes aos inventários adjacentes,
    o sistema ME receberá estes itens em algum momento do futuro próximo ou distante". É com ele que você fará
    fabricação automática com quase qualquer máquina de mod, ou com fornalhas e afins. Como eles têm um uso muito geral
    e não se importam com o que acontece entre o envio dos ingredientes e o recebimento do resultado, você pode fazer
    coisas bem malucas, como enviar os ingredientes para uma cadeia de produção industrial complexa inteira, que vai
    separar as coisas, receber outros ingredientes de fazendas de produção infinita e imprimir o roteiro completo de Bee
    Movie: o sistema ME não se importa, contanto que receba o resultado especificado pelo padrão. Na verdade, nem se
    importa se os ingredientes estão relacionados ao resultado de alguma forma. Você poderia dizer a ele "1 Tábuas de
    Cerejeira = 1 Estrela do Nether" e fazer sua fazenda de Wither matar um Wither ao receber as Tábuas de Cerejeira, e
    funcionaria.

É possível usar mais de um <ItemLink id="pattern_provider" /> com padrões idênticos, e eles funcionam em paralelo. Além
disso, você pode fazer um padrão dizer, por exemplo, 8 pedregulhos = 8 pedras em vez de 1 pedregulho = 1 pedra, e o
provedor de padrões vai inserir 8 pedregulhos na sua montagem de fundição a cada operação, em vez de um por vez.

## A Forma Mais Geral de "Padrão"

Na verdade, existe uma forma de "padrão" ainda mais "geral" que o padrão de processamento. Um
<ItemLink id="level_emitter" /> com um cartão de fabricação pode ser configurado para emitir um sinal de redstone a fim
de fabricar algo. Este "padrão" não define os ingredientes, nem se importa com eles. Tudo o que ele diz é "Se você
emitir redstone deste emissor de nível, o sistema ME receberá este item em algum momento do futuro próximo ou distante".
Isso costuma ser usado para ligar e desligar fazendas infinitas que não exigem ingredientes de entrada, ou para ativar
um sistema que lida com receitas recursivas (que a fabricação automática padrão não entende), como, por exemplo, "1
pedregulho = 2 pedregulhos" se você tiver uma máquina que duplica pedregulho.

# A CPU de Fabricação

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/crafting_cpus.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

CPUs de fabricação gerenciam requisições/trabalhos de fabricação. Elas armazenam os ingredientes intermediários enquanto
trabalhos de fabricação com várias etapas são executados, e afetam o tamanho que os trabalhos podem ter e, até certo
ponto, a velocidade com que são concluídos. Elas são multiblocos e precisam ser prismas retangulares com pelo menos 1
armazenamento de fabricação.

CPUs de fabricação são formadas por:

*   (Obrigatório) [Armazenamentos de fabricação](../items-blocks-machines/crafting_cpu_multiblock.md), disponíveis em
    todos os tamanhos padrão de célula (1k, 4k, 16k, 64k, 256k). Eles armazenam os ingredientes e ingredientes
    intermediários envolvidos em uma fabricação, então são necessários armazenamentos maiores ou em maior quantidade
    para a CPU lidar com trabalhos com mais ingredientes.
*   (Opcional) <ItemLink id="crafting_accelerator" />, que faz o sistema enviar lotes de ingredientes dos provedores de
    padrões com mais frequência. Isso permite, por exemplo, que um provedor de padrões cercado por 6 montadores
    moleculares envie ingredientes para todos os 6 de uma vez (e, portanto, use todos), em vez de apenas um.
*   (Opcional) <ItemLink id="crafting_monitor" />, que exibe o trabalho que a CPU está executando no momento. Ele pode
    ser colorido com um <ItemLink id="color_applicator" />
*   (Opcional) <ItemLink id="crafting_unit" />, que apenas preenche espaço para que a CPU forme um prisma retangular.

Cada CPU de fabricação cuida de 1 requisição ou trabalho; então, se quiser requisitar um processador de cálculo e 256
pedras lisas ao mesmo tempo, você precisa de 2 multiblocos de CPU.

Elas podem ser configuradas para atender requisições de jogadores, da automação (pontos de exportação e interfaces) ou
de ambos.

# Provedores de Padrões

<Row>
<BlockImage id="pattern_provider" scale="4" />

<BlockImage id="pattern_provider" p:push_direction="up" scale="4" />

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/blocks/cable_pattern_provider.snbt" />
</GameScene>
</Row>

O <ItemLink id="pattern_provider" /> é a principal forma pela qual o seu sistema de fabricação automática interage com o
mundo. Ele envia os ingredientes de seus [padrões](../items-blocks-machines/patterns.md) aos inventários adjacentes, e
itens podem ser inseridos nele para entrarem na rede. Muitas vezes é possível economizar um canal levando por tubos o
resultado de uma máquina de volta a um provedor de padrões próximo (muitas vezes o mesmo que enviou os ingredientes) em
vez de usar um <ItemLink id="import_bus" /> para puxar o resultado da máquina para a rede.

Vale notar que, como ele envia os ingredientes diretamente do [armazenamento de
fabricação](../items-blocks-machines/crafting_cpu_multiblock.md#armazenamento-de-fabricação) de uma CPU de fabricação,
ele na verdade nunca tem os ingredientes no próprio inventário, então você não pode retirá-los dele por tubos. Você
precisa fazer o provedor enviar para outro inventário (como um barril) e então puxar de lá com um tubo.

Vale notar também que o provedor precisa enviar TODOS os ingredientes de uma vez; ele não consegue enviar meio lote. Dá
para tirar proveito disso.

Provedores de padrões têm uma interação especial com interfaces em [sub-redes](../ae2-mechanics/subnetworks.md): se a
interface não tiver sido modificada (nada nos espaços de requisição), o provedor ignora a interface por completo e envia
direto para o [armazenamento](../ae2-mechanics/import-export-storage.md) dessa sub-rede, sem passar pela interface nem
enchê-la de lotes de receitas e, mais importante, sem inserir o próximo lote até haver espaço no armazenamento.

Vários provedores de padrões com padrões idênticos são permitidos e funcionam em paralelo.

Os provedores de padrões tentam distribuir seus lotes em rodízio entre todas as faces, usando assim em paralelo todas as
máquinas conectadas.

## Variantes

Os Provedores de Padrões têm 3 variantes: normal, direcional e plano. Isso afeta para quais lados específicos eles
enviam ingredientes, de quais recebem itens e a quais fornecem conexão de rede.

*   Os provedores de padrões normais enviam ingredientes para todos os lados, recebem entradas de todos os lados e, como
    a maioria das máquinas do AE2, funcionam como um cabo, fornecendo conexão de rede a todos os lados.

*   Provedores de padrões direcionais são feitos usando uma <ItemLink id="certus_quartz_wrench" /> em um provedor de
    padrões normal para mudar a direção dele. Eles só enviam ingredientes para o lado selecionado, recebem entradas de
    todos os lados e, especificamente, não fornecem uma conexão de rede no lado selecionado. Isso permite que eles
    enviem para máquinas do AE2 sem conectar as redes, caso você queira criar uma sub-rede.

*   Provedores de padrões planos são uma [subparte de cabo](../ae2-mechanics/cable-subparts.md) e, por isso, vários
    podem ser colocados no mesmo cabo, o que permite montagens compactas. Eles agem de forma parecida com o lado
    selecionado de um provedor de padrões direcional: fornecem padrões, recebem entradas e não oferecem conexão de rede
    em sua face.

Provedores de padrões podem ser alternados entre normal e plano em uma grade de fabricação.

## Confirgurações

Provedores de padrões possuem uma variedade de modos:

*   **Modo de Bloqueio** impede que o provedor envie um novo lote de ingredientes se já houver ingredientes na máquina.
*   **Travar processamento** pode travar o provedor sob várias condições de redstone, ou até que o resultado da
    fabricação anterior seja inserido naquele provedor de padrões específico.
*   O provedor pode ser mostrado ou oculto no <ItemLink id="pattern_access_terminal" />.

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. No caso de vários
[padrões](../items-blocks-machines/patterns.md) para o mesmo item, os padrões em provedores de maior prioridade serão
usados em vez dos padrões em provedores de menor prioridade, a menos que a rede não tenha os ingredientes do padrão de
maior prioridade.

# Montadores Moleculares

<BlockImage id="molecular_assembler" scale="4" />

O <ItemLink id="molecular_assembler" /> recebe os itens inseridos nele e executa a operação definida por um
<ItemLink id="pattern_provider" /> adjacente, ou pelo <ItemLink id="crafting_pattern" />,
<ItemLink id="smithing_table_pattern" /> ou <ItemLink id="stonecutting_pattern" /> inserido, e depois envia o resultado
aos inventários adjacentes.

Seu principal uso é ao lado de um <ItemLink id="pattern_provider" />. Os provedores de padrões têm um comportamento
especial neste caso, e enviam aos montadores adjacentes informações sobre o padrão em questão junto com os ingredientes.
Como os montadores ejetam automaticamente o resultado das fabricações nos inventários adjacentes (e, portanto, nos
espaços de retorno do provedor de padrões), um montador em um provedor de padrões é tudo o que você precisa para
automatizar padrões de fabricação.

<GameScene zoom="4" background="transparent">
<ImportStructure src="../assets/assemblies/assembler_tower.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>
