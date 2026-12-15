package evaluaciones.retos.cuevasRuben.ejercicioFinal;

import java.util.Scanner;

public class ExamenTipoTest {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] preguntas = {
            "¿Qué tipo de lenguaje es Java?",
            "¿Cuál es el método principal de un programa Java?",
            "¿Qué tipo de dato guarda números enteros?",
            "¿Qué instrucción muestra texto en pantalla?",
            "¿Qué símbolo inicia un comentario de una línea?",
            "¿Qué tipo de dato sirve para guardar texto?",
            "¿Qué operador compara si dos valores son iguales?",
            "¿Qué clase permite leer datos del teclado?",
            "¿Qué tipo de dato puede valer true o false?",
            "¿Qué estructura se usa para repetir instrucciones?"
        };

        String[] opciones = {
            "A) De marcas  B) De programación  C) De estilos  D) De bases de datos",
            "A) main  B) start  C) run  D) init",
            "A) double  B) String  C) int  D) boolean",
            "A) Scanner  B) System.read()  C) print.input()  D) System.out.println()",
            "A) //  B) **  C) ##  D) \\\\",
            "A) int  B) String  C) boolean  D) char",
            "A) =  B) !  C) ==  D) &&",
            "A) Print  B) Input  C) Keyboard  D) Scanner",
            "A) boolean  B) String  C) int  D) double",
            "A) class  B) package  C) for  D) import"
        };

        char[] respuestasCorrectas = {'B', 'A', 'C', 'D', 'A', 'B', 'C', 'D', 'A', 'C'};
        boolean[] resultado = new boolean[10];
        int aciertos = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Pregunta " + (i + 1) + ": " + preguntas[i]);
            System.out.println(opciones[i]);
            System.out.print("Escribe A, B, C o D: ");

            String respuesta = teclado.nextLine();

            if (respuesta.equalsIgnoreCase(
                    String.valueOf(respuestasCorrectas[i]))) {
                resultado[i] = true;
                aciertos++;
            } else {
                resultado[i] = false;
            }

            System.out.println();
        }

        System.out.println("RESULTADOS:");
        for (int i = 0; i < 10; i++) {
            if (resultado[i]) {
                System.out.println("Pregunta " + (i + 1) + ": correcta");
            } else {
                System.out.println("Pregunta " + (i + 1) + ": incorrecta");
            }
        }

  
        double nota = (aciertos * 10.0) / 10;

        System.out.println("Aciertos: " + aciertos + " de 10");
        System.out.println("Nota final: " + nota + " sobre 10");

        if (aciertos >= 5) {
            System.out.println("Has aprobado");
        } else {
            System.out.println("Has suspendido");
        }

        teclado.close();
    }
}