---
navigation:
  title: Dicas e Truques
  position: 20
---

# Dicas e Truques

Uma série de pequenas recomendações aleatórias

* Remova o Optifine
* Você pode girar e dar zoom nas cenas do guia que têm os botões de zoom e de ocultar/mostrar anotações
* Mantenha sua rede em formato de árvore e evite loops
* [Dispositivos](ae2-mechanics/devices.md) de bloco inteiro em grupos de 8 ou menos, a menos que você entenda muito bem
  como os [canais](ae2-mechanics/channels.md) são roteados em uma rede
* Escolha uma madeira e use sempre ela em todos os seus [padrões](items-blocks-machines/patterns.md). Sim, ativar as
  substituições nos padrões às vezes funciona, mas usar o mesmo tipo de madeira em todo lugar evita muita dor de cabeça.
* Organize seus [padrões](items-blocks-machines/patterns.md) verticalmente no <ItemLink id="pattern_access_terminal" />/
  distribua os padrões entre seus [provedores](items-blocks-machines/pattern_provider.md) para que as receitas possam
  ser feitas em paralelo.
* Adicione uma [célula de energia](items-blocks-machines/energy_cells.md) para que sua rede aguente picos de energia.
* Você pode usar água no <ItemLink id="condenser" />
* A melhor maneira de manter sua rede limpa é não colocar nela loot aleatório de mobs, como espadas e armaduras. Cada
  combinação única de encantamento e durabilidade é mais um [tipo](ae2-mechanics/bytes-and-types.md).
* Um evento de "item entrando no sistema" precisa acontecer ao devolver o resultado de um [padrão de
  processamento](items-blocks-machines/patterns.md), por exemplo por um <ItemLink id="import_bus" />, uma
  <ItemLink id="interface" /> ou o espaço de retorno de um <ItemLink id="pattern_provider" />; você não pode
  simplesmente mandar o resultado por um tubo para um baú com um <ItemLink id="storage_bus" /> nele.
* Não se esqueça de que você pode girar e dar zoom nas cenas do guia que têm os botões de zoom e de ocultar/mostrar
  anotações
* O <ItemLink id="pattern_provider" /> só envia lotes completos da receita, e apenas por um único lado. Isso é útil para
  garantir que as máquinas não recebam lotes parciais, mas às vezes você quer que os ingredientes vão para vários
  lugares. Você pode fazer isso usando uma <ItemLink id="interface" />, seja em uma [sub-rede de
  "tubo"](example-setups/pipe-subnet.md), seja aproveitando a capacidade dela de guardar várias pilhas de itens
  diferentes, fluidos, químicos etc. ao mesmo tempo, para usá-la como uma espécie de baú/tanque intermediário.
* Você pode girar e dar zoom nas cenas do guia que têm os botões de zoom e de ocultar/mostrar anotações