import java.util.Scanner;

public class ExamenTestFortnite {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] preguntas = {
            "¿Qué empresa desarrolló Fortnite?",
            "¿Cuántos jugadores participan en una partida clásica de Battle Royale?",
            "¿Cómo se llama la moneda virtual de Fortnite?",
            "¿Qué motor gráfico utiliza Fortnite?",
            "¿Cómo se llama el vehículo que lleva a los jugadores a la isla?",
            "¿Qué tres materiales se usan para construir?",
            "¿Cómo se llama el modo cooperativo contra zombis?",
            "¿Cómo se llama el círculo que va reduciendo la zona segura del mapa?",
            "¿Cómo se llama el mensaje que aparece al ganar una partida?",
            "¿Qué recolectas con el pico para poder construir?"
        };

        String[][] opciones = {
            {"Valve", "Epic Games", "Activision", "Ubisoft"},
            {"50", "75", "100", "150"},
            {"V-Bucks", "Robux", "Gemas", "Monedas de oro"},
            {"Unity", "Source", "Unreal Engine", "CryEngine"},
            {"Helicóptero", "Autobús de batalla", "Avión de carga", "Globo aerostático"},
            {"Madera, piedra y metal", "Hierro, cobre y oro", "Tela, cuero y madera", "Cristal, acero y plástico"},
            {"Creativo", "Salvar el Mundo", "Reload", "Sin Construcción"},
            {"El Vacío", "La Niebla", "La Tormenta", "El Anillo"},
            {"Victoria Magistral", "Game Over", "Campeón Supremo", "Misión Cumplida"},
            {"Munición", "Materiales", "Monedas", "Pociones"}
        };

        // Índice (1-4) de la respuesta correcta de cada pregunta
        int[] correctas = {2, 3, 1, 3, 2, 1, 2, 3, 1, 2};

        int puntaje = 0;

        System.out.println("===================================");
        System.out.println("   EXAMEN DE FORTNITE - 10 PREGUNTAS");
        System.out.println("===================================\n");

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("Pregunta " + (i + 1) + ": " + preguntas[i]);
            for (int j = 0; j < opciones[i].length; j++) {
                System.out.println("  " + (j + 1) + ") " + opciones[i][j]);
            }

            int respuesta = 0;
            boolean valida = false;
            while (!valida) {
                System.out.print("Tu respuesta (1-4): ");
                if (sc.hasNextInt()) {
                    respuesta = sc.nextInt();
                    if (respuesta >= 1 && respuesta <= 4) {
                        valida = true;
                    } else {
                        System.out.println("Opción no válida. Elige entre 1 y 4.");
                    }
                } else {
                    System.out.println("Debes escribir un número.");
                    sc.next();
                }
            }

            if (respuesta == correctas[i]) {
                System.out.println("¡Correcto!\n");
                puntaje++;
            } else {
                System.out.println("Incorrecto. La respuesta era: "
                        + opciones[i][correctas[i] - 1] + "\n");
            }
        }

        System.out.println("===================================");
        System.out.println("Respuestas correctas: " + puntaje + " de " + preguntas.length);

        // Cada pregunta vale 1 punto, así que la nota va de 0 a 10
        double nota = (double) puntaje * 10 / preguntas.length;
        double notaMinima = 6.0;

        System.out.println("NOTA FINAL: " + nota + " / 10");

        if (nota >= notaMinima) {
            System.out.println("RESULTADO: APROBADO");
            if (puntaje == preguntas.length) {
                System.out.println("¡Victoria Magistral! Eres un experto de Fortnite.");
            }
        } else {
            System.out.println("RESULTADO: REPROBADO (necesitas un " + notaMinima + " para pasar)");
            System.out.println("Sigue jugando y vuelve a intentarlo.");
        }
        System.out.println("===================================");

        sc.close();
    }
}