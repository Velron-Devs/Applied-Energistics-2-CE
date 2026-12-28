---
navigation:
  parent: example-setups/example-setups-index.md
  title: Fazenda Semiautomática de Certus
  icon: certus_quartz_crystal
  position: 115
---

# Fazenda Semiautomática de Certus

Infelizmente, a [fazenda simples de certus](simple-certus-farm.md) precisa de uma
<ItemLink id="flawless_budding_quartz" /> para funcionar de forma totalmente automática. Isso exige [E/S
Espacial](../ae2-mechanics/spatial-io.md) ou construir a fazenda no [meteorito](../ae2-mechanics/meteorites.md).

No entanto, o AE2 pode colocar e quebrar blocos, então talvez seja possível fazer a sua fazenda *substituir a drusa de
certus para você*. (De tempos em tempos, você terá que colocar algumas <ItemLink id="flawed_budding_quartz" /> no barril
de entrada e retirar <ItemLink id="quartz_block" /> do barril de drusas de certus esgotadas)

Para fazer isso de forma totalmente automática, veja [Fazenda Avançada de Certus](advanced-certus-farm.md).

Esta fazenda é um pouco mais complexa que a [fazenda simples de certus](simple-certus-farm.md), porque na verdade são 3
montagens separadas espremidas em uma só.

Veja [Crescimento de Certus](../ae2-mechanics/certus-growth.md) para as velocidades estimadas.

**ESTA É UMA CONSTRUÇÃO COMPLEXA, COM COISAS ESCONDIDAS ATRÁS DE OUTRAS COISAS; GIRE A CÂMERA PARA VÊ-LA DE TODOS OS
ÂNGULOS**

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/semiauto_certus_farm.snbt" />

  <BoxAnnotation color="#ddaaaa" min="3.7 2 1" max="4 3 2">
        (1) Plano de Aniquilação #1: Não tem interface para configurar, mas pode ser encantado com Fortuna.
  </BoxAnnotation>

  <BoxAnnotation color="#ddaaaa" min="2 2 1" max="2.3 3 2">
        (2) Ponto de Armazenamento #1: Filtrado para Cristal de Quartzo Certus.
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 2.5 1.5" color="#ff0000">
    Sub-rede do Destruidor de Agregados
  </DiamondAnnotation>

  <BoxAnnotation color="#aaddaa" min="3.7 1 1" max="4 2 2">
        (3) Plano de Aniquilação #2: Não tem interface para configurar, mas está encantado com Toque Suave.
  </BoxAnnotation>

  <BoxAnnotation color="#aaddaa" min="2 1 1" max="2.3 2 2">
        (4) Ponto de Armazenamento #2: Filtrado para Bloco de Quartzo Certus.
        <BlockImage id="quartz_block" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 1.5 1.5" color="#00ff00">
    Sub-rede do Destruidor de Blocos de Certus
  </DiamondAnnotation>

  <BoxAnnotation color="#ffddaa" min="4 0.7 1" max="5 1 2">
        (5) Plano de Formação: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#ffddaa" min="2 0 1" max="2.3 1 2">
        (6) Ponto de Importação: Na configuração padrão.
  </BoxAnnotation>

  <DiamondAnnotation pos="3 0.5 1.5" color="#ddcc00">
    Sub-rede do Colocador de Drusas
  </DiamondAnnotation>

  <BoxAnnotation color="#aaaadd" min="0.7 2 1" max="1 3 2">
        (7) Ponto de Armazenamento #3: Filtrado para Cristal de Quartzo Certus. Tem prioridade maior que a do seu
        armazenamento principal.
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

    <DiamondAnnotation pos="1.5 0.5 1.5" color="#00ff00">
        Insira manualmente a Drusa de Quartzo Certus Imperfeita.
        <BlockImage id="flawed_budding_quartz" scale="2" />
    </DiamondAnnotation>

    <DiamondAnnotation pos="1.5 1.5 1.5" color="#00ff00">
        Extraia manualmente o Bloco de Quartzo Certus.
        <BlockImage id="quartz_block" scale="2" />
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="165" pitch="5" />
</GameScene>

## Configurações

### Destruidor de Agregados:

* O primeiro <ItemLink id="annihilation_plane" /> (1) não tem interface e não pode ser configurado, mas pode ser
  encantado com Fortuna.
* O primeiro <ItemLink id="storage_bus" /> (2) é filtrado para <ItemLink id="certus_quartz_crystal" />.

### Destruidor de Blocos de Certus:

* O segundo <ItemLink id="annihilation_plane" /> (3) não tem interface e não pode ser configurado, mas precisa ser
  encantado com Toque Suave.
* O segundo <ItemLink id="storage_bus" /> (4) é filtrado para <ItemLink id="quartz_block" />.

### Colocador de Drusas:

* O <ItemLink id="formation_plane" /> (5) está na configuração padrão.
* O <ItemLink id="import_bus" /> (6) está na configuração padrão.

### Na rede principal:

* O terceiro <ItemLink id="storage_bus" /> (7) é filtrado para <ItemLink id="certus_quartz_crystal" /> e tem a
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) definida como maior que a do seu
  armazenamento principal.

## Como funciona

### Destruidor de Agregados:

A sub-rede do destruidor de agregados funciona de forma muito parecida com a sub-rede da [fazenda simples de
certus](simple-certus-farm.md).

1. O <ItemLink id="annihilation_plane" /> tenta quebrar o que está à sua frente, mas só consegue quebrar
   <ItemLink id="quartz_cluster" /> porque o único armazenamento da sub-rede é o <ItemLink id="storage_bus" />, filtrado
   para <ItemLink id="certus_quartz_crystal" />.
2. O <ItemLink id="storage_bus" /> armazena os cristais de quartzo certus no barril.

### Destruidor de Blocos de Certus

A sub-rede do destruidor de blocos de certus serve para quebrar a drusa esgotada assim que ela vira um
<ItemLink id="quartz_block" /> comum. Ele funciona de forma parecida com o destruidor de agregados.

1. O <ItemLink id="annihilation_plane" /> tenta quebrar o que está à sua frente, mas só consegue quebrar
   <ItemLink id="quartz_block" /> porque o único armazenamento da sub-rede é o <ItemLink id="storage_bus" />, filtrado
   para <ItemLink id="quartz_block" />. O plano precisa ter Toque Suave para que a drusa não se degrade ao ser quebrada
   e, assim, o plano não a quebre antes da hora.
2. O <ItemLink id="storage_bus" /> guarda o bloco de quartzo certus no barril de drusas de certus esgotadas; você terá
   que jogá-lo manualmente na água com <ItemLink id="charged_certus_quartz_crystal" /> para renová-lo.

### Colocador de Drusas

A sub-rede do colocador de drusas serve para colocar uma nova <ItemLink id="flawed_budding_quartz" /> quando a sub-rede
do destruidor quebra a antiga, já esgotada.

1. O <ItemLink id="import_bus" /> importa uma drusa do barril de entrada.
2. O único armazenamento da sub-rede é o <ItemLink id="formation_plane" />, que coloca a drusa.

### Na Rede Principal

* O <ItemLink id="storage_bus" /> dá à rede principal (e também à [Automação do Carregador](charger-automation.md))
  acesso a todos os cristais de quartzo certus no barril. Ele tem
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) alta, para que os cristais de
  quartzo certus voltem de preferência para o barril, e não para o seu armazenamento principal.