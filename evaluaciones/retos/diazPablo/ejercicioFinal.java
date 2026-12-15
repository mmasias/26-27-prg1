import java.util.Scanner;


public class ejercicioFinal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] preguntas = {
            
import java.util.Scanner;

public class ExamenFutbol {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] preguntas = {
            "¿Cuantos jugadores tiene un equipo de futbol?",
            "¿Que jugador es conocido como CR7?",
            "¿De que pais es Messi?",
            "¿Que deporte juega Cristiano Ronaldo?",
            "¿Que color tiene la tarjeta de expulsion?"
        };

        char[] respuestas = {'B', 'A', 'C', 'B', 'C'};

        int puntos = 0;

        for (int i = 0; i < preguntas.length; i++) {

            System.out.println("\n" + preguntas[i]);

            if (i == 0) {
                System.out.println("A) 10");
                System.out.println("B) 11");
                System.out.println("C) 12");
            }

            if (i == 1) {
                System.out.println("A) Cristiano Ronaldo");
                System.out.println("B) Messi");
                System.out.println("C) Neymar");
            }

            if (i == 2) {
                System.out.println("A) Brasil");
                System.out.println("B) España");
                System.out.println("C) Argentina");
            }

            if (i == 3) {
                System.out.println("A) Baloncesto");
                System.out.println("B) Futbol");
                System.out.println("C) Tenis");
            }

            if (i == 4) {
                System.out.println("A) Amarilla");
                System.out.println("B) Azul");
                System.out.println("C) Roja");
            }

            System.out.print("Tu respuesta: ");
            char respuesta = sc.next().toUpperCase().charAt(0);

            if (respuesta == respuestas[i]) {
                System.out.println("Correcto!");
                puntos++;
            } else {
                System.out.println("Incorrecto!");
            }
        }

        System.out.println("\nHas conseguido " + puntos + " puntos de 5");

        sc.close();
    }
}

            