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

            System.out.println("WASD mover | Q salir");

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

            if (tecla.equals("q")) {
                salir = true;
            }
        }

        teclado.close();
    }
}
