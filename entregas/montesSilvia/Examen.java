import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[][] preguntas = {
            {
                "¿Qué es un algoritmo?",
                "a) Un lenguaje de programacion",
                "b) Una secuencia ordenada y finita de pasos",
                "c) Una variable",
                "d) Un tipo de ordenador"
            },
            {
                "¿Cuál es la extensión de un archivo fuente de Java?",
                "a) .txt",
                "b) .html",
                "c) .java",
                "d) .class"
            },
            {
                "¿Qué tipo de dato permite almacenar números enteros?",
                "a) int",
                "b) double",
                "c) boolean",
                "d) char"
            },
            {
                "¿Cuál de estos identificadores es válido en Java?",
                "a) 2numero",
                "b) mi variable",
                "c) int",
                "d) numero2"
            },
            {
                "¿Cuál es el resultado de 10 % 3?",
                "a) 3",
                "b) 1",
                "c) 0",
                "d) 10"
            },
            {
                "¿Qué instrucción permite mostrar información por pantalla?",
                "a) Scanner",
                "b) nextInt()",
                "c) System.out.println()",
                "d) return"
            },
            {
                "¿Qué operador representa el AND lógico en Java?",
                "a) &&",
                "b) ||",
                "c) !",
                "d) =="
            },
            {
                "¿Qué bucle se ejecuta al menos una vez?",
                "a) for",
                "b) while",
                "c) if",
                "d) do-while"
            },
            {
                "¿Cuál es el primer índice de un arreglo en Java?",
                "a) 1",
                "b) 0",
                "c) -1",
                "d) 2"
            },
            {
                "¿Qué palabra indica que un método no devuelve un valor?",
                "a) static",
                "b) int",
                "c) void",
                "d) return"
            }
        };

        char[] respuestasCorrectas = {
            'b', 'c', 'a', 'd', 'b',
            'c', 'a', 'd', 'b', 'c'
        };

        int aciertos = 0;
        int fallos = 0;
        char respuesta;

        System.out.println("============================");
        System.out.println("     EXAMEN PROGRAMACION 1");
        System.out.println("============================");
        System.out.println("Numero de preguntas: 10");
        System.out.println("Cada acierto vale 1 punto.");

        for (int i = 0; i < preguntas.length; i++) {

            System.out.println();
            System.out.println("Pregunta " + (i + 1) + ":");

            for (int j = 0; j < preguntas[i].length; j++) {
                System.out.println(preguntas[i][j]);
            }

            do {
                System.out.print("Introduce tu respuesta: ");
                respuesta = teclado.next().charAt(0);

                if (respuesta != 'a' && respuesta != 'b'
                        && respuesta != 'c' && respuesta != 'd') {

                    System.out.println("Respuesta no valida.");
                }

            } while (respuesta != 'a' && respuesta != 'b'
                    && respuesta != 'c' && respuesta != 'd');

            if (esCorrecta(respuesta, respuestasCorrectas[i])) {
                aciertos++;
                System.out.println("Respuesta correcta.");
            } else {
                fallos++;
                System.out.println("Respuesta incorrecta.");
                System.out.println("La respuesta correcta era: "
                        + respuestasCorrectas[i]);
            }
        }

        double nota = (double) aciertos / preguntas.length * 10;

        System.out.println();
        System.out.println("============================");
        System.out.println("    RESULTADO DEL EXAMEN");
        System.out.println("============================");

        System.out.println("Aciertos: " + aciertos);
        System.out.println("Fallos: " + fallos);
        System.out.println("Nota final: " + nota + " / 10");

        if (nota >= 5) {
            System.out.println("APROBADO");
        } else {
            System.out.println("SUSPENSO");
        }

        teclado.close();
    }

    public static boolean esCorrecta(char respuesta, char correcta) {
        return respuesta == correcta;
    }
}