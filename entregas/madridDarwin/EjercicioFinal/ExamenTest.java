import java.util.Scanner;

public class ExamenTest {

    static final Scanner teclado = new Scanner(System.in);

    static final String[] PREGUNTAS = {
        "¿En qué año llegó el ser humano a la Luna?",
        "¿Quién pintó la Mona Lisa?",
        "¿Cuál es el país más grande del mundo por superficie?",
        "¿Cuántos huesos tiene el cuerpo humano adulto?",
        "¿Qué elemento químico tiene el símbolo Au?",
        "¿En qué continente se encuentra Egipto?",
        "¿Quién escribió 'Romeo y Julieta'?",
        "¿Cuál es el animal terrestre más rápido?",
        "¿Cuántos jugadores de un equipo juegan a la vez en un partido de fútbol?",
        "¿Cuál es el idioma con más hablantes nativos del mundo?"
    };

    static final String[][] OPCIONES = {
        {"1959", "1969", "1979", "1989"},
        {"Leonardo da Vinci", "Picasso", "Van Gogh", "Dalí"},
        {"Canadá", "China", "Rusia", "Estados Unidos"},
        {"106", "306", "406", "206"},
        {"Oro", "Plata", "Aluminio", "Cobre"},
        {"Asia", "Europa", "África", "Oceanía"},
        {"Cervantes", "Dickens", "Tolstói", "Shakespeare"},
        {"León", "Guepardo", "Caballo", "Leopardo"},
        {"9", "10", "11", "12"},
        {"Chino mandarín", "Inglés", "Español", "Hindi"}
    };

    static final int[] CORRECTAS = {2, 1, 3, 4, 1, 3, 4, 2, 3, 1};

    static final int TOTAL = PREGUNTAS.length;

    public static void main(String[] args) {
        mostrarTitulo("EXAMEN TIPO TEST");
        System.out.println(TOTAL + " preguntas, 4 opciones cada una.\n");

        int[] respuestas = hacerExamen();
        mostrarNota(contarAciertos(respuestas));

        teclado.close();
    }

    static int[] hacerExamen() {
        int[] respuestas = new int[TOTAL];

        for (int i = 0; i < TOTAL; i++) {
            mostrarPregunta(i);
            respuestas[i] = leerRespuesta();
            System.out.println();
        }
        return respuestas;
    }

    static int contarAciertos(int[] respuestas) {
        int aciertos = 0;

        for (int i = 0; i < TOTAL; i++) {
            if (respuestas[i] == CORRECTAS[i]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    static String comentar(double nota) {
        if (nota >= 9) return "¡Sobresaliente! Excelente trabajo.";
        if (nota >= 7) return "¡Notable! Muy buen resultado.";
        if (nota >= 6) return "Bien. Vas por buen camino.";
        if (nota >= 5) return "Aprobado, pero puedes mejorar.";
        return "Suspenso. ¡Repasa e inténtalo de nuevo!";
    }

    static int leerRespuesta() {
        int respuesta = 0;

        while (respuesta < 1 || respuesta > 4) {
            System.out.print("Tu respuesta (1-4): ");

            if (teclado.hasNextInt()) {
                respuesta = teclado.nextInt();
            }
            teclado.nextLine();

            if (respuesta < 1 || respuesta > 4) {
                System.out.println("Opción no válida. Introduce un número del 1 al 4.");
            }
        }
        return respuesta;
    }

    static void mostrarTitulo(String titulo) {
        System.out.println("=================================");
        System.out.println("  " + titulo);
        System.out.println("=================================");
    }

    static void mostrarPregunta(int i) {
        System.out.println("Pregunta " + (i + 1) + "/" + TOTAL + ": " + PREGUNTAS[i]);

        for (int j = 0; j < OPCIONES[i].length; j++) {
            System.out.println("  " + (j + 1) + ") " + OPCIONES[i][j]);
        }
    }

    static void mostrarNota(int aciertos) {
        double nota = (double) aciertos / TOTAL * 10;

        mostrarTitulo("RESULTADO FINAL");
        System.out.println("Aciertos: " + aciertos + " de " + TOTAL);
        System.out.printf("Nota: %.1f / 10%n", nota);
        System.out.println(comentar(nota));
    }
}