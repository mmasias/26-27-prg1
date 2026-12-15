import java.util.Scanner;

public class Formulario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] preguntas = {
            "¿Cuándo se estrena Avengers: Doomsday en España?\n\n1) 15 diciembre 2026\n2) 17 diciembre 2026\n3) 20 diciembre 2026\n4) 1 enero 2027",

            "¿Quién interpreta a Doctor Doom?\n\n1) Robert Downey Jr.\n2) Chris Evans\n3) Tom Holland\n4) Chris Hemsworth",

            "¿Cuál es el nombre real de Doctor Doom?\n\n1) Tony Stark\n2) Reed Richards\n3) Victor Von Doom\n4) Bruce Banner",

            "¿Cuántas gemas del infinito existen?\n\n1) 3\n2) 4\n3) 5\n4) 6",

            "¿De qué material está hecho principalmente el escudo del Capitán América en el MCU?\n\n1) Titanio\n2) Vibranium\n3) Hierro\n4) Aluminio",

            "¿Quién es el hermano adoptivo de Thor?\n\n1) Loki\n2) Hulk\n3) Thanos\n4) Spider-Man",

            "¿Cómo se llama el martillo de Thor?\n\n1) Stormbreaker\n2) Excalibur\n3) Mjolnir\n4) Jonathan",

            "¿Quién dirige Avengers: Doomsday?\n\n1) Christopher Nolan\n2) James Gunn\n3) Steven Spielberg\n4) Los hermanos Russo",

            "¿Quién se sacrifica utilizando las gemas en Avengers: Endgame?\n\n1) Thor\n2) Iron Man\n3) Hulk\n4) Hawkeye",

            "¿Cuál es el nombre real de Spider-Man interpretado por Tom Holland?\n\n1) Peter Parker\n2) Miles Morales\n3) Steve Rogers\n4) Mi profesor de programación"
        };

    int[] respuestaCorrectas = {2, 1, 3, 4, 2, 1, 3, 4, 2, 1};

        int[] respuestas = new int[preguntas.length];

        int puntaje = 0;

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("Pregunta " + (i + 1) + "\n" + preguntas[i]);
            System.out.print("\nElija la respuesta: ");
            respuestas[i] = sc.nextInt();
            System.out.println();
        }

        for (int i = 0; i < preguntas.length; i++) {
            if (respuestas[i] == respuestaCorrectas[i]) {
                System.out.println("Pregunta " + (i + 1) + ": Correcta");
                puntaje++;
            } else {
                System.out.println("Pregunta " + (i + 1) + ": Incorrecta");
            }
        }

        System.out.println("\nPuntaje final: " + puntaje + "/" + preguntas.length);
    }
}x