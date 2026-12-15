import java.util.Scanner;

public class Ejercicioexamen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int acertadas = 0;

        String[] preguntas = {
            "¿Cómo se llama el martillo de Thor?",
            "¿En qué película aparece Thanos por primera vez?",
            "¿Cómo se llama el padre de Tony Stark?",
            "¿Dónde se sacrifica Natasha Romanoff para conseguir la Gema del Alma?",
            "¿Cuál es el país de Black Panther?",
            "¿Quiénes no forman parte del equipo original de los Vengadores de 2012?",
            "¿Loki es el hermano biológico de Thor?",
            "¿Qué frase dice Tony Stark al final de Vengadores: Endgame?",
            "¿Quién mata a Loki en Infinity War?",
            "¿Qué Gema del Infinito tiene Visión en la frente?"
        };

        String[][] opciones = {
            {"1) Gungnir", "2) Mjölnir", "3) Stormbreaker", "4) Vanir"},
            {"1) Los Vengadores", "2) Guardianes de la Galaxia", "3) Vengadores: Infinity War", "4) Thor: El mundo oscuro"},
            {"1) Howard Stark", "2) Alexander Pierce", "3) Edwin Jarvis", "4) Obadiah Stane"},
            {"1) Titán", "2) Wakanda", "3) Vormir", "4) Asgard"},
            {"1) Genosha", "2) Sokovia", "3) Wakanda", "4) Latveria"},
            {"1) Hulk", "2) Ojo de Halcón", "3) Spider-Man", "4) Sentry"},
            {"1) Verdadero", "2) Falso"},
            {"1) Soy Iron Man", "2) Vengadores, reuníos", "3) Os quiero 3000", "4) Cueste lo que cueste"},
            {"1) Thor", "2) Thanos", "3) Hulk", "4) Iron Man"},
            {"1) Gema del Poder", "2) Gema del Tiempo", "3) Gema de la Mente", "4) Gema del Espacio"}
        };

        String[] respuestasCorrectas = {"2", "1", "1", "3", "3", "34", "2", "1", "2", "3"};

        for (int numPregunta = 0; numPregunta < preguntas.length; numPregunta++) {
            mostrarPregunta(numPregunta + 1, preguntas[numPregunta], opciones[numPregunta]);
            String respuestaUsuario = leerRespuesta(scanner);

            if (comprobarRespuesta(respuestaUsuario, respuestasCorrectas[numPregunta])) {
                acertadas++;
            }
        }

        System.out.println("\nResultado: " + acertadas + "/" + preguntas.length);
        scanner.close();
    }

    public static void mostrarPregunta(int numero, String pregunta, String[] opcionesPregunta) {
        System.out.println("\n" + numero + ". " + pregunta);

        for (int numOpcion = 0; numOpcion < opcionesPregunta.length; numOpcion++) {
            System.out.println(opcionesPregunta[numOpcion]);
        }
    }

    public static String leerRespuesta(Scanner scanner) {
        System.out.print("Tu respuesta : ");
        return scanner.nextLine();
    }

    public static boolean comprobarRespuesta(String respuestaUsuario, String respuestaCorrecta) {
        if (respuestaUsuario.equals(respuestaCorrecta)) {
            return true;
        }
        return false;
    }
}