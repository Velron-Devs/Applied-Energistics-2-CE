---
navigation:
  title: Primeiros passos (1.20+)
  position: 10
---

<div class="notification is-info">
  As informações a seguir se aplicam somente ao Applied Energistics 2 no Minecraft 1.20 e mais recentes.
</div>

# Primeiros passos

## Obtendo os Materiais Iniciais

<GameScene zoom="4" background="transparent">
  <ImportStructure src="assets/assemblies/meteor_interior.snbt" />
</GameScene>

Para começar no Applied Energistics 2, primeiro é preciso encontrar um [meteorito](ae2-mechanics/meteorites.md). Eles
são bem comuns e costumam deixar buracos enormes no terreno, então você provavelmente já topou com um nas suas viagens.
Se não topou, pode fabricar uma <ItemLink id="meteorite_compass" />, que apontará para o
<ItemLink id="mysterious_cube" /> mais próximo.

Depois de encontrar um meteorito, minere até o centro dele. Você vai encontrar agregados de quartzo certus, brotos de
quartzo certus, [drusas de quartzo certus](items-blocks-machines/budding_certus.md) de vários tipos e um Cubo Misterioso
no centro.

Minere os agregados de quartzo certus e quaisquer blocos de quartzo certus que encontrar. (O quartzo certus também pode
ser minerado de [minério](items-blocks-machines/certus_quartz_ore.md).) Você também pode pegar as drusas de certus, mas
sem Toque Suave elas se degradam em 1 nível.

Não quebre nenhuma drusa de certus infalível, pois mesmo com Toque Suave ela se degrada para uma drusa de certus
imperfeita, e repará-la de volta para infalível custa uma estrela do Nether.

Minere também o Cubo Misterioso no centro do meteorito para obter todas as 4 prensas inscritoras.

## Cultivando Quartzo Certus

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_certus_1.snbt" />
</GameScene>

Os brotos de quartzo certus nascem das [drusas de quartzo certus](items-blocks-machines/budding_certus.md), como na
ametista. Se você quebrar um broto que não terminou de crescer, ele solta um <ItemLink id="certus_quartz_dust" />, e a
Fortuna não altera essa quantidade. Se você quebrar um agregado totalmente crescido, ele solta quatro unidades de
<ItemLink id="certus_quartz_crystal" />, e a Fortuna aumenta essa quantidade.

Existem 4 níveis de drusas de certus: Infalível, Imperfeita, Barata e Danificada.

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_blocks.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

Cada vez que um broto avança mais um estágio, a drusa tem uma chance de se degradar em um nível, até virar um bloco de
quartzo certus comum. Elas podem ser reparadas (e novas drusas criadas) jogando a drusa (ou um bloco de quartzo certus)
na água com uma ou mais unidades de <ItemLink id="charged_certus_quartz_crystal" />.

<RecipeFor id="damaged_budding_quartz" />

As drusas de certus infalíveis não se degradam e geram certus infinitamente. No entanto, elas não podem ser movidas com
uma picareta, nem mesmo com Toque Suave (mas *podem* ser movidas com o [armazenamento
espacial](ae2-mechanics/spatial-io.md)), e [fabricá-las](items-blocks-machines/budding_certus.md#receitas) custa uma
estrela do Nether.

Sozinhos, os brotos de quartzo certus crescem muito devagar. Felizmente, o <ItemLink id="growth_accelerator" /> acelera
enormemente esse processo quando colocado ao lado da drusa. Sua primeira prioridade deve ser construir alguns deles.

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_certus_2.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

Se você não tiver quartzo suficiente para fazer também um <ItemLink id="energy_acceptor" /> ou uma
<ItemLink id="vibration_chamber" />, pode fazer uma <ItemLink id="crank" /> e prendê-la na ponta do seu acelerador.

A coleta automática do certus é [descrita aqui](example-setups/simple-certus-farm.md).

## Um Parêntese Rápido sobre o Fluix

Outro material de que você vai precisar é o Fluix, que você já encontrou ao fazer os aceleradores de crescimento. Ele é
feito jogando certus carregado, redstone e quartzo do Nether na água. Fazer isso automaticamente é "deixado como um
exercício para o leitor."

O <ItemLink id="charger" /> é necessário para produzir <ItemLink id="charged_certus_quartz_crystal" />, se você ainda
não fez um.

## Inscrevendo Alguns Processadores

Ao saquear um meteorito, você terá encontrado quatro "prensas" ao quebrar o Cubo Misterioso. Elas são usadas no
<ItemLink id="inscriber" /> para fazer os três tipos de processador.

<ItemGrid>
  <ItemIcon id="silicon_press" />

  <ItemIcon id="logic_processor_press" />

  <ItemIcon id="calculation_processor_press" />

  <ItemIcon id="engineering_processor_press" />
</ItemGrid>

O inscritor é uma máquina em que o lado importa, assim como a fornalha do jogo base. Inserir por cima ou por baixo
coloca os itens nos espaços de cima ou de baixo, e inserir pela lateral ou por trás os coloca no espaço central. Os
resultados podem ser retirados pela lateral ou por trás.

Para facilitar a automação com funis (e talvez reduzir o macarrão de tubos), os inscritores podem ser girados com uma
<ItemLink id="certus_quartz_wrench" />.

Produza alguns processadores de cada tipo como preparação para o próximo passo: montar um sistema ME bem básico.
Automatizar a produção de processadores é "[deixado como um exercício para o
leitor](example-setups/processor-automation.md)".

## Tecnologia de Matéria e Energia: Redes ME e Armazenamento

### O que é armazenamento ME?

Pronuncia-se Emm-Eee e significa Matéria Energia.

Matéria Energia é o principal componente do Applied Energistics 2; é como a versão de cientista maluco de um baú
multibloco, e pode revolucionar o seu armazenamento. O ME é muito diferente dos outros sistemas de armazenamento do
Minecraft, e pode ser preciso pensar um pouco fora da caixa para se acostumar com ele; mas, quando você começar, grandes
quantidades de armazenamento em um espaço minúsculo e vários terminais de acesso são apenas a ponta do iceberg do que se
tornará possível.

### O que eu preciso saber para começar?

Primeiro, o ME armazena itens dentro de outros itens, chamados [células de
armazenamento](items-blocks-machines/storage_cells.md); há 5 níveis, com quantidades cada vez maiores de armazenamento.
Para usar uma célula de armazenamento, ela deve ser colocada dentro de um <ItemLink id="chest" /> ou um
<ItemLink id="drive" />.

O <ItemLink id="chest" /> mostra o conteúdo da célula assim que ela é colocada dentro dele, e você pode colocar e
retirar itens como se fosse um <ItemLink id="minecraft:chest" />, com a diferença de que os itens ficam na verdade
guardados nas células de armazenamento, e não no próprio <ItemLink id="chest" />.

O <ItemLink id="chest" /> é bem situacional e tem utilidade limitada. Para realmente aproveitar o AE2, você precisa
montar uma [Rede ME](ae2-mechanics/me-network-connections.md).

## Seu primeiro sistema ME

Agora que você tem todos os materiais e máquinas básicos do Applied Energistics 2, pode fazer seu primeiro sistema ME
(Matéria Energia). Ele será bem básico: sem fabricação automática, sem logística, só um armazenamento simples, bacana e
pesquisável.

<GameScene zoom="6" interactive={true}>
<ImportStructure src="assets/assemblies/tiny_me_system.snbt" />

</GameScene>

*   Lista de ingredientes:
    * 1x <ItemLink id="drive" />
    * 1x <ItemLink id="terminal" /> ou <ItemLink id="crafting_terminal" />
    * 1x <ItemLink id="energy_acceptor" />
    * Alguns [cabos](items-blocks-machines/cables.md), de vidro, cobertos ou inteligentes, mas não densos
    * Algumas [células de armazenamento](items-blocks-machines/storage_cells.md), de preferência da variedade de 4k, que
      tem um bom equilíbrio entre capacidade e tipos (seria mais eficiente
      [particionar](items-blocks-machines/cell_workbench.md) uma mistura de 4k e 1k, mas essa é uma complexidade em que
      não vamos entrar agora)
---
1.  Coloque o gabinete no chão.
2.  O aceitador de energia (e vários outros [dispositivos](ae2-mechanics/devices.md) do AE2) vem em 2 formatos, cubo e
    plano. Dá para alternar entre eles em uma grade de fabricação. Se o seu aceitador de energia for um cubo, coloque-o
    ao lado do gabinete. Se for um quadrado plano, coloque um cabo no gabinete e coloque o aceitador nele.
3.  Leve energia até o aceitador de energia com um cabo/tubo/conduíte do seu mod de geração de energia favorito.
4.  Coloque um cabo em cima do gabinete (ou em outro lugar na altura dos olhos) e coloque nele o seu terminal ou
    terminal de fabricação.
5.  Coloque suas células de armazenamento no gabinete
6.  Lucro
7.  Fuce nas configurações do terminal
8.  Deleite-se com seu poder e sua capacidade supremos
9.  Perceba que esta rede é, no fim das contas, bem pequena

### Expandindo sua rede

Agora você tem um armazenamento básico e acesso a ele. É um bom começo, mas você provavelmente vai querer automatizar
algum processamento.

Um ótimo exemplo disso é colocar um <ItemLink id="export_bus" /> em cima de uma fornalha para despejar minérios, e um
<ItemLink id="import_bus" /> embaixo da fornalha para retirar os minérios fundidos.

O <ItemLink id="export_bus" /> permite exportar itens da rede para o inventário conectado, enquanto o
<ItemLink id="import_bus" /> importa itens do inventário conectado para a rede.

### Ultrapassando Limites

A esta altura, você provavelmente já tem perto de 8 [dispositivos](ae2-mechanics/devices.md); quando chegar a 9, vai ter
que começar a gerenciar os [canais](ae2-mechanics/channels.md). Muitos dispositivos — mas não todos — requerem um canal
para funcionar.

Por padrão, uma rede suporta 8 canais; quando passar desse limite, você terá que adicionar um
<ItemLink id="controller" /> à sua rede. isso permite expandir muito a sua rede. Os [cabos
inteligentes](items-blocks-machines/cables.md) permitem ver como os canais são distribuídos pela sua rede. Use-os
bastante no começo para aprender como os canais se comportam, ou se você tiver muita redstone e pedra luminosa.
