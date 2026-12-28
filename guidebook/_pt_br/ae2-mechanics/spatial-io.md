---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: E/S Espacial
  icon: spatial_storage_cell_2
---

# E/S Espacial

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/spatial_storage_1x1x1.snbt" />

  <BoxAnnotation color="#33dd33" min="1 1 1" max="2 2 2">
        O volume a ser movido
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />

</GameScene>

A E/S Espacial é uma forma de recortar e colar volumes físicos de espaço no seu mundo. Ela pode ser usada para mover uma
<ItemLink id="flawless_budding_quartz" />, ter na sua base uma sala em que você troca o interior para usos diferentes,
ou até mover o portal do End!

Ela funciona *trocando* o volume definido por um volume de tamanho idêntico na dimensão de armazenamento espacial,
enviando o que estiver no conjunto de pilões para a dimensão de armazenamento espacial, e o que estiver na dimensão para
o conjunto de pilões.

Isso significa que, se você tiver como viajar entre dimensões (a E/S espacial *pode* ser usada para fazer um
teletransportador, mas isso é muito complexo, meio gambiarra e foge do escopo deste guia), pode usar as células
espaciais como máquinas compactas de tamanho personalizado ou dimensões de bolso.

# A Montagem Multibloco

A E/S Espacial exige uma disposição específica dos seus componentes para funcionar e para definir o volume a ser
recortado e colado.

Todos os componentes precisam estar na mesma [rede](me-network-connections.md) para funcionar, e você só pode ter uma
montagem de E/S espacial em uma rede. Por isso, recomenda-se uma [sub-rede](subnetworks.md).

## O Porto de Entrada/Saída Espacial

<BlockImage id="spatial_io_port" p:powered="true" scale="4" />

O <ItemLink id="spatial_io_port" /> controla a operação de E/S espacial. Ele mostra estatísticas sobre a montagem
multibloco e guarda as [células espaciais](../items-blocks-machines/spatial_cells.md)

Ele mostra
- A [energia](energy.md) armazenada e máxima na rede
- Energia necessária para executar a operação. Ela pode ser bem grande e é consumida instantaneamente, então
  certifique-se de ter [células de energia](../items-blocks-machines/energy_cells.md) suficientes para comportar tudo.
- Eficiência do conjunto de pilões
- Tamanho do volume definido

Para executar uma operação de E/S espacial, coloque uma célula de armazenamento espacial no espaço de entrada e dê um
pulso de redstone ao porto de E/S espacial. Ele então vai *trocar* o volume dentro dos pilões pelo volume na dimensão de
armazenamento espacial. Isso significa que, se você enviar um conjunto de blocos para a dimensão de armazenamento
espacial, *depois colocar outro conjunto de blocos nos pilões*, puser a célula de volta no espaço de entrada e acionar o
porto de E/S de novo, o 2º conjunto de blocos vai desaparecer e o 1º conjunto vai reaparecer.

**CUIDADO: qualquer entidade no volume definido, inclusive você, será levada junto, e, se você não tiver como sair,
ficará preso na dimensão de armazenamento espacial, em uma caixa escura e sem nada.** Use isso para pregar peças nos
seus amigos!

## Pilões

<BlockImage id="spatial_pylon" p:powered_on="true" scale="4" />

Os blocos <ItemLink id="spatial_pylon" /> são a parte principal de uma montagem de E/S espacial e definem o volume
afetado.

O volume é definido pela caixa delimitadora externa dos pilões, reduzida em 1 bloco em todas as direções.

As regras são:
- Tamanho mínimo de 3x3x3 (que define um volume 1x1x1)
- Todos os pilões espaciais devem estar na caixa delimitadora externa
- Todos os pilões espaciais devem estar na mesma rede
- Todos os pilões devem ter pelo menos 2 blocos de comprimento

Por exemplo, digamos que você queira definir um volume de 3x3x3. Seguindo a regra 2, todos os pilões precisam estar
dentro de uma casca de 5x5x5 ao redor do volume que você quer definir. Eles podem estar em praticamente qualquer
configuração, contanto que fiquem contidos nessa casca de 5x5x5 com 1 bloco de espessura.

<GameScene zoom="4" interactive={true}>
<ImportStructure src="../assets/assemblies/spatial_storage_3x3x3_pylon_demonstration.snbt" />

<BoxAnnotation color="#33dd33" min="1 1 1" max="4 4 4">
        O volume a ser movido
  </BoxAnnotation>

<BoxAnnotation color="#3333ff" min="5 5 0" max="0 0 5">
  </BoxAnnotation>

<IsometricCamera yaw="195" pitch="30" />
</GameScene>

Uma montagem mais razoável é esta:

<GameScene zoom="4" interactive={true}>
<ImportStructure src="../assets/assemblies/better_spatial_storage_3x3x3.snbt" />

<BoxAnnotation color="#33dd33" min="1 1 1" max="4 4 4">
        O volume a ser movido
  </BoxAnnotation>

<BoxAnnotation color="#3333ff" min="5 5 0" max="0 0 5">
  </BoxAnnotation>

<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Eficiência

A eficiência do conjunto de pilões depende de quanto da casca você preenche. Montagens mínimas ao redor de grandes
volumes serão muito ineficientes e podem exigir *bilhões* de AE.

## Dimensões da Célula

Depois que uma [célula espacial](../items-blocks-machines/spatial_cells.md) é usada, ela ganha um conjunto permanente de
dimensões XYZ (por exemplo, 3x4x2) e fica ligada a um volume de espaço na dimensão de armazenamento espacial. **VOCÊ NÃO
PODE RESETAR, REFORMATAR NEM REDIMENSIONAR UMA CÉLULA ESPACIAL DEPOIS QUE ELA FOI USADA.** Faça uma nova célula se
quiser usar dimensões diferentes.

Essas não são as mesmas dimensões que aparecem no nome de uma célula; uma célula 16^3 pode ter quaisquer dimensões *de
até* 16x16x16

Note que este volume é direcional e não pode ser girado. Um volume de 2x2x3 não é o mesmo que um volume de 3x2x2, embora
tenham o mesmo tamanho.

se as dimensões XYZ de uma célula não corresponderem ao volume definido (visto no porto de E/S), o porto de E/S não
funcionará.