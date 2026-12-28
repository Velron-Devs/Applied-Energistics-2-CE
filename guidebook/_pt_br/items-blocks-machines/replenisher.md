---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ME Replenisher
  icon: replenisher
  position: 112
categories:
- devices
item_ids:
- ae2:replenisher
---

# O ME Replenisher

<BlockImage id="replenisher" scale="8" />

Uma <ItemLink id="interface" /> grande, feita para manter coisas em estoque: tem 18 espaços, e cada um deles pode
estocar muito mais do que uma pilha normal. Clique com o botão do meio em um espaço configurado para definir a
quantidade. Ela usa um [canal](../ae2-mechanics/channels.md).

Um botão decide o que acontece com os itens acima da quantidade configurada: ficar no replenisher ou voltar para a rede.

## Melhorias

*   <ItemLink id="crafting_card" /> solicita os itens que faltam à [fabricação
    automática](../ae2-mechanics/autocrafting.md). Quantidades enormes são fabricadas em vários trabalhos menores.
*   <ItemLink id="fuzzy_card" />

## Remover

O conteúdo fica dentro do item do bloco quando o replenisher é quebrado, desmontado com uma chave ou explodido, e volta
quando ele é colocado de novo. Só os cartões de melhoria caem separados. Comandos que substituem blocos, como
`/setblock`, apagam o conteúdo, como fazem com baús.

<RecipeFor id="replenisher" />
