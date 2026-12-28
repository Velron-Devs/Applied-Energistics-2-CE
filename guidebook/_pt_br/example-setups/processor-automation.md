---
navigation:
  parent: example-setups/example-setups-index.md
  title: Automação de Processadores
  icon: logic_processor
---

# Automação da Produção de Processadores

Há muitas maneiras de automatizar [processadores](../items-blocks-machines/processors.md), e esta é uma delas.

Este esquema geral pode ser feito com qualquer tipo de tubo de logística de itens, conduíte, duto ou seja lá como o mod
chama, desde que você possa filtrá-lo.

![Diagrama do Fluxo do Processo](../assets/diagrams/processor_flow_diagram.png)

Aqui está detalhado como fazer isso só com o AE2, usando [sub-redes de "tubo"](pipe-subnet.md).

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md). Se você só quer automatizar um processador isoladamente, troque o
provedor de padrões por outro barril e coloque os ingredientes direto no barril de cima.

Por acaso, isto é retrocompatível com versões anteriores do AE2 porque, mesmo que o <ItemLink id="inscriber" /> dependa
do lado, as sub-redes de tubo ainda inserem e extraem pelas faces corretas.

## Uma Lição de Codificação de Padrões

Muitas vezes, o [padrão](../items-blocks-machines/patterns.md) que você precisa codificar **NÃO VAI CORRESPONDER AO QUE
VOCÊ VÊ NO JEI**, nem ao que o JEI gera quando você clica no botão +. Neste caso, o JEI vai gerar 2 padrões separados,
um para os componentes impressos e outro para a montagem final, e o padrão dos componentes impressos vai incluir uma
[prensa](../items-blocks-machines/presses.md). Não é isso que queremos, porque não é isso que a montagem vai fazer.
Queremos 1 padrão que receba os recursos brutos e produza o processador pronto e, como a prensa já está no inscritor,
não devemos colocá-la no padrão.

---

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/processor_automation.snbt" />

  <BoxAnnotation color="#dddddd" min="5 1 0" max="6 2 1" thickness=".05">
        (1) Provedor de Padrões: Na configuração padrão, com os padrões de processamento relevantes.

        <Row>
            ![Padrão lógico](../assets/diagrams/logic_pattern_small.png)
            ![Padrão de cálculo](../assets/diagrams/calculation_pattern_small.png)
            ![Padrão de Engenharia](../assets/diagrams/engineering_pattern_small.png)
        </Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4.7 2 0" max="5 3 1" thickness=".05">
        (2) Ponto de Armazenamento #1: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 1 0" max="4.3 2 1" thickness=".05">
        (3) Ponto de Exportação #1: Filtrado para Silício, tem 2 Cartões de Aceleração
        <Row><ItemImage id="silicon" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 4 0" max="4.3 3 1" thickness=".05">
        (4) Ponto de Exportação #2: Filtrado para Barra de Ouro, tem 2 Cartões de Aceleração
        <Row><ItemImage id="minecraft:gold_ingot" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 5 0" max="4.3 4 1" thickness=".05">
        (5) Ponto de Exportação #3: Filtrado para Cristal de Quartzo Certus, tem 2 Cartões de Aceleração
        <Row><ItemImage id="certus_quartz_crystal" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 6 0" max="4.3 5 1" thickness=".05">
        (6) Ponto de Exportação #4: Filtrado para Diamante, tem 2 Cartões de Aceleração
        <Row><ItemImage id="minecraft:diamond" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 3 0" max="2 2 1" thickness=".05">
        (7) Ponto de Exportação #5: Filtrado para Pó de Redstone, tem 2 Cartões de Aceleração
        <Row><ItemImage id="minecraft:redstone" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 1 0" max="3 2 1" thickness=".05">
        (8) Inscritor #1: Na configuração padrão. Tem uma Prensa Inscritora de Silício e 4 Cartões de Aceleração
        <Row><ItemImage id="silicon_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 3 0" max="3 4 1" thickness=".05">
        (9) Inscritor #2: Na configuração padrão. Tem uma Prensa Inscritora Lógica e 4 Cartões de Aceleração
        <Row><ItemImage id="logic_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 4 0" max="3 5 1" thickness=".05">
        (10) Inscritor #3: Na configuração padrão. Tem uma Prensa Inscritora de Cálculo e 4 Cartões de Aceleração
        <Row><ItemImage id="calculation_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 5 0" max="3 6 1" thickness=".05">
        (11) Inscritor #4: Na configuração padrão. Tem uma Prensa Inscritora de Engenharia e 4 Cartões de Aceleração
        <Row><ItemImage id="engineering_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 2 0" max="1 3 1" thickness=".05">
        (12) Inscritor #5: Na configuração padrão. Tem 4 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 2 0" max="3 1 1" thickness=".05">
        (13) Ponto de Importação #1: Na configuração padrão, tem 2 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 4 0" max="3 3 1" thickness=".05">
        (14) Ponto de Importação #2: Na configuração padrão, tem 2 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 5 0" max="3 4 1" thickness=".05">
        (15) Ponto de Importação #3: Na configuração padrão, tem 2 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 6 0" max="3 5 1" thickness=".05">
        (16) Ponto de Importação #4: Na configuração padrão, tem 2 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 3 0" max="1 3.3 1" thickness=".05">
        (17) Ponto de Armazenamento #2: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 1.7 0" max="1 2 1" thickness=".05">
        (18) Ponto de Armazenamento #3: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 0" max="0.7 3 1" thickness=".05">
        (19) Ponto de Importação #5: Na configuração padrão, tem 2 Cartões de Aceleração
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="5 0.7 0" max="6 1 1" thickness=".05">
        (20) Ponto de Armazenamento #4: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.3 2.7 0.3" max="3.7 3 0.7" thickness=".05">
        A Fibra de Quartzo alimenta os 3 inscritores, porque os inscritores funcionam como cabos e assim transmitem
        energia
  </BoxAnnotation>

<DiamondAnnotation pos="7 1.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="185" pitch="5" />
</GameScene>

## Configurações

* O <ItemLink id="pattern_provider" /> (1) está na configuração padrão, com cada <ItemLink id="processing_pattern" />
  necessário. Observe que os padrões vão direto dos recursos brutos ao processador pronto, e eles **NÃO** incluem a
  [prensa](../items-blocks-machines/presses.md).

  ![Padrão lógico](../assets/diagrams/logic_pattern.png)
  ![Padrão de cálculo](../assets/diagrams/calculation_pattern.png)
  ![Padrão de Engenharia](../assets/diagrams/engineering_pattern.png)

* Cada <ItemLink id="storage_bus" /> (2, 17, 18, 20) está na configuração padrão.
* Cada <ItemLink id="export_bus" /> (3–7) está filtrado para o respectivo ingrediente. Eles têm 2 unidades de
  <ItemLink id="speed_card" />.
    <Row>
      <ItemImage id="silicon" scale="2" />
      <ItemImage id="minecraft:gold_ingot" scale="2" />
      <ItemImage id="certus_quartz_crystal" scale="2" />
      <ItemImage id="minecraft:diamond" scale="2" />
      <ItemImage id="minecraft:redstone" scale="2" />
    </Row>
* Cada <ItemLink id="import_bus" /> (13–16, 19) está na configuração padrão. Eles têm 2 unidades de
  <ItemLink id="speed_card" />.
* Cada <ItemLink id="inscriber" /> está na configuração padrão. Eles têm a [prensa](../items-blocks-machines/presses.md)
  correspondente e 4 unidades de <ItemLink id="speed_card" />.
   <Row>
     <ItemImage id="silicon_press" scale="2" />
     <ItemImage id="logic_processor_press" scale="2" />
     <ItemImage id="calculation_processor_press" scale="2" />
     <ItemImage id="engineering_processor_press" scale="2" />
   </Row>

## Como funciona

1. O <ItemLink id="pattern_provider" /> envia os ingredientes para o barril.
2. A primeira [sub-rede de tubo](pipe-subnet.md) (laranja) puxa do barril o silício, o pó de redstone e o ingrediente do
   processador em questão (Barra de Ouro, Cristal de Quartzo Certus ou Diamante) e os coloca no
   <ItemLink id="inscriber" /> correspondente.
3. Os quatro primeiros <ItemLink id="inscriber" /> fazem o <ItemLink id="printed_silicon" /> e o
   <ItemLink id="printed_logic_processor" />, <ItemLink id="printed_calculation_processor" /> ou
   <ItemLink id="printed_engineering_processor" />.
4. A segunda e a terceira [sub-rede de tubo](pipe-subnet.md) (verdes) tiram os circuitos impressos dos quatro primeiros
   <ItemLink id="inscriber" /> e os colocam no quinto <ItemLink id="inscriber" />, o da montagem final.
5. O quinto <ItemLink id="inscriber" /> monta o [processador](../items-blocks-machines/processors.md).
6. A quarta [sub-rede de tubo](pipe-subnet.md) (roxa) coloca o processador no provedor de padrões, devolvendo-o à rede
   principal.