# Taquilla de estreno: Doomsday

Esta noche se estrena la película y la sala 3 tiene la sesión de las 00:01. Los clientes llegan en grupos y quieren dos cosas: sentarse juntos y en el mejor sitio posible. El taquillero no tiene tiempo de mirar el plano butaca a butaca, así que el programa debe proponerle el mejor hueco.

Hay un cliente especial. Victor von Doom ha comprado una entrada (nadie sabe cómo) y ha dejado claras sus condiciones:

> *Doom no comparte reposabrazos. Y nadie se sienta delante de Doom.*

## La sala

10 filas, de la `A` (la más cercana a la pantalla) a la `J`. Cada fila tiene 16 butacas, numeradas del 1 al 16, con un pasillo entre la 8 y la 9. Un grupo nunca se sienta a los dos lados del pasillo.

El esqueleto trae la sala (con las butacas ya vendidas por internet, las rotas y la de Doom), las letras de las filas, los mosaicos, el precio de cada fila y la fila ideal. No hay que escribir nada de eso.

```java
import java.util.Scanner;

public class Taquilla {
    public static void main(String[] args) {

        int[][] sala = {
                { 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0 },
                { 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 1, 1, 1, 0 },
                { 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 }
        };

        char[] letrasFilas = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J' };

        String[] mosaicos = { "[ ]", "[X]", "[/]", "[D]" };
        String MOSAICO_PROPUESTA = "[*]";

        int[] precios = { 6, 6, 6, 9, 9, 9, 9, 9, 7, 7 };

        final int FILA_IDEAL = 6;

    }
}
```

|Valor|Butaca|Mosaico|¿Se puede vender?|
|:-:|-|:-:|:-:|
|0|Libre|`[ ]`|Sí (salvo las que veta Doom)|
|1|Ocupada|`[X]`|No|
|2|Rota|`[/]`|No|
|3|Doom|`[D]`|Ni se te ocurra|

**Las condiciones de Doom.** Aunque estén libres, no se venden:

- la butaca de su derecha, porque compartiría reposabrazos con ella (la de su izquierda está al otro lado del pasillo, así que esa sí se vende);
- la butaca que tiene justo delante, en la fila anterior, porque le taparía la pantalla.

El programa no sabe de antemano dónde está Doom: lo busca en la matriz.

## Cómo funciona la taquilla

1. Se dibuja la sala, como en el ejemplo.
2. El programa pregunta `¿Cuántas entradas? (0 para cerrar la taquilla) > `.
   - Con `0` se cierra la taquilla (ver el último apartado).
   - Si el número no está entre 1 y 8, se muestra `Los grupos son de 1 a 8 personas.` y se vuelve a preguntar.
3. El programa busca el **mejor hueco** para ese grupo, según el apartado siguiente. Si no queda ninguno, muestra `No quedan N butacas juntas.` y vuelve al paso 1.
4. Se dibuja la sala con las butacas propuestas como `[*]`, y debajo la propuesta y su precio: `Propuesta: fila G, butacas 5 a 8 · 4 x 9 € = 36 €`.
5. El programa pregunta `¿Aceptar? (S/N) > `. Con `S` (en mayúscula o minúscula) las butacas pasan a estar ocupadas y la venta se suma a la caja. Con cualquier otra respuesta no se vende nada. En los dos casos se vuelve al paso 1.

## El mejor hueco

Un hueco para un grupo de `n` personas es una serie de `n` butacas seguidas de una misma fila, todas libres, ninguna vetada por Doom y todas al mismo lado del pasillo.

Para cada hueco se calcula una **puntuación**: cuanto más baja, mejor.

```
puntuación = 4 × |fila − FILA_IDEAL| + |primera + última − 15|
```

`fila`, `primera` y `última` son índices de la matriz, que empiezan en 0. El primer término castiga alejarse de la fila ideal. El segundo, alejarse del centro de la fila: `primera + última` es el doble de la posición central del hueco, y 15 es el doble del centro de la sala. Así todo se calcula con enteros.

Si hay empate, gana el hueco que se encuentra antes al recorrer la sala de la fila `A` a la `J`, y dentro de cada fila de izquierda a derecha.

## Ejemplo

Al abrir la taquilla llega un grupo de 4:

```
                        P A N T A L L A
      1  2  3  4  5  6  7  8     9 10 11 12 13 14 15 16
  A [X][X][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  B [ ][ ][ ][ ][ ][X][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  C [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][X][X][ ][ ][ ][ ]
  D [ ][ ][/][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  E [ ][ ][ ][ ][ ][ ][X][X]   [ ][ ][ ][ ][ ][ ][ ][ ]
  F [ ][ ][ ][ ][ ][ ][ ][ ]   [D][ ][ ][ ][X][X][X][ ]
  G [ ][ ][ ][X][*][*][*][*]   [ ][ ][ ][ ][ ][/][ ][ ]
  H [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][X][X][ ][ ][ ][ ][ ]
  I [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  J [X][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][X]
Propuesta: fila G, butacas 5 a 8 · 4 x 9 € = 36 €
¿Aceptar? (S/N) > s
```

G5-G8 y G9-G12 empatan, con puntuación 4. Gana G5-G8 porque está más a la izquierda.

Después llega una pareja:

```
                        P A N T A L L A
      1  2  3  4  5  6  7  8     9 10 11 12 13 14 15 16
  A [X][X][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  B [ ][ ][ ][ ][ ][X][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  C [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][X][X][ ][ ][ ][ ]
  D [ ][ ][/][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  E [ ][ ][ ][ ][ ][ ][X][X]   [ ][ ][ ][ ][ ][ ][ ][ ]
  F [ ][ ][ ][ ][ ][ ][ ][ ]   [D][ ][ ][ ][X][X][X][ ]
  G [ ][ ][ ][X][X][X][X][X]   [*][*][ ][ ][ ][/][ ][ ]
  H [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][X][X][ ][ ][ ][ ][ ]
  I [ ][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][ ]
  J [X][ ][ ][ ][ ][ ][ ][ ]   [ ][ ][ ][ ][ ][ ][ ][X]
Propuesta: fila G, butacas 9 a 10 · 2 x 9 € = 18 €
¿Aceptar? (S/N) > 
```

La pareja se sienta justo detrás de Doom. Detrás sí se puede; delante, no.

## Cierre de taquilla

Al introducir `0` se muestra el resumen de la sesión. Si la pareja del ejemplo acepta y se cierra la taquilla:

```
Entradas vendidas en taquilla: 6
Recaudación: 54 €
Ocupación de la sala: 22 de 158 butacas (13 %)
```

- Solo cuentan las entradas vendidas en taquilla, no las que ya venían en la matriz.
- La ocupación cuenta todas las butacas ocupadas, también la de Doom, sobre las butacas que no están rotas. El porcentaje se redondea hacia abajo.

## Antes de escribir código

- ¿Qué métodos estáticos salen de forma natural? Piensa, por ejemplo, en `esVendible(sala, fila, butaca)`, `puntuacion(...)`, `buscarMejorHueco(...)` o `dibujarSala(...)`. ¿Qué recibe y qué devuelve cada uno? ¿Cómo devuelve un método «fila y primera butaca» si solo puede devolver un valor?
- ¿Dónde está Doom? ¿Lo buscas una vez o cada vez que compruebas una butaca?
- ¿Cómo dibujas la propuesta sin estropear la sala si el cliente dice que no?
- Busca a mano el mejor hueco para un grupo de 8 en la sala inicial. ¿Coincide con lo que da tu programa?

## Para quien quiera más

- **Plan B.** Si no quedan `n` butacas juntas, el programa ofrece repartir el grupo en dos huecos lo más cercanos posible.
- **Sala llena.** Cuando no queda ninguna butaca vendible, la taquilla se cierra sola con el mensaje `Entradas agotadas`.
- **Doom cambia de sitio.** Una nueva opción mueve a Doom a otra butaca libre. ¿Qué pasa si eso deja a alguien sentado justo delante de él?
