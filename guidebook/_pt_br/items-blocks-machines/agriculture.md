---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Automação de Agricultura
  icon: molecular_assembler
  position: 312
categories:
- machines
item_ids:
- ae2:crop_assembly_chamber
- ae2:biomaterial_synthesis_chamber
- ae2:amplification_card
- ae2:yield_synthesis_card
- ae2:milk_protein
- ae2:fungus_mixture
---

# Automação de Agricultura

Com Mystical Agriculture instalado, duas máquinas cultivam plantações e fazem materiais biológicos dentro da rede. O
item no espaço delas é só um modelo: ele nunca é gasto. No Fabric, é preciso o port não
oficial de Mystical Agriculture.

Cada ciclo custa 200 AE e leva 10 segundos, ou 1 segundo com dois <ItemLink id="speed_card" />. A energia pode vir da
rede ou de cabos de FE, que enchem uma reserva interna que a máquina usa primeiro.

## Câmara de Montagem de Plantações

Feita com seis <ItemLink id="energy_cell" /> em volta de um <ItemLink id="molecular_assembler" />, com um acelerador de
crescimento em cima e outro embaixo.

Ela dá o que a plantação totalmente crescida soltaria ao ser quebrada, com as sementes. Nada é plantado no mundo. Ela
aceita tudo o que cresce em estágios, inclusive as sementes de Mystical Agriculture, sem precisar de terra arada nem do
bloco que a plantação exige. As flores dão 3 iguais e a flor do coro dá a si mesma e uma fruta do coro.

Também precisa de 1 balde de água por ciclo. O tanque dela guarda 200 baldes, pode ser enchido por canos e é usado antes
da água da rede.

O Cartão de Amplificação triplica a produção. Cabem até 6, e ele é feito com quatro destas câmaras, quatro
coprocessadores de fabricação e um cartão avançado.

## Câmara de Síntese de Biomateriais

Feita com um <ItemLink id="molecular_assembler" /> cercado por oito <ItemLink id="fluix_crystal" />.

| Modelo | Produtos |
| --- | --- |
| Ovo gerador de galinha | Ovo |
| Ovo gerador de ovelha | Lã branca |
| Ovo gerador de vaca | Proteína do Leite |
| Ovo gerador de coguvaca | Proteína do Leite e Mistura de Fungos |
| Muda | 5 troncos e a muda, mais uma maçã com o carvalho |
| Cogumelo ou fungo do Nether | 3 iguais |

Com Industrial Foregoing, as mudas também dão látex, os ovos geradores dão o fluido da receita da perfuratriz a laser de
fluidos e as outras criaturas dão gosma rosa e carne líquida. Os discos de monstros também servem de modelo: cada ciclo
dá o de todas as criaturas formadas.

O Cartão de Rendimento de Síntese triplica a produção. Cabem até 6, e ele é feito como o de amplificação, com estas
câmaras.

## Saída

O botão da esquerda escolhe para onde vão os produtos: para a rede, ou só para os recipientes dos lados escolhidos. No
segundo modo, ou sem uma rede funcionando, o que não couber se perde. Cuide do espaço.

A Proteína do Leite tira os efeitos como o leite e, com um balde de água, faz um balde de leite. A Mistura de Fungos é
comida como o ensopado de cogumelos, é feita com dois cogumelos e, com uma tigela, faz ensopado.
