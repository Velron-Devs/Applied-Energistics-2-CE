---
navigation:
  parent: occultae-index.md
  title: Conclave
  icon: ae2:conclave_throne
  position: 7
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
- ae2:sigil_zagan
---

# Conclave

O fim da escada. Um **Conclave** é um altar que chama um dos demônios da Goetia para servir à rede ME, em troca de
um sacrifício e de um tributo em almas que nunca para.

## O altar

O <ItemLink id="conclave_throne" /> fica no centro de um piso de <ItemLink id="conclave_stone" />, cercado de
colunas de <ItemLink id="conclave_pillar" /> com uma vela (qualquer uma) no topo. O Trono liga no cabo ME.

* **Altar menor** (Presidentes e Duques): piso 5×5 e 4 colunas de 2 Pilares nos cantos.
* **Altar maior** (Reis): piso 7×7 e 8 colunas de 3 Pilares (cantos e meio de cada lado).

Clique no Trono com um **sigilo** para dizer quem será chamado. A janela mostra o sacrifício, o que a rede já tem e o
que falta no altar.

## O pacto

1. **Invocar** tira o sacrifício da rede (almas e itens) e o próprio demônio aparece sobre o Trono,
   girando devagar, com as cabeças seguindo quem olha.
2. Enquanto durar, o demônio dá o poder dele à **rede inteira**.
3. A cada minuto ele cobra um **tributo em almas** do seu tema. Em cada ciclo ele tem um **capricho**, um tipo de
   alma sorteado do tema e mostrado na janela: cobra o tributo nessas almas, ou o **dobro** em outras almas do tema.
   Faltou, o pacto quebra. Uma fazenda de almas de um bicho só não sustenta um demônio.

Tirar o sigilo, quebrar o altar ou dispensar o demônio também acaba o pacto, e o sacrifício não volta. Uma rede
aguenta **um Rei** e **dois** Duques ou Presidentes ao mesmo tempo, cada demônio uma vez só.

## Os demônios

| Demônio | Patente | Poder | Sacrifício | Tributo |
|---|---|---|---|---|
| <ItemLink id="sigil_paimon" /> | Rei | toda receita de mesa de trabalho vira padrão; o Trono faz na hora | 32 almas de aldeão, 4 de Evocador, 2 estrelas do Nether, 2 essências de Marid, 8 Processadores Anímicos | 32 almas/min |
| <ItemLink id="sigil_belial" /> | Rei | **canais infinitos**: a rede ignora o limite de canais do AE2 (cabos e rede sem controlador) | 32 almas de blaze, 16 de esqueleto wither, 2 estrelas do Nether, 2 essências de Marid, 8 Latões de Salomão | 32 almas/min |
| <ItemLink id="sigil_bune" /> | Duque | **Cofre de Bune**: armazenamento sem limite de tipos nem de quantidade. Se o pacto quebra, o cofre **tranca** até Bune voltar | 32 almas de piglin, 16 blocos de ouro, 8 de esmeralda, 4 Latões de Salomão | 8 almas/min |
| <ItemLink id="sigil_zagan" /> | Rei | o minério bruto que entra na rede vira o **dobro** em lingotes (1 ferro bruto → 2 lingotes de ferro); um pedido de crafting que espera minério bruto ainda o recebe | 32 almas de vaca, 16 de afogado, 2 estrelas do Nether, 2 essências de Marid, 8 blocos de ouro bruto, 8 de ferro bruto | 32 almas/min |
| <ItemLink id="sigil_glasya_labolas" /> | Presidente | os Altares colhem sem energia, cada alma sai em dobro e o raio deles cresce 4 blocos | 16 almas de saqueador, 4 de Vingador, 4 Latões de Salomão, 1 essência de Marid | 8 almas/min |
| <ItemLink id="sigil_marbas" /> | Presidente | toda máquina para onde um Pattern Provider da rede empurra trabalha no **dobro da velocidade** (fornalhas, máquinas de outros mods, a Molecular Assembler e o Inscriber) | 8 almas de golem de ferro, 16 de zumbi, 4 Latões de Salomão, 8 Processadores de Engenharia, 1 essência de Marid | 8 almas/min |

Temas: **Paimon** aldeão, bruxa, enderman, Evocador; **Belial** blaze, esqueleto wither, ghast, cubo de magma; **Zagan** vaca, afogado, bruxa, piglin zumbificado; **Bune** piglin, piglin zumbificado, zumbi, esqueleto; **Glasya-Labolas** saqueador, Vingador, aranha, hoglin; **Marbas** golem de ferro, zumbi, zumbi do deserto, aranha da caverna.

Cada sigilo mostra o demônio como o *Ars Goetia* o descreve: **Paimon** vem coroado, precedido de um cortejo de
trombetas e címbalos; **Belial**, como dois anjos numa carruagem de fogo; **Bune**, um dragão de três cabeças (cão,
grifo e homem); **Glasya-Labolas**, um cão com asas de grifo; **Marbas**, um grande leão de pata de Latão, com engrenagens girando
nas costas; **Zagan**, um touro com asas de grifo e chifres com ponta de ouro.

Os padrões de Paimon têm prioridade baixa: os que você codificar ganham deles. O Cofre de Bune fica guardado no
mundo; quebrar o Trono leva o cofre junto no item.

## Fazendo o Conclave

O gargalo é o <ItemLink id="iesnium_alloy_ingot" />: cada lingote é um ritual **Marid** de 12 ingredientes no Grande Círculo de Salomão (dois
blocos de iesnium, Liga Anímica, essência de Afrit...) com o sacrifício de um Evocador, Vingador, Devastador ou Piglin
Brutamontes, e rende **um**. À mão é um martírio de tigelas; numa [Câmara Ritual](ritual-chamber.md) Marid com a linha Anímica, ligada à
rede, a alma do sacrifício vem do [Altar](soul-reliquary.md).

Com o Latão, o resto é mesa de trabalho: 8 OutraPedras em volta de um Latão dão 8 Pedras do Conclave, e duas Pedras
empilhadas dão 2 Pilares. Só o Trono volta ao círculo, num ritual **Marid** cheio. Um altar menor leva **5 Latões**;
um altar de Rei, **10** (mais 4 do Trono). Veja com os próprios olhos:

<RecipeFor id="iesnium_alloy_ingot" />

<RecipeFor id="conclave_throne" />

<RecipeFor id="conclave_stone" />

<RecipeFor id="conclave_pillar" />

<RecipeFor id="sigil_paimon" />

<RecipeFor id="sigil_belial" />

<RecipeFor id="sigil_bune" />

<RecipeFor id="sigil_glasya_labolas" />

<RecipeFor id="sigil_marbas" />

<RecipeFor id="sigil_zagan" />
