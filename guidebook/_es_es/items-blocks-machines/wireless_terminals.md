---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminales inalámbricas
  icon: wireless_crafting_terminal
  position: 410
categories:
- tools
item_ids:
- ae2:wireless_terminal
- ae2:wireless_crafting_terminal
---

# Terminales inalámbricas

<Row>
  <ItemImage id="wireless_terminal" scale="4" />

  <ItemImage id="wireless_crafting_terminal" scale="4" />
</Row>

Las terminales inalámbricas son versiones portátiles de las [terminales](terminals.md) normales con cable. Tienen
exactamente las mismas pantallas que ellas, salvo que, en vez de ranuras para <ItemLink id="view_cell" />, tienen
ranuras para [tarjetas de mejora](upgrade_cards.md)

Para vincularlas a una red, inserta la terminal en la ranura superior derecha de un
<ItemLink id="wireless_access_point" /> conectado a esa red. (La ranura que tiene el dibujo de una terminal inalámbrica
y una flecha debajo)

Deben estar dentro del alcance de un <ItemLink id="wireless_access_point" /> para funcionar.

Su energía se puede recargar en un <ItemLink id="charger" />.

# Terminal inalámbrica

<ItemImage id="wireless_terminal" scale="4" />

Tu terminal básica, ¡ahora portátil! Mira el contenido del [almacenamiento de tu
red](../ae2-mechanics/import-export-storage.md), accede a él y solicita cosas a tu montaje de [fabricación
automática](../ae2-mechanics/autocrafting.md) desde cualquier sitio dentro del alcance de un
<ItemLink id="wireless_access_point" />.

## La pantalla

Consulta [Terminales](terminals.md)

## Mejoras

La terminal inalámbrica admite las siguientes [mejoras](upgrade_cards.md):

*   <ItemLink id="energy_card" />: aumenta la capacidad de la batería

## Receta

<RecipeFor id="wireless_terminal" />

# Terminal de fabricación inalámbrica

<ItemImage id="wireless_crafting_terminal" scale="4" />

La terminal de fabricación inalámbrica es parecida a una terminal inalámbrica normal, con los mismos ajustes y
secciones, pero con una cuadrícula de fabricación añadida que se rellena automáticamente desde el [almacenamiento de
red](../ae2-mechanics/import-export-storage.md). ¡Ten cuidado al hacer Shift + clic en el resultado!

## La pantalla

Consulta [Terminales](terminals.md)

## Mejoras

La terminal de fabricación inalámbrica admite las siguientes [mejoras](upgrade_cards.md):

*   <ItemLink id="energy_card" />: aumenta la capacidad de la batería

## Receta

<RecipeFor id="wireless_crafting_terminal" />

# Otras terminales inalámbricas

<Row>
  <ItemImage id="wireless_pattern_encoding_terminal" scale="4" />

  <ItemImage id="wireless_pattern_access_terminal" scale="4" />

  <ItemImage id="wireless_filter_terminal" scale="4" />

  <ItemImage id="wireless_drive_terminal" scale="4" />
</Row>

También hay versiones inalámbricas de las terminales de codificación de patrones, de acceso a patrones, de
[filtros y discos](management_terminals.md).

<RecipeFor id="wireless_filter_terminal" />

<RecipeFor id="wireless_drive_terminal" />

# Terminal universal inalámbrica

<ItemImage id="wireless_universal_terminal" scale="4" />

Combina dos terminales inalámbricas distintas para tener una que cambia entre ellas, con un botón que abre la lista o
con Shift + rueda del ratón mientras la sostienes. Se pueden añadir más del mismo modo.

# Tarjetas inalámbricas

* <ItemLink id="quantum_bridge_card" />: mantiene la terminal conectada desde cualquier sitio a través de un
  [puente cuántico](../ae2-mechanics/quantum-bridge.md), con una singularidad entrelazada junto a las ranuras de mejora
* <ItemLink id="magnet_card" />: atrae los objetos cercanos, al inventario o a la red
* [Tarjetas de importación y exportación](transfer_cards.md)
* <ItemLink id="feeding_card" />: te alimenta desde la red

# Reposición

Con la reposición activada en los ajustes de la terminal, o con su tecla, los montones que gastes se rellenan desde la
red.

La barra de acceso rápido muestra cuánto queda de cada objeto en la red.

# Elegir bloque

Al usar "elegir bloque" (normalmente el clic central) en un bloque que no llevas en el inventario, sale un montón de la
red y se pone en tu barra de acceso rápido. La terminal tiene que estar conectada, pero no hace falta tenerla en la mano.

Viene activado. Los ajustes inalámbricos, un botón de la barra lateral de la terminal, permiten desactivarlo, y también
tienen **Fabricar si falta**: si la red no tiene ninguno pero lo puede fabricar, pregunta cuántos quieres.

# Modos del imán

Con una <ItemLink id="magnet_card" /> instalada, su tecla pasa por estos modos:

| Modo | Objetos cercanos | Objetos que recoge |
| --- | --- | --- |
| Apagado | Se quedan en su sitio | Van al inventario |
| Recoger al inventario | Los atrae | Van al inventario |
| Recoger a la red | Los atrae | Van a la red |
| Imán apagado, recoger a la red | Se quedan en su sitio | Van a la red |

El filtro del imán, en los ajustes inalámbricos, elige qué objetos atrae y cuáles van a la red.

# Tarjeta de alimentación

<ItemImage id="feeding_card" scale="4" />

Con una <ItemLink id="feeding_card" /> instalada, comes de la red cuando tienes hambre, sin tocar la terminal. Elige la comida
que más llena sin que se desperdicie nada. Cuando te faltan 3 muslos, también usa comida que se desperdicia en parte.

Nunca usa comida con efectos, buenos o malos, como las manzanas doradas o la carne podrida, ni estofados sospechosos ni
frutas chorus. Los cuencos vacíos vuelven a la red. Se puede desactivar en los ajustes inalámbricos.

<RecipeFor id="feeding_card" />

# Color y nombre

Fabrica una terminal inalámbrica junto con tintes para colorear su pantalla y la punta de su antena. Los colores se mezclan como en
la armadura de cuero, y un caldero con agua los quita. Sus ventanas toman un tono más claro del mismo color.

Abajo del todo, en los ajustes inalámbricos, puedes renombrar la terminal sin usar un yunque. Deja el nombre vacío para
recuperar el original.

Cuando una terminal ya se ha teñido con los 16 tintes, aunque no sea a la vez, la opción Arcoíris de los ajustes inalámbricos hace
que pase por todos los colores. También lo consigues si la llamas jeb_.

# Teclas

Están en los controles del juego, en Applied Energistics 2. No tienen tecla hasta que elijas una:

* Abrir cada terminal inalámbrica, o una celda portátil, sin tenerla en la mano
* Activar o desactivar la reposición
* Cambiar el modo del imán
* Guardar en la red lo que tienes en la mano

# Llevar puesta la terminal

Las terminales inalámbricas y las celdas portátiles también se pueden llevar puestas, y siguen funcionando: con Curios
en NeoForge, y con Curios Fabric, Trinkets o Accessories en Fabric. Las teclas de arriba también las abren desde ahí.
