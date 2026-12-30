---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Almas de Criaturas
  icon: mob_soul_storage_cell_1k
  position: 414
categories:
- tools
item_ids:
- ae2:soul_reliquary
- ae2:soul_designator
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
- ae2:mob_soul_storage_cell_1k
- ae2:mob_soul_storage_cell_4k
- ae2:mob_soul_storage_cell_16k
- ae2:mob_soul_storage_cell_64k
- ae2:spirit_quartz
- ae2:spirit_geode
- ae2:small_spirit_quartz_bud
- ae2:medium_spirit_quartz_bud
- ae2:large_spirit_quartz_bud
- ae2:spirit_quartz_cluster
- ae2:chalk_anima
- ae2:chalk_anima_impure
- ae2:anima_alloy_ingot
- ae2:anima_press
- ae2:printed_anima_circuit
- ae2:anima_processor
---

# Almas de Criaturas

Com o Occultism, a rede pode guardar as almas das criaturas, cada tipo em separado.
Elas não têm relação com as [almas](souls.md) do Industrial Foregoing Souls.

As almas aparecem nos terminais com a forma da sua criatura. Suas células guardam 8 almas por byte e até 63 tipos de
criaturas. Elas podem ser particionadas, e aceitam um Cartão Inversor, um de Distribuição Igualitária e um de Destruição de
Sobras.

Para filtrar por uma alma, clique com o botão direito em um espaço de filtro com uma Gema da Alma cheia. Em um terminal, clique
com o botão direito com ela para guardar a alma e ficar com a gema. Uma [Câmara de Rituais](ritual_chamber.md)
pode devolver as almas às gemas, se `ritualChamberSoulGems` estiver ativado na configuração.

<OptionalSection modId="occultism">
  <RecipeFor id="mob_soul_storage_cell_1k" />

  <RecipeFor id="mob_soul_storage_cell_4k" />

  <RecipeFor id="mob_soul_storage_cell_16k" />

  <RecipeFor id="mob_soul_storage_cell_64k" />
</OptionalSection>

## Altar de Almas

Coloca na rede as almas das criaturas que morrem ao redor dele, não importa o que as mate. Elas continuam soltando seus itens.
Ele alcança 4 blocos para cada lado, para cima e para baixo, e o botão à esquerda da tela marca essa área no mundo. Precisa de
um canal, e se conecta por qualquer lado, menos por cima.

Cada criatura custa 100 AE, e mais 5 AE por ponto da sua vida máxima. Sem essa energia, ou sem espaço para a alma, o altar não
colhe nada. Jogadores, suportes de armadura e chefes não dão alma.

Ele tem 2 espaços para cartões:
- **Cartão de Alcance**: mais 2 blocos em cada direção.
- **Cartão Amplificador**: mais 1 alma por criatura, por 3 vezes a energia. Com dois, 3 almas por 9 vezes a energia.

O filtro aceita ovos geradores e Gemas da Alma cheias, e o campo acima dele filtra as criaturas pelas suas tags, como no
<ItemLink id="export_bus" />. O botão à esquerda alterna entre colher apenas essas criaturas ou todas as outras. Com o filtro
vazio, colhe todas.

Clique nele com o botão direito com uma Gema da Alma, Gema da Trindade ou Gema de Alma Frágil cheia para guardar a criatura como
alma. Funis e tubos também podem inseri-las, e a gema vazia vai para a rede. Os Soul Vials do Ender IO e a Mob Imprisonment
Tool do Industrial Foregoing também servem.

Criaturas que ficam na área sem vida por 5 segundos, por causa de um erro, são removidas.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_reliquary" />

  <RecipeFor id="reliquary_card_range" />

  <RecipeFor id="reliquary_card_amplifier" />
</OptionalSection>

## Designador de Almas

Configura de longe o filtro de um Altar de Almas. Agache e clique com o botão direito no altar para vinculá-lo, e depois clique
com o botão direito em uma criatura para adicioná-la ao filtro ou removê-la.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_designator" />
</OptionalSection>

Ele também vincula [Âncoras de Invocação](summoner.md) a um Invocador.

## Materiais

- **Quartzo Espiritual**: jogue <ItemLink id="charged_certus_quartz_crystal" /> no Fogo Espiritual.
- **Geodo Espiritual**: enquanto houver fogo espiritual a até 3 blocos, Quartzo Espiritual cresce nos lados livres, como
  na ametista germinante.
- **Giz de Anima**: jogue Giz de Anima Impuro no Fogo Espiritual. Ele desenha os glifos do Círculo de Anima, um pentáculo do
  Dicionário dos Espíritos.
- **Liga de Anima**: um ritual no Círculo de Anima com o Livro de Vínculo: Djinni vinculado, 2 lingotes de ferro e 2 Quartzos
  Espirituais, em que uma criatura comum é sacrificada. Rende 2.
- **Prensa Inscritora de Anima**: outro ritual no mesmo círculo, com um bloco de ferro, 2 Ligas de Anima, um Quartzo Espiritual e
  2 Outras Pedras. O <ItemLink id="inscriber" /> a copia com um bloco de ferro.

<OptionalSection modId="occultism">
  <RecipeFor id="chalk_anima_impure" />

  <RecipeFor id="printed_anima_circuit" />

  <RecipeFor id="anima_processor" />
</OptionalSection>
