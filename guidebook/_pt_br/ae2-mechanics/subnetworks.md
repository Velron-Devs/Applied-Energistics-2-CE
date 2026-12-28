---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Sub-redes
---

# Sub-redes

<GameScene zoom="4" interactive={true}>
<ImportStructure src="../assets/assemblies/subnet_demonstration.snbt" />

<DiamondAnnotation pos="6.5 2.5 0.5" color="#00ff00">
        Sub-rede de Tubo de Itens
    </DiamondAnnotation>

<DiamondAnnotation pos="5.5 2.5 0.5" color="#00ff00">
        Sub-rede de Tubo de Fluidos
    </DiamondAnnotation>

<DiamondAnnotation pos="4.5 2.5 0.5" color="#00ff00">
        Plano de Aniquilação Filtrado
    </DiamondAnnotation>

<DiamondAnnotation pos="3.5 2.5 0.5" color="#00ff00">
        Sub-rede com Plano de Formação
    </DiamondAnnotation>

<DiamondAnnotation pos="2.5 2.5 0.5" color="#00ff00">
        Sub-rede que usa a interação entre Interface e Ponto de Armazenamento para servir de subarmazenamento local que
        a rede principal pode acessar
    </DiamondAnnotation>

<DiamondAnnotation pos="1.5 1.5 0.5" color="#00ff00">
        Outra sub-rede de tubo de itens, para devolver os itens carregados ao Provedor de Padrões
    </DiamondAnnotation>

<IsometricCamera yaw="195" pitch="30" />
</GameScene>

"Sub-rede" é um termo de definição um tanto vaga, mas pode-se dizer que uma sub-rede é qualquer
[rede](../ae2-mechanics/me-network-connections.md) que dá suporte à sua rede principal ou realiza alguma tarefa pequena.
Normalmente são pequenas o suficiente para não exigir controladores. Seus 2 principais usos tendem a ser:

* Para restringir quais [dispositivos](../ae2-mechanics/devices.md) têm acesso a qual armazenamento (você não quer que o
  ponto de importação de uma sub-rede de "tubo" tenha acesso ao armazenamento da rede principal, ou ele colocará os
  itens nas suas células de armazenamento, e não no inventário de destino).
* Para economizar canais na sua rede principal, por exemplo fazendo um provedor de padrões enviar para uma interface
  ligada a vários pontos de armazenamento em várias máquinas, usando 1 canal, em vez de colocar um provedor de padrões
  em cada máquina, usando vários canais.

Ao criar uma sub-rede, é muito importante ficar de olho nas [conexões de
rede](../ae2-mechanics/me-network-connections.md). Muitas vezes, as pessoas juntam um emaranhado de interfaces, pontos e
outras coisas e esperam que seja uma sub-rede, enquanto todos os dispositivos ainda estão conectados à rede principal
por vários dispositivos de bloco inteiro.

Cabos de cores diferentes não têm nada a ver com criar uma sub-rede, além do fato de que não se conectam entre si.

Alguns exemplos de sub-rede são:

* Uma montagem para substituir sua Lixeira/Melhoria de Anulação por uma rede AE2 inteira que decide como aproveitar
  melhor o seu lixo. Encaminhe os itens de forma inteligente para um conjunto de composteiras ou algum reciclador de
  mod, conforme a disponibilidade e a demanda.
* Criar abstrações. Gerencie todos os detalhes de uma operação de fabricação complexa a partir da sua sub-rede, de modo
  que, do ponto de vista da sua rede principal, a fábrica inteira "parece" uma única máquina.
* Paralelismo. Substituir uma máquina lenta por 10 cópias dela. Do ponto de vista da sua rede principal, nada mudou, e
  você nem está usando mais canais.
* Um ponto de importação e um ponto de armazenamento montados para transferir itens ou fluidos de um recipiente para
  outro, como um tubo de itens ou fluidos.
* Um plano de aniquilação e um ponto de armazenamento, para que o único lugar onde o plano de aniquilação possa colocar
  o que quebra seja o ponto de armazenamento, o que permite filtrar o plano.
* Uma interface e um plano de formação, para que tudo o que for inserido na interface seja enviado ao plano de formação
  e colocado/solto no mundo.
* Uma montagem para produzir quartzo certus automaticamente, regulada e controlada por um
  <ItemLink id="level_emitter" /> na rede principal.
* Um sistema de armazenamento especializado que a rede principal acessa pela interação especial de ponto de
  armazenamento em interface, para guardar a produção de uma fazenda sem encher sem parar o seu armazenamento principal.
* E assim por diante

A <ItemLink id="quartz_fiber" /> é muito útil para criar sub-redes. Ela transfere energia entre redes sem conectá-las,
permitindo que você energize sub-redes sem precisar colocar aceitadores de energia e cabos de energia em todos os
lugares.
