import java.util.Scanner;

public class constructorMundos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int FILA = 0;
        final int COLUMNA = 1;
        int[] materialActual = { 0 };
        int[][] mundo;
        int[] rangoMapa;
        int[] posicionCursor = { 0, 0 };
        System.out.println("Cuantas filas y columnas quieres que tenga el mapa?");
        rangoMapa = new int[] { scanner.nextInt(), scanner.nextInt() };
        mundo = new int[rangoMapa[FILA]][rangoMapa[COLUMNA]];
        boolean[] continuar = { true };
        do {
            imprimirMundo(mundo, posicionCursor, materialActual);
            comprovarInput(posicionCursor, mundo, rangoMapa, continuar, materialActual);
            limpiarPantalla();
        } while (continuar[0]);
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < mundo.length; fila++) {
            System.out.print("    {");
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                System.out.print(" " + mundo[fila][columna] + ",");
            }
            System.out.println();
        }
    }

    static void comprovarInput(int[] posicionCursor, int[][] mundo, int[] rangoMapa, boolean[] continuar,
            int[] materialActual) {
        final int FILA = 0;
        final int COLUMNA = 1;
        Scanner scanner = new Scanner(System.in);
        String inputLetras;

        inputLetras = (String) scanner.nextLine();
        if (inputLetras.equalsIgnoreCase("w") && posicionCursor[FILA] > 0) {
            posicionCursor[FILA]--;
        } else if (inputLetras.equalsIgnoreCase("s") && posicionCursor[FILA] < rangoMapa[FILA] - 1) {
            posicionCursor[FILA]++;
        } else if (inputLetras.equalsIgnoreCase("a") && posicionCursor[COLUMNA] > 0) {
            posicionCursor[COLUMNA]--;
        } else if (inputLetras.equalsIgnoreCase("d") && posicionCursor[COLUMNA] < rangoMapa[COLUMNA] - 1) {
            posicionCursor[COLUMNA]++;
        } else if (inputLetras.equalsIgnoreCase("e")) {
            mundo[posicionCursor[FILA]][posicionCursor[COLUMNA]] = materialActual[0];
        } else if (inputLetras.equalsIgnoreCase("q")) {
            continuar[0] = false;
        } else if (inputLetras.equals("0")) {
            materialActual[0] = 0;
        } else if (inputLetras.equals("1")) {
            materialActual[0] = 1;
        } else if (inputLetras.equals("2")) {
            materialActual[0] = 2;
        } else if (inputLetras.equals("3")) {
            materialActual[0] = 3;
        }

    }

    static void imprimirMundo(int[][] mundo, int[] posicionCursor, int[] materialActual) {
        final int FILA = 0;
        final int COLUMNA = 1;
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        final String CURSOR = "<0>";
        int[] contadorMateriales = new int[materiales.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == posicionCursor[FILA] && columna == posicionCursor[COLUMNA]) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                    contadorMateriales[mundo[fila][columna]]++;
                }
            }
            System.out.println();
        }
        System.out.println("Contador de materiales:");
        for (int i = 0; i < materiales.length; i++) {
            System.out.print(materiales[i] + ": " + contadorMateriales[i] + " | ");
        }
        System.out.println();
        System.out.println("Material actual: " + materiales[materialActual[0]]);
        System.out.println("WASD mover . 0-3 materiales . E poner . Q salir");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
