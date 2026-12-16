import java.util.Scanner;

public class ExamenTest {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int nota = 0;

        System.out.println("========================================");
        System.out.println("            EXAMEN TIPO TEST");
        System.out.println("========================================");

        // ---------- FUTBOL ----------
        nota += hacerPregunta(1, "Que pais gano el Mundial de 2010?",
                "Paises Bajos", "Espana", "Alemania", "Brasil", "B");

        nota += hacerPregunta(2, "Que equipo ha ganado mas Champions League?",
                "AC Milan", "Bayern de Munich", "Real Madrid", "Liverpool", "C");

        nota += hacerPregunta(3, "Que jugador ha ganado mas Balones de Oro?",
                "Cristiano Ronaldo", "Lionel Messi", "Johan Cruyff", "Michel Platini", "B");

        nota += hacerPregunta(4, "Como se llama el estadio del Real Madrid?",
                "Santiago Bernabeu", "Camp Nou", "Metropolitano", "San Mames", "A");

        // ---------- MARVEL ----------
        nota += hacerPregunta(5, "Cual es el nombre real de Iron Man?",
                "Bruce Banner", "Steve Rogers", "Peter Parker", "Tony Stark", "D");

        nota += hacerPregunta(6, "Como se llama el martillo de Thor?",
                "Stormbreaker", "Mjolnir", "Gungnir", "Excalibur", "B");

        nota += hacerPregunta(7, "Quien es el villano principal de Infinity War?",
                "Loki", "Ultron", "Hela", "Thanos", "D");

        // ---------- CULTURA GENERAL ----------
        nota += hacerPregunta(8, "Cual es la capital de Australia?",
                "Sidney", "Canberra", "Melbourne", "Perth", "B");

        nota += hacerPregunta(9, "Cual es el planeta mas grande del sistema solar?",
                "Saturno", "Neptuno", "Tierra", "Jupiter", "D");

        nota += hacerPregunta(10, "Quien pinto la Mona Lisa?",
                "Pablo Picasso", "Miguel Angel", "Leonardo da Vinci", "Vincent van Gogh", "C");

        // ---------- RESULTADO FINAL ----------
        System.out.println();
        System.out.println("========================================");
        System.out.println("NOTA FINAL: " + nota + " / 10");
        if (nota >= 5) {
            System.out.println("RESULTADO: APROBADO");
        } else {
            System.out.println("RESULTADO: SUSPENSO");
        }
        System.out.println("========================================");
    }

    // Muestra una pregunta con sus 4 opciones, lee la respuesta
    // y devuelve 1 si es correcta o 0 si es incorrecta.
    static int hacerPregunta(int numero, String pregunta, String a, String b,
                             String c, String d, String correcta) {
        System.out.println();
        System.out.println("Pregunta " + numero + "/10");
        System.out.println(pregunta);
        System.out.println("  A) " + a);
        System.out.println("  B) " + b);
        System.out.println("  C) " + c);
        System.out.println("  D) " + d);

        String respuesta = leerRespuesta();

        if (respuesta.equals(correcta)) {
            System.out.println("Correcto! +1 punto");
            return 1;
        } else {
            System.out.println("Incorrecto. La respuesta correcta era la " + correcta);
            return 0;
        }
    }

    // Pide la respuesta hasta que el usuario escriba A, B, C o D.
    static String leerRespuesta() {
        String respuesta = "";
        boolean valida = false;

        while (!valida) {
            System.out.print("Tu respuesta (A/B/C/D): ");
            respuesta = teclado.nextLine().trim().toUpperCase();

            if (respuesta.equals("A") || respuesta.equals("B")
                    || respuesta.equals("C") || respuesta.equals("D")) {
                valida = true;
            } else {
                System.out.println("Opcion no valida. Escribe A, B, C o D.");
            }
        }
        return respuesta;
    }
}
