---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Multibloco da CPU de Fabricação (Armazenamento, Coprocessador, Monitor, Unidade)
  icon: 1k_crafting_storage
  position: 210
categories:
- devices
item_ids:
- ae2:1k_crafting_storage
- ae2:4k_crafting_storage
- ae2:16k_crafting_storage
- ae2:64k_crafting_storage
- ae2:256k_crafting_storage
- ae2:crafting_accelerator
- ae2:dense_crafting_accelerator
- ae2:hyperdense_crafting_accelerator
- ae2:quantum_crafting_accelerator
- ae2:interstellar_crafting_accelerator
- ae2:crafting_monitor
- ae2:crafting_unit
---

# A CPU de Fabricação

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/crafting_cpus.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<Row>
  <BlockImage id="1k_crafting_storage" scale="4" />

  <BlockImage id="crafting_accelerator" scale="4" />

  <BlockImage id="crafting_monitor" scale="4" />

  <BlockImage id="crafting_unit" scale="4" />
</Row>

CPUs de fabricação gerenciam requisições/trabalhos de fabricação. Elas armazenam os ingredientes intermediários enquanto
trabalhos de fabricação com várias etapas são executados, e afetam o tamanho que os trabalhos podem ter e, até certo
ponto, a velocidade com que são concluídos. Veja [fabricação automática](../ae2-mechanics/autocrafting.md) para mais
detalhes.

Cada CPU de fabricação cuida de 1 requisição ou trabalho; então, se quiser requisitar um processador de cálculo e 256
pedras lisas ao mesmo tempo, você precisa de 2 multiblocos de CPU.

Elas podem ser configuradas para atender requisições de jogadores, da automação (pontos de exportação e interfaces) ou
de ambos.

Clicar com o botão direito em uma delas abre uma interface de status de fabricação, onde você pode conferir o progresso
da fabricação que a CPU está executando.

## Confirgurações

*   A CPU pode ser configurada para aceitar requisições somente de jogadores, somente da automação (como um
    <ItemLink id="export_bus" /> com <ItemLink id="crafting_card" />) ou de ambos.

## Construção

CPUs de Fabricação são multiblocos e precisam ser prismas retangulares sólidos, sem lacunas. Elas são feitas de vários
componentes.

Cada CPU deve conter pelo menos 1 bloco de armazenamento de fabricação (e a menor CPU possível é, na verdade, um único
armazenamento de fabricação de 1k).

# Unidade de fabricação

<BlockImage id="crafting_unit" scale="4" />

(Opcional) As unidades de fabricação apenas preenchem espaço em uma CPU para que ela forme um prisma retangular sólido,
caso você não tenha os outros componentes em quantidade suficiente. Elas também são um ingrediente base dos outros
componentes.

<RecipeFor id="crafting_unit" />

# Armazenamento de Fabricação

<Row>
  <BlockImage id="1k_crafting_storage" scale="4" />

  <BlockImage id="4k_crafting_storage" scale="4" />

  <BlockImage id="16k_crafting_storage" scale="4" />

  <BlockImage id="64k_crafting_storage" scale="4" />

  <BlockImage id="256k_crafting_storage" scale="4" />
</Row>

(Obrigatório) Os armazenamentos de fabricação existem em todos os tamanhos padrão de célula (1k, 4k, 16k, 64k, 256k).
Eles guardam os ingredientes e os ingredientes intermediários envolvidos em uma fabricação, então é preciso ter
armazenamentos maiores ou em maior número para a CPU lidar com fabricações com mais ingredientes.

<Column>
  <Row>
    <RecipeFor id="1k_crafting_storage" />

    <RecipeFor id="4k_crafting_storage" />

    <RecipeFor id="16k_crafting_storage" />
  </Row>

  <Row>
    <RecipeFor id="64k_crafting_storage" />

    <RecipeFor id="256k_crafting_storage" />
  </Row>
</Column>

# Unidade de Co Processamento de Fabricação

<BlockImage id="crafting_accelerator" scale="4" />

(Opcional) Os coprocessadores de fabricação fazem o sistema enviar lotes de ingredientes de cada
<ItemLink id="pattern_provider" /> com mais frequência, pois fazem a CPU processar os ticks mais rápido. Isso permite
que elas acompanhem máquinas que processam rápido. Um exemplo disso é um provedor de padrões cercado por vários blocos
de <ItemLink id="molecular_assembler" />, que consegue enviar ingredientes mais rápido do que um único montador consegue
processar e, assim, distribui os lotes de ingredientes entre os montadores ao redor.

Algumas receitas complexas têm várias etapas que podem ser feitas em paralelo, como fazer tábuas e livros
simultaneamente para fazer estantes. Na tela de status da fabricação (que aparece ao clicar com o botão direito em uma
CPU ou pelo ícone de martelo em um [terminal](terminals.md)), essas etapas aparecem como "agendadas". Cada coprocessador
extra permite que mais uma dessas etapas seja feita em paralelo (e, portanto, apareça como "fabricando"). No entanto,
isso não é tão relevante, porque normalmente você terá, só pela velocidade de inserção, mais coprocessadores do que o
número de etapas de uma receita que poderiam ser feitas em paralelo.

<RecipeFor id="crafting_accelerator" />

As unidades de coprocessamento por níveis fazem o trabalho de muitos coprocessadores em um único bloco:

<Row>
  <BlockImage id="dense_crafting_accelerator" scale="3" />

  <BlockImage id="hyperdense_crafting_accelerator" scale="3" />

  <BlockImage id="quantum_crafting_accelerator" scale="3" />

  <BlockImage id="interstellar_crafting_accelerator" scale="3" />
</Row>

| Unidade | Coprocessadores |
| --- | --- |
| Densa | 10 |
| Hiperdensa | 40 |
| Quântica | 70 |
| Interestelar | 200 |

<RecipeFor id="dense_crafting_accelerator" />

<RecipeFor id="hyperdense_crafting_accelerator" />

<RecipeFor id="quantum_crafting_accelerator" />

<RecipeFor id="interstellar_crafting_accelerator" />

# Monitor de Fabricação

<BlockImage id="crafting_monitor" scale="4" />

(Opcional) O monitor de fabricação mostra a fabricação que a CPU está executando no momento. A tela pode ser colorida
com um <ItemLink id="color_applicator" />.

<RecipeFor id="crafting_monitor" />
