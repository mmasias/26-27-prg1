import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][] mundo = new int[filas][columnas];
        int materialElegido = 1;
        Scanner scanner = new Scanner(System.in);
        boolean saliendo = false;

        do {
            limpiarPantalla();
            int[] conteo = new int[4];
            for (int f = 0; f < filas; f++) {
                for (int c = 0; c < columnas; c++) {
                    conteo[mundo[f][c]]++;
                    if (f == filaCursor && c == columnaCursor) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(mosaicos[mundo[f][c]]);
                    }
                }
                System.out.println();
            }

            System.out.println("Material: " + materiales[materialElegido]);
            System.out.println("suelo: " + conteo[0] + " | pared: " + conteo[1] + " | agua: " + conteo[2] + " | árbol: " + conteo[3]);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("Q")) {
                saliendo = true;
            } else if (entrada.equalsIgnoreCase("W")) {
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
            }
        } while (!saliendo);

        System.out.println("int[][] mundo = {");
        for (int f = 0; f < filas; f++) {
            System.out.print("        { ");
            for (int c = 0; c < columnas; c++) {
                System.out.print(mundo[f][c]);
                if (c < columnas - 1) {
                    System.out.print(", ");
                }
            }
            if (f < filas - 1) {
                System.out.println(" },");
            } else {
                System.out.println(" }");
            }
        }
        System.out.println("};");

        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}