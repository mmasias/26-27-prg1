import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        final int PARED = 1;

        int[][] mundo = new int[filas][columnas];
        int materialElegido = PARED;

        limpiarPantalla();
        dibujarMundo(mundo, mosaicos, filaCursor, columnaCursor);
        mostrarEstado(mundo, materiales, materialElegido);
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos, int filaCursor, int columnaCursor) {
        final String CURSOR = "<O>";
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mostrarEstado(int[][] mundo, String[] materiales, int materialElegido) {
        int[] casillasPorMaterial = new int[materiales.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                casillasPorMaterial[mundo[fila][columna]]++;
            }
        }

        System.out.println("Material: " + materiales[materialElegido]);
        for (int material = 0; material < materiales.length; material++) {
            if (material > 0) {
                System.out.print(" | ");
            }
            System.out.print(materiales[material] + ": " + casillasPorMaterial[material]);
        }
        System.out.println();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
