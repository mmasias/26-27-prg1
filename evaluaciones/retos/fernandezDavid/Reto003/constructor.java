import java.util.Scanner;

public class constructor {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] mundo = new int[15][30];

        String[] materiales = {"suelo", "pared", "agua", "arbol"};
        String[] dibujos = {" . ", "[#]", "~~~", "^Y^"};

        int fila = 7;
        int columna = 15;
        int material = 1;

        boolean salir = false;

        while (salir == false) {

            for (int i = 0; i < 15; i++) {

                for (int j = 0; j < 30; j++) {

                    if (i == fila && j == columna) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(dibujos[mundo[i][j]]);
                    }
                }

                System.out.println();
            }

            int[] contador = new int[4];

            for (int i = 0; i < 15; i++) {

                for (int j = 0; j < 30; j++) {

                    contador[mundo[i][j]]++;
                }
            }

            System.out.println("Material: " + materiales[material]);

            System.out.println("Suelo: " + contador[0]);
            System.out.println("Pared: " + contador[1]);
            System.out.println("Agua: " + contador[2]);
            System.out.println("Arbol: " + contador[3]);

            System.out.println("WASD mover | 0-3 material | E colocar | Q salir");

            String tecla = teclado.nextLine();

            if (tecla.equals("w") && fila > 0) {
                fila--;
            }

            if (tecla
Get-Item constructor.java | Select-Object Name, Length
@'
import java.util.Scanner;

public class constructor {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] mundo = new int[15][30];

        String[] materiales = {"suelo", "pared", "agua", "arbol"};
        String[] dibujos = {" . ", "[#]", "~~~", "^Y^"};

        int fila = 7;
        int columna = 15;
        int material = 1;

        boolean salir = false;

        while (salir == false) {

            for (int i = 0; i < 15; i++) {

                for (int j = 0; j < 30; j++) {

                    if (i == fila && j == columna) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(dibujos[mundo[i][j]]);
                    }
                }

                System.out.println();
            }

            int[] contador = new int[4];

            for (int i = 0; i < 15; i++) {

                for (int j = 0; j < 30; j++) {

                    contador[mundo[i][j]]++;
                }
            }

            System.out.println("Material: " + materiales[material]);

            System.out.println("Suelo: " + contador[0]);
            System.out.println("Pared: " + contador[1]);
            System.out.println("Agua: " + contador[2]);
            System.out.println("Arbol: " + contador[3]);

            System.out.println("WASD mover | 0-3 material | E colocar | Q salir");

            String tecla = teclado.nextLine();

            if (tecla.equals("w") && fila > 0) {
                fila--;
            }

            if (tecla.equals("s") && fila < 14) {
                fila++;
            }

            if (tecla.equals("a") && columna > 0) {
                columna--;
            }

            if (tecla.equals("d") && columna < 29) {
                columna++;
            }

            if (tecla.equals("0")) {
                material = 0;
            }

            if (tecla.equals("1")) {
                material = 1;
            }

            if (tecla.equals("2")) {
                material = 2;
            }

            if (tecla.equals("3")) {
                material = 3;
            }

            if (tecla.equals("e")) {
                mundo[fila][columna] = material;
            }

            if (tecla.equals("q")) {
                salir = true;
            }
        }

        // Mostrar el mundo como codigo Java
        System.out.println("int[][] mundo = {");

        for (int i = 0; i < 15; i++) {

            System.out.print("{");

            for (int j = 0; j < 30; j++) {

                System.out.print(mundo[i][j]);

                if (j < 29) {
                    System.out.print(", ");
                }
            }

            System.out.print("}");

            if (i < 14) {
                System.out.print(",");
            }

            System.out.println();
        }

        System.out.println("};");

        teclado.close();
    }
}
