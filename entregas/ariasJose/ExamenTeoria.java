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
        int[] eleccionUsuario = {0};

        final int NUMERO_DE_RESPUESTAS = 4;
        final int NUMERO_DE_PREGUNTAS = 2;
        int aciertos = 0;
        int malas = 0;
        int pregunta = 0;
        boolean estaEnExamen = true;

        do {
            hacerPregunta(preguntas, respuestas, scanner, eleccionUsuario, aciertos, respuestaCorrecta, malas);
            pregunta++;
        } while (pregunta < 0);
    }

    static void hacerPregunta(String[] preguntas, String[][] respuestas, Scanner scanner, int[] eleccionUsuario, int aciertos, int[] respuestaCorrecta, int malas ) {
        for (int pregunta=0 ; pregunta < preguntas.length ; pregunta++) {
            System.out.println(preguntas[pregunta]);
            for (int respuesta=0 ; respuesta < respuestas[pregunta].length ; respuesta++) {
                System.out.println(respuestas[pregunta][respuesta]);
            } 
            preguntarRespuesta(scanner, eleccionUsuario);
            if (eleccionUsuario[0] == respuestaCorrecta[pregunta]) {
                aciertos++;
            } else {
                malas++;
            }
        }
    }

    static void preguntarRespuesta(Scanner scanner, int[] eleccionUsuario) {
        int respuestaUsuario = scanner.nextInt();
        eleccionUsuario[0] = respuestaUsuario;
    }
    
}