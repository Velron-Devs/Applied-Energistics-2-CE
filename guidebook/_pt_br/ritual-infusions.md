---
navigation:
  parent: occultae-index.md
  title: Infusões Rituais
  icon: ae2:chalk_anima
  position: 65
---

# Infusões Rituais

Um ritual do Occultism, feito à mão: desenhe o círculo anímico do tier, ponha a peça na **tigela dourada** e os ingredientes
nas tigelas sacrificiais, e comece como qualquer ritual. O item volta **o mesmo**, com os encantamentos e a
durabilidade, mais uma infusão. Funciona com equipamento de qualquer mod (pelas tags `ae2:infusable/...`). Uma
infusão por item.

| Infusão | Pentáculo | Vai em | Ingredientes |
|---|---|---|---|
| **Elmo do Terceiro Olho** | Círculo Anímico Menor (Foliot) | capacetes | 2 datura, otherworld essence, <ItemLink id="spirit_quartz" /> |
| **Ferramenta Vinculada** | Círculo Anímico (Djinni) | picaretas, pás, machados, enxadas | 2 fluix pearls, <ItemLink id="anima_alloy_ingot" />, pérola do Ender |
| **Lâmina Ceifadora** | Círculo Anímico Maior (Afrit) | espadas e machados | essência de Afrit, soul gem, 2 <ItemLink id="anima_alloy_ingot" />; sacrifício de um mob comum |
| **Peitoral Anímico** | Grande Círculo de Salomão (Marid) | peitorais | essência de Marid, totem da imortalidade, <ItemLink id="anima_processor" />, 2 <ItemLink id="iesnium_alloy_ingot" /> |
| **Botas Etéreas** | Círculo Anímico Menor (Foliot) | botas | 2 penas, membrana de phantom, <ItemLink id="spirit_quartz" /> |
| **Arco Anímico** | Círculo Anímico (Djinni) | arcos | 2 fluix crystals, <ItemLink id="anima_alloy_ingot" />, flecha espectral |
| **Ferramenta Ígnea** | Círculo Anímico Maior (Afrit) | picaretas, pás, machados, enxadas | essência de Afrit, 2 varas de blaze, <ItemLink id="anima_alloy_ingot" /> |
| **Grevas Coletoras** | Grande Círculo de Salomão (Marid) | calças | essência de Marid, olho do Ender, <ItemLink id="anima_processor" />, 2 <ItemLink id="iesnium_alloy_ingot" /> |

* **Elmo do Terceiro Olho:** na cabeça, dá o Terceiro Olho do Occultism: você vê os blocos do Outro Mundo, sem o
  filtro roxo nem o ícone do efeito (o Terceiro Olho da datura continua com os dois).
* **Ferramenta Vinculada:** os drops de cada bloco que você quebra vão direto para a rede ME vinculada (pagando a
  energia do AE2); o que não couber cai como sempre.
* **Lâmina Ceifadora:** o mob que ela mata manda a alma para a rede vinculada, pela energia que o Altar paga por alma.
  Jogadores, chefes, mobs da tag `ae2:soulless` e mobs invocados de uma alma não dão nada.
* **Peitoral Anímico:** na hora de morrer, gasta 16 almas da rede vinculada (das mais abundantes primeiro) e te salva
  como um totem; depois descansa 5 minutos. Não salva do vazio nem do `/kill`.
* **Botas Etéreas:** nos pés, a queda não machuca.
* **Arco Anímico:** sem flechas no inventário, cada disparo tira uma flecha comum da rede vinculada (pagando a
  energia do AE2). Com flechas suas, usa as suas; Infinidade e o criativo não gastam.
* **Ferramenta Ígnea:** o que o bloco quebrado dropa sai fundido, como da fornalha (minério vira lingote, areia vira
  vidro). Não precisa de vínculo.
* **Grevas Coletoras:** o que você pega do chão vai direto para a rede vinculada (pagando a energia do AE2); o que não
  couber vai para o inventário. Agachado, pega normalmente.

## Giz Anímico e os círculos anímicos

Os rituais do mod (criação e infusão) usam pentáculos próprios, os **círculos anímicos**, desenhados com o
<ItemLink id="chalk_anima" /> e com gizes do Occultism: giz branco impuro, dois <ItemLink id="spirit_quartz" /> e
areia (ou terra) das almas fazem o giz impuro, que o **Spirit Fire** purifica. Ele funciona como os gizes do Occultism
(um glifo por clique, gasta com o uso); o giz arco-íris e o do vazio também valem.

<RecipeFor id="chalk_anima_impure" />

Cada tier repete o círculo do anterior no centro e soma um anel que alterna Giz Anímico com a cor do tier, com outra
cor nos pontos cardeais:

* **Círculo Anímico Menor** (Foliot, 9×9): anímico e roxo, pontos de fundação (branco, cinza ou preto), quatro velas.
* **Círculo Anímico** (Djinni, 13×13): anel de anímico e verde-lima, pontos de fundação sem o branco, quatro crânios.
* **Círculo Anímico Maior** (Afrit, 17×17): anel de anímico e laranja, pontos **vermelhos** (essência de Afrit),
  quatro cristais sintonizados com espíritos e mais quatro velas.
* **Grande Círculo de Salomão** (Marid, 21×21): anel de anímico e **azul** (essência de Marid), pontos pretos, quatro
  crânios de esqueleto wither e mais quatro cristais.

O desenho de cada um, com o botão de visualizar no mundo, está no Dicionário dos Espíritos, na aba **Pentáculos**
(e no atalho da aba **Occult AE**). Na [Câmara Ritual](ritual-chamber.md), a linha **Anímica** embute os círculos
(do Djinni ao Marid) e faz os rituais de criação do mod; as infusões continuam só à mão.

## Vínculo

A Ferramenta Vinculada, o Arco Anímico, a Lâmina Ceifadora, o Peitoral Anímico e as Grevas Coletoras precisam de uma rede: **shift + clique direito em
qualquer máquina do Occult AE** (um Altar, um Zelador, uma Câmara...) com o item na mão. A máquina tem que estar na
mesma dimensão, carregada e ligada; senão, o item funciona como um comum. A dica do item mostra onde ele está vinculado.
