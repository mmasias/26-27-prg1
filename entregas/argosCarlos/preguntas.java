import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class preguntas {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner teclado = new Scanner(System.in);
        Scanner archivo = new Scanner(new File("preguntas.txt"));

        int puntuacion = 0, respuesta, i = 0;
        String[][] preguntas = new String[10][6];

        while (archivo.hasNextLine() && i < 10) {
            preguntas[i] = archivo.nextLine().split(";");
            i++;
        }

        for (int j = 0; j < i; j++) {
            System.out.println("\nPregunta " + (j + 1) + ": " + preguntas[j][0]);

            for (int k = 1; k <= 4; k++)
                System.out.println(k + ") " + preguntas[j][k]);

            System.out.print("Elige una respuesta (1-4): ");
            respuesta = teclado.nextInt();

            if (respuesta >= 1 && respuesta <= 4) {
                if (respuesta == Integer.parseInt(preguntas[j][5])) {
                    System.out.println("Correcto");
                    puntuacion++;
                } else {
                    System.out.println("Incorrecto");
                }
            } else {
                System.out.println("Opcion no valida");
            }
        }

        System.out.println("\nAciertos: " + puntuacion);
        System.out.println("Fallos: " + (i - puntuacion));
        System.out.println("Nota: " + puntuacion);

        if (puntuacion >= 5)
            System.out.println("Has aprobado");
        else
            System.out.println("Has suspendido");

        archivo.close();
        teclado.close();
    }
}
