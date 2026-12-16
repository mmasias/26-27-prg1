
import java.util.Scanner;

public class EjercicioFinal {

    static final Scanner teclado = new Scanner(System.in);

    static final String[] PREGUNTAS = {
        "¿Qué selección ganó el primer Mundial de fútbol en 1930?",
        "¿Quién es el máximo goleador histórico de la Champions League?",
        "¿Qué equipo ganó la Champions League de 2004?",
        "¿En qué año ganó España su primer Mundial?",
        "¿Qué jugador ganó tres Balones de Oro consecutivos entre 2009 y 2011?",
        "¿Qué selección eliminó a Brasil en el Mundial de 1982?",
        "¿Quién marcó el gol de la victoria en la final del Mundial de 2010?",
        "¿Qué equipo ganó la primera edición de la Copa de Europa en 1956?",
        "¿Qué entrenador ganó tres Champions League consecutivas con el Real Madrid?",
        "¿Qué selección ganó la Eurocopa de 2004?"
    };

    static final String[][] OPCIONES = {
        {"Argentina", "Brasil", "Uruguay", "Italia"},
        {"Lionel Messi", "Cristiano Ronaldo", "Robert Lewandowski", "Karim Benzema"},
        {"AC Milan", "FC Porto", "AS Mónaco", "Liverpool"},
        {"2006", "2008", "2010", "2012"},
        {"Cristiano Ronaldo", "Lionel Messi", "Ronaldinho", "Kaká"},
        {"Italia", "Argentina", "Alemania", "Francia"},
        {"Andrés Iniesta", "David Villa", "Fernando Torres", "Xavi Hernández"},
        {"Barcelona", "Real Madrid", "Benfica", "AC Milan"},
        {"Carlo Ancelotti", "Zinedine Zidane", "José Mourinho", "Pep Guardiola"},
        {"Grecia", "Portugal", "España", "Francia"}
    };

    static final int[] CORRECTAS = {3, 2, 2, 3, 2, 1, 1, 2, 2, 1};

    static final int TOTAL = PREGUNTAS.length;

    public static void main(String[] args) {
        mostrarTitulo("EXAMEN TIPO TEST DE FUTBOL");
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
        if (nota >= 9) return "¡Sobresaliente! Sabes muchísimo de fútbol.";
        if (nota >= 7) return "¡Notable! Eres un gran aficionado.";
        if (nota >= 6) return "Bien. Conoces bastante de fútbol.";
        if (nota >= 5) return "Aprobado, pero todavía puedes mejorar.";
        return "Suspenso. ¡Te toca repasar la historia del fútbol!";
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
    

