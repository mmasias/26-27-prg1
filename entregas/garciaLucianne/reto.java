
import java.util.Scanner;

public class reto-003 {

    public static void main(String[] args) {

        String[] mosaicos = {" . ", "[#]", "~~~", "^Y^"};
        String[] materiales = {"suelo", "pared", "agua", "árbol"};
        String cursor = "<0>";
        int filas = 15;
        int columnas = 30;
        int filaCursor = 7;
        int columnaCursor = 15;

        Scanner scanner = new Scanner(System.in);
        int[][] mundo = new int[filas][columnas];
        int materialElegido = 1;
        boolean jugando = true;

        while (jugando) {
            limpiarPantalla();
            dibujarPantalla(mundo, mosaicos, materiales, cursor, filaCursor, columnaCursor, materialElegido);

            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("W")) {
                if (filaCursor > 0) {
                    filaCursor--;
                }
            } else if (entrada.equalsIgnoreCase("S")) {
                if (filaCursor < filas - 1) {
                    filaCursor++;
                }
            } else if (entrada.equalsIgnoreCase("A")) {
                if (columnaCursor > 0) {
                    columnaCursor--;
                }
            } else if (entrada.equalsIgnoreCase("D")) {
                if (columnaCursor < columnas - 1) {
                    columnaCursor++;
                }
            } else if (entrada.equals("0")) {
                materialElegido = 0;
            } else if (entrada.equals("1")) {
                materialElegido = 1;
            } else if (entrada.equals("2")) {
                materialElegido = 2;
            } else if (entrada.equals("3")) {
                materialElegido = 3;
            } else if (entrada.equalsIgnoreCase("E")) {
                mundo[filaCursor][columnaCursor] = materialElegido;
            } else if (entrada.equalsIgnoreCase("Q")) {
                jugando = false;
            }
        }

        imprimir(mundo);
        scanner.close();
    }

    static void dibujarPantalla(int[][] mundo, String[] mosaicos, String[] materiales, String cursor, int filasCursor, int columnasCursor, int matElegido) {
        int[] contadores = new int[4];

        for (int i = 0; i < mundo.length; i++) {
            for (int j = 0; j < mundo[i].length; j++) {
                int valorCasilla = mundo[i][j];
                contadores[valorCasilla]++;

                if (i == filasCursor && j == columnasCursor) {
                    System.out.print(cursor);
                } else {
                    System.out.print(mosaicos[valorCasilla]);
                }
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Material: " + materiales[matElegido]);
        System.out.println("suelo: " + contadores[0] + " | pared: " + contadores[1] + " | agua: " + contadores[2] + " | árbol: " + contadores[3]);
    }

    static void imprimir(int[][] mundo) {
        System.out.println();
        System.out.println("int[][] mundo = {");
        for (int i = 0; i < mundo.length; i++) {
            System.out.print("    { ");
            for (int j = 0; j < mundo[i].length; j++) {
                System.out.print(mundo[i][j]);
                if (j < mundo[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (i < mundo.length - 1) {
                System.out.println(",");
            } else {
                System.out.println();
            }
        }
        System.out.println("};");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
