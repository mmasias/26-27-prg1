import java.util.Scanner;

public class ExamenTipoTest {

    static final int ANCHO_PANTALLA = 60;
    static final char PRIMERA_OPCION = 'a';
    static final double NOTA_MAXIMA = 10.0;
    static final double NOTA_APROBADO = 5.0;

    public static void main(String[] args) {

        String[] enunciados = {
                "¿Cómo se llama el protagonista de Red Dead Redemption 2?",
                "¿Quién es el líder de la banda?",
                "¿En qué año empieza la historia?",
                "¿Qué golpe fallido obliga a la banda a huir al principio?",
                "¿En qué pueblo nevado se esconde la banda en el capítulo 1?",
                "¿A quién le cobra Arthur la deuda que le acaba contagiando?",
                "¿Qué enfermedad contrae Arthur?",
                "¿Qué ciudad del juego está inspirada en Nueva Orleans?",
                "¿Cómo se apellida el agente de Pinkerton que persigue a la banda?",
                "¿Quién es el protagonista del epílogo?"
        };

        String[][] opciones = {
                { "John Marston", "Arthur Morgan", "Micah Bell", "Javier Escuella" },
                { "Hosea Matthews", "Micah Bell", "Dutch van der Linde", "Bill Williamson" },
                { "1899", "1911", "1885", "1907" },
                { "El robo del tren de Leviathan", "El golpe de Blackwater", "El banco de Saint Denis", "El asalto a Valentine" },
                { "Strawberry", "Annesburg", "Colter", "Tumbleweed" },
                { "Leopold Strauss", "Thomas Downes", "Kieran Duffy", "Uncle" },
                { "Cólera", "Gripe", "Tuberculosis", "Tétanos" },
                { "Saint Denis", "Rhodes", "Valentine", "Blackwater" },
                { "Ross", "Cornwall", "Pinkerton", "Milton" },
                { "Sadie Adler", "Charles Smith", "Arthur Morgan", "John Marston" }
        };

        char[] respuestasCorrectas = { 'b', 'c', 'a', 'b', 'c', 'b', 'c', 'a', 'd', 'd' };

        char[] respuestasAlumno = new char[enunciados.length];

        Scanner entrada = new Scanner(System.in);

        mostrarPortada(enunciados.length);
        esperarIntro(entrada);

        for (int numeroPregunta = 0; numeroPregunta < enunciados.length; numeroPregunta++) {
            limpiarPantalla();
            mostrarPregunta(numeroPregunta, enunciados.length, enunciados[numeroPregunta], opciones[numeroPregunta]);
            respuestasAlumno[numeroPregunta] = pedirRespuesta(entrada, opciones[numeroPregunta].length);
        }

        int aciertos = contarAciertos(respuestasAlumno, respuestasCorrectas);
        double nota = calcularNota(aciertos, enunciados.length);

        limpiarPantalla();
        mostrarResultado(aciertos, enunciados.length, nota);
        mostrarCorreccion(enunciados, opciones, respuestasAlumno, respuestasCorrectas);

        entrada.close();
    }

    static void mostrarPortada(int totalPreguntas) {
        limpiarPantalla();
        mostrarLinea('=');
        mostrarCentrado("EXAMEN TIPO TEST");
        mostrarCentrado("Edición Red Dead Redemption 2");
        mostrarLinea('=');
        System.out.println();
        System.out.println("  Preguntas: " + totalPreguntas);
        System.out.println("  Cada pregunta tiene una única respuesta correcta.");
        System.out.println("  Responde escribiendo la letra de la opción y pulsa Intro.");
        System.out.println("  Los fallos no restan.");
        System.out.println();
        mostrarLinea('-');
        System.out.print("  Pulsa Intro para empezar...");
    }

    static void esperarIntro(Scanner entrada) {
        entrada.nextLine();
    }

    static void mostrarPregunta(int numeroPregunta, int totalPreguntas, String enunciado, String[] opciones) {
        mostrarLinea('=');
        mostrarCentrado("Pregunta " + (numeroPregunta + 1) + " de " + totalPreguntas);
        mostrarLinea('=');
        System.out.println();
        System.out.println("  " + enunciado);
        System.out.println();
        for (int indiceOpcion = 0; indiceOpcion < opciones.length; indiceOpcion++) {
            System.out.println("    " + letraDeOpcion(indiceOpcion) + ") " + opciones[indiceOpcion]);
        }
        System.out.println();
        mostrarLinea('-');
    }

    static char pedirRespuesta(Scanner entrada, int totalOpciones) {
        char ultimaOpcion = letraDeOpcion(totalOpciones - 1);
        char respuesta = ' ';
        boolean esValida = false;

        while (!esValida) {
            System.out.print("  Tu respuesta (" + PRIMERA_OPCION + "-" + ultimaOpcion + "): ");
            String textoLeido = entrada.nextLine().trim().toLowerCase();

            if (textoLeido.length() == 1) {
                respuesta = textoLeido.charAt(0);
                esValida = respuesta >= PRIMERA_OPCION && respuesta <= ultimaOpcion;
            }

            if (!esValida) {
                System.out.println("  Opción no válida. Escribe una sola letra entre "
                        + PRIMERA_OPCION + " y " + ultimaOpcion + ".");
            }
        }
        return respuesta;
    }

    static int contarAciertos(char[] respuestasAlumno, char[] respuestasCorrectas) {
        int aciertos = 0;
        for (int indice = 0; indice < respuestasAlumno.length; indice++) {
            if (respuestasAlumno[indice] == respuestasCorrectas[indice]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    static double calcularNota(int aciertos, int totalPreguntas) {
        return NOTA_MAXIMA * aciertos / totalPreguntas;
    }

    static void mostrarResultado(int aciertos, int totalPreguntas, double nota) {
        mostrarLinea('=');
        mostrarCentrado("RESULTADO");
        mostrarLinea('=');
        System.out.println();
        System.out.println("  Aciertos: " + aciertos + " de " + totalPreguntas);
        System.out.println("  Nota:     " + String.format("%.1f", nota) + " / " + String.format("%.0f", NOTA_MAXIMA));
        System.out.println("  Estado:   " + (nota >= NOTA_APROBADO ? "APROBADO" : "SUSPENSO"));
        System.out.println();
    }

    static void mostrarCorreccion(String[] enunciados, String[][] opciones,
            char[] respuestasAlumno, char[] respuestasCorrectas) {
        mostrarLinea('-');
        mostrarCentrado("CORRECCIÓN");
        mostrarLinea('-');

        for (int indice = 0; indice < enunciados.length; indice++) {
            boolean esAcierto = respuestasAlumno[indice] == respuestasCorrectas[indice];
            String marca = esAcierto ? "[OK]" : "[X] ";

            System.out.println();
            System.out.println("  " + marca + " " + (indice + 1) + ". " + enunciados[indice]);
            System.out.println("         Tu respuesta: " + describirOpcion(respuestasAlumno[indice], opciones[indice]));
            if (!esAcierto) {
                System.out.println("         Correcta:     " + describirOpcion(respuestasCorrectas[indice], opciones[indice]));
            }
        }
        System.out.println();
        mostrarLinea('=');
    }

    static String describirOpcion(char letra, String[] opciones) {
        return letra + ") " + opciones[indiceDeLetra(letra)];
    }

    static char letraDeOpcion(int indiceOpcion) {
        return (char) (PRIMERA_OPCION + indiceOpcion);
    }

    static int indiceDeLetra(char letra) {
        return letra - PRIMERA_OPCION;
    }

    static void mostrarLinea(char simbolo) {
        System.out.println(String.valueOf(simbolo).repeat(ANCHO_PANTALLA));
    }

    static void mostrarCentrado(String texto) {
        int margen = (ANCHO_PANTALLA - texto.length()) / 2;
        System.out.println(" ".repeat(Math.max(margen, 0)) + texto);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}