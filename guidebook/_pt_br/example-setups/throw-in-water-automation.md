---
navigation:
  parent: example-setups/example-setups-index.md
  title: Automação de Jogar na Água
  icon: fluix_crystal
---

# Automação de receitas de jogar na água

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md).

Algumas receitas exigem que os itens sejam jogados na água (embora uma montagem parecida possa ser usada para jogar
itens em outros lugares). Isso pode ser automatizado com um <ItemLink id="formation_plane" />, um
<ItemLink id="annihilation_plane" /> e um pouco de infraestrutura de apoio (são basicamente 2 [sub-redes de
tubo](pipe-subnet.md) modificadas).

Esta montagem deve ser usada junto com a [automação do carregador](charger-automation.md), que fornece o
<ItemLink id="charged_certus_quartz_crystal" />.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/throw_in_water.snbt" />

<BoxAnnotation color="#dddddd" min="2 0 1" max="3 1 2">
        (1) Provedor de Padrões: Na configuração padrão, com os padrões de processamento relevantes.

        ![Padrão de Fluix](../assets/diagrams/fluix_pattern_small.png)
        ![Padrão de Drusa Imperfeita](../assets/diagrams/flawed_budding_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1.7 0 1" max="2 1 2">
        (2) Interface: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 .7 1" max="2 1 2">
        (3) Plano de Formação: Configurado para soltar as entradas como itens.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 2 1" max="2 2.3 2">
        (4) Plano de Aniquilação: Não tem interface para configurar.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 1 1" max="3 1.3 2">
        (5) Ponto de Armazenamento: Filtrado para os resultados dos padrões
        <Row><ItemImage id="fluix_crystal" scale="2" /><BlockImage id="flawless_budding_quartz" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="3.9 0.5 1.5" color="#00ff00">
        Para a rede principal e a automação do carregador
        <GameScene zoom="3" background="transparent">
          <ImportStructure src="../assets/assemblies/charger_automation.snbt" />
          <IsometricCamera yaw="195" pitch="30" />
        </GameScene>
    </DiamondAnnotation>

  <IsometricCamera yaw="180" pitch="0" />
</GameScene>

## Configurações e Padrões

* O <ItemLink id="pattern_provider" /> (1) está na configuração padrão, com cada <ItemLink id="processing_pattern" />
  necessário
  * Para <ItemLink id="fluix_crystal" />, a receita padrão do JEI/REI funciona bem:

    ![Padrão de Fluix](../assets/diagrams/fluix_pattern.png)

  * No caso da <ItemLink id="flawed_budding_quartz" />, provavelmente é melhor fazê-la direto a partir do
    <ItemLink id="quartz_block" />, o que evita que a entrada de uma receita seja a saída de outra e impeça o ponto de
    armazenamento de filtrar:

    ![Padrão de Drusa Imperfeita](../assets/diagrams/flawed_budding_pattern.png)

* A <ItemLink id="interface" /> (2) está na configuração padrão.
* O <ItemLink id="formation_plane" /> (3) está configurado para soltar as entradas como itens.
* O <ItemLink id="annihilation_plane" /> (4) não tem interface e não pode ser configurado.
* O <ItemLink id="storage_bus" /> (5) é filtrado para as saídas dos padrões.

## Como funciona

1.  O <ItemLink id="pattern_provider" /> envia os ingredientes para a <ItemLink id="interface" /> ao lado dele, na
    sub-rede verde
2.  A interface (configurada, por padrão, para não armazenar nada) tenta enviar seu conteúdo para o [armazenamento da
    rede](../ae2-mechanics/import-export-storage.md)
3.  O único armazenamento na sub-rede verde é o <ItemLink id="formation_plane" />, que solta na água os itens que recebe
4.  O <ItemLink id="annihilation_plane" /> na sub-rede laranja tenta coletar os itens que acabaram de ser soltos, mas
    não consegue, porque o <ItemLink id="storage_bus" /> em cima do provedor de padrões (o único armazenamento da
    sub-rede laranja) está filtrado para aceitar apenas os resultados das fabricações possíveis
5.  Os itens realizam sua transformação no mundo.
6.  Agora o plano de aniquilação pode coletar os itens à sua frente, já que o ponto de armazenamento tem permissão para
    guardá-los.
7.  O ponto de armazenamento guarda os itens resultantes no provedor de padrões, devolvendo-os à rede.
