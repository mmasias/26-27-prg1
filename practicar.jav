import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // APARTADO 1: Edad
        int edad;

        do {
            System.out.println("Introduce tu edad:");
            edad = sc.nextInt();
        } while (edad < 18);

        System.out.println("Eres mayor de edad");

        // APARTADO 2: Notas
        double suma = 0;
        double nota;
        double media;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Introduce la nota " + i);
            nota = sc.nextDouble();
            suma = suma + nota;
        }

        // Calcular la media
        media = suma / 5;

        System.out.println("Tu media es: " + media);

        // Comprobar si ha aprobado
        if (media >= 5) {
            System.out.println("Has aprobado");
        } else {
            System.out.println("Has suspendido");
        }

        sc.close();
    }
}