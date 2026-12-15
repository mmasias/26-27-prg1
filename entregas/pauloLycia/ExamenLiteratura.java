import java.util.Scanner;

public class ExamenLiteratura {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] preguntas = crearPreguntas();
        String[][] opciones = crearOpciones();
        int[] respuestasCorrectas = crearRespuestasCorrectas();

        mostrarBienvenida();
        String nombre = pedirNombre(entrada);

        int[] respuestasUsuario = realizarExamen(entrada, preguntas, opciones);
        int aciertos = contarAciertos(respuestasUsuario, respuestasCorrectas);
        double nota = calcularNota(aciertos, preguntas.length);

        mostrarRevision(preguntas, opciones, respuestasUsuario, respuestasCorrectas);
        mostrarResultadoFinal(nombre, aciertos, preguntas.length, nota);

        mostrarDespedida(nombre);
        entrada.close();
    }

    static String[] crearPreguntas() {
        String[] preguntas = {
            "¿Quién escribió \"Don Quijote de la Mancha\"?",
            "¿Quién escribió \"Cien años de soledad\"?",
            "¿En qué país nació el escritor José Saramago?",
            "¿Quién escribió la obra de teatro \"Romeo y Julieta\"?",
            "¿Qué escritor angoleño escribió la novela \"Mayombe\"?",
            "¿Quién escribió la novela \"1984\"?",
            "¿Quién escribió la novela brasileña \"Dom Casmurro\"?",
            "¿Qué es un soneto?",
            "¿Quién escribió \"El principito\"?",
            "¿Qué escritor creó al detective Sherlock Holmes?"
        };
        return preguntas;
    }

    static String[][] crearOpciones() {
        String[][] opciones = {
            {"Lope de Vega", "Miguel de Cervantes", "Federico García Lorca", "Calderón de la Barca"},
            {"Mario Vargas Llosa", "Julio Cortázar", "Gabriel García Márquez", "Isabel Allende"},
            {"Brasil", "España", "Angola", "Portugal"},
            {"William Shakespeare", "Charles Dickens", "Oscar Wilde", "Jane Austen"},
            {"Pepetela", "Mia Couto", "Agostinho Neto", "José Eduardo Agualusa"},
            {"Aldous Huxley", "Ray Bradbury", "George Orwell", "Franz Kafka"},
            {"Jorge Amado", "Machado de Assis", "Clarice Lispector", "Paulo Coelho"},
            {"Una novela corta", "Un cuento infantil", "Una obra de teatro", "Un poema de catorce versos"},
            {"Victor Hugo", "Antoine de Saint-Exupéry", "Albert Camus", "Julio Verne"},
            {"Agatha Christie", "Edgar Allan Poe", "Arthur Conan Doyle", "Charles Dickens"}
        };
        return opciones;
    }

    static int[] crearRespuestasCorrectas() {
        int[] respuestasCorrectas = {2, 3, 4, 1, 1, 3, 2, 4, 2, 3};
        return respuestasCorrectas;
    }

    static void mostrarBienvenida() {
        System.out.println("==============================================");
        System.out.println("      EXAMEN DE LIBROS Y LITERATURA");
        System.out.println("==============================================");
        System.out.println("Responde 10 preguntas de opción múltiple.");
        System.out.println("Cada pregunta tiene 4 opciones y solo una es correcta.");
        System.out.println("Escribe el número de la opción (1, 2, 3 o 4).");
        System.out.println("Cada respuesta correcta vale 1 punto.");
        System.out.println("Solo tienes un intento, como en un examen final.");
        System.out.println("==============================================");
        System.out.println();
    }

    static String pedirNombre(Scanner entrada) {
        System.out.print("Escribe tu nombre: ");
        String nombre = entrada.nextLine();
        System.out.println();
        System.out.println("¡Bienvenido/a, " + nombre + "! Empezamos.");
        System.out.println();
        return nombre;
    }

    static int[] realizarExamen(Scanner entrada, String[] preguntas, String[][] opciones) {
        int[] respuestasUsuario = new int[preguntas.length];

        for (int i = 0; i < preguntas.length; i++) {
            mostrarPregunta(i, preguntas[i], opciones[i]);
            respuestasUsuario[i] = pedirRespuesta(entrada, opciones[i].length);
            System.out.println();
        }

        return respuestasUsuario;
    }

    static void mostrarPregunta(int numero, String pregunta, String[] opcionesPregunta) {
        System.out.println("----------------------------------------------");
        System.out.println("Pregunta " + (numero + 1) + ": " + pregunta);
        System.out.println("----------------------------------------------");

        for (int j = 0; j < opcionesPregunta.length; j++) {
            System.out.println("  " + (j + 1) + ") " + opcionesPregunta[j]);
        }
    }

    static int pedirRespuesta(Scanner entrada, int numeroOpciones) {
        int respuesta;

        do {
            System.out.print("Tu respuesta: ");
            respuesta = entrada.nextInt();

            if (respuesta < 1 || respuesta > numeroOpciones) {
                System.out.println("Opción no válida. Escribe un número del 1 al " + numeroOpciones + ".");
            }
        } while (respuesta < 1 || respuesta > numeroOpciones);

        return respuesta;
    }

    static int contarAciertos(int[] respuestasUsuario, int[] respuestasCorrectas) {
        int aciertos = 0;

        for (int i = 0; i < respuestasUsuario.length; i++) {
            if (respuestasUsuario[i] == respuestasCorrectas[i]) {
                aciertos++;
            }
        }

        return aciertos;
    }

    static double calcularNota(int aciertos, int totalPreguntas) {
        double nota = aciertos * 10.0 / totalPreguntas;
        return nota;
    }

    static String obtenerCalificacion(double nota) {
        String calificacion;
        int notaEntera = (int) nota;

        switch (notaEntera) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                calificacion = "Suspenso";
                break;
            case 5:
            case 6:
                calificacion = "Aprobado";
                break;
            case 7:
            case 8:
                calificacion = "Notable";
                break;
            case 9:
            case 10:
                calificacion = "Sobresaliente";
                break;
            default:
                calificacion = "Nota no válida";
                break;
        }

        return calificacion;
    }

    static void mostrarRevision(String[] preguntas, String[][] opciones,
                                int[] respuestasUsuario, int[] respuestasCorrectas) {
        System.out.println("==============================================");
        System.out.println("           REVISIÓN DE RESPUESTAS");
        System.out.println("==============================================");

        for (int i = 0; i < preguntas.length; i++) {
            int elegida = respuestasUsuario[i];
            int correcta = respuestasCorrectas[i];

            System.out.println();
            System.out.println("Pregunta " + (i + 1) + ": " + preguntas[i]);
            System.out.println("  Tu respuesta:      " + elegida + ") " + opciones[i][elegida - 1]);

            if (elegida == correcta) {
                System.out.println("  Resultado:         CORRECTA");
            } else {
                System.out.println("  Respuesta correcta: " + correcta + ") " + opciones[i][correcta - 1]);
                System.out.println("  Resultado:         INCORRECTA");
            }
        }

        System.out.println();
    }

    static void mostrarResultadoFinal(String nombre, int aciertos, int totalPreguntas, double nota) {
        int fallos = totalPreguntas - aciertos;

        System.out.println("==============================================");
        System.out.println("              RESULTADO FINAL");
        System.out.println("==============================================");
        System.out.println("Alumno/a:   " + nombre);
        System.out.println("Aciertos:   " + aciertos + " de " + totalPreguntas);
        System.out.println("Fallos:     " + fallos);
        System.out.println("Nota:       " + nota + " / 10");
        System.out.println("Calificación: " + obtenerCalificacion(nota));
        System.out.println();
        mostrarMensaje(nota);
        System.out.println("==============================================");
        System.out.println();
    }

    static void mostrarMensaje(double nota) {
        if (nota == 10) {
            System.out.println("¡Perfecto! Eres un/a gran lector/a.");
        } else if (nota >= 7) {
            System.out.println("¡Muy bien! Conoces bastante de literatura.");
        } else if (nota >= 5) {
            System.out.println("Has aprobado, pero aún puedes leer un poco más.");
        } else {
            System.out.println("No has aprobado. ¡Ánimo, sigue leyendo!");
        }
    }

    static void mostrarDespedida(String nombre) {
        System.out.println("Gracias por hacer el examen, " + nombre + ". ¡Hasta pronto!");
    }
}
