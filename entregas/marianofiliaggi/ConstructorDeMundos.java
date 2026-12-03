import java.util.Scanner;

public class ConstructorDeMundos {

    // ----- Parte que normalmente trae el esqueleto -----
    static final String[] MOSAICOS = { " . ", "[#]", "~~~", "^Y^" };
    static final String[] NOMBRES = { "suelo", "pared", "agua", "árbol" };
    static final int FILAS = 15;
    static final int COLUMNAS = 30;
    static final int FILA_INICIAL = 7;
    static final int COLUMNA_INICIAL = 15;

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    // ----------------------------------------------------

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] mundo = new int[FILAS][COLUMNAS]; // todo a 0 = suelo
        int filaCursor = FILA_INICIAL;
        int colCursor = COLUMNA_INICIAL;
        int material = 1; // al empezar, la pared

        boolean terminar = false;
        while (!terminar) {
            limpiarPantalla();

            // Dibujar el mundo
            for (int f = 0; f < FILAS; f++) {
                for (int c = 0; c < COLUMNAS; c++) {
                    if (f == filaCursor && c == colCursor) {
                        System.out.print("<O>");
                    } else {
                        System.out.print(MOSAICOS[mundo[f][c]]);
                    }
                }
                System.out.println();
            }

            // Contar casillas de cada material
            int[] cuenta = new int[4];
            for (int f = 0; f < FILAS; f++) {
                for (int c = 0; c < COLUMNAS; c++) {
                    cuenta[mundo[f][c]]++;
                }
            }

            // Líneas de estado
            System.out.println("Material: " + NOMBRES[material]);
            System.out.println("suelo: " + cuenta[0] + " | pared: " + cuenta[1]
                    + " | agua: " + cuenta[2] + " | árbol: " + cuenta[3]);
            System.out.print("WASD mover · 0-3 material · E poner · Q salir > ");

            // Leer la tecla
            String linea = teclado.nextLine();
            if (linea.length() > 0) {
                char tecla = Character.toLowerCase(linea.charAt(0));

                if (tecla == 'w') {
                    if (filaCursor > 0) {
                        filaCursor--;
                    }
                } else if (tecla == 's') {
                    if (filaCursor < FILAS - 1) {
                        filaCursor++;
                    }
                } else if (tecla == 'a') {
                    if (colCursor > 0) {
                        colCursor--;
                    }
                } else if (tecla == 'd') {
                    if (colCursor < COLUMNAS - 1) {
                        colCursor++;
                    }
                } else if (tecla == '0') {
                    material = 0;
                } else if (tecla == '1') {
                    material = 1;
                } else if (tecla == '2') {
                    material = 2;
                } else if (tecla == '3') {
                    material = 3;
                } else if (tecla == 'e') {
                    mundo[filaCursor][colCursor] = material;
                } else if (tecla == 'q') {
                    terminar = true;
                }
                // Cualquier otra tecla no hace nada
            }
        }

        // Escribir el mundo como código Java
        System.out.println();
        System.out.println("int[][] mundo = {");
        for (int f = 0; f < FILAS; f++) {
            System.out.print("        { ");
            for (int c = 0; c < COLUMNAS; c++) {
                System.out.print(mundo[f][c]);
                if (c < COLUMNAS - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print(" }");
            if (f < FILAS - 1) {
                System.out.print(",");
            }
            System.out.println();
        }
        System.out.println("};");

        teclado.close();
    }
}