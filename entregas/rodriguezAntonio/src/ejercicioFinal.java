package rodriguezAntonio.src;
import java.util.Scanner;

public class ejercicioFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] preguntas = { 
            "1. ¿Cuales son las pupusas mas ricas?",
            "2. ¿Que titan heredo Eren?",
            "3. ¿Cual es la capital de Francia?",
            "4. ¿Que carrera estoy cursando?",
            "5. ¿Cual es el lenguaje de programacion que estamos usando?",
            "6. ¿Que vengador regresa en endgame?",
            "7. ¿Donde se encuentran las mejores tortilla de patata",
            "8. ¿Cual es el resultado de 2 + 2?",
            "9. ¿Cual es el color del cielo?",
            "10. ¿Cual es el animal mas rapido del mundo?"
        };

        String[][] respuestas = {
            {"A) Pupusas de queso", "B) Pupusas de frijol", "C) Pupusas de chicharrón" ,"D) Pupusas de frijol con queso"},
            {"A) Titán de ataque", "B) Titán colosal", "C) Titán acorazado", "D) Titán bestia"},
            {"A) Madrid", "B) París", "C) Berlín", "D) Roma"},
            {"A) Ingeniería", "B) Medicina", "C) Derecho", "D) Arquitectura"},
            {"A) Java", "B) Python", "C) C++", "D) JavaScript"},
            {"A) Iron Man", "B) Capitán América", "C) Thor", "D) Hulk"},
            {"A) Madrid", "B) Santander", "C) Valencia", "D) Sevilla"},
            {"A) 3", "B) 4", "C) 5", "D) 6"},
            {"A) Azul", "B) Verde", "C) Rojo", "D) Amarillo"},
            {"A) Guepardo", "B) León", "C) Tigre", "D) Leopardo"}
        };

        String[] respuestasCorrectas = {
            "D", "A", "B", "A", "A", "B", "B", "B", "A", "A"
        };

        String[] respuestasUsuario = new String[preguntas.length];
        int aciertos = aplicarFormulario(preguntas, respuestas, respuestasCorrectas, respuestasUsuario, sc);
        mostrarResultado(aciertos, preguntas.length, preguntas, respuestas, respuestasCorrectas, respuestasUsuario);
    }

    public static int aplicarFormulario(String[] preguntas, String[][] respuestas, String[] respuestasCorrectas, String[] respuestasUsuario, Scanner sc) {
        int aciertos = 0;
        for (int pregunta = 0; pregunta < preguntas.length; pregunta++) {
            System.out.println();
            System.out.println(preguntas[pregunta]);
            for (int respuesta = 0; respuesta < respuestas[pregunta].length; respuesta++) {
                System.out.println(respuestas[pregunta][respuesta]);
            }
            System.out.println();
            System.out.print("Respuesta: ");
            String respuesta = verificarSiRespuestaValida(sc);
            respuestasUsuario[pregunta] = respuesta;
            if (respuesta.equalsIgnoreCase(respuestasCorrectas[pregunta])) {
                aciertos++;
            }
        }
        return aciertos;
    }

    public static String verificarSiRespuestaValida(Scanner sc) {
        String entrada;
        do {
            System.out.print("Tu respuesta (A, B, C o D): ");
            entrada = sc.next();

            if (!entrada.equalsIgnoreCase("A")
                    && !entrada.equalsIgnoreCase("B")
                    && !entrada.equalsIgnoreCase("C")
                    && !entrada.equalsIgnoreCase("D")) {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (!entrada.equalsIgnoreCase("A")
                && !entrada.equalsIgnoreCase("B")
                && !entrada.equalsIgnoreCase("C")
                && !entrada.equalsIgnoreCase("D"));

        return entrada;
    }

    public static void mostrarResultado(int aciertos, int total, String[] preguntas, String[][] respuestas,
        String[] respuestasCorrectas, String[] respuestasUsuario) {
        System.out.println();
        System.out.println("===============================");
        System.out.println("FORMULARIO FINALIZADO");
        System.out.println("Respuestas correctas: " + aciertos + " de " + total);
        System.out.println("===============================");
        System.out.println();

        if (aciertos < preguntas.length) {
            System.out.println("Respuestas incorrectas: " + (total - aciertos));
            System.out.println("DETALLE DE ERRORES:");
            for (int pregunta = 0; pregunta < preguntas.length; pregunta++) {
                if (!respuestasUsuario[pregunta].equalsIgnoreCase(respuestasCorrectas[pregunta])) {
                    System.out.println("- " + preguntas[pregunta]);
                    System.out.println("  Tu respuesta: " + respuestasUsuario[pregunta]);
                    System.out.println("  Respuesta correcta: " + respuestasCorrectas[pregunta]);
                }
            }
        } else {
            System.out.println("¡Felicidades! No tuviste ningún fallo.");
        }
    }
}

