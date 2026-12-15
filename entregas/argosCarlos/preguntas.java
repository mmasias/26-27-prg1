
import java.util.Scanner;

public class preguntas {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        final int NUM_PREGUNTAS = 10;
        int puntuacion = 0;
        int respuesta;

        String[][] preguntas = {
            {"¿Qué tipo de dato almacena números enteros?",
             "A) String", "B) int", "C) boolean", "D) double", "B"},

            {"¿Qué instrucción muestra texto por pantalla?",
             "A) Scanner", "B) System.in", "C) System.out.println", "D) int", "C"},

            {"¿Qué símbolo se utiliza para sumar?",
             "A) +", "B) -", "C) *", "D) /", "A"},

            {"¿Qué estructura permite repetir instrucciones?",
             "A) if", "B) else", "C) Scanner", "D) for", "D"},

            {"¿Qué palabra se utiliza para declarar una constante?",
             "A) static", "B) final", "C) int", "D) void", "B"},

            {"¿Qué estructura permite tomar decisiones?",
             "A) if", "B) for", "C) Scanner", "D) array", "A"},

            {"¿Qué método permite obtener datos del teclado?",
             "A) println", "B) main", "C) nextInt", "D) static", "C"},

            {"¿Cómo se declara un array de enteros?",
             "A) int array;", "B) int[] numeros;", "C) array int;", "D) numeros int;", "B"},

            {"¿Qué estructura se ejecuta al menos una vez?",
             "A) for", "B) if", "C) while", "D) do-while", "D"},

            {"¿Qué posición ocupa el primer elemento de un array?",
             "A) 1", "B) -1", "C) 0", "D) 2", "C"}
        };

        System.out.println("==============================");
        System.out.println("       CUESTIONARIO JAVA");
        System.out.println("==============================");

        for (int i = 0; i < NUM_PREGUNTAS; i++) {

            System.out.println();
            System.out.println("Pregunta " + (i + 1));
            System.out.println(preguntas[i][0]);

            System.out.println(preguntas[i][1]);
            System.out.println(preguntas[i][2]);
            System.out.println(preguntas[i][3]);
            System.out.println(preguntas[i][4]);

            System.out.print("Elige una respuesta (1-4): ");
            respuesta = teclado.nextInt();

            if (respuesta >= 1 && respuesta <= 4) {

                if ((respuesta == 1 && preguntas[i][5].equals("A")) ||
                    (respuesta == 2 && preguntas[i][5].equals("B")) ||
                    (respuesta == 3 && preguntas[i][5].equals("C")) ||
                    (respuesta == 4 && preguntas[i][5].equals("D"))) {

                    System.out.println("¡Respuesta correcta!");
                    puntuacion++;

                } else {
                    System.out.println("Respuesta incorrecta.");
                }

            } else {
                System.out.println("Opcion no valida.");
            }
        }

        System.out.println();
        System.out.println("==============================");
        System.out.println("        RESULTADO FINAL");
        System.out.println("==============================");

        System.out.println("Preguntas: " + NUM_PREGUNTAS);
        System.out.println("Aciertos: " + puntuacion);
        System.out.println("Fallos: " + (NUM_PREGUNTAS - puntuacion));
        System.out.println("Nota: " + puntuacion);

        if (puntuacion >= 5) {
            System.out.println("¡Has aprobado!");
        } else {
            System.out.println("Has suspendido.");
        }

        teclado.close();
    }
}
