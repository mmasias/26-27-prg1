import java.util.Scanner;

public class ExamenTest {

    static final Scanner teclado = new Scanner(System.in);

    static final String[] PREGUNTAS = {
        "¿Qué empresa creó la consola PlayStation?",
        "¿Cómo se llama el protagonista principal de The Legend of Zelda?",
        "¿En qué videojuego aparecen los Creepers?",
        "¿Qué empresa desarrolló Grand Theft Auto V?",
        "¿Cómo se llama el hermano de Mario?",
        "¿Qué videojuego popularizó el Battle Royale en 2017?",
        "¿Cuál es el Pokémon número 25 de la Pokédex?",
        "¿En qué videojuego aparece Kratos?",
        "¿Qué empresa desarrolló originalmente la saga Halo?",
        "¿En qué año salió a la venta la Nintendo Switch?"
    };

    static final String[][] OPCIONES = {
        {"Microsoft", "Sony", "Nintendo", "Sega"},
        {"Zelda", "Ganondorf", "Link", "Epona"},
        {"Terraria", "Roblox", "Minecraft", "Stardew Valley"},
        {"Ubisoft", "Electronic Arts", "Rockstar Games", "Activision"},
        {"Wario", "Luigi", "Yoshi", "Toad"},
        {"PUBG", "Among Us", "Fall Guys", "Valorant"},
        {"Charizard", "Bulbasaur", "Pikachu", "Mewtwo"},
        {"Assassin's Creed", "God of War", "Dark Souls", "Doom"},
        {"343 Industries", "Valve", "Bungie", "Bethesda"},
        {"2015", "2016", "2017", "2018"}
    };

    static final int[] CORRECTAS = {2, 3, 3, 3, 2, 1, 3, 2, 3, 3};

    static final int TOTAL = PREGUNTAS.length;

    public static void main(String[] args) {
        mostrarTitulo("EXAMEN TIPO TEST DE VIDEOJUEGOS");
        System.out.println(TOTAL + " preguntas, 4 opciones cada una.\n");

        int[] respuestas = hacerExamen();
        mostrarNota(contarAciertos(respuestas));

        teclado.close();
    }

    static int[] hacerExamen() {
        int[] respuestas = new int[TOTAL];

        for (int i = 0; i < TOTAL; i++) {
            mostrarPregunta(i);
            respuestas[i] = leerRespuesta();
            System.out.println();
        }
        return respuestas;
    }

    static int contarAciertos(int[] respuestas) {
        int aciertos = 0;

        for (int i = 0; i < TOTAL; i++) {
            if (respuestas[i] == CORRECTAS[i]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    static String comentar(double nota) {
        if (nota >= 9) return "¡Sobresaliente! Sabes muchísimo de videojuegos.";
        if (nota >= 7) return "¡Notable! Eres un gran jugador.";
        if (nota >= 6) return "Bien. Conoces bastante de videojuegos.";
        if (nota >= 5) return "Aprobado, pero todavía puedes mejorar.";
        return "Suspenso. ¡Te toca repasar tus conocimientos de videojuegos!";
    }

    static int leerRespuesta() {
        int respuesta = 0;

        while (respuesta < 1 || respuesta > 4) {
            System.out.print("Tu respuesta (1-4): ");

            if (teclado.hasNextInt()) {
                respuesta = teclado.nextInt();
            }
            teclado.nextLine();

            if (respuesta < 1 || respuesta > 4) {
                System.out.println("Opción no válida. Introduce un número del 1 al 4.");
            }
        }
        return respuesta;
    }

    static void mostrarTitulo(String titulo) {
        System.out.println("=================================");
        System.out.println("  " + titulo);
        System.out.println("=================================");
    }

    static void mostrarPregunta(int i) {
        System.out.println("Pregunta " + (i + 1) + "/" + TOTAL + ": " + PREGUNTAS[i]);

        for (int j = 0; j < OPCIONES[i].length; j++) {
            System.out.println("  " + (j + 1) + ") " + OPCIONES[i][j]);
        }
    }

    static void mostrarNota(int aciertos) {
        double nota = (double) aciertos / TOTAL * 10;

        mostrarTitulo("RESULTADO FINAL");
        System.out.println("Aciertos: " + aciertos + " de " + TOTAL);
        System.out.printf("Nota: %.1f / 10%n", nota);
        System.out.println(comentar(nota));
    }
}

