import java.util.Scanner;

public class ejercicioFinal {

    static final int POSICION_ENUNCIADO = 0;
    static final int PRIMERA_OPCION = 1;
    static final int INICIO_NUMERACION = 1;
    static final int RESPUESTA_NO_NUMERICA = 0;
    static final double NOTA_MAXIMA = 10;
    public static void main(String[] args) {
        int aciertos = 0;
        for (int preguntaActual = 0; preguntaActual < PREGUNTAS.length; preguntaActual++) {
            mostrarPregunta(preguntaActual);
            if (pedirRespuesta(PREGUNTAS[preguntaActual]) == OPCION_CORRECTA[preguntaActual]) {
                aciertos++;
            }
        }
        mostrarCalificacion(aciertos);
    }

    static final String[][] PREGUNTAS = {
        { "¿Qué actor interpreta a Doctor Doom en Avengers: Doomsday?", "Robert Downey Jr.", "Chris Evans", "Pedro Pascal", "Tom Holland" },
        { "¿Quiénes dirigen Avengers: Doomsday?", "James Gunn", "Jon Favreau", "Los hermanos Russo", "Sam Raimi" },
        { "¿Cuál es el planeta natal de Thor?", "Midgard", "Asgard", "Xandar", "Titán" },
        { "¿Qué gema del infinito lleva Visión en la frente?", "Gema del Tiempo", "Gema del Poder", "Gema del Alma", "Gema de la Mente" },
        { "¿De qué metal está hecho el escudo del Capitán América?", "Adamantium", "Vibranium", "Uru", "Titanio" },
        { "¿Qué actor interpreta a Spider-Man en el Universo Cinematográfico de Marvel?", "Andrew Garfield", "Tobey Maguire", "Tom Holland", "Miles Teller" },
        { "¿Cuál fue la primera película del Universo Cinematográfico de Marvel?", "Iron Man", "El increíble Hulk", "Thor", "Capitán América: El primer vengador" },
        { "¿Cómo se llama la inteligencia artificial de Tony Stark en las primeras películas?", "Viernes", "Ultrón", "Karen", "J.A.R.V.I.S." },
        { "¿Quién chasquea los dedos al final de Vengadores: Infinity War?", "Loki", "Thanos", "Hela", "Ultrón" },
        { "¿Cuál es el nombre real de Black Panther?", "M'Baku", "N'Jadaka", "T'Challa", "Zuri" }
    };

    static final int[] OPCION_CORRECTA = { 1, 3, 2, 4, 2, 3, 1, 4, 2, 3 };
    
    static void mostrarPregunta(int preguntaActual) {
        String[] pregunta = PREGUNTAS[preguntaActual];
        System.out.println("\nPregunta " + (preguntaActual + INICIO_NUMERACION));
        System.out.println(pregunta[POSICION_ENUNCIADO]);
        for (int opcion = PRIMERA_OPCION; opcion < pregunta.length; opcion++) {
            System.out.println(opcion + ") " + pregunta[opcion]);
        }
    }

    static int pedirRespuesta(String[] pregunta) {
        int respuesta;
        boolean respuestaValida;
        do {
            System.out.print("Elija la respuesta: ");
            respuesta = leerNumero();
            respuestaValida = respuesta >= PRIMERA_OPCION && respuesta < pregunta.length;
            if (!respuestaValida) {
                System.out.println("Respuesta no válida.");
            }
        } while (!respuestaValida);
        return respuesta;
    }

    static final Scanner scanner = new Scanner(System.in);

    static int leerNumero() {
        try {
            return Integer.parseInt(scanner.next());
        } catch (NumberFormatException textoNoNumerico) {
            return RESPUESTA_NO_NUMERICA;
        }
    }

    static void mostrarCalificacion(int aciertos) {
        double nota = NOTA_MAXIMA * aciertos / PREGUNTAS.length;
        System.out.println("\nHa terminado de responder el test.");
        System.out.println("Aciertos: " + aciertos + " de " + PREGUNTAS.length);
        System.out.printf("Calificación: %.1f sobre %.0f%n", nota, NOTA_MAXIMA);
    }
}
