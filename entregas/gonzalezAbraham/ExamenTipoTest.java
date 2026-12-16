import java.util.Scanner;

public class ExamenTipoTest {
    public static void main(String[] args) {

        String[] preguntas = {
                "¿Qué devuelve 5 / 2 si los dos números son int?",
                "¿Cuál es el índice del primer elemento de un array?",
                "¿Qué bucle ejecuta su cuerpo al menos una vez?",
                "¿Cuántos tipos de datos primitivos hay en Java?",
                "¿Qué palabra convierte una variable en constante?",
                "¿Qué devuelve 7 % 3?",
                "En int[][] mundo, ¿qué es mundo[2]?",
                "¿Cómo se comparan los textos de dos String?",
                "¿Qué devuelve un método declarado como void?",
                "Si un array tiene 10 elementos, ¿qué pasa al leer la posición 10?"
        };

        String[][] opciones = {
                { "2.5", "2", "3", "Un error" },
                { "0", "1", "-1", "Depende del tipo" },
                { "for", "while", "do-while", "Ninguno" },
                { "4", "6", "8", "10" },
                { "static", "const", "void", "final" },
                { "1", "2", "2.33", "0" },
                { "Una casilla", "Una columna", "Una fila", "Un número" },
                { "Con ==", "Con equals", "Con =", "No se pueden comparar" },
                { "0", "null", "false", "Nada" },
                { "Da el último elemento", "Da 0", "El programa falla", "Da el primero" }
        };

        int[] respuestasCorrectas = { 2, 1, 3, 3, 4, 1, 3, 2, 4, 3 };

        Scanner entrada = new Scanner(System.in);
        mostrarBienvenida(preguntas.length);

        do {
            int[] respuestasDelUsuario = new int[preguntas.length];
            int[] orden = barajarPreguntas(preguntas.length);

            for (int posicion = 0; posicion < orden.length; posicion++) {
                int pregunta = orden[posicion];
                mostrarPregunta(posicion, preguntas[pregunta], opciones[pregunta]);
                respuestasDelUsuario[pregunta] = pedirRespuesta(entrada, opciones[pregunta].length);
            }

            int aciertos = contarAciertos(respuestasDelUsuario, respuestasCorrectas);
            mostrarResultado(aciertos, preguntas.length);
            mostrarFallos(orden, preguntas, opciones, respuestasDelUsuario, respuestasCorrectas);
        } while (quiereRepetir(entrada));
    }

    static void mostrarBienvenida(int numeroDePreguntas) {
        System.out.println("EXAMEN TIPO TEST DE PROGRAMACIÓN I");
        System.out.println("==================================");
        System.out.println("Son " + numeroDePreguntas + " preguntas con una sola respuesta correcta.");
        System.out.println("Escriba el número de la opción y pulse Enter.");
    }

    static int[] barajarPreguntas(int numeroDePreguntas) {
        int[] orden = new int[numeroDePreguntas];
        for (int posicion = 0; posicion < orden.length; posicion++) {
            orden[posicion] = posicion;
        }
        for (int posicion = orden.length - 1; posicion > 0; posicion--) {
            int elegida = (int) (Math.random() * (posicion + 1));
            int preguntaGuardada = orden[posicion];
            orden[posicion] = orden[elegida];
            orden[elegida] = preguntaGuardada;
        }
        return orden;
    }

    static int contarAciertos(int[] respuestasDelUsuario, int[] respuestasCorrectas) {
        int aciertos = 0;
        for (int pregunta = 0; pregunta < respuestasCorrectas.length; pregunta++) {
            if (respuestasDelUsuario[pregunta] == respuestasCorrectas[pregunta]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    static void mostrarResultado(int aciertos, int numeroDePreguntas) {
        final double NOTA_MAXIMA = 10;

        double nota = aciertos * NOTA_MAXIMA / numeroDePreguntas;
        System.out.println();
        System.out.println("Aciertos: " + aciertos + "/" + numeroDePreguntas);
        System.out.println("Nota: " + nota);
        System.out.println("Calificación: " + calificar(nota));
    }

    static String calificar(double nota) {
        final double NOTA_APROBADO = 5;
        final double NOTA_NOTABLE = 7;
        final double NOTA_SOBRESALIENTE = 9;

        String calificacion = "Suspenso";
        if (nota >= NOTA_SOBRESALIENTE) {
            calificacion = "Sobresaliente";
        } else if (nota >= NOTA_NOTABLE) {
            calificacion = "Notable";
        } else if (nota >= NOTA_APROBADO) {
            calificacion = "Aprobado";
        }
        return calificacion;
    }

    static void mostrarFallos(int[] orden, String[] preguntas, String[][] opciones, int[] respuestasDelUsuario,
            int[] respuestasCorrectas) {
        for (int posicion = 0; posicion < orden.length; posicion++) {
            int pregunta = orden[posicion];
            int respondida = respuestasDelUsuario[pregunta];
            int correcta = respuestasCorrectas[pregunta];
            if (respondida != correcta) {
                System.out.println();
                System.out.println("Fallo en la pregunta " + (posicion + 1) + ": " + preguntas[pregunta]);
                System.out.println("  Su respuesta: " + opciones[pregunta][respondida - 1]);
                System.out.println("  Correcta:     " + opciones[pregunta][correcta - 1]);
            }
        }
    }

    static void mostrarPregunta(int posicion, String enunciado, String[] opciones) {
        System.out.println();
        System.out.println("Pregunta " + (posicion + 1) + ": " + enunciado);
        for (int opcion = 0; opcion < opciones.length; opcion++) {
            System.out.println("  " + (opcion + 1) + ") " + opciones[opcion]);
        }
    }

    static int pedirRespuesta(Scanner entrada, int numeroDeOpciones) {
        String respuesta;
        boolean esValida;
        do {
            System.out.print("Respuesta (1-" + numeroDeOpciones + ") > ");
            respuesta = entrada.nextLine().trim();
            esValida = esOpcionValida(respuesta, numeroDeOpciones);
            if (!esValida) {
                System.out.println("Escriba un número entre 1 y " + numeroDeOpciones);
            }
        } while (!esValida);
        return respuesta.charAt(0) - '0';
    }

    static boolean esOpcionValida(String respuesta, int numeroDeOpciones) {
        return respuesta.length() == 1
                && respuesta.charAt(0) >= '1'
                && respuesta.charAt(0) <= '0' + numeroDeOpciones;
    }

    static boolean quiereRepetir(Scanner entrada) {
        String respuesta;
        do {
            System.out.println();
            System.out.print("¿Repetir el examen? (S/N) > ");
            respuesta = entrada.nextLine().trim().toUpperCase();
        } while (!respuesta.equals("S") && !respuesta.equals("N"));
        return respuesta.equals("S");
    }
}
