import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {
        int totalPreguntasExamen = 10;
        ejecutarExamen(totalPreguntasExamen);
    }

    public static void ejecutarExamen(int cantidadPreguntas) {
        Scanner scanner = new Scanner(System.in);
        String[] bancoPreguntas = obtenerBancoPreguntas();
        String[][] bancoOpciones = obtenerBancoOpciones();
        String[] bancoRespuestas = obtenerBancoRespuestas();
        String[] incisosValidos = {"a", "b", "c", "d"};

        int limite = ajustarCantidad(cantidadPreguntas, bancoPreguntas.length);
        String[] preguntas = seleccionarPreguntas(bancoPreguntas, limite);
        String[][] opciones = seleccionarOpciones(bancoOpciones, limite);
        String[] respuestasCorrectas = seleccionarPreguntas(bancoRespuestas, limite);
        String[] respuestasUsuario = new String[preguntas.length];

        int i = 0;
        while (i < preguntas.length) {
            mostrarPregunta(i, preguntas, opciones);
            respuestasUsuario[i] = leerRespuesta(scanner, incisosValidos);
            evaluarRespuesta(respuestasUsuario[i], respuestasCorrectas[i]);
            i++;
        }

        int buenas = contarBuenas(respuestasUsuario, respuestasCorrectas);
        int malas = preguntas.length - buenas;
        mostrarResultados(buenas, malas);

        scanner.close();
        System.exit(0);
    }

    public static int contarBuenas(String[] respuestasUsuario, String[] respuestasCorrectas) {
        int buenas = 0;
        int i = 0;
        while (i < respuestasUsuario.length) {
            if (respuestasUsuario[i].equals(respuestasCorrectas[i])) {
                buenas++;
            }
            i++;
        }
        return buenas;
    }

    public static void mostrarResultados(int buenas, int malas) {
        System.out.println("Resultados del examen:");
        System.out.println("Respuestas buenas: " + buenas);
        System.out.println("Respuestas malas: " + malas);
    }

    public static void evaluarRespuesta(String respuestaUsuario, String respuestaCorrecta) {
        if (respuestaUsuario.equals(respuestaCorrecta)) {
            System.out.println("Correcta");
        } else {
            System.out.println("Incorrecta");
        }
        System.out.println();
    }

    public static String leerRespuesta(Scanner scanner, String[] incisosValidos) {
        String respuesta;
        boolean esValida;
        do {
            System.out.print("Elija la respuesta: ");
            respuesta = scanner.nextLine().trim().toLowerCase();
            esValida = validarInciso(respuesta, incisosValidos);
            if (!esValida) {
                System.out.println("Inciso no válido. Ingrese a, b, c o d.");
            }
        } while (!esValida);
        return respuesta;
    }

    public static boolean validarInciso(String respuesta, String[] incisosValidos) {
        int i = 0;
        while (i < incisosValidos.length) {
            if (respuesta.equals(incisosValidos[i])) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static void mostrarPregunta(int indice, String[] preguntas, String[][] opciones) {
        System.out.println("Pregunta " + (indice + 1));
        System.out.println(preguntas[indice]);
        System.out.println();
        int j = 0;
        while (j < opciones[indice].length) {
            System.out.println(opciones[indice][j]);
            j++;
        }
        System.out.println();
    }

    public static int ajustarCantidad(int solicitada, int disponible) {
        if (solicitada > disponible) {
            return disponible;
        } else if (solicitada <= 0) {
            return 1;
        } else {
            return solicitada;
        }
    }

    public static String[] seleccionarPreguntas(String[] origen, int cantidad) {
        String[] seleccion = new String[cantidad];
        int i = 0;
        while (i < cantidad) {
            seleccion[i] = origen[i];
            i++;
        }
        return seleccion;
    }

    public static String[][] seleccionarOpciones(String[][] origen, int cantidad) {
        int columnas = origen[0].length;
        String[][] seleccion = new String[cantidad][columnas];
        int i = 0;
        while (i < cantidad) {
            int j = 0;
            while (j < columnas) {
                seleccion[i][j] = origen[i][j];
                j++;
            }
            i++;
        }
        return seleccion;
    }

    public static String[] obtenerBancoPreguntas() {
        String[] preguntas = {
            "¿Quién no aparece en Doomsday?",
            "¿Voy a aprobar programación 1?",
            "¿De qué metal está hecho el escudo del Capitán América?",
            "¿Cómo se llama el martillo de Thor?",
            "¿Quién es el villano en la primera película de Los Vengadores?",
            "¿Cuál es el nombre real de Black Widow?",
            "¿Qué gema del infinito tenía Visión en la frente?",
            "¿En qué ciudad ocurre la batalla final contra Ultrón?",
            "¿Cuál es el alter ego de Bruce Banner?",
            "¿Cuántas gemas del infinito existen en total?",
            "¿Cuál es el nombre real de Iron Man?",
            "¿Quién dijo la frase Yo soy Iron Man al final de Endgame?"
        };
        return preguntas;
    }

    public static String[][] obtenerBancoOpciones() {
        String[][] opciones = {
            {"a) Tony Stark", "b) Peter Parker", "c) Stan Lee", "d) Mi mamá"},
            {"a) Sí", "b) No", "c) No sé", "d) Por favor"},
            {"a) Adamantium", "b) Titanio", "c) Vibranium", "d) Acero"},
            {"a) Stormbreaker", "b) Gungnir", "c) Mjolnir", "d) Excalibur"},
            {"a) Thanos", "b) Ultrón", "c) Loki", "d) Red Skull"},
            {"a) Wanda Maximoff", "b) Natasha Romanoff", "c) Carol Danvers", "d) Pepper Potts"},
            {"a) Gema del Alma", "b) Gema del Poder", "c) Gema de la Mente", "d) Gema del Tiempo"},
            {"a) Nueva York", "b) Sokovia", "c) Wakanda", "d) Berlín"},
            {"a) Hawkeye", "b) Falcon", "c) Ant-Man", "d) Hulk"},
            {"a) 5", "b) 6", "c) 7", "d) 4"},
            {"a) Steve Rogers", "b) Tony Stark", "c) Bruce Wayne", "d) Clint Barton"},
            {"a) Steve Rogers", "b) Thor", "c) Tony Stark", "d) Doctor Strange"}
        };
        return opciones;
    }

    public static String[] obtenerBancoRespuestas() {
        String[] respuestas = {
            "d", "a", "c", "c", "c", "b", "c", "b", "d", "b", "b", "c"
        };
        return respuestas;
    }
}