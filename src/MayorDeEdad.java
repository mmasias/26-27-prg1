
import java.util.Scanner;

public class MayorDeEdad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cual es tu edad?");
        int edad = scanner.nextInt();

        String mensaje = (edad >= 18)
            ?  "Eres Mayor de Edad"
            : "Eres Menos de Edad";


        System.out.println(mensaje);
        scanner.close();
    }
}
