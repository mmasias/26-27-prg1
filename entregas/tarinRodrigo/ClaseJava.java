import java.util.Scanner;

public class ClaseJava {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int ACIERTOS_NETHERITA = 10;
        final int ACIERTOS_DIAMANTE = 5;

        String[] preguntas = {
                "¿Qué mob explota cuando se te acerca?",
                "¿Con qué pico se puede picar obsidiana?",
                "¿Con qué se domestica un lobo?",
                "¿Qué pasa si duermes en una cama en el Nether?",
                "¿Cuántos lingotes lleva un bloque de hierro?",
                "¿Cuántos bloques de tierra caben en un stack?",
                "¿Qué mob se enfada si lo miras a los ojos?",
                "¿Cuál es el jefe final del End?",
                "¿Qué mineral se usa para hacer circuitos?",
                "¿Quién creó Minecraft?"
        };

        String[][] opciones = {
                { "Zombi", "Esqueleto", "Creeper", "Araña" },
                { "Piedra", "Hierro", "Oro", "Diamante" },
                { "Zanahorias", "Huesos", "Pescado", "Trigo" },
                { "Se hace de día", "Nada", "La cama explota", "Vas al End" },
                { "9", "4", "8", "6" },
                { "16", "32", "99", "64" },
                { "Vaca", "Enderman", "Aldeano", "Slime" },
                { "El dragón", "El Wither", "El Warden", "Un Ghast" },
                { "Carbón", "Esmeralda", "Redstone", "Cuarzo" },
                { "Bill Gates", "Elon Musk", "Steve Jobs", "Notch" }
        };

        int[] respuestasCorrectas = { 3, 4, 2, 3, 1, 4, 2, 1, 3, 4 };
        int[] respuestas = new int[preguntas.length];
        int aciertos = 0;

        System.out.println("CUESTIONARIO DE MINECRAFT");
        System.out.println("=========================");

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("PREGUNTA " + (i + 1));
            System.out.println(preguntas[i]);

            for (int j = 0; j < opciones[i].length; j++) {
                System.out.println((j + 1) + ") " + opciones[i][j]);
            }

            System.out.print("Elija la respuesta: ");
            respuestas[i] = scanner.nextInt();
            System.out.println("- - - - - - - - - - - - -");
        }

        System.out.println("RESULTADOS");
        System.out.println("=========================");

        for (int i = 0; i < preguntas.length; i++) {
            if (respuestas[i] == respuestasCorrectas[i]) {
                System.out.println("Pregunta " + (i + 1) + ": Bien!!");
                aciertos++;
            } else {
                System.out.println("Pregunta " + (i + 1) + ": Mal, era la " + respuestasCorrectas[i]);
            }
        }

        System.out.println("Aciertos: " + aciertos + " de " + preguntas.length);

        if (aciertos >= ACIERTOS_NETHERITA) {
            System.out.println("Nivel netherita!!!");
        } else if (aciertos >= ACIERTOS_DIAMANTE) {
            System.out.println("Nivel diamante!!");
        } else {
            System.out.println("Nivel madera, toca jugar mas");
        }

        scanner.close();
    }
}
