# Constructor de mundos

Los mundos de los ejercicios de clase son matrices escritas a mano. Este programa es la herramienta para construirlas: un editor en el que se recorre una matriz vacía con un cursor, se ponen paredes, agua y árboles casilla a casilla, y al terminar se obtiene el mundo como código Java, listo para pegarlo en otro programa.

El [esqueleto](../repo-examen/esqueletos/constructor/Examen.java) trae los mosaicos con los que se dibuja cada material, el nombre de cada material, las dimensiones del mundo (15 filas por 30 columnas), la posición inicial del cursor y el método `limpiarPantalla()`. No hay que escribir nada de eso.

## Materiales

|Valor|Material|Mosaico|
|:-:|-|:-:|
|0|Suelo|` . `|
|1|Pared|`[#]`|
|2|Agua|`~~~`|
|3|Árbol|`^Y^`|

Al empezar, todo el mundo es suelo y el material elegido es la pared.

## Pantalla

- Se dibuja el mundo entero. El cursor se dibuja como `<O>`, en lugar del mosaico de su casilla.
- Debajo, dos líneas de estado:
  - `Material: agua`: el material elegido.
  - `suelo: 446 | pared: 1 | agua: 3 | árbol: 0`: cuántas casillas hay de cada material.

## Teclas

El usuario escribe una tecla y pulsa Enter. Las letras valen en mayúscula y en minúscula.

|Tecla|Qué hace|
|:-:|-|
|`W` `A` `S` `D`|Mueve el cursor una casilla arriba, a la izquierda, abajo o a la derecha. El cursor no sale del mundo: si la casilla de destino está fuera, se queda donde estaba. Moverse no cambia ninguna casilla.|
|`0` `1` `2` `3`|Elige el material.|
|`E`|La casilla del cursor pasa a ser del material elegido.|
|`Q`|Termina y escribe el mundo como código Java (ver abajo).|

Cualquier otra tecla no hace nada.

## Salida al terminar

Al pulsar `Q`, debajo de la última pantalla se escribe el mundo con este formato exacto: una fila de la matriz por línea, comas entre los números, una coma después de cada fila salvo la última y el cierre en su propia línea.

```
int[][] mundo = {
        { 0, 0, 0, ..., 0 },
        { 0, 1, 1, ..., 0 },
        ...
        { 0, 0, 0, ..., 0 }
};
```

## Ejemplo

Tras elegir el agua (`2`) y ponerla en (7, 15), (7, 16) y (7, 17), elegir la pared (`1`), bajar una casilla y ponerla en (8, 17):

```
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  . ~~~~~~~~~ .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . <O> .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
 .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . 
Material: pared
suelo: 446 | pared: 1 | agua: 3 | árbol: 0
WASD mover · 0-3 material · E poner · Q salir > q
```

Tras pulsar `Q`, debajo de la pantalla anterior se escribe el mundo:

```
int[][] mundo = {
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }
};
```
