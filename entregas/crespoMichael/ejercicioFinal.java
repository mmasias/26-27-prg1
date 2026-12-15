package entregas.crespoMichael;

import java.util.Scanner;

public class ejercicioFinal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] preguntas = {
                "¿Cuál es el tipo de dato para guardar números enteros en Java?",
                "¿Qué palabra clave se usa para crear un objeto en Java?",
                "¿Cuál es el método principal donde empieza un programa Java?",
                "¿Qué estructura se usa para repetir un bloque de código un número conocido de veces?",
                "¿Qué símbolo se usa para comparar si dos valores son iguales?"
        };

        String[][] opciones = {
                { "A) String", "B) int", "C) boolean", "D) char" },
                { "A) new", "B) class", "C) this", "D) static" },
                { "A) start()", "B) run()", "C) main()", "D) init()" },
                { "A) if", "B) switch", "C) for", "D) try" },
                { "A) =", "B) ==", "C) !=", "D) =>" }
        };

        char[] respuestasCorrectas = { 'B', 'A', 'C', 'C', 'B' };

        int correctas = 0;
        int incorrectas = 0;

        System.out.println("===== EXAMEN DE SELECCIÓN MÚLTIPLE =====");
        System.out.println("Responde con la letra A, B, C o D.\n");

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("Pregunta " + (i + 1) + ": " + preguntas[i]);
            for (int j = 0; j < opciones[i].length; j++) {
                System.out.println("   " + opciones[i][j]);
            }

            char respuesta = pedirRespuesta(entrada);

            if (respuesta == respuestasCorrectas[i]) {
                System.out.println("¡Correcto!\n");
                correctas++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta era " + respuestasCorrectas[i] + ".\n");
                incorrectas++;
            }
        }

        double nota = (correctas * 10.0) / preguntas.length;

        System.out.println("===== RESULTADOS =====");
        System.out.println("Respuestas correctas:   " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);
        System.out.println("Nota final: " + nota + " / 10");

        if (nota >= 6) {
            System.out.println("Resultado: APROBADO");
        } else {
            System.out.println("Resultado: REPROBADO");
        }

        entrada.close();
    }

    static char pedirRespuesta(Scanner entrada) {
        while (true) {
            System.out.print("Tu respuesta: ");
            String texto = entrada.nextLine().trim().toUpperCase();

            if (texto.length() == 1 && texto.charAt(0) >= 'A' && texto.charAt(0) <= 'D') {
                return texto.charAt(0);
            }
            System.out.println("Opción no válida. Escribe A, B, C o D.");
        }
    }
}
