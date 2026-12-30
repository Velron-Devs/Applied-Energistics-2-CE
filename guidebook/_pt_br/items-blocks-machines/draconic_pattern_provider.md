---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Provedor de Padrões Dracônico
  icon: pattern_provider
  position: 212
categories:
- devices
item_ids:
- ae2:draconic_pattern_provider
- ae2:cable_draconic_pattern_provider
---

# Provedor de Padrões Dracônico

Com o Draconic Evolution instalado, o <ItemLink id="draconic_pattern_provider" /> faz receitas de fusão com a fabricação automática.
Existe como bloco e como painel para cabos, e cada um se transforma no outro na grade de fabricação. O bloco é feito por fusão, com
injetores de dracônio.

## Montagem

1. Monte um núcleo de fusão com injetores suficientes, com energia e do nível que as receitas pedirem.
2. Coloque o provedor encostado no núcleo, ou a até 8 blocos em cada direção. O núcleo que encosta no provedor tem prioridade.
3. Coloque um <ItemLink id="import_bus" /> no núcleo, ou devolva o resultado à rede de outra forma. O provedor não faz isso.
4. Codifique cada receita como um [padrão](patterns.md) de processamento. O catalisador, na quantidade completa, e todos os
   ingredientes são as entradas.

## Como funciona

O provedor espera até que o núcleo e todos os seus injetores estejam vazios. Então coloca o catalisador no núcleo e um item em cada
injetor, e começa a fusão. Se nenhuma receita de fusão puder começar com esses itens, eles ficam na rede.

## Limites

* Um ingrediente que a receita não consome fica no seu injetor. Retire-o antes da próxima fusão.
* Algumas receitas passam dados ao resultado, como as melhorias de equipamento carregado ou modular. O resultado pode então não ser igual
  ao do padrão, e o trabalho de fabricação não termina.
* Não compartilhe injetores entre dois núcleos.
