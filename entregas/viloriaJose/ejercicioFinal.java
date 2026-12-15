import java.util.Scanner;

public class EjercicioFinal {

    static final int TOTAL_PREGUNTAS = 10;
    static final int CANTIDAD_OPCIONES = 4;
    static final int INDICE_OPCION_A = 0;
    static final int INDICE_OPCION_B = 1;
    static final int INDICE_OPCION_C = 2;
    static final int INDICE_OPCION_D = 3;
    static final int PUNTUACION_PERFECTA = 10;
    static final int PUNTUACION_NOTABLE = 7;
    static final int PUNTUACION_APROBADO = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] enunciadosPreguntas = obtenerEnunciados();
        String[][] matrizOpciones = obtenerOpciones();
        char[] respuestasCorrectas = obtenerRespuestasCorrectas();
        mostrarBienvenida();
        int aciertosTotales = ejecutarCuestionario(scanner, enunciadosPreguntas, matrizOpciones, respuestasCorrectas);

        mostrarResultadoFinal(aciertosTotales);

        scanner.close();
    }

    static void mostrarBienvenida() {
        System.out.println("Responde escribiendo A, B, C o D y pulsa Enter.");
    }

    static String[] obtenerEnunciados() {
        String[] preguntas = new String[TOTAL_PREGUNTAS];

        preguntas[0] = "¿Qué hace realmente Mario al golpear los bloques de ladrillo en Super Mario Bros?";
        preguntas[1] = "En The Legend of Zelda, ¿cómo se llama el chico vestido de verde?";
        preguntas[2] = "¿Cuál es la principal causa de muerte en Minecraft?";
        preguntas[3] = "¿Qué objeto legendario de Portal es en realidad una mentira?";
        preguntas[4] = "En Dark Souls, ¿qué mensaje aparece en pantalla aproximadamente cada tres minutos?";
        preguntas[5] = "¿Cuál es el verdadero superpoder de Batman?";
        preguntas[6] = "¿Por qué Superman se pone unas gafas y nadie lo reconoce?";
        preguntas[7] = "¿Qué ocurre si intentas levantar el martillo de Thor sin ser digno?";
        preguntas[8] = "¿Por qué los programadores confunden Halloween con Navidad?";
        preguntas[9] = "¿Cuál es la diferencia entre un bug y una feature?";

        return preguntas;
    }

    static String[][] obtenerOpciones() {
        String[][] opciones = new String[TOTAL_PREGUNTAS][CANTIDAD_OPCIONES];

        opciones[0][INDICE_OPCION_A] = "A) Usa su cabeza de acero reforzado";
        opciones[0][INDICE_OPCION_B] = "B) Los rompe con el puño";
        opciones[0][INDICE_OPCION_C] = "C) Les grita hasta que se desmoronan";
        opciones[0][INDICE_OPCION_D] = "D) Pide una licencia de demolición al Reino Champiñón";

        opciones[1][INDICE_OPCION_A] = "A) Zelda";
        opciones[1][INDICE_OPCION_B] = "B) Luigi";
        opciones[1][INDICE_OPCION_C] = "C) Link";
        opciones[1][INDICE_OPCION_D] = "D) Ganondorf";

        opciones[2][INDICE_OPCION_A] = "A) Un Creeper acercándose sigilosamente por la espalda";
        opciones[2][INDICE_OPCION_B] = "B) Morir de viejo esperando que salga el sol";
        opciones[2][INDICE_OPCION_C] = "C) Una oveja enfadada";
        opciones[2][INDICE_OPCION_D] = "D) Intoxicación por comer demasiadas manzanas";

        opciones[3][INDICE_OPCION_A] = "A) La pistola de portales";
        opciones[3][INDICE_OPCION_B] = "B) El cubo de compañía";
        opciones[3][INDICE_OPCION_C] = "C) El pastel";
        opciones[3][INDICE_OPCION_D] = "D) Las botas de caída larga";

        opciones[4][INDICE_OPCION_A] = "A) ¡Enhorabuena, eres invencible!";
        opciones[4][INDICE_OPCION_B] = "B) HAS MUERTO | YOU DIED";
        opciones[4][INDICE_OPCION_C] = "C) Guardando partida automáticamente...";
        opciones[4][INDICE_OPCION_D] = "D) ¿Seguro que no quieres bajar la dificultad?";

        opciones[5][INDICE_OPCION_A] = "A) Visión de rayos X";
        opciones[5][INDICE_OPCION_B] = "B) Volar cuando nadie lo mira";
        opciones[5][INDICE_OPCION_C] = "C) Ser multimillonario";
        opciones[5][INDICE_OPCION_D] = "D) Hablar con los murciélagos";

        opciones[6][INDICE_OPCION_A] = "A) Usa hipnosis kryptoniana en las lentes";
        opciones[6][INDICE_OPCION_B] = "B) Porque encorva un poco la espalda y se peina con raya";
        opciones[6][INDICE_OPCION_C] = "C) Porque en Metrópolis todos necesitan ir al oculista";
        opciones[6][INDICE_OPCION_D] = "D) Ambas B y C son correctas en el universo DC";

        opciones[7][INDICE_OPCION_A] = "A) Te da una descarga eléctrica de cortesía";
        opciones[7][INDICE_OPCION_B] = "B) Simplemente no se mueve ni un milímetro";
        opciones[7][INDICE_OPCION_C] = "C) Explota";
        opciones[7][INDICE_OPCION_D] = "D) Te pide el DNI para comprobar tus antecedentes";

        opciones[8][INDICE_OPCION_A] = "A) Porque no salen de casa y no ven el calendario";
        opciones[8][INDICE_OPCION_B] = "B) Porque OCT 31 es igual a DEC 25 (Octal vs Decimal)";
        opciones[8][INDICE_OPCION_C] = "C) Porque ambos días hay que compilar en producción";
        opciones[8][INDICE_OPCION_D] = "D) Porque Santa Claus usa Linux";

        opciones[9][INDICE_OPCION_A] = "A) El bug cuesta dinero y la feature da dinero";
        opciones[9][INDICE_OPCION_B] = "B) Un bug bien documentado pasa a llamarse feature";
        opciones[9][INDICE_OPCION_C] = "C) El bug ocurre los viernes a las 18:00";
        opciones[9][INDICE_OPCION_D] = "D) Ninguna, ambos son culpa del becario";

        return opciones;
    }

    static char[] obtenerRespuestasCorrectas() {
        char[] soluciones = new char[TOTAL_PREGUNTAS];

        soluciones[0] = 'B';
        soluciones[1] = 'C';
        soluciones[2] = 'A';
        soluciones[3] = 'C';
        soluciones[4] = 'B';
        soluciones[5] = 'C';
        soluciones[6] = 'D';
        soluciones[7] = 'B';
        soluciones[8] = 'B';
        soluciones[9] = 'B';

        return soluciones;
    }

    static int ejecutarCuestionario(Scanner scanner, String[] preguntas, String[][] opciones, char[] respuestasCorrectas) {
        int contadorAciertos = 0;

        for (int indicePregunta = 0; indicePregunta < TOTAL_PREGUNTAS; indicePregunta++) {
            mostrarPreguntaActual(indicePregunta, preguntas[indicePregunta], opciones[indicePregunta]);

            char respuestaUsuario = pedirRespuestaValida(scanner);

            if (respuestaUsuario == respuestasCorrectas[indicePregunta]) {
                System.out.println("-> ¡CORRECTO! +1 punto de sabiduría friki.\n");
                contadorAciertos++;
            } else {
                System.out.println("-> ¡FALLASTE! La respuesta correcta era la " + respuestasCorrectas[indicePregunta] + ".\n");
            }
        }

        return contadorAciertos;
    }

    static void mostrarPreguntaActual(int indicePregunta, String enunciado, String[] opcionesPregunta) {
        int numeroPreguntaVisible = indicePregunta + 1;
        System.out.println("Pregunta " + numeroPreguntaVisible + " de " + TOTAL_PREGUNTAS + ":");
        System.out.println(enunciado);

        for (int indiceOpcion = 0; indiceOpcion < CANTIDAD_OPCIONES; indiceOpcion++) {
            System.out.println("   " + opcionesPregunta[indiceOpcion]);
        }
    }

    static char pedirRespuestaValida(Scanner scanner) {
        char letraElegida = ' ';
        boolean esEntradaValida = false;

        while (!esEntradaValida) {
            System.out.print("Ingresa tu respuesta (en mayúscula): ");
            String entradaTexto = scanner.nextLine();

            if (entradaTexto.length() == 1) {
                letraElegida = entradaTexto.charAt(0);

                if (letraElegida == 'A' || letraElegida == 'B' || letraElegida == 'C' || letraElegida == 'D') {
                    esEntradaValida = true;
                } else {
                    System.out.println("No es válido, ingresa tu respuesta de nuevo");
                }

            } else {
                System.out.println("Ingresa solo una opción");
            }
        }

        return letraElegida;
    }

    static void mostrarResultadoFinal(int aciertosTotales) {
        System.out.println("RESULTADO FINAL: Has acertado " + aciertosTotales + " de " + TOTAL_PREGUNTAS + " preguntas.");

        if (aciertosTotales == PUNTUACION_PERFECTA) {
            System.out.println("¡Excelente!");
        } else if (aciertosTotales >= PUNTUACION_NOTABLE) {
            System.out.println("¡Muy bien!");
        } else if (aciertosTotales >= PUNTUACION_APROBADO) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Game Over");
        }
    }
}