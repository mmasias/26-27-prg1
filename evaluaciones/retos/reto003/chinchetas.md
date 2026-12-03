# Mapa con chinchetas

Un mapa como el de cualquier aplicación de mapas: el mundo es mucho más grande que la pantalla, así que solo se ve la parte que rodea al cursor. Al desplazarse, la vista se mueve con él. En los sitios que interesan se pone una chincheta, que sigue ahí al volver.

El [esqueleto](../repo-examen/esqueletos/chinchetas/Examen.java) trae el mundo (una matriz de 40 filas por 80 columnas), los mosaicos con los que se dibuja cada tipo de terreno, la posición inicial del cursor, el tamaño de la vista (11 filas por 11 columnas) y el método `limpiarPantalla()`. No hay que escribir nada de eso.

## Terreno

|Valor|Terreno|Mosaico|
|:-:|-|:-:|
|0|Hierba|` . `|
|1|Agua|`~~~`|
|2|Bosque|`^Y^`|
|3|Montaña|`/^\`|
|4|Casa|`[#]`|
|5|Camino|` = `|

El terreno solo se dibuja: el cursor puede estar en cualquier casilla.

## La vista

- Se dibujan solo las casillas de la vista: 11 filas por 11 columnas.
- La vista se centra en el cursor: 5 filas por encima y 5 por debajo, 5 columnas a la izquierda y 5 a la derecha. El cursor está siempre en el centro.
- El cursor se dibuja como `<O>` y cada chincheta como `(P)`, en lugar del mosaico de su casilla. Si el cursor está sobre una chincheta, se dibuja el cursor.
- Debajo de la vista se muestra una línea de estado: `Posición (12, 37) | Chinchetas: 2/5 | Fuera de la vista: 1`, con la posición del cursor (fila, columna), las chinchetas puestas sobre el máximo y cuántas de ellas no se ven en la vista actual.

## Teclas

El usuario escribe una tecla y pulsa Enter. Las letras valen en mayúscula y en minúscula.

|Tecla|Qué hace|
|:-:|-|
|`W` `A` `S` `D`|Mueve el cursor una casilla arriba, a la izquierda, abajo o a la derecha. El cursor puede pisar cualquier terreno, pero solo va de la fila 5 a la 34 y de la columna 5 a la 74, para que la vista quepa siempre entera en el mundo: si la casilla de destino queda fuera de ese rango, se queda donde estaba.|
|`P`|Si en la casilla del cursor no hay chincheta, pone una; si ya la hay, la quita. Como mucho hay 5 chinchetas: con 5 puestas, `P` en una casilla sin chincheta no hace nada.|
|`Q`|Termina.|

Al quitar una chincheta, las que se pusieron después de ella conservan su orden. Cualquier otra tecla no hace nada.

## Ir a la siguiente chincheta

Con `N`, el cursor va a la siguiente chincheta, en el orden en que se pusieron: la primera vez a la primera, la siguiente vez a la segunda, y tras la última vuelve a la primera. Sin chinchetas no hace nada. Al quitar una chincheta, `N` vuelve a empezar por la primera.

## Ejemplo

Al empezar:

```
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 =  =  =  =  = <O> =  =  =  =  = 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
Posición (20, 40) | Chinchetas: 0/5 | Fuera de la vista: 0
WASD mover · P chincheta · N siguiente · Q salir > p
```

Tras poner una chincheta en (20, 40), subir 8 casillas, poner otra en (12, 40) y desplazarse 3 casillas a la izquierda. La segunda chincheta se ve en la vista; la primera queda fuera.

```
/^\/^\/^\/^\/^\/^\/^\/^\/^\/^\/^\
 .  . /^\/^\/^\/^\/^\/^\/^\/^\/^\
 .  .  . /^\/^\/^\/^\/^\/^\/^\/^\
 .  .  .  .  . /^\/^\/^\/^\/^\ . 
 .  .  .  .  .  . /^\/^\/^\ .  . 
 .  .  .  .  . <O> .  . (P) .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  . 
Posición (12, 37) | Chinchetas: 2/5 | Fuera de la vista: 1
WASD mover · P chincheta · N siguiente · Q salir > 
```
