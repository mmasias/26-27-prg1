import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        Scanner entrada = new Scanner(System.in);

        int[][] mundo = new int[filas][columnas];
        int material = 1;
        boolean editando = true;

        while (editando) {
            limpiarPantalla();
            dibujarMundo(mundo, mosaicos, filaCursor, columnaCursor);
            System.out.println("Material: " + materiales[material]);
            mostrarConteo(mundo, materiales);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            String tecla = entrada.nextLine();

            if (tecla.equalsIgnoreCase("q")) {
                editando = false;
            } else if (tecla.equalsIgnoreCase("w")) {
                if (filaCursor > 0) {
                    filaCursor--;
                }
            } else if (tecla.equalsIgnoreCase("s")) {
                if (filaCursor < filas - 1) {
                    filaCursor++;
                }
            } else if (tecla.equalsIgnoreCase("a")) {
                if (columnaCursor > 0) {
                    columnaCursor--;
                }
            } else if (tecla.equalsIgnoreCase("d")) {
                if (columnaCursor < columnas - 1) {
                    columnaCursor++;
                }
            } else if (tecla.equalsIgnoreCase("e")) {
                mundo[filaCursor][columnaCursor] = material;
            } else {
                for (int i = 0; i < materiales.length; i++) {
                    if (tecla.equalsIgnoreCase("" + i)) {
                        material = i;
                    }
                }
            }
        }

        imprimirMundo(mundo);
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCursor, int columnaCursor) {
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print("<O>");
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mostrarConteo(int[][] mundo, String[] materiales) {
        int[] cantidades = new int[materiales.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                cantidades[mundo[fila][columna]]++;
            }
        }
        for (int i = 0; i < materiales.length; i++) {
            System.out.print(materiales[i] + ": " + cantidades[i]);
            if (i < materiales.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    static void imprimirMundo(int[][] mundo) {
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < mundo.length; fila++) {
            System.out.print("        { ");
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                System.out.print(mundo[fila][columna]);
                if (columna < mundo[fila].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (fila < mundo.length - 1) {
                System.out.print(",");
            }
            System.out.println();
        }
        System.out.println("};");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
