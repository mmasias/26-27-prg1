
import java.util.Scanner;

public class examentest {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int aciertos = 0;
        int fallos = 0;
        String respuesta;

        String[] preguntas = {
            "1. ¿Cuál es la capital de España?",
            "2. ¿Cuánto es 5 + 3?",
            "3. ¿Qué lenguaje estamos utilizando?",
            "4. ¿Cuántos días tiene una semana?",
            "5. ¿Cuál es el planeta rojo?",
            "6. ¿Cuánto es 10 x 2?",
            "7. ¿Qué animal es conocido como el rey de la selva?",
            "8. ¿Cuántos meses tiene un año?",
            "9. ¿Cuál es el océano más grande?",
            "10. ¿Qué color sale de mezclar azul y amarillo?"
        };

        String[][] opciones = {
            {"A) Madrid", "B) Barcelona", "C) Sevilla", "D) Valencia"},
            {"A) 6", "B) 8", "C) 10", "D) 12"},
            {"A) Python", "B) C++", "C) Java", "D) HTML"},
            {"A) 5", "B) 6", "C) 7", "D) 8"},
            {"A) Venus", "B) Marte", "C) Júpiter", "D) Saturno"},
            {"A) 10", "B) 15", "C) 20", "D) 25"},
            {"A) Tigre", "B) León", "C) Elefante", "D) Lobo"},
            {"A) 10", "B) 11", "C) 12", "D) 13"},
            {"A) Atlántico", "B) Índico", "C) Ártico", "D) Pacífico"},
            {"A) Verde", "B) Naranja", "C) Morado", "D) Rojo"}
        };

        String[] correctas = {
            "A", "B", "C", "C", "B",
            "C", "B", "C", "D", "A"
        };

        System.out.println("================================");
        System.out.println("       EXAMEN TIPO TEST");
        System.out.println("================================");

        for (int i = 0; i < preguntas.length; i++) {

            System.out.println();
            System.out.println(preguntas[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(opciones[i][j]);
            }

            System.out.print("Tu respuesta (A/B/C/D): ");
            respuesta = teclado.nextLine().toUpperCase();

            if (respuesta.equals(correctas[i])) {
                System.out.println("¡Correcto!");
                aciertos++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta era: "
                        + correctas[i]);
                fallos++;
            }
        }

        System.out.println();
        System.out.println("================================");
        System.out.println("          RESULTADOS");
        System.out.println("================================");

        System.out.println("Preguntas acertadas: " + aciertos);
        System.out.println("Preguntas falladas: " + fallos);

        System.out.println("Nota final: " + (aciertos * 10 / 10.0));

        System.out.println("================================");

        teclado.close();
    }
}
