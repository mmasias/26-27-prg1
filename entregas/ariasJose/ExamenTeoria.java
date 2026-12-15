import java.util.Scanner;
class ExamenTeoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String[] preguntas = {"1. ¿Quién no aparece en Doomsday?", "2. ¿Voy a aprobar programación 1?"};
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
            hacerPregunta(preguntas, respuestas, scanner);
        } while (estaEnExamen == true);
    }

    static void hacerPregunta(String[] preguntas, String[][] respuestas, Scanner scanner) {
        for (int pregunta=0 ; pregunta < preguntas.length ; pregunta++) {
            System.out.println(preguntas[pregunta]);
            for (int respuesta=0 ; respuesta < respuestas[pregunta].length ; respuesta++) {
                System.out.println(respuestas[pregunta][respuesta]);
            } 
            int eleccionUsuario = preguntarRespuesta(scanner);
            System.out.println(eleccionUsuario);
        }
    }

    static int preguntarRespuesta(Scanner scanner) {
        int eleccionUsuario = scanner.nextInt();
        return eleccionUsuario;
    }
    
}