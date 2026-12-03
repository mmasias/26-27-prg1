import java.util.Scanner;

public class Constructor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int FILAS = 15;
        final int COLUMNAS = 30;
        final int FILA_INICIAL = 7;
        final int COLUMNA_INICIAL = 15;
        final int MATERIAL_INICIAL = 1;

        int[][] mundo = new int[FILAS][COLUMNAS];
        int[] posicionCursor = { FILA_INICIAL, COLUMNA_INICIAL };
        int materialElegido = MATERIAL_INICIAL;
        boolean estaEditando = true;

        do {
            limpiarPantalla();
            imprimirMundo(mundo, posicionCursor);
            int[] contadores = contarMateriales(mundo);
            imprimirEstado(contadores, materialElegido);
            imprimirInstrucciones();

            String tecla = scanner.nextLine();

            if (tecla.equalsIgnoreCase("q")) {
                estaEditando = false;
            } else if (tecla.equalsIgnoreCase("e")) {
                colocarMaterial(mundo, posicionCursor, materialElegido);
            } else {
                materialElegido = elegirMaterial(tecla, materialElegido);
                moverCursor(tecla, posicionCursor, mundo);
            }
        } while (estaEditando);

        imprimirCodigoMundo(mundo);
        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void imprimirMundo(int[][] mundo, int[] posicionCursor) {
        final String[] MOSAICOS = { " . ", "[#]", "~~~", "^Y^" };
        final String CURSOR = "<O>";
        final int FILA = 0;
        final int COLUMNA = 1;

        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                boolean estaCursor = fila == posicionCursor[FILA] && columna == posicionCursor[COLUMNA];
                if (estaCursor) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(MOSAICOS[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static int[] contarMateriales(int[][] mundo) {
        final int CANTIDAD_MATERIALES = 4;

        int[] contadores = new int[CANTIDAD_MATERIALES];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                contadores[mundo[fila][columna]]++;
            }
        }
        return contadores;
    }

    static void imprimirEstado(int[] contadores, int materialElegido) {
        final String[] MATERIALES = { "suelo", "pared", "agua", "árbol" };
        final int SUELO = 0;
        final int PARED = 1;
        final int AGUA = 2;
        final int ARBOL = 3;

        System.out.println("Material: " + MATERIALES[materialElegido]);
        System.out.println("suelo: " + contadores[SUELO] + " | pared: " + contadores[PARED] + " | agua: " + contadores[AGUA] + " | árbol: " + contadores[ARBOL]);
    }

    static void imprimirInstrucciones() {
        System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
    }

    static void colocarMaterial(int[][] mundo, int[] posicionCursor, int materialElegido) {
        final int FILA = 0;
        final int COLUMNA = 1;

        mundo[posicionCursor[FILA]][posicionCursor[COLUMNA]] = materialElegido;
    }

    static int elegirMaterial(String tecla, int materialActual) {
        final String[] TECLAS_MATERIALES = { "0", "1", "2", "3" };

        int nuevoMaterial = materialActual;
        for (int indice = 0; indice < TECLAS_MATERIALES.length; indice++) {
            if (tecla.equals(TECLAS_MATERIALES[indice])) {
                nuevoMaterial = indice;
            }
        }
        return nuevoMaterial;
    }

    static void moverCursor(String tecla, int[] posicionCursor, int[][] mundo) {
        final int FILA = 0;
        final int COLUMNA = 1;

        int nuevaFila = posicionCursor[FILA];
        int nuevaColumna = posicionCursor[COLUMNA];

        if (tecla.equalsIgnoreCase("w")) {
            nuevaFila--;
        } else if (tecla.equalsIgnoreCase("s")) {
            nuevaFila++;
        } else if (tecla.equalsIgnoreCase("a")) {
            nuevaColumna--;
        } else if (tecla.equalsIgnoreCase("d")) {
            nuevaColumna++;
        }

        if (estaDentroDelMundo(nuevaFila, nuevaColumna, mundo)) {
            posicionCursor[FILA] = nuevaFila;
            posicionCursor[COLUMNA] = nuevaColumna;
        }
    }

    static boolean estaDentroDelMundo(int fila, int columna, int[][] mundo) {
        return fila >= 0 && fila < mundo.length && columna >= 0 && columna < mundo[0].length;
    }

    static void imprimirCodigoMundo(int[][] mundo) {
        System.out.println();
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
}