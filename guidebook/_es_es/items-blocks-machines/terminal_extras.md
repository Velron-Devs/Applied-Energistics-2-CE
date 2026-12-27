---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Extras de terminales y crafteo
  icon: crafting_terminal
  position: 417
categories:
- tools
---

# Búsqueda

La terminal recuerda las búsquedas recientes (flecha abajo) y completa lo que escribe (Tab). `@` busca por mod, `#` por
etiqueta, `*` por id y `$` en las descripciones.

# Objetos fijados y favoritos

Apunte a un objeto y pulse F, o haga Alt + clic, para fijarlo en la parte de arriba de la terminal; repítalo para quitarlo.
Lo que usted fabrica con autocrafteo se fija solo. `manualPinRows` (de 0 a 9; 3 por defecto) es el máximo de filas para lo que
fije usted, y `pinAutoCraftedItems` desactiva lo automático. Las dos son opciones del cliente.

Debajo de los objetos fijados, las terminales tienen filas para sus [favoritos](favorites_and_craft_tags.md) (Ctrl + clic derecho agrega, Ctrl + clic izquierdo quita). El
número de filas es la opción `favoriteRows` del cliente (de 0 a 20; 1 por defecto).

# Modo oscuro

El botón de la barra lateral de la terminal cambia entre el tema claro y el oscuro.

# Terminal universal

Un solo botón muestra la terminal actual y abre la lista de las instaladas para elegir.

# Autocrafteo

* Las cantidades admiten cálculos, `k`, `m`, `g`, factoriales y notación científica.
* La pantalla de confirmación muestra cuánto de sus existencias usa el trabajo.
* Mantenga Mayús sobre **Forzar** para empezar aunque falten ingredientes; la CPU los esperará.
* **Exportar** guarda el árbol de crafteo como imagen.
* Un mensaje avisa cuando termina un trabajo que usted pidió.
* Si una máquina suya no puede empezar un trabajo porque faltan ingredientes, un mensaje dice cuáles.

# Discos llenos

Un mensaje en el chat avisa cuando un disco de un rack se queda sin bytes o sin tipos, y dónde está.
