
import java.util.Scanner;

public class TrabajoFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] p = {
            {"¿Cuál es el planeta más grande?", "Marte", "Júpiter", "Saturno", "Neptuno", "2"},
            {"¿En qué año llegó el hombre a la Luna?", "1965", "1967", "1969", "1972", "3"},
            {"¿Cuál es la capital de Australia?", "Sídney", "Melbourne", "Canberra", "Perth", "3"},
            {"¿Cuántos lados tiene un hexágono?", "5", "6", "7", "8", "2"},
            {"¿Qué elemento químico tiene símbolo O?", "Oro", "Oxígeno", "Osmio", "Ozono", "2"},
            {"¿Quién pintó la Mona Lisa?", "Van Gogh", "Picasso", "Leonardo da Vinci", "Dalí", "3"},
            {"¿Cuál es el océano más grande?", "Atlántico", "Índico", "Ártico", "Pacífico", "4"},
            {"¿Cuántos jugadores tiene un equipo de fútbol en el campo?", "9", "10", "11", "12", "3"},
            {"¿Cuál es el animal terrestre más rápido?", "León", "Guepardo", "Caballo", "Leopardo", "2"},
            {"¿Cuál es el lenguaje que utiliza la JVM?", "Python", "C", "Java", "HTML", "3"}
        };

        int[] respuestas = new int[p.length];
        int aciertos = 0;

        System.out.println("========== TRIVIAL QUIZ ==========");
        System.out.println("¡Bienvenido! " + p.length + " preguntas");

        for (int i = 0; i < p.length; i++) {
            System.out.printf("\nPREGUNTA %d/%d\n%s\n", i + 1, p.length, p[i][0]);

            for (int j = 1; j <= 4; j++)
                System.out.println(j + ". " + p[i][j]);

            System.out.print("Tu respuesta (1-4): ");
            while (!sc.hasNextInt() || (respuestas[i] = sc.nextInt()) < 1 || respuestas[i] > 4) {
                System.out.print("Introduce un número del 1 al 4: ");
                if (sc.hasNext()) sc.next();
            }

            if (respuestas[i] == Integer.parseInt(p[i][5])) aciertos++;
        }

        System.out.println("\n========== RESULTADOS ==========");

        for (int i = 0; i < p.length; i++) {
            int correcta = Integer.parseInt(p[i][5]);
            System.out.printf("\nPregunta %d: %s\nTu respuesta: %s\nRespuesta correcta: %s\n",
                i + 1, respuestas[i] == correcta ? "CORRECTA" : "INCORRECTA",
                p[i][respuestas[i]], p[i][correcta]);
        }

        System.out.printf("\nAciertos: %d/%d\nFallos: %d/%d\nNOTA FINAL: %.2f/10\n",
            aciertos, p.length, p.length - aciertos, p.length,
            aciertos * 10.0 / p.length);

        sc.close();
    }
}
