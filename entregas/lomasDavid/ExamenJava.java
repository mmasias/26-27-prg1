import java.util.Scanner;

public class ExamenJava {
    public static void main(String[] args) {
        String[] preguntas = {
            "Que Gema del Infinito esta en el cetro de Loki?;Poder;Mente;Alma;Tiempo",
            "Cual es el planeta natal de Thanos?;Xandar;Sakaar;Vormir;Titan",
            "De que material es el escudo del Capitan America?;Vibranium;Adamantium;Uru;Titanio",
            "Quien es el hermano adoptivo de Thor?;Hela;Heimdall;Loki;Korg",
            "Como se llama la IA que quiere destruir a la humanidad en La era de Ultron?;Jarvis;Friday;Vision;Ultron",
            "Quien chasquea los dedos para derrotar al ejercito de Thanos en Endgame?;Tony Stark;Steve Rogers;Thor;Clint Barton",
            "Quien se sacrifica para conseguir la Gema del Alma en Endgame?;Clint Barton;Gamora;Natasha Romanoff;Loki",
            "Cual es el pais africano donde vive Pantera Negra?;Wakanda;Latveria;Genosha;Sokovia",
            "Como se llama el martillo original de Thor?;Stormbreaker;Mjolnir;Gungnir;Jarnbjorn",
            "Cuantas Gemas del Infinito existen?;4;5;6;7"
        };
        String correctas = "2413413123";
        String[] textos = {"Suspenso", "Bien", "Notable", "Sobresaliente"};
        Scanner sc = new Scanner(System.in);
        int nota = 0;

        for (int i = 0; i < preguntas.length; i++) {
            String[] p = preguntas[i].split(";");
            System.out.println((i + 1) + ". " + p[0]);
            for (int j = 1; j <= 4; j++) System.out.println("   " + j + ") " + p[j]);

            String r;
            do {
                System.out.print("Respuesta (1-4): ");
                r = sc.nextLine().trim();
            } while (!r.matches("[1-4]"));

            if (r.charAt(0) == correctas.charAt(i)) nota++;
            System.out.println();
        }

        int nivel = nota <= 4 ? 0 : nota <= 6 ? 1 : nota <= 8 ? 2 : 3;
        System.out.println("Nota: " + nota + "/10 - " + textos[nivel]);
    }
}
