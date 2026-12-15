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