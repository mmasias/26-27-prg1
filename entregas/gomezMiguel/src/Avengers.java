import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {
        int totalPreguntasExamen = 10;
        ejecutarExamen(totalPreguntasExamen);
    }

    public static void ejecutarExamen(int cantidadPreguntas) {
        Scanner scanner = new Scanner(System.in);
        String[] bancoPreguntas = obtenerBancoPreguntas();
        scanner.close();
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
}