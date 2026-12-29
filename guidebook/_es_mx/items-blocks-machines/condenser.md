---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Condensador de materia
  icon: condenser
  position: 310
categories:
- machines
item_ids:
- ae2:condenser
---

# El condensador de materia

<BlockImage id="condenser" scale="8" />

El condensador de materia se puede usar como cubo de basura o para crear <ItemLink id="matter_ball" /> y
[singularidades](singularities.md). Acepta cualquier objeto, fluido, etc. que se pueda guardar en una celda de
almacenamiento.

## Ajustes/recetas

*   En el modo de cubo de basura, el condensador de materia simplemente destruye todo lo que entra
*   En el modo de bolas de materia, el condensador hace <ItemLink id="matter_ball" /> con lo que le metas. Este modo
    requiere poner un componente de almacenamiento en la ranura superior del condensador. Cada bola de materia necesita
    256 objetos o cubetas, así que un <ItemLink id="cell_component_1k" /> (que da 8192 bits de capacidad) es más que
    suficiente.
*   En el modo de singularidades, el condensador hace [singularidades](singularities.md) con lo que le metas. Este modo
    requiere poner un componente de almacenamiento en la ranura superior del condensador. Cada singularidad necesita
    256,000 objetos o cubetas, así que un <ItemLink id="cell_component_64k" /> (que da 524,288 bits de capacidad) es más
    que suficiente.

Ten en cuenta que, en los dos últimos modos, que producen algún recurso, el condensador de materia *sí puede* atascarse,
y no aceptará nada más si tanto la reserva de energía como la de objetos de salida están completamente llenas.

## Recetas personalizadas

Los paquetes de datos pueden añadir otros productos. El botón junto a la salida cambia entre ellos, y el botón `>` muestra la
lista completa. Una receta va en `data/<namespace>/recipe/<nombre>.json`:

```json
{
  "type": "ae2:condenser",
  "result": {
    "id": "minecraft:nether_star",
    "count": 1
  },
  "required_power": 131072,
  "catalyst": [
    { "item": "minecraft:diamond" },
    { "tag": "c:storage_blocks/gold" }
  ]
}
```

*   `result`: el objeto que hace, con su cantidad y, si hace falta, sus componentes.
*   `required_power`: cuánta materia cuesta un resultado, contada en objetos o cubetas.
*   `catalyst` (opcional): objetos o etiquetas. Uno de ellos tiene que estar en la ranura superior, y no se gasta. Sin él, se
    necesita un componente de almacenamiento donde quepa `required_power`, como con las bolas de materia.

La misma receta con KubeJS, que solo existe para NeoForge:

```js
ServerEvents.recipes(event => {
  event.recipes.ae2.condenser("minecraft:nether_star", 131072, ["minecraft:diamond"])
})
```

Las bolas de materia y las singularidades son las recetas `ae2:condenser/matter_ball` y `ae2:condenser/singularity`, así que
los paquetes de datos también pueden cambiarlas o quitarlas. No tienen `required_power`, y usan los valores de la
configuración de AE2. Si se quita la receta elegida, el condensador no acepta nada hasta que elijas otro producto.

Todas las recetas sirven también en los [condensadores Mk1 a Mk8](tiered_condensers.md).

## Receta

<RecipeFor id="condenser" />
