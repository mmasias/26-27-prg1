import java.util.Scanner;

public class Reto003 {

    static final String[] MOSAICOS = { " . ", "[#]", "~~~", "^Y^" };
    static final String[] NOMBRES = { "suelo", "pared", "agua", "árbol" };
    static final String CURSOR = "<O>";

    static final int FILAS = 15;
    static final int COLUMNAS = 30;

    static final int SUELO = 0;
    static final int PARED = 1;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] mundo = new int[FILAS][COLUMNAS];
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                mundo[fila][columna] = SUELO;
            }
        }

        int filaCursor = 7;
        int columnaCursor = 15;
        int materialElegido = PARED;
        boolean editando = true;

        while (editando) {
            limpiarPantalla();
            dibujarMundo(mundo, filaCursor, columnaCursor);
            mostrarEstado(mundo, materialElegido);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");

            String tecla = entrada.nextLine().trim().toUpperCase();

            if (tecla.equals("W") && filaCursor > 0) {
                filaCursor--;
            } else if (tecla.equals("S") && filaCursor < FILAS - 1) {
                filaCursor++;
            } else if (tecla.equals("A") && columnaCursor > 0) {
                columnaCursor--;
            } else if (tecla.equals("D") && columnaCursor < COLUMNAS - 1) {
                columnaCursor++;
            } else if (tecla.equals("0") || tecla.equals("1") || tecla.equals("2") || tecla.equals("3")) {
                materialElegido = Integer.parseInt(tecla);
            } else if (tecla.equals("E")) {
                mundo[filaCursor][columnaCursor] = materialElegido;
            } else if (tecla.equals("Q")) {
                editando = false;
            }
        }

        escribirMundoComoCodigo(mundo);
        entrada.close();
    }

    static void dibujarMundo(int[][] mundo, int filaCursor, int columnaCursor) {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(MOSAICOS[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mostrarEstado(int[][] mundo, int materialElegido) {
        int[] cantidades = new int[MOSAICOS.length];
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                cantidades[mundo[fila][columna]]++;
            }
        }

        System.out.println("Material: " + NOMBRES[materialElegido]);

        String resumen = "";
        for (int material = 0; material < NOMBRES.length; material++) {
            if (material > 0) {
                resumen = resumen + " | ";
            }
            resumen = resumen + NOMBRES[material] + ": " + cantidades[material];
        }
        System.out.println(resumen);
    }

    static void escribirMundoComoCodigo(int[][] mundo) {
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < FILAS; fila++) {
            String linea = "        { ";
            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (columna > 0) {
                    linea = linea + ", ";
                }
                linea = linea + mundo[fila][columna];
            }
            linea = linea + " }";
            if (fila < FILAS - 1) {
                linea = linea + ",";
            }
            System.out.println(linea);
        }
        System.out.println("};");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
