# El campesino y las gallinas

Un campesino tiene que capturar las 5 gallinas que se han escapado por el campo. El jugador mueve al campesino con el teclado; las gallinas se mueven al azar.

El [esqueleto](../repo-examen/esqueletos/gallinas/Examen.java) trae el mundo (una matriz de 14 filas por 22 columnas), los mosaicos con los que se dibuja cada tipo de terreno, la posición inicial del campesino, la posición inicial de cada gallina (una fila `{ fila, columna }` por gallina) y el método `limpiarPantalla()`. No hay que escribir nada de eso.

## Terreno

|Valor|Terreno|Mosaico|Campesino|Gallinas|
|:-:|-|:-:|:-:|:-:|
|0|Hierba|` . `|Pasa|Pasan|
|1|Valla|`[#]`|No pasa|No pasan|
|2|Árbol|`^Y^`|No pasa|No pasan|
|3|Agua|`~~~`|No pasa|Pasan|
|4|Boca del tobogán|`(U)`|Pasa|Pasan|

El mundo está rodeado de valla, así que nadie puede salir de él.

## Cómo se juega

1. Se dibuja el mundo. El campesino se dibuja como `_O_` y cada gallina libre como ` G `, en lugar del mosaico de su casilla. Debajo se muestra el turno y las gallinas capturadas: `Turno 3 | Gallinas capturadas: 1/5`.
2. El jugador escribe una tecla y pulsa Enter. `W`, `A`, `S` y `D` (en mayúscula o minúscula) mueven al campesino una casilla arriba, a la izquierda, abajo o a la derecha. `Q` termina la partida. Con cualquier otra tecla el campesino no se mueve.
3. Si la casilla de destino es un terreno que el campesino no puede pisar, el campesino se queda donde estaba.
4. Si el campesino llega a la casilla de una gallina, la captura: la gallina desaparece del mundo y suma una captura.
5. Después, cada gallina libre elige al azar entre moverse arriba, abajo, a la izquierda, a la derecha o quedarse quieta. Se mueve solo si la casilla de destino es un terreno que las gallinas pueden pisar y no la ocupa el campesino ni otra gallina; si no, se queda donde estaba. Si se mueve y llega a una boca del tobogán, sale por la otra boca, como se describe en el apartado siguiente.
6. Cada tecla distinta de `Q` cuenta un turno.
7. La partida termina al capturar las 5 gallinas o al pulsar `Q`. En los dos casos se dibuja el mundo por última vez y se muestra `Todas las gallinas capturadas en N turnos.` o `Partida abandonada.`

Para elegir al azar un número entero entre 0 y 4, ambos incluidos:

```java
int numero = (int) (Math.random() * 5);
```

## El tobogán

En el mundo hay exactamente dos casillas con valor 4: las dos bocas de un tobogán que solo usan las gallinas. Una gallina que llega a una boca sale por la otra, siempre que esa otra boca no esté ocupada por el campesino ni por otra gallina; si lo está, se queda en la boca a la que ha llegado. Una gallina que ya está en una boca y se queda quieta no usa el tobogán. El campesino pisa las bocas como si fueran hierba.

El esqueleto no da las coordenadas de las bocas: están en la matriz.

## Ejemplo

Al empezar:

```
[#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#]
[#] .  .  .  .  .  .  .  .  . ^Y^^Y^ .  .  .  .  .  .  .  G  . [#]
[#] . [#][#][#][#][#] .  .  .  . ^Y^ .  .  . ~~~~~~~~~ .  .  . [#]
[#] . [#](U) G  . [#] .  .  .  .  .  .  . ~~~~~~~~~~~~~~~ .  . [#]
[#] . [#] .  .  .  .  .  .  .  .  .  .  .  . ~~~~~~~~~ .  .  . [#]
[#] . [#][#][#] . [#] .  . ^Y^ .  .  .  .  .  .  .  .  .  .  . [#]
[#] .  .  .  .  .  .  . ^Y^^Y^^Y^ .  .  .  .  .  . [#][#][#] . [#]
[#]^Y^ .  .  .  .  .  .  . ^Y^ . _O_ .  .  .  .  .  .  . [#] . [#]
[#]^Y^^Y^ .  . ~~~~~~ .  .  .  .  .  . [#][#] .  .  .  . [#] . [#]
[#] .  .  . ~~~~~~~~~~~~ .  .  .  .  . [#] .  G  . ^Y^ .  .  . [#]
[#] .  G  .  . ~~~~~~ .  .  . ^Y^ .  . [#] .  . ^Y^^Y^^Y^ .  . [#]
[#] .  .  .  .  .  .  .  . ^Y^^Y^^Y^ .  .  .  .  . ^Y^ .  . (U)[#]
[#] .  .  .  .  .  .  .  .  .  .  .  .  .  .  G  .  .  .  .  . [#]
[#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#]
Turno 0 | Gallinas capturadas: 0/5
WASD (Q para salir) > d
```

Tras pulsar `D`: el campesino avanza una casilla a la derecha y cada gallina se ha movido o se ha quedado quieta.

```
[#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#]
[#] .  .  .  .  .  .  .  .  . ^Y^^Y^ .  .  .  .  .  .  G  .  . [#]
[#] . [#][#][#][#][#] .  .  .  . ^Y^ .  .  . ~~~~~~~~~ .  .  . [#]
[#] . [#](U) G  . [#] .  .  .  .  .  .  . ~~~~~~~~~~~~~~~ .  . [#]
[#] . [#] .  .  .  .  .  .  .  .  .  .  .  . ~~~~~~~~~ .  .  . [#]
[#] . [#][#][#] . [#] .  . ^Y^ .  .  .  .  .  .  .  .  .  .  . [#]
[#] .  .  .  .  .  .  . ^Y^^Y^^Y^ .  .  .  .  .  . [#][#][#] . [#]
[#]^Y^ .  .  .  .  .  .  . ^Y^ .  . _O_ .  .  .  .  .  . [#] . [#]
[#]^Y^^Y^ .  . ~~~~~~ .  .  .  .  .  . [#][#] G  .  .  . [#] . [#]
[#] .  .  . ~~~~~~~~~~~~ .  .  .  .  . [#] .  .  . ^Y^ .  .  . [#]
[#] .  G  .  . ~~~~~~ .  .  . ^Y^ .  . [#] .  . ^Y^^Y^^Y^ .  . [#]
[#] .  .  .  .  .  .  .  . ^Y^^Y^^Y^ .  .  .  G  . ^Y^ .  . (U)[#]
[#] .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  .  . [#]
[#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#][#]
Turno 1 | Gallinas capturadas: 0/5
WASD (Q para salir) > 
```
