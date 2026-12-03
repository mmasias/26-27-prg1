import java.util.Scanner;

public class reto003{

    static final String[] MOSAICOS = { " . ", "[#]", "~~~", "^Y^" };
    static final String[] NOMBRES = { "suelo", "pared", "agua", "árbol" };
    static final String CURSOR = "<O>";

    static final int FILAS = 15;
    static final int COLUMNAS = 30;

    static final int FILA_INICIAL = 7;
    static final int COLUMNA_INICIAL = 15;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] mundo = new int[FILAS][COLUMNAS];
        int filaCursor = FILA_INICIAL;
        int columnaCursor = COLUMNA_INICIAL;
        int material = 1;

        boolean jugando = true;
        while (jugando) {
            limpiarPantalla();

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

            int[] cuentas = new int[MOSAICOS.length];
            for (int fila = 0; fila < FILAS; fila++) {
                for (int columna = 0; columna < COLUMNAS; columna++) {
                    cuentas[mundo[fila][columna]]++;
                }
            }

            System.out.println("Material: " + NOMBRES[material]);
            String estado = "";
            for (int i = 0; i < cuentas.length; i++) {
                if (i > 0) {
                    estado += " | ";
                }
                estado += NOMBRES[i] + ": " + cuentas[i];
            }
            System.out.println(estado);

            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");
            String tecla = entrada.nextLine().trim();

            int nuevaFila = filaCursor;
            int nuevaColumna = columnaCursor;

            if (tecla.equalsIgnoreCase("w")) {
                nuevaFila--;
            } else if (tecla.equalsIgnoreCase("a")) {
                nuevaColumna--;
            } else if (tecla.equalsIgnoreCase("s")) {
                nuevaFila++;
            } else if (tecla.equalsIgnoreCase("d")) {
                nuevaColumna++;
            } else if (tecla.equals("0")) {
                material = 0;
            } else if (tecla.equals("1")) {
                material = 1;
            } else if (tecla.equals("2")) {
                material = 2;
            } else if (tecla.equals("3")) {
                material = 3;
            } else if (tecla.equalsIgnoreCase("e")) {
                mundo[filaCursor][columnaCursor] = material;
            } else if (tecla.equalsIgnoreCase("q")) {
                jugando = !jugando;
            }

            if (nuevaFila >= 0 && nuevaFila < FILAS && nuevaColumna >= 0 && nuevaColumna < COLUMNAS) {
                filaCursor = nuevaFila;
                columnaCursor = nuevaColumna;
            }
        }

        System.out.println();
        System.out.println("int[][] mundo = {");
        for (int fila = 0; fila < FILAS; fila++) {
            String linea = "        { ";
            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (columna > 0) {
                    linea += ", ";
                }
                linea += mundo[fila][columna];
            }
            linea += " }";
            if (fila < FILAS - 1) {
                linea += ",";
            }
            System.out.println(linea);
        }
        System.out.println("};");

        entrada.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
