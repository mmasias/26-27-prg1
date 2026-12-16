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

        for (int pregunta = 0; pregunta < preguntas.length; pregunta++) {
            mostrarPregunta(pregunta, preguntas[pregunta], opciones[pregunta]);
        }
    }

    static void mostrarPregunta(int pregunta, String enunciado, String[] opciones) {
        System.out.println();
        System.out.println("Pregunta " + (pregunta + 1) + ": " + enunciado);
        for (int opcion = 0; opcion < opciones.length; opcion++) {
            System.out.println("  " + (opcion + 1) + ") " + opciones[opcion]);
        }
    }
}
