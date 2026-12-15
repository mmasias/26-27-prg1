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

        int aciertos = aplicarFormulario(preguntas, respuestas, respuestasCorrectas, sc);
        mostrarResultado(aciertos, preguntas.length);




    }

    public static int aplicarFormulario(String[] preguntas, String[][] respuestas, String[] respuestasCorrectas, Scanner sc) {
        int aciertos = 0;
        for (int i = 0; i < preguntas.length; i++) {
            System.out.println(preguntas[i]);
            for (int j = 0; j < respuestas[i].length; j++) {
                System.out.println(respuestas[i][j]);
            }
            System.out.print("Respuesta: ");
            String respuesta = verificarSiRespuestaValida(sc);
            if (respuesta.equalsIgnoreCase(respuestasCorrectas[i])) {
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

    public static void mostrarResultado(int aciertos, int total) {
        System.out.println("\n===============================");
        System.out.println("FORMULARIO FINALIZADO");
        System.out.println("Respuestas correctas: " + aciertos + " de " + total);
        System.out.println("===============================");
    }

}

