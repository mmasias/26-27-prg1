
import java.util.Scanner;

public class ExamenTest {

    static final Scanner teclado = new Scanner(System.in);

    static final String[] PREGUNTAS = {
        "¿Qué jugador es conocido como King James?",
        "¿Qué equipo ganó el campeonato NBA en 2024?",
        "¿Cuántos anillos de campeón tiene Michael Jordan?",
        "¿En qué equipo juega Stephen Curry?",
        "¿Qué jugador mide aproximadamente 2,24 metros?",
        "¿De qué país es Giannis Antetokounmpo?",
        "¿Qué equipo tiene su sede en Los Ángeles?",
        "¿Quién es conocido como The Greek Freak?",
        "¿Qué jugador consiguió el récord histórico de puntos en la NBA?",
        "¿En qué equipo comenzó su carrera Kobe Bryant?"
    };

    static final String[][] OPCIONES = {
        {"Stephen Curry", "LeBron James", "Kevin Durant", "Kobe Bryant"},
        {"Boston Celtics", "Dallas Mavericks", "Denver Nuggets", "Miami Heat"},
        {"4", "5", "6", "7"},
        {"Los Angeles Lakers", "Golden State Warriors", "Boston Celtics", "Chicago Bulls"},
        {"Victor Wembanyama", "Nikola Jokic", "Shaquille O'Neal", "Yao Ming"},
        {"España", "Nigeria", "Grecia", "Francia"},
        {"Chicago Bulls", "Los Angeles Lakers", "New York Knicks", "Boston Celtics"},
        {"Luka Doncic", "Joel Embiid", "Giannis Antetokounmpo", "Jayson Tatum"},
        {"Kareem Abdul-Jabbar", "Kobe Bryant", "Michael Jordan", "LeBron James"},
        {"Los Angeles Lakers", "Charlotte Hornets", "Philadelphia 76ers", "Chicago Bulls"}
    };

    static final int[] CORRECTAS = {
        2, 1, 3, 2, 4, 3, 2, 3, 4, 3
    };

    static final int TOTAL = PREGUNTAS.length;

    public static void main(String[] args) {

        mostrarTitulo("EXAMEN TIPO TEST DE LA NBA");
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

        if (nota >= 9) return "¡Sobresaliente! Eres una auténtica leyenda de la NBA.";
        if (nota >= 7) return "¡Notable! Sabes muchísimo de baloncesto.";
        if (nota >= 6) return "¡Bien! Conoces bastante de NBA, pero puedes mejorar.";
        if (nota >= 5) return "¡Aprobado! Tienes conocimientos, pero toca seguir entrenando.";

        return "Suspenso. ¡Te toca ver más partidos de la NBA!";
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
