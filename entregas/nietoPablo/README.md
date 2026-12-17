# Ejercicio final - Pablo Nieto

Examen tipo test de informática por consola. Hay diez preguntas con cuatro opciones y una sola correcta. Se utiliza un array de preguntas, una matriz de opciones y un array de respuestas correctas.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 ExamenTipoTest.java
java ExamenTipoTest
```

- Introducir un número del 1 al 4 por pregunta.
- Las entradas inválidas se vuelven a solicitar.
- Cada acierto suma un punto; los fallos no restan.
- Al finalizar se muestra la nota, la calificación y la corrección de cada pregunta.

## Casos de prueba

- Todas correctas: 2, 4, 1, 3, 4, 3, 1, 2, 3, 2 → 10/10.
- Todas incorrectas: 1, 1, 2, 1, 1, 1, 2, 1, 1, 1 → 0/10.
- Escribir una letra, 0 o 5: se debe solicitar la respuesta nuevamente.
