# Ejercicio final: examen tipo test

Abraham Gonzalez

Examen por consola con 10 preguntas de Programación I y 4 opciones en cada una.

## Cómo ejecutarlo

Desde esta carpeta:

```bash
javac -encoding UTF-8 ExamenTipoTest.java
java ExamenTipoTest
```

## Cómo se guardan los datos

Los tres arrays comparten índice, que identifica a la pregunta:

|Variable|Qué guarda|
|-|-|
|`preguntas`|El enunciado|
|`opciones`|Una fila con sus opciones|
|`respuestasCorrectas`|El número de la opción correcta, empezando en 1|

Para añadir una pregunta basta con añadir un elemento a cada uno.

## Qué hace

1. Baraja el orden de las preguntas.
2. Pide cada respuesta hasta que sea válida.
3. Muestra los aciertos, la nota sobre 10 y la calificación.
4. Repasa los fallos con la respuesta correcta.
5. Ofrece repetir el examen.
