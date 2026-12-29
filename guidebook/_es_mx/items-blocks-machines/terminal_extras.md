---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Extras de terminales y fabricación
  icon: crafting_terminal
  position: 417
categories:
- tools
---

# Búsqueda

La terminal recuerda las búsquedas recientes (flecha abajo) y completa lo que escribes (Tab). `@` busca por mod, `#` por
etiqueta, `*` por id y `$` en las descripciones.

# Objetos fijados y favoritos

Apunta a un objeto y presiona F, o haz Alt + clic, para fijarlo en la parte de arriba de la terminal; repítelo para quitarlo.
Lo que fabricas automáticamente se fija solo. `manualPinRows` (de 0 a 9; 3 por defecto) es el máximo de filas para lo que
fijas tú, y `pinAutoCraftedItems` desactiva lo automático. Las dos son opciones del cliente.

Debajo de los objetos fijados, las terminales tienen filas para tus [favoritos](favorites_and_craft_tags.md) (Ctrl + clic derecho agrega, Ctrl + clic izquierdo quita). El
número de filas es la opción `favoriteRows` del cliente (de 0 a 20; 1 por defecto).

# Modo oscuro

El botón de la barra lateral de la terminal cambia entre el tema claro y el oscuro.

# Terminal universal

Un solo botón muestra la terminal actual y abre la lista de las instaladas para elegir.

# Fabricación automática

* Las cantidades admiten cálculos, `k`, `m`, `g`, factoriales y notación científica.
* La pantalla de confirmación muestra cuánto de tus existencias usa el trabajo.
* Mantén Shift sobre **Forzar** para empezar aunque falten ingredientes; la CPU los esperará.
* **Exportar** guarda el árbol de fabricación como imagen.
* Un mensaje avisa cuando termina un trabajo que pediste.
* Si una de tus máquinas no puede empezar un trabajo porque faltan ingredientes, un mensaje dice cuáles.

# Discos llenos

Un mensaje en el chat avisa cuando un disco de una unidad ME se queda sin bytes o sin tipos, y dónde está.
