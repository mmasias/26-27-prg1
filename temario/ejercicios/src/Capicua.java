import java.util.Scanner;

class Capicua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int BASE = 10;
        final int MAXIMO_CIFRAS = 10;

        int numero;
        do {
            System.out.print("Introduce un numero: ");
            numero = sc.nextInt();
        } while (numero < 0);

        int[] cifras = new int[MAXIMO_CIFRAS];
        int cantidad = 0;
        int resto = numero;

        do {
            cifras[cantidad] = resto % BASE;
            cantidad++;
            resto = resto / BASE;
        } while (resto > 0);

        boolean esCapicua = true;
        for (int i = 0; i < cantidad / 2 && esCapicua; i++) {
            esCapicua = cifras[i] == cifras[cantidad - 1 - i];
        }

        if (esCapicua) {
            System.out.println("El numero es capicua");
        } else {
            System.out.println("El numero no es capicua");
        }  
    }
}