import java.util.Scanner;
class ExamenTeoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String[] preguntas = {"¿Quién no aparece en Doomsday?", "¿Voy a aprobar programación 1?"};
        String[][] respuestas = {
            {"1. Tony Stark", "2. Peter Parker", "3. Stan Lee", "4. Mi mamá"},
            {"1. Sí", "2. No", "No sé", "Por favor"}
        };

        int[] respuestaCorrecta = {4, 1};

        final int NUMERO_DE_RESPUESTAS = 4;
        int aciertos = 0;
        int malas = 0;
        boolean estaEnExamen = true;

        do {
            for (int pregunta=0 ; pregunta < preguntas.length ; pregunta++) {
                System.out.println(preguntas[pregunta]);
            }
        } while (estaEnExamen == true);
    }
}