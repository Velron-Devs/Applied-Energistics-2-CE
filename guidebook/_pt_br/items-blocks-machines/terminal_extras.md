---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Extras de Terminais e Fabricação
  icon: crafting_terminal
  position: 417
categories:
- tools
---

# Pesquisa

O terminal lembra pesquisas recentes (seta para baixo) e completa o que você digita (Tab). `@` pesquisa por mod, `#` por
tag, `*` por id do item e `$` nas dicas.

# Fixados e Favoritos

Aponte para uma entrada e pressione F, ou use Alt + clique nela, para fixá-la no topo do terminal; faça de novo para
desafixá-la. Os itens que você fabrica automaticamente são fixados sozinhos. `manualPinRows` (0 a 9; 3 por padrão) é o
máximo de linhas que os seus próprios fixados podem ocupar, e `pinAutoCraftedItems` desativa os automáticos. As duas são
configurações de cliente.

Abaixo das entradas fixadas, os terminais têm linhas para os seus [favoritos](favorites_and_craft_tags.md) (Ctrl + botão
direito adiciona, Ctrl + botão esquerdo remove). O número de linhas é a configuração de cliente `favoriteRows` (0 a 20;
1 por padrão).

# Modo Escuro

O botão na barra lateral de um terminal alterna entre o tema claro e o escuro.

# Universal Terminal

Um botão mostra o terminal atual; ele abre uma lista dos instalados para escolher.

# Fabricação automática

* As quantidades aceitam cálculos, `k`, `m`, `g`, fatoriais e notação científica.
* A tela de confirmação mostra quanto do seu estoque um trabalho usa.
* Segure Shift em **Force** para iniciar um trabalho com ingredientes faltando; a CPU espera por eles.
* **Export** salva a árvore de fabricação como uma imagem.
* Uma mensagem avisa quando um trabalho que você solicitou termina.
* Quando uma máquina sua não consegue iniciar um trabalho porque faltam ingredientes, uma mensagem diz quais são.

# Células Cheias

Uma mensagem no chat avisa quando uma célula em um gabinete fica sem bytes ou tipos, e onde ela está.
