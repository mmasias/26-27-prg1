import java.util.Scanner;

public class constructor {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] mundo = new int[15][30];

        String[] materiales = {"suelo", "pared", "agua", "árbol"};
        String[] dibujos = {" . ", "[#]", "~~~", "^Y^"};

        int fila = 7;
        int columna = 15;
        int material = 1;

        boolean salir = false;

        while (salir == false) {

            // Dibujar el mundo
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

            // Contar materiales
            int suelo = 0;
            int pared = 0;
            int agua = 0;
            int arbol = 0;

            for (int i = 0; i < 15; i++) {

                for (int j = 0; j < 30; j++) {

                    if (mundo[i][j] == 0) {
                        suelo++;
                    } else if (mundo[i][j] == 1) {
                        pared++;
                    } else if (mundo[i][j] == 2) {
                        agua++;
                    } else if (mundo[i][j] == 3) {
                        arbol++;
                    }
                }
            }

            System.out.println("Material: " + materiales[material]);

            System.out.println("suelo: " + suelo
                    + " | pared: " + pared
                    + " | agua: " + agua
                    + " | árbol: " + arbol);

            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");

            String tecla = teclado.nextLine().toLowerCase();

            // Mover arriba
            if (tecla.equals("w")) {

                if (fila > 0) {
                    fila--;
                }

            } else if (tecla.equals("s")) {

                if (fila < 14) {
                    fila++;
                }

            } else if (tecla.equals("a")) {

                if (columna > 0) {
                    columna--;
                }

            } else if (tecla.equals("d")) {

                if (columna < 29) {
                    columna++;
                }

            } else if (tecla.equals("0")) {

                material = 0;

            } else if (tecla.equals("1")) {

                material = 1;

            } else if (tecla.equals("2")) {

                material = 2;

            } else if (tecla.equals("3")) {

                material = 3;

            } else if (tecla.equals("e")) {

                mundo[fila][columna] = material;

            } else if (tecla.equals("q")) {

                salir = true;
            }

            // Limpiar pantalla
            if (salir == false) {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        }

        // Mostrar el mundo como codigo Java
        System.out.println("int[][] mundo = {");

        for (int i = 0; i < 15; i++) {

            System.out.print("        { ");

            for (int j = 0; j < 30; j++) {

                System.out.print(mundo[i][j]);

                if (j < 29) {
                    System.out.print(", ");
                }
            }

            System.out.print(" }");

            if (i < 14) {
                System.out.print(",");
            }

            System.out.println();
        }

        System.out.println("};");

        teclado.close();
    }
}